# About This Fork

The goal of this fork is simple: to add features and tweaks that I personally find interesting while staying as close to the original Gearslip project as possible. I have no intention of reinventing the wheel or changing the underlying foundation unless absolutely necessary. Wherever possible, existing functionality will be preserved, even if its behaviour is adjusted to better suit my preferences.

The changes in this fork may be my own ideas, or features suggested by others that I've come across and liked enough to experiment with. Not every idea originates with me, and I'll do my best to give credit where it's due.

I'm not a professional software developer, and this is my first time managing a project on GitHub. I also can't promise that this fork will be actively maintained. That said, as long as I'm using Gearslip, I'll do my best to share the personal tweaks and improvements I make so others can try them too.

# GS-Tweaks

## Features & Customizations

For information about the original Gearslip app and its features, see the [official Gearslip project](https://github.com/twinksoftware/Gearslip).

The following is a summary of the additional features and changes included in GS-Tweaks.

## Appearance & Interface

- **Dark interface:** Keeps the app and car display styled with black backgrounds and white text and icons.
- **Outlined interface elements:** Adds white outlines to music controls, navigation elements, and other selected interface components to make them easier to distinguish.
- **Transparent app tiles:** Removes solid backgrounds from app icons on the car display for a cleaner appearance.
- **Updated player appearance:** Refines the music player and navigation bar styling while keeping the original functionality.

## App Selection & Customization

- **Show All Phone Apps:** A toggle that lets you choose whether all compatible apps installed on your phone appear on the car display. Requires Shizuku.
- **Synchronized app visibility:** The Show All setting stays consistent between the phone and car.
- **Manual app selection:** Apps you manually select remain visible even when Show All is turned off.
- **Custom app icons:** Adds support for the Arcticons icon pack, giving supported apps an alternative appearance on the car display.
- **Custom icon toggle:** Lets you turn Arcticons support on or off without changing your phone's system-wide icon settings.
- **Automatic icon fallback:** If a matching custom icon isn't available, the app uses the original icon instead.
- **Shortcut icon support:** Custom icons also work for pinned apps, map shortcuts, and music shortcuts.
- **App Colors compatibility:** Keeps the original App Colors setting and its saved preference, although its effect is temporarily disabled while custom icons are enabled.
- **Simplified app settings:** Removes the Recommended Apps sections from the setup guide and Apps menu to keep things less cluttered.

## Driving Behaviour & Restrictions

- **No moving-vehicle screen lock:** The interface no longer locks simply because the vehicle is moving.
- **Driving detection retained:** GPS and vehicle-speed detection remain in place, preserving the existing detection and restriction handling.

## Audio & Notifications

- **Shizuku status warning:** If Shizuku is selected as the audio source but isn't running, a warning appears on the car display.
- **Clearer audio troubleshooting:** Makes it easier to identify why audio may not be working when Shizuku is selected.

## Diagnostics & Debug Information

- **Advanced car sensor logging:** Provides additional logging of car sensor information to help investigate issues and understand what the vehicle is reporting.
- **Dedicated Debug Info section:** Moves Debug Info into its own entry under the app settings.
- **Dated change history:** Includes a changelog showing the changes made to the fork.
- **Latest 10 entries:** Keeps the Debug Info changelog limited to the ten most recent entries.
- **Consistent version numbering:** Uses a four-part version format (`0.x.y.z`), with the final number tracking changes made to this fork.

## Screenshots

### Headunit Style
<img width="3120" height="1440" alt="11453" src="https://github.com/user-attachments/assets/362756b8-6857-44fc-97dc-ef51f13dc84f" />

### Car Menu Style
<img width="3120" height="1067" alt="11452" src="https://github.com/user-attachments/assets/eca17da0-b7c2-47f6-94b2-efdd830679a5" />

### Show All Apps/Arcticons Toggles (GS App)
<img width="1256" height="4100" alt="11451" src="https://github.com/user-attachments/assets/731866b0-0738-497d-805f-9e820a62bf27" />

### Show All Apps Toggle (On Head Unit)
<img width="3120" height="1440" alt="11455" src="https://github.com/user-attachments/assets/f4870e6a-7c11-4541-a8e8-962add8e4291" />


### Shizuku Not Running Warning
<img width="2422" height="672" alt="11450" src="https://github.com/user-attachments/assets/b2ccdd18-1b3a-4a6a-b0af-ded68eceeca8" />

## AI Disclosure

AI is used to help write the code behind these changes. My usual approach is to explain what I'd like to accomplish and have AI work out the implementation. If it gets stuck, takes an approach I don't like, or I think there's a better way to handle something, I'll step in and guide or modify the code myself. AI does much of the coding, but the ideas, decisions, testing, and direction come from me.
