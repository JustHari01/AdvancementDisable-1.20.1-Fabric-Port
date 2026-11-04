# Advancement Disable — Fabric 1.20.1 Unofficial Backport

An unofficial Fabric backport of [Advancement Disable](https://github.com/cschierig/AdvancementDisable) for Minecraft 1.20.1. It removes advancements from namespaces listed in the configuration file. Matching remains exact, as in the upstream project.

## Usage

Start the game once to create `config/advancementdisable.toml`, then list the namespaces whose advancements should be removed:

```toml
disabledMods = [
    "minecraft"
]
```

The filter runs when the server loads advancements. It removes every advancement whose namespace exactly matches an entry in `disabledMods`; it does not use regular expressions.

## Dependencies

Bundles [night-config](https://github.com/TheElectronWill/night-config)

## Attribution and license

Based on the upstream [Advancement Disable](https://github.com/cschierig/AdvancementDisable) project. This backport's source is hosted at [JustHari01/AdvancementDisable-1.20.1-Fabric-Port](https://github.com/JustHari01/AdvancementDisable-1.20.1-Fabric-Port). It retains the upstream LGPL-3.0-only license; see [LICENSE](LICENSE). Upstream attribution and assets are retained from the source repository.

This is an unofficial community backport and is not affiliated with or endorsed by the upstream project maintainer.

AI assistance was used for the 1.20.1 compatibility port.
