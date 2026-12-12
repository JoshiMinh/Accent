# Changelog

## 8.1

### Backup import compatibility

- Restored import support for ZIP backups exported by previous app versions with the legacy database entry.
- The importer now recognizes both the current and legacy database entries. It restores common database records, settings, and bundled local wallpaper media.
- The app remains a fresh Android package under `com.stackbase.accent`; use the in-app Backup & Restore flow to bring data across from another package.

### Launcher icon

- Tightened the supplied launcher artwork crop slightly and regenerated regular and round icons at every Android density.

### Release

- Set Android version name to 8.1 and version code to 22.
- Signed release APKs with the Accent release key configured in GitHub Actions.

## 8.0

### Accent identity and installation

- Standardized the Android app name, Gradle project name, source catalog, documentation, and website on Accent.
- Changed the Android application ID to `com.stackbase.accent` and moved Kotlin source and test packages to match.
- This is a fresh Android package. It installs separately; Android does not automatically migrate app data from another package.
- Updated canonical links, extension manifest URLs, and schema references to the Accent GitHub repository and GitHub Pages site.
- Preserved the existing Git history.

### New visual identity and launcher crop

- Added the supplied full-color app icon and transparent favicon as source assets in `images/icons/accent-app-icon.png` and `images/icons/accent-favicon.png`.
- Replaced density-specific Android launcher resources and removed the former launcher graphics and superseded logo assets.
- Use the complete density-specific launcher bitmaps instead of placing the full-bleed art in an adaptive background layer. This keeps the A mark from being enlarged and clipped by Android's launcher mask.
- Updated the website favicon and wordmark plus the README logo to use the matching variants.

### Source catalog and developer references

- Updated the official extension catalog and manifest links for the Accent repository.
- Added a JSON Schema for source manifests at `https://joshiminh.github.io/Accent/schemas/source-v1.json` and updated extension manifests and the in-app editor example to reference it.
- Updated website canonical, social, and sitemap links for the Accent GitHub Pages address.
- Renamed build outputs and updated the Android namespace and source package paths.

### Release and compatibility

- Set the Android version to 8.0 and increased the version code to 20.
- Release APKs use the new Accent signing key configured in GitHub Actions.
- The package identity change means this release installs as a separate app; app data from another package is not migrated automatically.
- Kept the existing minimum Android version, core wallpaper workflows, and supported source providers.
