# WitchOne Client — v1.0.0

Minecraft Java 1.8.9 client-side Mixin foundation, no Forge.

## Build
Every push to `main` triggers GitHub Actions. The workflow restores the versioned source archive, verifies its SHA-256, compiles with Java 8 / Gradle 8.7, and uploads `WitchOne-Client-v1` as a workflow artifact.

The original source tree and supplied WitchOne artwork are inside the restored archive. CI checks the Java build and required packaged resources; it does not launch Minecraft.

## Status
This is a first buildable foundation, not a fully finished or runtime-verified client. See the restored project's `README.md` and `docs/FEATURE_STATUS.md` for implemented items and known gaps.

OptiFine and Minecraft binaries are not redistributed. Use a legitimate OptiFine 1.8.9 installation/profile with a compatible LaunchWrapper/Mixin setup. This project is not Forge-based.
