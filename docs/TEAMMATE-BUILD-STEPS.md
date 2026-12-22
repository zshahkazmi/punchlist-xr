# Teammate build steps (emulator PC: 16GB+ RAM, GTX 1060+ class GPU)
1. Install Android Studio + PICO Spatial SDK + PICO emulator (official docs).
2. Create project from PICO Kotlin template; copy domain/ + test/ in.
3. Render pins as entities at SpatialPin coordinates; colour by severity.
4. Wire panel UI to domain logic; run unit tests.
5. Build APK, test in emulator, record <3min demo video.
6. Report exact SDK versions used; no invented APIs.
