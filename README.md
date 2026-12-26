# SONORA (Phase 1)
Your Music. Your Mood. Your World.

## Chalane ka tareeka
1. Zip extract karein. Android Studio > Open > `Sonora` folder.
2. JDK 17 select karein (Settings > Build Tools > Gradle).
3. Gradle Sync hone dein (internet chahiye). SDK 35 maange to install karein.
4. Phone par USB debugging on karke Run dabayein.

## Plan
| Phase | Kaam | Done kab maanenge |
|---|---|---|
| 1 | Project, theme, 5 tabs, Hilt setup | App khule, tabs chalein |
| 2 | Permission, MediaStore scan, Room, local search | Phone ke asli gaane list hon |
| 3 | Media3 player, MediaSessionService, mini player | Screen off par bhi baje |
| 4 | Audio features se mood, confidence, manual correction, WorkManager | Corrections rescan ke baad bhi rahein |
| 5 | YouTube search + official player, Spotify API | Sources alag labelled hon |
| 6 | Playlists, favourites, equalizer, sleep timer | Restart ke baad data rahe |
| 7 | Saare tests, optimization, APK | Testing report |

Architecture: MVVM + Clean (`ui`, `domain`, `data`). `domain` aur `data` Phase 2 mein banenge.

## Limitations
- YouTube: background/screen-off playback aur download allowed nahi.
- Spotify: playback par account aur API restrictions hain; Phase 5 mein latest rules check karenge.
- AI: pehle simple audio-feature classifier. Punjabi/Bhojpuri/Bollywood jaisi categories metadata par nirbhar hongi; unsure gaane "Needs Review" mein.
