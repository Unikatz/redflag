# Sprint log

Notes from the sprint build runs. Newest first. Nothing on this branch is live until the product owner approves it at the sprint review.

## 30 Dec 2026 · Nothing new to build

- Every build item in Sprint 1 (9 to 17, 25 to 29) is already in review, and each one's commit is on this branch. Only item 1 (the PO's own play-through on Vercel) is left, and it isn't a build item.
- Merged main into this branch to bring in the weekly cases for the week of 26 Dec 2026. No conflicts.
- **Checks run:** `node --check` on every inline script in both HTML files, `validate-fresh.mjs` (week 2026-12-26, 3 cases, 11 exercises), `build-preview.mjs`: pass. Headless Chromium at 390px: the test page opens on the first screen, and an old save with `streak` and `hearts` reloads. No errors from the app (only blocked Google Fonts and the file:// fetch of fresh.json in the sandbox).
- **Still on hold:** item 17 stays on this branch; the 24 Dec build stays live.
- **Waiting for the product owner:** nothing. Friday's sprint review can show everything.

## 29 Dec 2026 · Fixes 25 to 29 built (PO asked for them now, not Wednesday)

**Built, ready for review** (Friday, with Guardian)

- **25, good catch.** Calling a safe message a scam is a Good catch: it is cleared, doesn't come back, isn't saved for Look again, counts as right first time, and the footer is calm green with "Next". It doesn't count for or against the "how sure" totals. Choice: in Spot the red flags, finding every red flag but also tapping a safe part is a good catch too (no bonus points, so tapping everything isn't rewarded).
- **26, Nation State opt-in only.** Advanced cases show only after the player switches Advanced on. Removed the 23 Dec rule that switched Advanced on for old saves with a closed Ransom Room case, which put Nation State in front of At work players who never chose it. Closed Advanced cases stay saved.
- **27, office AI cases.** "A video call from the boss" and "AI tools and private data" are At work only (not Adults either, as written in item 27). Teens, Adults and Seniors keep "A call from family"; their AI-era dossier reads "Cloned voices: when a call from family isn't really them". Lesson keys didn't change, so saves still load.
- **28, Gut-feel compass off by default.** New players start with it off. Old saves start with it off too, because it was on without being asked; their totals are kept. Turning it on in Settings is remembered (`gutChosen`). When it's off and unused, My safety shows only how to turn it on.
- **29, docs.** Removed the Weekly seasons, Circle of care and Field notebook lines from the android/README.md roadmap. Counts are now 10 dossiers, 22 cases, 110 exercises; Everyday cases per track: Kids 8, Teens 14, Adults 14, Seniors 12, At work 16, plus 4 Advanced. The track table and test checklist match the app.
- `sw.js` is now `rfr-v0.6.2`.

**Checks run:** `node --check` on both HTML files, `validate-fresh.mjs`, `build-preview.mjs`: pass. Headless Chromium at 390px, web test page and Android copy: good catch on a safe message and in Spot the red flags, case lists for all five tracks with Advanced off and on, an old At work save with a closed Ransom Room case and the compass on, My safety and Settings on Seniors, the share card. No errors from the app.

**Still on hold:** item 17 stays on this branch; the 24 Dec build stays live.

## 29 Dec 2026 · Product owner hold and fixes

- **Hold:** the 24 Dec build stays live for testers. Item 17 (Send this case) stays on this branch and is not merged to main yet.
- **Fixes for Wednesday's build** (Refinery items 25 to 29, approved Musts in Sprint 1, to be checked at Friday's review with Guardian):
  - 25: a good catch (flagging a safe message) is not a miss, doesn't come back as Look again, and doesn't lower Right first time.
  - 26: Nation State only in the opt-in Advanced track, not on by default for Seniors or At work.
  - 27: the boss video call and AI tools with client data cases are on At work only, not Seniors or Teens.
  - 28: Gut-feel compass off by default, an option players can turn on.
  - 29: remove the Weekly seasons, Circle of care and Field notebook roadmap lines from android/README.md; update the case counts in README.md and the track table in android/README.md.

## 28 Dec 2026 · Sprint 1 · Calm confidence (`sprint/rfr-sprint-1`)

Main already had items 9 to 16 (released 24 Dec for MVP testing). Merged main into this branch first.

**Built, ready for review**

- **Item 17, Send this case.** Every finished case (weekly ones and replays too) ends with a "Send this case to someone" card. It shows the exact message first, then WhatsApp, Telegram and Copy message buttons, plus "Other apps" where the phone offers a share sheet. The message names the case and its dossier and links to the site. It never includes points or answers.

**Choices made**

- No card on the Kids track: sending links in chat apps is a grown-up's choice.
- The link opens the app's home, not the case itself. A link straight into one case would need a new start-up path; it can be a later item if the PO wants it.
- The app sends nothing itself. The buttons open WhatsApp or Telegram's own share pages, so no new network call is made by the app. On Android the link opens the phone's WhatsApp or Telegram.
- Outside the website (Android, test pages) the link is `https://redflag-psi.vercel.app/` (the repo's homepage). Change `SITE` in `index.html` if the domain changes.
- `privacy.html` explains the share buttons, dated 28 Dec 2026. `sw.js` is now `rfr-v0.6.1`.

**Checks run**

- `node --check` on every inline script in both HTML files, `validate-fresh.mjs`, `build-preview.mjs`: pass.
- Headless Chromium at 390px: case report on Adults, Seniors, a weekly case and the Android copy show the card; Kids shows none; links and copy button checked. No errors from the app (only blocked Google Fonts and the file:// fetch of fresh.json in the sandbox).

**Grok team:** no new comments on the open `grok-review` issues since the last replies. No ideas drafted.

**Still to do in this sprint:** item 1 (MVP review on Vercel) is the product owner's own play-through. All build items are now in review.

**Waiting for the product owner:** nothing.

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
