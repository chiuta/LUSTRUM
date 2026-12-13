// Generează index.html (pagina de prezentare) și README.md + README.<xx>.md din tools/i18n.json.
// Rulare: node tools/build.mjs
import { readFileSync, writeFileSync } from "node:fs";
import { createHash } from "node:crypto";
import { dirname, join } from "node:path";
import { fileURLToPath } from "node:url";

// Secțiunea de semnare: engleză pentru toate limbile, română pentru README.ro.md.
const SIGN = {en: "## Signing the Android APK\n\nRelease APKs are signed **only** with a private key read from environment variables (`LUSTRUM_KEYSTORE`, `LUSTRUM_STORE_PASS`, `LUSTRUM_KEY_PASS`, `LUSTRUM_KEY_ALIAS`). Without them the build is signed with the Android debug key and named `lustrum-test-INSECURE.apk`: never distribute it. No key is kept in the repository.\n\n1. Generate a key once and keep it and its passwords safe, outside the repo: `keytool -genkeypair -v -keystore lustrum.jks -alias lustrum -keyalg RSA -keysize 4096 -validity 10000`\n2. Add repository secrets (Settings, Secrets and variables, Actions): `ANDROID_KEYSTORE_B64` (output of `base64 -w0 lustrum.jks`), `ANDROID_KEYSTORE_PASSWORD`, `ANDROID_KEY_ALIAS`, `ANDROID_KEY_PASSWORD`. A `v*` tag without them fails.\n3. Publish the certificate SHA-256 fingerprint (shown in the job summary, from `apksigner verify --print-certs`) so anyone can verify the APK.\n\nAPKs previously signed with the old public key (now removed) must be uninstalled and installed again once.\n", ro: "## Semnarea APK-ului Android\n\nAPK-urile de release se semneaz\u0103 **doar** cu o cheie privat\u0103, citit\u0103 din variabile de mediu (`LUSTRUM_KEYSTORE`, `LUSTRUM_STORE_PASS`, `LUSTRUM_KEY_PASS`, `LUSTRUM_KEY_ALIAS`). F\u0103r\u0103 ele, build-ul se semneaz\u0103 cu cheia debug Android \u0219i se nume\u0219te `lustrum-test-INSECURE.apk`: nu \u00eel distribui. \u00cen repo nu se p\u0103streaz\u0103 nicio cheie.\n\n1. Genereaz\u0103 cheia o singur\u0103 dat\u0103 \u0219i p\u0103streaz\u0103-o, cu parolele, \u00een siguran\u021b\u0103, \u00een afara repo-ului: `keytool -genkeypair -v -keystore lustrum.jks -alias lustrum -keyalg RSA -keysize 4096 -validity 10000`\n2. Adaug\u0103 secretele repo-ului (Settings, Secrets and variables, Actions): `ANDROID_KEYSTORE_B64` (rezultatul `base64 -w0 lustrum.jks`), `ANDROID_KEYSTORE_PASSWORD`, `ANDROID_KEY_ALIAS`, `ANDROID_KEY_PASSWORD`. Un tag `v*` f\u0103r\u0103 ele e\u0219ueaz\u0103.\n3. Public\u0103 amprenta SHA-256 a certificatului (apare \u00een sumarul jobului, din `apksigner verify --print-certs`), ca oricine s\u0103 verifice APK-ul.\n\nAPK-urile semnate \u00eenainte cu vechea cheie public\u0103 (acum scoas\u0103) trebuie dezinstalate \u0219i reinstalate o dat\u0103.\n"};


function withCsp(h) {
  const hs = [...h.matchAll(/<script(?![^>]*\bsrc=)([^>]*)>([\s\S]*?)<\/script>/g)]
    .filter((m) => !/ld\+json/.test(m[1]))
    .map((m) => `'sha256-${createHash("sha256").update(m[2], "utf8").digest("base64")}'`);
  return h.replace("__CSP_SCRIPT__", [...new Set(hs)].join(" "));
}

const here = dirname(fileURLToPath(import.meta.url));
const root = join(here, "..");
const T = JSON.parse(readFileSync(join(here, "i18n.json"), "utf8"));
const ORDER = ["en", "ro", "fr", "it", "es", "pt", "de", "hu"];
const VERSION = "0.9.1";
const DATE = process.env.LUSTRUM_DATE || new Date().toISOString().slice(0, 10);
const SITE = "https://lustrum.chiuta.ro/";

