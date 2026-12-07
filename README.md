# Poxy Legacy (Minecraft 1.20.1)

An Android compatibility add-on intended for the community Voxy 1.20.1 build.

## What it changes

- Selects Voxy's LMDB storage backend by modifying the default storage configuration.
- Packages the Android LWJGL ZSTD and LMDB native bundles from the upstream Poxy project.
- Applies the storage mixin only when Android is detected.

## Target

- Minecraft 1.20.1
- Fabric Loader 0.18.4+
- Java 21+
- A Voxy 1.20.1 build that contains `StorageConfigUtil.createDefaultSerializer()` and `LMDBStorageBackend`

The initial target is the DA-57EVE community backport. Other 1.20.1 Voxy forks may use different class layouts and are not guaranteed to work.

## Build

GitHub Actions downloads the Android native bundles and runs Gradle. Open the **Actions** tab and select the latest workflow run. The JAR is attached under **Artifacts**.

## Important

This is an experimental compatibility port. It does not guarantee that Voxy works on every Android device, and it does not promise higher FPS or lower memory use. The upstream Poxy native bundles are version 3.3.6-SNAPSHOT; compatibility with the LWJGL version used by the selected Voxy build must still be tested on-device.

Poxy is licensed under GPL-3.0. Voxy is a separate dependency and is not included or redistributed here.


CI build workflow is triggered by pushes to `main` or manually from GitHub Actions.
