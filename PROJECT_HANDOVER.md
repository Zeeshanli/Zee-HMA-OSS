# Project Handover and Update Guide

## 1. Project Overview

- Project name: `HMA-OSS` (forked and renamed to Zee HMA).
- Original upstream repository: `https://github.com/frknkrc44/HMA-OSS.git`
- Current GitHub repository: `https://github.com/Zeeshanli/Zee-HMA-OSS.git`
- Local project path: `/root/projects/HMA-OSS`
- Current branch: `master`

This project is an Android app plus a Zygisk module. The app module provides the manager UI and configuration. The zygote module provides the Zygisk backend and depends on the built app APK during its build.

## 2. Git Remotes

- `origin` (fork): `https://github.com/Zeeshanli/Zee-HMA-OSS.git`
- `upstream` (original): `https://github.com/frknkrc44/HMA-OSS.git`

Keep `upstream` configured for future updates. Do not remove or overwrite it.

## 3. Current Package Identifiers

- App package / applicationId: `com.zee.hma`
- Zygisk package / applicationId: `com.zee.hma.zygote`
- Zygisk module ID: `zee_hma_zygisk`

Related build values:

- Root project name: `HMA-OSS`
- Root `appPackageName`: `com.zee.hma`
- Common module namespace: `com.zee.hma.common`
- Zygote entrypoint: `com.zee.hma.zygote.ZygoteEntry`
- Zygote Magisk module directory: `/data/adb/modules/zee_hma_zygisk`

## 4. What Was Renamed and Changed

The following original identifiers were renamed:

- `org.frknkrc44.hma_oss` -> `com.zee.hma`
- `org.frknkrc44.hma_oss.zygote` -> `com.zee.hma.zygote`
- `hma_oss_zygisk` -> `zee_hma_zygisk`

Changes included:

- Java/Kotlin source directories moved from `org/frknkrc44/hma_oss` to `com/zee/hma`.
- Package declarations and imports updated.
- Android manifest, navigation graph, layouts, preferences, and ProGuard rules updated.
- Build scripts updated for namespace, applicationId, module ID, entrypoint, and generated `Magic.java`.
- Magisk assets and scripts updated for the new package and module directory.
- A Git commit was created: `c7ad5612` ("Rename package identifiers to Zee HMA (com.zee.hma)").
- A backup branch/tag named `backup-before-rename` points to the pre-rename upstream commit `9094d7db`.

Intentionally not renamed:

- `icu.nullptr.hidemyapplist` core package remains unchanged.
- `org.frknkrc44.stub` stub module namespace remains unchanged.
- Root project name remains `HMA-OSS`.

## 5. Current Build Status and Output Paths

Debug build was verified successfully with `./gradlew assembleDebug`.

Exact output paths:

- App APK: `app/build/outputs/apk/debug/HMA-OSS-9094d7db+106-debug.apk`
- Zygisk module ZIP: `zygote/build/outputs/magisk/debug/HMA-OSS-ZYGISK-9094d7db+106-debug.zip`

A combined archive was also created outside the project for convenience:

- `/root/projects/HMA-OSS-built-artifacts.zip`

Release builds were not verified in this handover environment.

## 6. Required Build Environment

- JDK 21
- Gradle 9.8.0 (provided by `gradlew`)
- Android Gradle Plugin 9.4.1
- Kotlin 2.4.21
- Android SDK:
  - Platform `android-37` (compileSdk target 37, minor API level 2)
  - Build-tools
  - Platform-tools
- Minimum SDK: 29
- Target SDK: 37

Network access is required for the first Gradle build because dependencies and the Gradle distribution are downloaded.

## 7. Build Commands

From the project root:

```sh
./gradlew assembleDebug
```

This builds both the app APK and the Zygisk module ZIP. The zygote build depends on the app build for the manager APK and handles that dependency automatically.

Other useful commands:

```sh
./gradlew tasks
./gradlew assembleRelease
```

`assembleRelease` was not verified in this handover environment.

## 8. Clone on a New Machine

```sh
git clone --recurse-submodules https://github.com/Zeeshanli/Zee-HMA-OSS.git
cd Zee-HMA-OSS
```

Then configure remotes if needed:

```sh
git remote add upstream https://github.com/frknkrc44/HMA-OSS.git
```

Build:

```sh
./gradlew assembleDebug
```

## 9. Fetch and Merge Future Upstream Updates Safely

```sh
git fetch upstream
git log --oneline upstream/master -5
git merge upstream/master
```

Because the package was renamed, upstream changes may touch old package paths. Resolve conflicts by:

1. Keeping the new `com.zee.hma` paths.
2. Moving any upstream changes from old paths into the renamed paths.
3. Updating references consistently.
4. Running `./gradlew assembleDebug` before committing.

Avoid `git reset --hard` or force-push. Use a feature branch for risky merges:

```sh
git checkout -b upstream-sync
git merge upstream/master
```

## 10. Build, Test, and Push Future Updates

After making changes:

```sh
./gradlew assembleDebug
git add -A
git commit -m "Describe the change"
git push origin master
```

Verify before push:

```sh
git status
git log --oneline -3
git remote -v
```

## 11. Known Limitations and Verification Status

- Debug build was verified successfully.
- Release build was not verified in this handover environment.
- Pre-existing resource warnings about `settings_data_isolation_summary` substitution may appear; they are non-fatal.
- The zygote module build depends on the app build and may take longer.
- `icu.nullptr.hidemyapplist` core package and `org.frknkrc44.stub` stub namespace were intentionally left unchanged.
- No passwords, tokens, or private keys are stored in the repository.
- Authentication for GitHub push must be configured locally; this documentation does not contain credentials.