# Red Flag Run: Android MVP

**Vision:** help anyone, anywhere, feel confident rather than afraid around new tech, by practising real scams safely and always knowing what to do next.

Red Flag Run is a case-file style learning game. Players practise real scams safely, in short cases. Store wording is in `STORE-LISTING.md`. Mascot: **Pip**, a little shield with a red flag.

---

## Build and run

1. Install **Android Studio** (Ladybug or newer) with Android SDK 36.
2. **File → Open** and choose this repo's `android` folder.
3. Let Gradle sync. Android Studio downloads Gradle 8.11 and the Android plugin. Accept any upgrade suggestion it offers.
4. Plug in a phone with USB debugging on, or start an emulator, then press **Run ▶**.
5. To make an installable file for reviewers: **Build → Build App Bundle(s) / APK(s) → Build APK(s)**. The APK lands in `app/build/outputs/apk/debug/`. Share it, and reviewers install it by allowing "unknown sources".

No API keys or backend are needed. The game runs fully offline. Fonts load from Google Fonts when the phone is online, and the app falls back to system fonts otherwise.

## How it's built

| Part | What it is |
|---|---|
| `app/src/main/assets/index.html` | The whole game (HTML/CSS/JS, one file, no libraries) |
| `MainActivity.kt` | A native WebView shell. It serves the game from a secure local origin so progress persists, handles edge-to-edge insets and the back button, and opens outside links in the browser |
| `res/` | App name, theme and an adaptive launcher icon (Pip) |

Progress is saved on the device: finished lessons, points per case, the player's chosen "why", how-sure totals, protections marked as done, confidence answers and questions to look at again. Nothing is collected or sent anywhere. Android cloud backup and phone-to-phone transfer are off (`AndroidManifest.xml`, `res/xml/data_extraction_rules.xml`), so progress doesn't move to a new phone.

To update the game content, edit `UNITS` in `index.html`. Every exercise is one line built with a small helper (`C`, `P`, `F`, `M`, `O`).

---

## What's in the MVP

**Learning loop (Duolingo-style)**
- Onboarding: choose an age group, country and what matters most to you ("Choose your why")
- Lesson path of units and lessons, which unlock in order with a START marker
- Blame-free feedback. A miss costs nothing, names the red flag and comes back for a second look
- "Good catch": calling a safe message a scam earns a small reward for being careful
- Points live inside a case only (with a perfect-case bonus). No streaks, ranks, daily goals or leaderboards
- Wrong answers come back at the end of the lesson and are saved for Practice
- "Your next move" at the end of each case: one real protection, 5 minutes or less, with steps and a Done button
- Recovery cases ("I already clicked"): clicked a link, shared a code, sent money. Each ends with a step-by-step recovery checklist, also kept in the Report tab
- AI-era cases: a cloned family voice call, a deepfake video call from a "boss", and private client data in AI tools
- Everyday is the default track. Ransomware and nation-state cases are an opt-in Advanced track (switch in My safety, or "Add Advanced cases" at the end of Cases). Not offered on the Kids track
- Confidence pulse: "I know what to do if something feels off" (1 to 5) before the first case and after every 5th case closed. Players can skip it
- A case report showing points for this case and answers right first time
- My safety tab: the player's why, a Safety map that lights up as real protections are switched on, and a Gut-feel compass ("when you felt sure, you were right 8 times out of 10")
- Sound and haptic feedback (toggle in My safety)

**5 exercise types**
1. **Scam or legit?** A realistic message card
2. **Multiple choice**
3. **Spot the red flags.** Tap the suspicious parts of a message
4. **Match the pairs.** Terms and meanings
5. **Put in order.** Response steps

**Every age**

| Track | Path |
|---|---|
| Kids (8 to 12) | Basics, Game On, Oops I clicked, Texts & Calls, Feeds & AI |
| Teens (13 to 17) | Basics, Texts & Calls, Game Chat, Feeds & AI, AI-era scams, Money, I already clicked, Work |
| Adults (18 to 59) | Basics, Texts & Calls, Money, I already clicked, Work, Feeds & AI, AI-era scams |
| Seniors (60+) | Basics, Texts & Calls, Money, I already clicked, Feeds & AI, AI-era scams. Large text is on by default |
| At work | Basics, Texts & Calls, At Work, Money, I already clicked, Feeds & AI, AI-era scams |

Ransom Room and Nation State are the opt-in Advanced track, offered on every track except Kids.

**Pilot-ready for SMEs and schools (v0.2)**
- An "At work" track for staff training. Nobody can get locked out
- A **completion certificate** with name and organisation, plus a preview with a watermark until the track is done
- A **source link** on every question that quotes a statistic or incident
- Country-neutral wording: Singapore figures are labelled as Singapore, and one Singapore-only question swaps for a neutral one in other countries
- A **Privacy & disclaimer** page (My safety). Replace the placeholder contact email before publishing

**Wherever you are**
- Country picker: Singapore, Malaysia, Philippines, India, Australia, UK, US, and "somewhere else"
- The **Report** tab shows that country's official scam hotline or site, its emergency number, and what to do if you've already paid
- Each lesson includes a country question, "Where do you report a scam?", built from the player's country

**Content**
- 12 dossiers, 25 cases, 123 exercises
- Built from public reports up to 29 Oct 2026, including Singapore Police and ScamShield, Sophos, KnowBe4 and US cyber agency advisories

---

## Review checklist

- [ ] First launch shows onboarding. Finishing it starts lesson 1 straight away
- [ ] Each of the 5 exercise types works and shows the right/wrong feedback panel
- [ ] A miss says "Good try", names the red flag or clue, and the question comes back later in the case
- [ ] Calling a safe message a scam says "Good catch" and adds 2 points to the case
- [ ] The confidence question shows before the first case and after the 5th case closed, and not in between
- [ ] Every case ends with "Your next move". Tapping Done saves it, and it stays done after a restart
- [ ] Finishing a lesson unlocks the next case. No streak, rank or total XP shows anywhere outside the case report
- [ ] On a first try, "Not sure / A hunch / Sure" locks in the answer, and the Gut-feel compass in My safety counts it
- [ ] Switching the age track in My safety changes the path
- [ ] Switching the country changes the Report tab and the country question
- [ ] Large text works for seniors. Dark mode follows the phone setting
- [ ] Android back button: closes dialogs, asks before quitting a lesson, returns to the Learn tab
- [ ] Source links open in the phone's browser
- [ ] "At work" track: finishing the track offers the certificate
- [ ] Certificate shows a PREVIEW watermark until the track is complete, and updates as you type a name
- [ ] Privacy & disclaimer page opens from My safety and the back button returns
- [ ] Close and reopen the app: progress is still there

## Not in the MVP (suggested next)

1. **Live content feed.** A small backend pulls scam alerts (ScamShield, police, CISA, national CERTs) and turns them into a "daily drop" lesson
2. **Languages.** Start with Malay, Tagalog, Hindi, Tamil and Chinese. The content is already separated from the code, so this is mainly translation and review
3. **More countries and local examples,** such as local banks, delivery firms and payment apps
4. **Weekly seasons.** Each week's cases form a season you can join any time; past seasons stay open (no streaks or reminders)
5. **Circle of care.** People you've shared a case or set up a safe word with (no leaderboards)
6. **Field notebook and Then and now** from the vision refresh
7. **Accounts and cloud sync,** so progress moves between phones
8. **Accessibility pass:** screen-reader testing, colour-blind check and voice-over mode for seniors
9. **Content review by experts** in each country before public launch
10. **Play Store release:** signing key, privacy policy, store listing and a content rating (see the target-age note in `STORE-LISTING.md`)
