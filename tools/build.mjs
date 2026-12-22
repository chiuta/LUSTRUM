// Generează index.html (pagina de prezentare) și README.md + README.<xx>.md din tools/i18n.json.
// Rulare: node tools/build.mjs
import { readFileSync, writeFileSync } from "node:fs";
import { dirname, join } from "node:path";
import { fileURLToPath } from "node:url";
import { createHash } from "node:crypto";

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
// CSP: every inline script is allowed only by its SHA-256 hash.
const hashes = [...html.matchAll(/<script\b[^>]*>([\s\S]*?)<\/script>/g)].map(m => `'sha256-${createHash("sha256").update(m[1]).digest("base64")}'`).join(" ");
const csp = `default-src 'none'; script-src ${hashes}; style-src 'unsafe-inline'; img-src 'self' data:; media-src 'self'; font-src 'self' data:; connect-src 'self'; base-uri 'none'; form-action 'none'`;
html = html.replace(/<meta charset=[^>]*>/i, m => `${m}\n<meta http-equiv="Content-Security-Policy" content="${csp}">`);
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
  out.push(`## ${t.status_title}`, "", t.status_text, "");
  out.push("---", "", `${t.lic} © 2026 Alexandru-Ionuț Chiuță (Alexio)`, "");
  if (c === "en") out.push("## Quality and security", "", "Vulnerability reporting: [SECURITY.md](SECURITY.md) (alexio@trom.tf). Dependency updates: Dependabot (Gradle, GitHub Actions). Builds run in `.github/workflows/build.yml`; the Gradle build was not run locally in this pass.", "");
  writeFileSync(join(root, file), out.join("\n"));
}
console.log("OK: index.html +", ORDER.length, "README files, date", DATE);
