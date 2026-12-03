# My Remote: universal remote + smart-home app (Android)

Handover notes for Claude. Read this first in every session in this folder.

## What we are building
An Android app that controls the user's (Guru's) devices from one place: TV, AC, RGB lights, with scenes,
schedules, rooms, themes and extras. Goal: replace paid universal-remote apps with a free, ad-free, own app.
Shared as an APK (not Play Store for now). Plain-language, teaching style — Guru is still learning.

## Guru's devices (confirmed 2026-12-03)
- **Phone the app runs on:** iQOO Neo 6 5G, Android. **HAS an IR blaster** (top edge) — so IR control works.
- **TV:** TCL 43P6L (43-inch **Google TV**). Best controlled over **Wi-Fi** using the **Android TV Remote
  protocol v2** (PIN pairing + mutual TLS, no developer mode). Gives D-pad, keyboard typing, app launch, power.
  IR is only a backup for basic buttons (IR cannot type or launch apps). Also support top ~10 TV brands by IR.
- **AC:** brand TBC — build for top ~10 brands, get **TCL perfect first**. NOTE: AC IR is NOT simple button
  codes; each command is a long **state frame** (temp+mode+fan+power together), brand-specific, and usually needs
  **testing on the phone** to confirm. Do not ship fake/guessed AC codes as if verified.
- **RGB lights:** Guru controls them today with a Play Store RGB remote app via the "normal remote" — most likely
  an **IR 44-key strip**. Plan: send the standard 44-key NEC codes from the phone IR blaster. CONFIRM the strip
  type (IR vs Bluetooth) before building Step 6.

## Current status (2026-12-03)
- **Step 1 + 2 done (skeleton):** Gradle project, GitHub Actions APK build, Material 3 theme (dark/light/system
  toggle), and the home screen showing the **10 categories** as tiles. Each tile opens a preview screen listing
  that category's planned features and which step builds them. No hardware wired yet.
- **Not committed or pushed yet** — waiting for Guru's OK (Guru's rule: ask before every commit and push).
- Cannot build or run on this laptop (work laptop: no Android Studio/SDK/JDK, and must not install them).
  APK is built by GitHub Actions and downloaded on the phone, same as the PaisaTrack project.

## The 10 categories (see app/src/main/java/com/myremote/model/Categories.kt)
1. TV Remote (Step 5)  2. TV Shortcuts (Step 5)  3. AC Control (Step 4)  4. RGB Lights (Step 6)
5. Scenes (Step 7)  6. Schedules (Step 7)  7. Rooms (Step 3)  8. From Anywhere (Step 9)
9. Themes (Step 8)  10. Smart Extras (Step 8)

## Build steps (the agreed order)
1. Project skeleton + CI (DONE).
2. Navigation + theme + 10 category screens as previews (DONE).
3. Rooms + "add a device" + local storage (Room database).
4. AC via IR (first real hardware control — easiest win). Test on phone.
5. TV: power + app-launch + volume, then D-pad / keyboard / mouse (Android TV Remote v2). Hardest part.
6. RGB lights (confirm IR vs Bluetooth first).
7. Scenes + Schedules engine.
8. Themes polish, widget, lock, usage log.
9. (Optional) Control-from-anywhere via Tailscale + an always-on home device.
Each step ends with: push -> Actions builds APK -> Guru installs & tests -> fix.

## Stack & versions (mirrors the working PaisaTrack setup)
- Kotlin + Jetpack Compose + Material 3. minSdk 26, compile/target 35, Java 17.
- AGP 8.7.3, Kotlin 2.0.21, Compose BOM 2024.12.01, Gradle 8.11.1 (provided by setup-gradle in CI; no wrapper in repo).
- Room (SQLite) to be added in Step 3. INTERNET + TRANSMIT_IR permissions already declared.

## Rules (important)
- **Ask Guru before every commit and push.** Never push on your own.
- Git identity for this personal repo (set locally, not --global): name **Guru**, email **apexgurut@gmail.com**.
- Remote: https://github.com/guru-1212/remote.git (branch main).
- No signing key yet -> CI builds a **debug** APK (reinstalls may need uninstalling the old one first). Add a
  signing key later (outside the repo) for smooth updates, like PaisaTrack.
- Keep it simple; explain in plain language with short steps.
