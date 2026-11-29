# Eclipse Client

A GitHub-ready Fabric client-mod starter for **Minecraft Java 26.3**.

## GitHub Actions build

This repository includes `.github/workflows/build.yml`. GitHub Actions automatically builds the project when you push to `main`/`master`, open a pull request, or manually run the workflow.

### Upload to GitHub

1. Extract this ZIP.
2. Create a new, empty GitHub repository.
3. Upload the **contents** of this folder to the repository root. Do not upload the ZIP as a single file.
4. Commit the files to `main`.
5. Open the repository's **Actions** tab.
6. Open the latest **Build Eclipse Client** run.
7. Under **Artifacts**, download `EclipseClient-<commit>`.

The compiled mod JAR will be inside the downloaded artifact.

## Build locally (optional)

Requirements:
- JDK 25
- Gradle 9.8.0

Run `build.bat` on Windows, or `gradle --no-daemon clean build` from a terminal.

Output: `build/libs/`

## Version configuration

Versions are centralized in `gradle.properties`:
- Minecraft: `26.3`
- Java: `25`
- Fabric Loader: `0.20.1`
- Fabric API: `0.166.2+26.3`
- Fabric Loom: `1.19-SNAPSHOT`
- Gradle: `9.8.0`

These values follow the current Fabric 26.3 development guidance. If Fabric publishes a newer compatible set, update these values together.

## Current implementation status

This is a **GitHub-buildable starter**, not the completed feature-rich client described in the earlier design. It currently contains a minimal client entrypoint so CI can verify the project structure and produce a valid starter JAR. HUD, GUI, rendering, and utility modules must be implemented and tested against Minecraft 26.3 APIs before being advertised as functional.

## Troubleshooting

- If Actions fails during dependency resolution, check the Fabric version values in `gradle.properties`.
- If Java toolchain resolution fails, confirm the workflow is using JDK 25.
- If the build succeeds but Minecraft refuses the JAR, verify the game profile is Java 26.3 and Fabric API is installed.
