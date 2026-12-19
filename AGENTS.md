# AGENTS.md

## Project

Architectury multi-loader Minecraft mod (`simple_server_rules`, package `dev.bigduckie.simpleserverrules`) for Minecraft 1.21.1 on Fabric and NeoForge. Java 21.

Intended flow, not yet implemented (repo is currently template code): the server sends rules when a player connects, the client shows a rules screen, and joining continues only after the player agrees.

## Modules

- `common/`: shared code and resources. `SimpleServerRules.init()` is called by both platform entrypoints.
- `fabric/`: Fabric entrypoints (`SimpleServerRulesFabric`, client-only `SimpleServerRulesFabricClient`).
- `neoforge/`: NeoForge entrypoint (`SimpleServerRulesNeoForge`, annotated `@Mod`). No separate client entrypoint yet.
- Mod metadata: `fabric/src/main/resources/fabric.mod.json`, `neoforge/src/main/resources/META-INF/neoforge.mods.toml`. Both expand `${version}` from `mod_version` in `gradle.properties`.
- Mixin config is shared in `common/src/main/resources/simple_server_rules.mixins.json` with package `dev.bigduckie.simpleserverrules.mixin` (directory does not exist yet). Register new mixins in its `client` or `mixins` arrays.

## Constraints

- Keep `common/` loader-neutral. It depends on Fabric Loader only for `@Environment` annotations; do not use other Fabric classes there.
- `pico_config` is a required dependency (`dev.bigduckie.picoconfig`, version from `pico_config_version`) and must stay declared in both mod metadata files. Fabric uses `modImplementation`; NeoForge uses `implementation`.
- Platform modules bundle `common` via Shadow (`shadowBundle` + `remapJar` input from `shadowJar`); build jars with `remapJar`, not raw `jar`.
- `opencode.jsonc` denies reading/editing `.env` files. `.env` is gitignored and holds `GITEA_TOKEN`, which is only needed for `publish*ToGiteaRepository` tasks.
- `.agents/skills/plain-docs/SKILL.md` defines the required doc-comment and Markdown style.

## Commands

Use the Gradle wrapper. No test suite or CI is configured; verify with a build.

- Build both loaders: `./gradlew :fabric:build :neoforge:build`
- Build one loader: `./gradlew :fabric:build` or `./gradlew :neoforge:build`
- Run client / server: `./gradlew :fabric:runClient`, `./gradlew :fabric:runServer` (same for `:neoforge:`)
- Compile only: `./gradlew :common:compileJava :fabric:compileJava :neoforge:compileJava`

Publishing targets Gitea at `https://git.bigduckie.dev/api/packages/big-duckie/maven`; fails unless `GITEA_TOKEN` is set in the environment or root `.env`.
