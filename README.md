<p align="center">
  <a name="create-shared-banner"><img src="https://raw.githubusercontent.com/reveltechnologies/Create-Shared/common-api/docs/images/create_shared_banner.png" alt="Create Shared" width="460" /></a>
</p>

<p align="center">
  <strong>A cross-loader library mod providing a unified Create addon API built on Revel Lib.</strong>
</p>

<p align="center">
  <a href="https://modrinth.com/mod/create-shared"><img src="https://img.shields.io/modrinth/dt/create-shared?label=Modrinth&color=4E95CE&labelColor=25282E&logo=modrinth&logoColor=4E95CE" alt="Modrinth Downloads" /></a>
  <a href="https://www.curseforge.com/minecraft/mc-mods/create-shared"><img src="https://img.shields.io/curseforge/dt/1747338?label=CurseForge&color=E8B949&labelColor=25282E&logo=curseforge&logoColor=E8B949" alt="CurseForge Downloads" /></a>
  <a href="https://github.com/reveltechnologies/Create-Shared/wiki"><img src="https://img.shields.io/badge/Docs-Wiki-4E95CE?labelColor=25282E" alt="Documentation Wiki" /></a>
  <a href="https://github.com/reveltechnologies/Create-Shared/issues"><img src="https://img.shields.io/github/issues/reveltechnologies/Create-Shared?label=Issues&color=E8B949&labelColor=25282E" alt="GitHub Issues" /></a>
  <a href="https://discord.gg/WE4vFTRwcV"><img src="https://img.shields.io/discord/1496883883243733156?label=Discord&color=4E95CE&labelColor=25282E&logo=discord&logoColor=4E95CE" alt="Discord" /></a>
  <a href="https://github.com/reveltechnologies/Create-Shared/blob/common-api/LICENSE"><img src="https://img.shields.io/badge/License-LGPL--3.0--only-E8B949?labelColor=25282E" alt="License: LGPL-3.0-only" /></a>
</p>

## Overview

**Create Shared** is a cross-loader, cross-version Minecraft library mod for **Create** addons built on **[Revel Lib](https://github.com/reveltechnologies/Revel-Lib)**. It lets addon authors share one unified codebase across **Forge**, **NeoForge**, and **Fabric** without repeating loader- or Create-version-specific work.

## For Players

Create Shared is a **library mod** and does not add standalone gameplay items or blocks on its own. If a mod you use requires Create Shared:

1. Download the release of **Create Shared** that matches your **Minecraft version** and **mod loader** (Forge, NeoForge, or Fabric) from [Modrinth](https://modrinth.com/mod/create-shared) or [CurseForge](https://www.curseforge.com/minecraft/mc-mods/create-shared).
2. Make sure matching versions of **Create** and **[Revel Lib](https://github.com/reveltechnologies/Revel-Lib)** are installed as well.
3. Drop the `.jar` files into your `mods/` folder alongside the addon that depends on them.

## For Developers

Create Shared lets you build a complete Create addon from start to finish in a single shared codebase:

1. **Write Once in a Shared Project**: Depend on `net.yigitguven.create_shared:create-shared-api` (which transitively brings in `com.reveltechnologies.revel_lib:common-api`) and keep your addon's core logic in one pure Java 17 project with zero Minecraft, loader, or Create imports.
2. **Build Kinetics, Machines & Ponder Easily**: Register kinetic blocks and block entities, stress impact and capacity, shaft/cogwheel render modes, wrench behaviors, goggle tooltips, and declarative Ponder tags and storyboards.
3. **Unified Create Recipes, Fan Processing & Logistics**: Define all 15 Create recipe types, custom Encased Fan processing types, boiler heat sources, Display Link sources/targets, Mechanical Arm interaction points, and contraption movement/interaction behaviors.
4. **Ship Across Loaders & Versions**: Compile once and run across supported Minecraft versions and mod loaders while Create Shared's platform branches bridge the differences in Create underneath.

Browse the [Create Shared Wiki](https://github.com/reveltechnologies/Create-Shared/wiki) for guides and API references, start from the ready-to-build [Starter Mod Template](https://github.com/reveltechnologies/create-shared-mod-template), or check the [Revel Lib Wiki](https://github.com/reveltechnologies/Revel-Lib/wiki) for core cross-loader APIs.

## Links

- **Modrinth:** [modrinth.com/mod/create-shared](https://modrinth.com/mod/create-shared)
- **CurseForge:** [curseforge.com/minecraft/mc-mods/create-shared](https://www.curseforge.com/minecraft/mc-mods/create-shared)
- **Mod Template:** [reveltechnologies/create-shared-mod-template](https://github.com/reveltechnologies/create-shared-mod-template)
- **Packages:** [GitHub Packages](https://github.com/reveltechnologies/Create-Shared/packages)
- **Wiki (Docs):** [GitHub Wiki](https://github.com/reveltechnologies/Create-Shared/wiki)
- **Source:** [GitHub Repository](https://github.com/reveltechnologies/Create-Shared)
- **Issues:** [GitHub Issues](https://github.com/reveltechnologies/Create-Shared/issues)
- **Discord:** [Join our Discord](https://discord.gg/WE4vFTRwcV)
- **Revel Lib:** [reveltechnologies/Revel-Lib](https://github.com/reveltechnologies/Revel-Lib)

## License

Create Shared is licensed under the **GNU Lesser General Public License v3.0 (`LGPL-3.0-only`)**. See [LICENSE](https://github.com/reveltechnologies/Create-Shared/blob/common-api/LICENSE) for the full text.
