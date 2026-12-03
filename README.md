# My Remote

One Android app to control your **TV, AC and RGB lights** — with scenes, schedules, rooms, themes and more.
Free, no ads, built for personal use.

## Status
Early build. The app skeleton and the **10-category home screen** are ready. Hardware control (TV, AC, lights)
is added step by step — see `CLAUDE.md` for the plan and current progress.

## The 10 areas
1. **TV Remote** — D-pad, keyboard, volume, mouse mode
2. **TV Shortcuts** — open apps, favourites, source
3. **AC Control** — on/off, temperature, mode, fan, timer (via the phone's IR blaster)
4. **RGB Lights** — colour, brightness, moods, effects
5. **Scenes** — one tap runs many devices (e.g. "Movie Night")
6. **Schedules** — timers and automatic actions
7. **Rooms** — all devices organised by room
8. **From Anywhere** — control home devices while away (optional, advanced)
9. **Themes** — dark / light / AMOLED, accent colours, widgets
10. **Smart Extras** — usage logs, voice, lock, backup

## How it is built
No Android Studio needed on the laptop. Every push to `main` makes **GitHub Actions** build an APK and publish it
on the **Releases** page — download it on the phone and install.

## Tech
Kotlin + Jetpack Compose + Material 3. Android 8.0 (API 26) and above.
