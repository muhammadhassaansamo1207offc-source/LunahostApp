# Lunasons App

Android wrapper app for the Lunahost hosting site (`https://hosting.lunasons.com`).
It's a WebView pointed at your live site, so it's already "connected to the
database" the same way the website is — through your existing PHP backend.
**No database credentials live in this app.**

## What's fixed here

- **Default white theme**, forced on even if the phone is in system dark mode
  (`AppCompatDelegate.MODE_NIGHT_NO` + a `values-night` theme override).
- **The black flash when switching apps** — this happens when the WebView
  surface or the window background is unset/black for the one frame before
  the page repaints. Fixed by:
  - White `windowBackground` baked into the theme (so there's nothing black
    for the system to show before your content draws).
  - `webView.setBackgroundColor(Color.WHITE)` set immediately in `onCreate`
    *and* re-applied in `onResume` (the exact moment of switching back in).
  - WebView's own "force dark" / algorithmic darkening turned off, since
    that's a separate mechanism from the app theme and can repaint content
    dark on its own.
  - Window-switch animation disabled (`windowAnimationStyle=@null`,
    `windowDisablePreview=true`) so there's no transition frame to flash at all.

## Build it

**Option A — Android Studio:** open this folder, let it sync, press Run.

**Option B — GitHub Actions (matches your RecruitShooter setup):** push this
to a repo and the included workflow (`.github/workflows/build.yml`) builds a
debug APK and uploads it as a build artifact — no local Android Studio needed.

**Option C — command line** (needs a local Android SDK):
```
./gradlew assembleDebug
```
APK lands at `app/build/outputs/apk/debug/app-debug.apk`.

## If you want the native (non-WebView) route later

The current app wraps the live site. If you later want real native screens
calling JSON endpoints from the PHP backend instead, that's a much bigger
rebuild — happy to help with specific endpoints when you're ready.
