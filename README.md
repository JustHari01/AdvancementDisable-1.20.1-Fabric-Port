# Advancement Disable (UNOFFICIAL)

Fabric 1.20.1 backport of [Advancement Disable](https://github.com/cschierig/AdvancementDisable). It removes advancements in namespaces listed in `config/advancementdisable.toml` when the server loads data.

```toml
disabledMods = ["minecraft"]
```

Namespace matching is exact. Restart the server after changing the configuration. Requires Java 17 and Fabric Loader 0.15.11 or newer. The mod includes Night Config.

## Source and license

The upstream project and its authors retain credit for the original implementation and icon. This unofficial port is distributed under LGPL-3.0-only. See [LICENSE](LICENSE). Source and issues are available at [the port repository](https://github.com/JustHari01/AdvancementDisable-1.20.1-Fabric-Port).

AI assistance was used for compatibility work and documentation.