// ── pagina ──
const hreflang = ORDER.map(c => `<link rel="alternate" hreflang="${c}" href="${SITE}?lang=${c}">`).join("\n") +
  `\n<link rel="alternate" hreflang="x-default" href="${SITE}">`;
const json = JSON.stringify(T).replace(/</g, "\\u003c");
let html = readFileSync(join(here, "template.html"), "utf8")
  .replace("<!--HREFLANG-->", hreflang)
  .replaceAll("__VERSION__", VERSION)
  .replace('"__I18N__"', () => json);
html = withCsp(html);
writeFileSync(join(root, "index.html"), html);

// ── documentație ──
const COLS = ["LUSTRUM", "CCleaner", "SD Maid SE", "Files by Google", "Norton Clean / Avast Cleanup"];
const M = [["y","n","y","y","n"],["y","n","p","n","n"],["y","n","y","n","n"],["y","p","y","p","y"],["p","y","y","n","p"],["p","y","y","n","p"],["p","p","y","n","y"],["p","y","n","n","y"],["p","n","y","n","n"]];
const SYM = { y: "✓", p: "~", n: "✗", x: "—" };

for (const c of ORDER) {
  const t = T[c];
  const file = c === "en" ? "README.md" : `README.${c}.md`;
  const bar = ORDER.map(k => {
    const f = k === "en" ? "README.md" : `README.${k}.md`;
    return k === c ? `**${T[k].name}**` : `[${T[k].name}](${f})`;
  }).join(" · ");
  const out = [];
  out.push(bar, "", "# LUSTRUM", "", `> **${t.h1a} ${t.h1b}**`, "", t.sub, "");
  out.push(`**${t.ver}: ${VERSION} · ${t.upd}: ${DATE}**`, "");
  out.push(`[${SITE.replace("https://", "")}](${SITE})`, "");
  out.push(`## ${t.f_title}`, "");
  t.features.forEach(f => out.push(`- **${f[0]}** — ${f[1]}`));
  out.push("", `## ${t.demo_title}`, "", t.demo_note, "");
  ["home-after", "files-junk", "dupes-exact", "dupes-similar", "swiper-marked", "schedule", "lab"].forEach((n, i) => out.push(`![${t.demo_shots[i]}](media/${n}.png)`));
  out.push("", `**${t.demo_vtitle}:** ` + ["scan", "dupes", "swiper", "schedule"].map((n, i) => `[▶ ${t.demo_vids[i]}](media/${n}.mp4)`).join(" · "));
  out.push("", `## ${t.p_title}`, "", t.p_text, "");
  t.points.forEach(p => out.push(`- ${p}`));
  out.push("", `## ${t.c_title}`, "", t.c_sub, "");
  out.push("| |" + COLS.map(x => ` ${x} |`).join(""));
  out.push("|---|" + COLS.map(() => ":---:|").join(""));
  M.forEach((r, i) => out.push(`| ${t.rows[i]} |` + r.map(v => ` ${SYM[v]} |`).join("")));
  out.push("", t.legend, "", `## ${t.n_title}`, "");
  t.n_items.forEach(p => out.push(`- ${p}`));
  out.push("", `## ${t.perm_title}`, "", `| ${t.perm_cols[0]} | ${t.perm_cols[1]} |`, "|---|---|");
  t.perms.forEach(p => out.push(`| ${p[0]} | ${p[1]} |`));
  out.push("", `## ${t.d_title}`, "", t.d_sub, "");
  t.steps.forEach((s, i) => out.push(`${i + 1}. ${s}`));
  out.push("", `## ${t.build_title}`, "", t.build_text, "");
  out.push(SIGN[file === "README.ro.md" ? "ro" : "en"]);
  out.push(`## ${t.status_title}`, "", t.status_text, "");
  out.push("---", "", `${t.lic} © 2026 Alexandru-Ionuț Chiuță (Alexio)`, "");
  writeFileSync(join(root, file), out.join("\n"));
}
console.log("OK: index.html +", ORDER.length, "README files, date", DATE);
