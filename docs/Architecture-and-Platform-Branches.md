[â† Back to Wiki Home](Home)

# Architecture & Platform Branches

Create Shared mirrors **[Revel Lib](https://github.com/reveltechnologies/Revel-Lib)**'s multi-branch architecture: one pure-Java API branch (`common-api`) plus one platform implementation branch per Minecraft version & mod loader.

## On This Page

- [Branch Model](#branch-model)
- [ServiceLoader Discovery](#serviceloader-discovery)
- [Versioning Convention](#versioning-convention)
- [Porting to a New Loader or MC Version](#porting-to-a-new-loader-or-mc-version)
- [GitHub Actions Workflows](#github-actions-workflows)

---

## Branch Model

| Branch | Artifact | Purpose |
| :--- | :--- | :--- |
| `common-api` | `net.yigitguven.create_shared:create-shared-api:<ver>` | Pure Java 17 API, docs/wiki source, release & package workflows. Zero Minecraft/Create/loader imports. |
| `1.21.1-neoforge` | `net.yigitguven.create_shared:create_shared:<ver>.<patch>` | NeoForge 1.21.1 + Create 6.0.10 implementation. Bundles `common-api` via `jarJar`. |
| *(future)* `1.20.1-forge`, `1.20.1-fabric`, etc. | `net.yigitguven.create_shared:create_shared:<ver>.<patch>` | Additional loader/version implementations following the exact same contract. |

---

## `ServiceLoader` Discovery

Platform branches expose their implementations through standard Java `META-INF/services/` files:

- `META-INF/services/net.yigitguven.create_shared.api.CreateRegistryService`
- `META-INF/services/net.yigitguven.create_shared.api.CreateWorldService`

Addon mods expose their entrypoint via:

- `META-INF/services/net.yigitguven.create_shared.api.CreateSharedMod`

At runtime, the platform mod initializer calls `ServiceLoader.load(CreateSharedMod.class)` and invokes `onInitialize()` on every discovered addon before attaching loader registries.

---

## Versioning Convention

- `common-api` uses a 4-segment version in `update.json` (for example, `1.0.0.0`).
- Loader branches use a 5-segment version in `gradle.properties` whose first 4 segments match `common-api` (for example, `1.0.0.0.1`), allowing patch fixes on a specific loader/version without bumping `common-api`.

---

## Porting to a New Loader or MC Version

1. Create a new branch named `<mcversion>-<loader>` (e.g. `1.20.1-forge`).
2. Depend on `com.reveltechnologies.revel_lib:common-api` and `net.yigitguven.create_shared:create-shared-api` (and bundle `create_shared:common-api` with `jarJar` / JiJ).
3. Implement `CreateRegistryService` and `CreateWorldService` and register them in `META-INF/services/`.
4. Call `ServiceLoader.load(CreateSharedMod.class)` during mod initialization.
5. Add `.github/workflows/build.yml` and `.github/workflows/sync-documentation.yml` (copied from `1.21.1-neoforge`).
6. Set `mod_version=<common-api-version>.1` in `gradle.properties` so the Release workflow automatically picks it up.

---

## GitHub Actions Workflows

On `common-api`:
- **`build.yml`** â€” Builds `common-api` on push and pull requests.
- **`publish-package.yml`** â€” Manually publishes `net.yigitguven.create_shared:create-shared-api` to GitHub Packages.
- **`release.yml`** â€” One-click manual release workflow: reads version from `update.json` and notes from `CHANGELOG.md`, tags and creates/updates the GitHub Release, publishes `common-api`, builds matching loader branches **read-only**, attaches their JARs, and bumps `update.json` to `next_version`.
- **`build-and-release.yml`** / **`build-branch-release.yml`** â€” Build and attach loader branch JARs to an existing GitHub Release.
- **`sync-releases.yml`** â€” Syncs GitHub Releases from `CHANGELOG.md`.
- **`wiki-sync.yml`** â€” Syncs `docs/` (excluding `docs/images/`) to the GitHub Wiki automatically.

On loader branches (e.g. `1.21.1-neoforge`):
- **`build.yml`** â€” Runs `./gradlew build` on push and pull requests.
- **`sync-documentation.yml`** â€” Keeps `LICENSE` and `README.md` synced from `origin/common-api`.
