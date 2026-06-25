# CJXCore

CJXCore is a small shared Paper plugin for CJX plugins.

It currently provides:

- `CjxMessages`, matching Reclaim's blue prefix and gray/yellow/green/red text style.
- `CjxEconomyService`, a Bukkit service API that Money registers for future plugins.

## Build

From the `CJXCore` repository root:

```bash
./gradlew clean build
```

The plugin jar will be created in:

```text
build/libs/CJXCore-1.0.0.jar
```

Install `CJXCore` before plugins that depend on it, such as Money.
