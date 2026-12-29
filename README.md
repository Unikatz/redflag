# Red Flag Run

**Help anyone, anywhere, feel confident rather than afraid around new tech, by practising real scams safely and always knowing what to do next.**

Red Flag Run is a free learning game. Players work through short *cases* built from real scam reports, such as fake parcel texts, fake friends and fake videos. Every case ends with "Your next move": one real protection that takes 5 minutes or less. The goal is that every player leaves a case more confident, not just with a higher score. There are no ads, no tracking and no accounts. Progress stays on the device.

## What's in this repo

| Path | What it is |
|---|---|
| `index.html` | The game: one self-contained HTML file with no libraries |
| `privacy.html` | Public privacy policy at `/privacy`, for Google Play |
| `manifest.webmanifest`, `sw.js`, `icons/`, `favicon.svg` | Make it installable ("Add to Home screen") and playable offline |
| `vercel.json` | Clean URLs, security headers, caching |
| `content/fresh.json` | **This week's cases**, refreshed every Saturday by pull request. See `content/README.md` |
| `scripts/validate-fresh.mjs`, `.github/workflows/` | Automatic checks on weekly content |
| `android/` | Android Studio project that wraps the game for Google Play. See `android/README.md` |
| `android/STORE-LISTING.md` | Draft wording for the Google Play listing |

## Deploy the website (Vercel)

Import this repo at **vercel.com → Add New → Project**. Keep the defaults (Framework **Other**, no build command, root `./`) and click **Deploy**. Every push to `main` redeploys automatically. Details are in `WEB-DEPLOY.md`.

## Before going public

- [ ] Replace `hello@[your-domain]` in `index.html`, `privacy.html` and `android/app/src/main/assets/index.html`
- [ ] Bump `VERSION` in `sw.js` when you change `index.html` (weekly content doesn't need it)
- [ ] For the first Play Store release (13+), hide the Kids track

## Content

There are 10 dossiers, 22 cases and 110 exercises across 5 formats: scam-or-legit, multiple choice, spot the red flags, match, and put in order. Age tracks are Kids, Teens, Adults, Seniors and At work. Everyday cases per track: Kids 8, Teens 14, Adults 14, Seniors 12, At work 16. The opt-in Advanced track (Ransom Room and Nation State) adds 4 more on every track except Kids. A wrong answer never costs anything: the game names the red flag and brings the question back for a second look. Being careful with a safe message is a good catch, never a miss. Official reporting channels are included for SG, MY, PH, IN, AU, UK and US. Content was checked against public sources up to 30 Oct 2026, with a source link on each question that quotes a statistic.
