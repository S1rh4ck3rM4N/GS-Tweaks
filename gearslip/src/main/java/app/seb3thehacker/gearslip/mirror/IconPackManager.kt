package app.seb3thehacker.gearslip.mirror

import android.content.Context
import android.content.Intent
import android.content.res.Resources
import android.graphics.drawable.Drawable
import android.util.Xml
import org.xmlpull.v1.XmlPullParser

/** Resolves installed Arcticons replacements for launcher activities. */
internal object IconPackManager {

    private const val PACKAGE = "com.donnnno.arcticons"

    @Volatile private var cachedPackageVersion: Long? = null
    @Volatile private var checkedForPack = false
    @Volatile private var enabled = true
    @Volatile private var cachedResources: Resources? = null
    @Volatile private var componentDrawables: Map<String, String> = emptyMap()

    /** Whether the supported icon pack is installed on this device. */
    fun isInstalled(context: Context): Boolean = runCatching {
        context.packageManager.getPackageInfo(PACKAGE, 0)
    }.isSuccess

    /** Enables or disables Gearslip's use of the installed pack and invalidates its cached map. */
    @Synchronized
    fun setEnabled(on: Boolean) {
        if (enabled == on) return
        enabled = on
        checkedForPack = false
        cachedPackageVersion = null
        cachedResources = null
        componentDrawables = emptyMap()
    }

    /** Refreshes the pack once per installed-app scan, including detecting installation/removal. */
    @Synchronized
    fun prepare(context: Context) {
        if (!enabled) {
            cachedPackageVersion = null
            cachedResources = null
            componentDrawables = emptyMap()
            checkedForPack = true
            return
        }
        val packageInfo = runCatching {
            context.packageManager.getPackageInfo(PACKAGE, 0)
        }.getOrNull()
        if (packageInfo == null) {
            cachedPackageVersion = null
            cachedResources = null
            componentDrawables = emptyMap()
            checkedForPack = true
            return
        }

        val version = packageInfo.longVersionCode
        if (checkedForPack && cachedPackageVersion == version && cachedResources != null) return

        val resources = runCatching {
            context.packageManager.getResourcesForApplication(PACKAGE)
        }.getOrNull()
        if (resources == null) {
            cachedPackageVersion = null
            cachedResources = null
            componentDrawables = emptyMap()
            checkedForPack = true
            return
        }

        cachedResources = resources
        componentDrawables = readAppFilter(context, resources)
        cachedPackageVersion = version
        checkedForPack = true
    }

    /** Resolves the app's launcher activity and returns its Arcticons drawable, if mapped. */
    fun loadIcon(context: Context, packageName: String): Drawable? {
        val manager = context.packageManager
        val launchIntent = manager.getLaunchIntentForPackage(packageName) ?: return null
        val activityName = launchIntent.component?.className
            ?: runCatching { manager.resolveActivity(launchIntent, 0)?.activityInfo?.name }.getOrNull()
            ?: return null
        return loadIcon(context, packageName, activityName)
    }

    /** Returns an Arcticons drawable for this app activity, or null when it has no mapping. */
    fun loadIcon(context: Context, packageName: String, activityName: String): Drawable? {
        if (!checkedForPack) prepare(context)
        val resources = cachedResources ?: return null
        val component = "ComponentInfo{$packageName/$activityName}"
        val shortActivity = activityName.removePrefix(packageName).takeIf { it != activityName }
        val shortComponent = shortActivity?.let { "ComponentInfo{$packageName/$it}" }
        val drawableName = componentDrawables[component]
            ?: shortComponent?.let(componentDrawables::get)
            ?: return null
        val drawableId = resources.getIdentifier(drawableName, "drawable", PACKAGE)
        if (drawableId == 0) return null
        return runCatching { resources.getDrawable(drawableId, context.theme) }.getOrNull()
    }

    private fun readAppFilter(context: Context, resources: Resources): Map<String, String> {
        val xmlId = resources.getIdentifier("appfilter", "xml", PACKAGE)
        if (xmlId != 0) {
            val parser = resources.getXml(xmlId)
            return try {
                parse(parser)
            } catch (_: Exception) {
                emptyMap()
            } finally {
                parser.close()
            }
        }

        val rawId = resources.getIdentifier("appfilter", "raw", PACKAGE)
        if (rawId != 0) {
            return runCatching {
                resources.openRawResource(rawId).use { input ->
                    val parser = Xml.newPullParser()
                    parser.setInput(input, "UTF-8")
                    parse(parser)
                }
            }.getOrDefault(emptyMap())
        }

        // Some icon packs expose appfilter.xml as an asset instead of a compiled resource.
        return runCatching {
            context.createPackageContext(PACKAGE, 0).assets.open("appfilter.xml").use { input ->
                val parser = Xml.newPullParser()
                parser.setInput(input, "UTF-8")
                parse(parser)
            }
        }.getOrDefault(emptyMap())
    }

    private fun parse(parser: XmlPullParser): Map<String, String> {
        val mappings = HashMap<String, String>()
        var event = parser.eventType
        while (event != XmlPullParser.END_DOCUMENT) {
            if (event == XmlPullParser.START_TAG && parser.name == "item") {
                val component = parser.getAttributeValue(null, "component")
                val drawable = parser.getAttributeValue(null, "drawable")
                if (!component.isNullOrBlank() && !drawable.isNullOrBlank()) {
                    mappings[component] = drawable
                }
            }
            event = parser.next()
        }
        return mappings
    }
}
