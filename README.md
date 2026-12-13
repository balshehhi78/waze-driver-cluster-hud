# waze-driver-cluster-hud

An Android companion bridge that reads live navigation notifications from Waze and renders a clean driver-focused HUD / secondary display (instrument cluster or head-up display) view.

## Features
- Listens to active Waze navigation notifications via `NotificationListenerService`.
- Extracts turn instructions, distances, and alert text in real time.
- Displays a minimalist, high-contrast overlay or secondary screen (`Presentation`) for instrument clusters or HUDs.
- Optional horizontal mirror mode for windshield Head-Up Display (HUD) projection.

## Project Structure
- `app/src/main/AndroidManifest.xml` — Required permissions and service declarations.
- `app/src/main/java/com/wazeclusterhud/WazeNotificationListener.kt` — Parses incoming Waze notifications.
- `app/src/main/java/com/wazeclusterhud/DriverScreenPresentation.kt` — Renders navigation data on a secondary display.

## Setup
1. Clone or download the repository and open it in Android Studio.
2. Install Waze on the target Android device/head unit.
3. Grant **Notification Access** and **Display over other apps** permissions to the app.

## Disclaimer
This project is an independent open-source utility and is not affiliated with or endorsed by Waze or Google.
