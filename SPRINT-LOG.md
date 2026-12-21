# Sprint log

Notes from the sprint build runs. Newest first. Nothing on this branch is live until the product owner approves it at the sprint review.

## 21 Dec 2026 · Sprint 1 · Calm confidence (`sprint/rfr-sprint-1`)

First run with push access. Items 9 to 12 were built again from their acceptance criteria, because earlier builds never reached GitHub.

**Built, ready for review**

- **Item 9, vision and copy.** New vision on the first screen, the Cases home, the README files and the page descriptions. Plain words on the first 3 screens. Draft store listing in `android/STORE-LISTING.md`.
- **Item 10, blame-free feedback.** Shields are gone. A miss says "Good try", names the red flag or clue, and comes back for a second look. Calling a safe message a scam is a "Good catch" (+2 XP). Red miss colours are now amber.
- **Item 11, Your next move.** Every case, weekly ones too, ends with one protection of 5 minutes or less, with steps and a Done button. Done can be undone. Kids have their own set to do with a grown-up.
- **Item 12, confidence pulse.** "I know what to do if something feels off" (1 to 5) before the first case and after every 5th case closed. It can be skipped, and still shows later if the app was closed first.

**Choices made**

- Team mode only ever meant "no shields", so its switch and label went too. The At work track stays.
- Drills and replays don't count towards "every 5th case". Weekly cases do.
- Players who already closed cases skip the "before the first case" question. Their first one comes at their next 5th case.
- Old saves keep XP, cases and settings. Retired fields (`hearts`, `team`) are dropped, and damaged fields fall back to defaults.
- Reset progress now clears closed cases straight away. Before, they could stay until a restart.
- `privacy.html` now lists what the new features store on the device, dated 21 Dec 2026.
- `sw.js` version is now `rfr-v0.5.0`.

**Checks run**

- `node --check` on every inline script in both HTML files, and `validate-fresh.mjs`: pass.
- Headless Chromium at 390px on the web test page and the Android copy: every case in all five tracks, misses on each question type, the pulse timing, old and damaged saves. No errors from the app.
- Not checked: Google Fonts are blocked in the build sandbox, so screens were checked with fallback fonts. The Android project was not compiled.

**Still to do in this sprint**

- Item 13 (remove streaks, confidence view), then 14, 15, 16 and 17. The streak, rank and XP total stay on screen until item 13.
- Item 1 (MVP review on Vercel) is the product owner's own play-through.

**Waiting for the product owner:** nothing.
