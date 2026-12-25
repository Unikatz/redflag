// Red Flag Run service worker: lets the game open and play offline.
// Bump VERSION whenever you deploy new content so players get the update.
const VERSION = "rfr-v0.7.0";
const CORE = ["/", "/privacy", "/manifest.webmanifest", "/favicon.svg", "/icons/icon-192.png", "/icons/icon-512.png", "/content/fresh.json"];

self.addEventListener("install", (e) => {
  e.waitUntil(caches.open(VERSION).then((c) => c.addAll(CORE)).then(() => self.skipWaiting()));
});

self.addEventListener("activate", (e) => {
  e.waitUntil(
    caches.keys()
      .then((keys) => Promise.all(keys.filter((k) => k !== VERSION).map((k) => caches.delete(k))))
      .then(() => self.clients.claim())
  );
});

// Keep a copy only when the server answered properly, so an error page is never shown offline later.
const keep = (req, res) => {
  if (res.ok) { const copy = res.clone(); caches.open(VERSION).then((c) => c.put(req, copy)).catch(() => {}); }
  return res;
};

self.addEventListener("fetch", (e) => {
  const req = e.request;
  if (req.method !== "GET") return;
  const url = new URL(req.url);
  if (url.origin === location.origin) {
    // Pages and weekly cases: network first so updates show up, cache as fallback when offline.
    if (req.mode === "navigate" || url.pathname.startsWith("/content/")) {
      e.respondWith(
        fetch(req)
          .then((res) => keep(req, res))
          .catch(() => caches.match(req).then((r) => r || caches.match("/")))
      );
      return;
    }
    // Static files: cache first.
    e.respondWith(caches.match(req).then((r) => r || fetch(req).then((res) => keep(req, res))));
    return;
  }
  // Google Fonts: cache after first load so text looks right offline.
  // Asking with CORS lets us see whether the answer is an error before keeping it.
  if (url.hostname === "fonts.googleapis.com" || url.hostname === "fonts.gstatic.com") {
    e.respondWith(
      caches.match(req.url)
        .then((r) => r || fetch(req.url, { mode: "cors", credentials: "omit" }).then((res) => keep(req.url, res)))
        .catch(() => new Response("", { status: 504, statusText: "Font not available offline" }))
    );
  }
});
