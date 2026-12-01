## [7.0.0] - 2026-11-30

* Migrated to Stonecutter + Kotlin, merging the 1.20.1 and 1.21.1 codebases into a unified codebase. **Both versions will now receive updates simultaneously**
* Added a **public API**: other mods can now send item and XP pickups to the player from the server, or show them on the client
* Reworked the **theme format**. Each theme is now a single file with a base style and conditional rules, replacing the separate `themes` and `styles` folders. Theme variables now also support numbers. **Resource packs with custom themes must be updated**
* Improved pickup sound overrides. They can now be fully disabled to fall back to vanilla behavior, and the sound pitch variance can be configured. Default volume and pitch values have also been adjusted to match vanilla.
* Renamed all config options to `snake_case` and changed theme IDs to the `namespace:id` format (e.g. `loot_journal:classic`). **Existing settings will be reset**
* Reorganized the config screen into clearer sections with hints
* Added Portuguese, French, Japanese, and Korean translations

## [6.2.2] - 2026-09-19

* **Updated to Fragmentum 5.0.0**. This update also applies to other Obscuria mods using Fragmentum, so please update them to their latest versions as well to ensure compatibility
* **The Obscuria Collection now uses a unified multi-version setup**, allowing 1.20.1, 1.21.1, and 26+ to be developed and updated together, leaving more time for new features and improvements

## [6.2.0] - 2026-05-10

* Improved the filter editing UI: filter categories now open in separate sub-screens, and filters now support **context-aware auto-completion** based on all items/tags/mods in your modpack. Thanks to **SoraRS** on GitHub for contributing this improvement

## [6.1.0] - 2026-04-03

* Fixed an issue where entries with identical items wouldn't merge correctly in some modpacks, causing incorrect total counts due to heavily modified tag behavior
* Added a **Merge Mode** config option, allowing you to choose the most suitable merging method for your modpack if the default one doesn't work properly
* Added a **new feature to track pickups from nearby players**. With flexible settings, you can track your friends among loaded nearby players and, if you want, only show items above common rarity. You won't see pickups from players who are invisible or wearing a carved pumpkin
* Added a config option to completely disable the Loot Journal (if you ever need to turn it off temporarily, a single toggle is enough)
* Added an option to disable the ray glow effect across all themes
