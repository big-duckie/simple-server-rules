---
name: modrinth-description
description: Write or rewrite the long-form description (the body text) for a Modrinth project, such as a Minecraft mod, modpack, plugin, resource pack, data pack, or shader. Informative but relaxed tone, screenshot placeholders, and the license stated at the bottom. Use this whenever the user mentions Modrinth, a mod/modpack/resource pack/shader page, a project description, "the page for my mod", or asks for a README-style blurb for something they're publishing, even if they don't say "Modrinth" explicitly. Also use when they want to improve or tidy an existing Modrinth description.
---

# Modrinth project descriptions

Write the body of a Modrinth project page in Markdown. The goal is a page that tells a visitor what the project is, why they'd want it, and how to use it, within the first few seconds of skimming, and in a voice that sounds like a person made it.

## Gather what you need

Work from whatever the user has already given you (README, changelog, feature list, code, a rambling description). Only ask about gaps that would otherwise force you to guess. The things that matter most:

- What the project does, in plain terms
- Project type and supported loaders/versions, if relevant (Fabric, Forge, NeoForge, Quilt, Paper, etc.)
- Dependencies (e.g. Fabric API) and any known incompatibilities
- The license (name, and ideally the SPDX identifier like `MIT` or `LGPL-3.0-only`)
- Which features are worth a screenshot

Never invent features, version support, or a license. If something is unknown, leave a clearly marked placeholder such as `[LICENSE]` and mention it in your reply so the user can fill it in.

## Tone

Informative, not corporate. Think of a friendly dev explaining their project to someone in a Discord server, not a product launch.

- Lead with what it does, not with how excited you are about it.
- Use plain language. Say "adds", "lets you", "changes", not "leverages", "empowers", "seamlessly", "robust", "elevate", "game-changing".
- Contractions are fine. A little personality or humor is fine if it fits the project; don't force it.
- Be specific. "Adds 14 new copper-based tools" beats "adds lots of new content".
- Be honest about limitations, work-in-progress areas, and incompatibilities. Readers trust pages that admit these.
- No marketing filler, no emoji spam. A sparing emoji is okay if the user's own style uses them.

## Structure

Adapt to the project; a tiny utility mod doesn't need six sections. A good default, in order:

1. **Opening paragraph(s)**: one to three sentences saying what the project is and what it changes for the player. No heading needed. Don't repeat the project name as an H1, because Modrinth already shows it above the description.
2. **First screenshot placeholder**: the single best visual of the project in action.
3. **Features / What it does**: a short list or a few short sections with `##` headings. Pair a feature with a screenshot placeholder when it's visual.
4. **Installation and requirements** (only if non-trivial): loader, dependencies, client/server side, and anything unusual like needing a datapack enabled or a config tweak.
5. **Compatibility / known issues** (only if there's something to say).
6. **Configuration or usage notes** (only if there's something to say).
7. **License**: always last, see below.

Use `##` for section headings and `###` sparingly. Skip sections that have nothing real to say rather than padding them.

## Screenshot placeholders

The user will drop in real image URLs later, so make each placeholder easy to find and obvious about what belongs there. Use standard Markdown image syntax with a descriptive alt text and a placeholder URL, followed by an HTML comment describing what to capture:

```markdown
![The new copper furnace smelting a stack of raw copper](SCREENSHOT_URL)
<!-- Screenshot: the copper furnace GUI mid-smelt, with the recipe book open -->
```

Guidelines:

- Alt text describes what the image shows (it's what screen readers and broken-image fallbacks display).
- Use the literal token `SCREENSHOT_URL` so the user can search for it. If there are several, number them: `SCREENSHOT_URL_1`, `SCREENSHOT_URL_2`.
- The comment gives concrete capture advice: what's on screen, from what angle, with which settings (e.g. "shaders off, GUI scale 2, daytime").
- Place them where they support the text, not clustered at the end. Usually 2 to 5 is plenty; more only for content-heavy projects like resource packs or shaders, where a before/after comparison is worth including.
- For shaders and resource packs, suggest comparison shots (vanilla vs. with the pack) when it would help.

## License section

End the description with a short license section. The user doesn't want links back to the Git repository, since Modrinth shows those in the sidebar, so don't add repo, issue tracker, or source links anywhere in the description.

```markdown
## License

This project is licensed under the [MIT License](https://opensource.org/license/mit).
```

- Name the license accurately. Link to the canonical license text (opensource.org, creativecommons.org, gnu.org) rather than the repo, if you link at all.
- If the user's license is custom or "All Rights Reserved", say so plainly and briefly describe what that means for reuse (e.g. whether modpack inclusion is allowed) only if the user told you.
- If the license is unknown, use `[LICENSE]` as a placeholder and flag it in your reply.

## Modrinth formatting notes

- Modrinth renders Markdown, and also supports a limited set of HTML. Stick to plain Markdown unless there's a good reason; it's more portable and less likely to break.
- Tables are supported and good for compatibility matrices or config options.
- Collapsible sections with `<details><summary>…</summary>…</details>` are handy for long changelogs or configuration references, but use them sparingly.
- Don't include links to the Git repo, issue tracker, or wiki. Modrinth's sidebar covers these. Links to other Modrinth projects (dependencies, companion mods) are fine and useful.
- Keep paragraphs short. Most visitors skim.

## Output

Give the user the description as a single Markdown code block they can copy straight into Modrinth, then a brief note listing anything they need to fill in or confirm (screenshot URLs, license, version support). Keep that note to a few lines.

If the user asks for changes, revise the whole description and keep the placeholder tokens intact.

## Example

Input: "Small Fabric mod that makes villagers' trades show up in a tooltip when you hover over them. MIT. Client-side only."

Output:

````markdown
Ever wanted to know what a villager is selling without opening the trade screen? This mod adds a tooltip that shows their current trades when you hover over them.

![Hovering over a librarian villager with the trade tooltip visible](SCREENSHOT_URL_1)
<!-- Screenshot: crosshair on a librarian, tooltip showing 2-3 trades, default GUI scale -->

## What it does

- Shows a villager's trades in a tooltip when you look at them
- Updates as trades unlock or restock
- Works on wandering traders too

![Tooltip on a wandering trader next to a llama](SCREENSHOT_URL_2)
<!-- Screenshot: wandering trader in a field, tooltip visible -->

## Requirements

- Fabric Loader
- Fabric API
- Client-side only. You don't need it on the server, and it works on servers that don't have it.

## License

This project is licensed under the [MIT License](https://opensource.org/license/mit).
````

Notes for the user: swap in your screenshot URLs, and confirm the supported Minecraft versions if you want them listed.
