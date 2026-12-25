# Sprint log

Notes from the sprint build runs. Newest first. Sprint 1 is live: it was merged to `main` in a5e22f4 on 24 Dec 2026. Newer work stays on its branch until the product owner approves it.

## 24 Dec 2026 · Grok review fixes (`grok-review/2026-12-24`)

**Built, ready for review**

- **#7:** My safety counts only cases on the current track, as the certificate does. Answer options use `aria-checked`.
- **#8:** Android backup and device transfer are off, to match the "on your device only" promise. The cost: progress doesn't move to a new phone.
- **#4:** Content-Security-Policy header. Android opens only https, http, mailto and tel links, and shows a message when no app can open one.
- **#9:** Kids get "Oops, I clicked" (never locked), a help path in the Report tab in place of the bank-card steps, and a grown-up card. Child helplines were checked on 24 Dec 2026.
- **#9, added 25 Dec 2026:** the help path has "I don't have a grown-up I feel safe with", a "Did it help?" step after telling someone, and "Feels off?" says to keep the chat instead of taking a screenshot. A qualified human safeguarding reviewer still needs to check all three.
- **#10:** "Spot the Trick" for Kids, and a new "Game Chat" dossier for Teens.
- **#11:** "Try a passkey on one account" for every track except Kids.
- **#6:** `sw.js` font fallback and error caching, docs, CI for the Android `fresh.json`, preview escaping, stricter `loadState`. `sw.js` is now `rfr-v0.7.0`.
- **#12:** "Profile" labels, this status line, and two source links that opened the wrong page (McAfee, The Daily Red Flag).

**Waiting for the product owner:** a contact email (#5), the Google Play target-age choice (`android/STORE-LISTING.md`), and a read of the Kids wording with a child aged 8 to 10.

**Not done:** "checked on" dates are unchanged, because not every source was re-checked (#12). Backup was not tested on a device (#8).

## 23 Dec 2026 · Sprint 1 · Calm confidence (`sprint/rfr-sprint-1`)

**Built, ready for review**

- **Item 13, no streaks + confidence view.** The streak, rank, daily goal, daily ring and total XP are gone. Points show only on each case report ("Points this case", "Right first time"). The Agent tab is now **My safety**:
  - **Choose your why.** The last onboarding step (it replaced the daily goal). It shows in the top bar and can be changed any time. Kids get their own two options.
  - **Safety map.** Areas of digital life (email, phone, bank, family chat, social media, work email, AI tools, home Wi-Fi; Kids: game account, trusted grown-up, family) light up as "Your next move" protections are marked Done. Tap an area to see and do what's in it. The player's why areas come first, and the next protection for their why is shown below.
  - **Gut-feel compass.** On a first try, the answer is locked in with "Not sure / A hunch / Sure". My safety then says, for example, "When you felt sure, you were right 8 times out of 10" (after 3 answers). Good catches don't count either way. It can be switched off in Settings.
- **Item 14, recovery pack.** New "I already clicked" dossier (every track except Kids, right after Money Moves): I clicked a link, I shared a code, I sent money. Each case ends with a recovery checklist that uses the player's country hotline. All three checklists are also in the Report tab. Sources: FTC and FCA on recovery scams.
- **Item 15, AI-era pack.** New "AI-era scams" dossier (Teens, Adults, Seniors, At work, after Feeds & AI): a call from family (cloned voice), a video call from the boss (deepfake; Arup 2024 example, Fortune source), AI tools and private data. New protection "Set one rule for AI tools", which lights the AI tools area.
- **Item 16, Everyday vs Advanced.** Everyday is the default. Ransom Room and Nation State are an opt-in Advanced track (Settings switch, or "Add Advanced cases" at the end of Cases), offered on every track except Kids.

**Choices made**

- `xp` is still saved (not shown), so nothing is lost if the PO wants a points view later. Retired fields `streak`, `lastDay`, `daily` and `goal` are dropped from old saves.
- Players who already closed an Advanced case get the Advanced track switched on automatically.
- With Advanced on, both Ransom Room and Nation State are added for every non-Kids track. Before, Seniors had neither and At work had no Nation State.
- Seniors and Teens never get office-only protections (call-back rule, work reporting).
- Item 15's doc row mentions the weekly pipeline tagging AI-era cases. It isn't in the Refinery acceptance, and the weekly content files belong to the Saturday task, so it was not built.
- `sw.js` is now `rfr-v0.6.0`. `privacy.html` lists the new on-device data (why, how-sure totals), dated 23 Dec 2026.

**Checks run**

- `node --check` on every inline script in both HTML files, and `validate-fresh.mjs`: pass.
- Headless Chromium at 390px on the test page: onboarding with the why step, a full case with misses and the gut-feel buttons, the case report, My safety (map, area details, Done updating the map, compass), Kids My safety, all three recovery cases and all three AI-era cases (Seniors, Teens, Singapore and "Somewhere else"), the Report tab checklists, the Advanced switch and invitation, old saves with streak/hearts/daily/goal fields. No errors from the app.
- Not checked: Google Fonts are blocked in the build sandbox. The Android project was not compiled; its `index.html` got the same changes and passes `node --check`.

**Still to do in this sprint**

- Item 17 ("Send this case" share link, Could).
- Item 1 (MVP review on Vercel) is the product owner's own play-through.

**Waiting for the product owner:** nothing.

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
