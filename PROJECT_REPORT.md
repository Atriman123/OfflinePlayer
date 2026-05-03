# Development Report: OfflinePlayer Music App

## 1. App Overview
**OfflinePlayer** is a modern, high-performance Android music player built using Java and XML layouts. It follows the **Material 3 (M3)** design system to provide a premium, dark-themed user experience.

## 2. Key Features
*   **Dynamic Library Loading**: Automatically scans the device for audio files using the Android MediaStore API.
*   **Modern Playback Controls**: Includes Play/Pause, Next, Previous, and a Repeat toggle.
*   **Interactive Mini-Player**: A persistent bottom bar that shows current song info and progress while browsing.
*   **Real-time Progress Tracking**: A synchronized SeekBar that allows users to seek through tracks with time indicators.
*   **Auto-Play Logic**: Intelligently plays the next track in the list when the current one finishes.
*   **Material 3 UI**: Features rounded cards, marquee text for long titles, and specialized dark-mode color palettes.

## 3. Challenges Faced & Solutions

### A. Permission Evolution (Android 13+)
*   **Problem**: In newer Android versions (API 33+), the traditional `READ_EXTERNAL_STORAGE` permission no longer works for media.
*   **Solution**: Implemented a conditional check. The app now requests `READ_MEDIA_AUDIO` for Android 13+ and falls back to `READ_EXTERNAL_STORAGE` for older devices.

### B. Toolchain & SDK Compatibility
*   **Problem**: Initial attempts to use the experimental Android SDK 36 failed because the development environment lacked the necessary `jlink` executables.
*   **Solution**: Downgraded the `compileSdk` and `targetSdk` to **35 (Stable)**. This ensured full compatibility with the current build tools while still supporting modern features.

### C. Material 3 Resource Errors
*   **Problem**: During the UI upgrade, several Material 3 attributes like `onPrimaryContainer` were not resolving because the naming convention in M3 requires the `color` prefix (e.g., `colorOnPrimaryContainer`).
*   **Solution**: Audited all XML layouts and corrected the attribute names to align with the Material 3 specification.

### D. Synchronizing UI with Audio State
*   **Problem**: Updating a SeekBar every second without lagging the UI or causing "jumping" when the user tries to manually seek.
*   **Solution**: Used a `Handler` with a `Runnable` (polling every 1000ms) and added a `fromUser` check in the `OnSeekBarChangeListener` to ensure manual seeks take priority over automatic updates.

### E. Memory Management
*   **Problem**: Audio players are notorious for "leaking" memory if the `MediaPlayer` is not properly shut down.
*   **Solution**: Implemented a robust `onDestroy()` method that releases the `MediaPlayer` and clears all `Handler` callbacks when the app is closed.

## 4. File Structure Summary
*   `MainActivity.java`: Core logic, permissions, and media control.
*   `Song.java`: Data model for music tracks.
*   `SongAdapter.java`: RecyclerView management and UI highlighting.
*   `activity_main.xml`: Main layout with Mini-Player.
*   `item_song.xml`: Individual song card design.
*   `themes.xml`: Dark mode styling definitions.
