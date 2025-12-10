# Upgrade to Java 21 (manual)

This repository's automated Copilot upgrade tools are not available under the current plan, so here are manual steps and helper scripts to upgrade your development/runtime to Java 21 on Windows.

## Goals
- Install JDK 21 (Temurin / Eclipse Adoptium recommended)
- Configure JAVA_HOME and PATH for your shell or system
- Compile and run the project with Java 21

## 1) Install a JDK 21 distribution
Recommended: Eclipse Temurin (Adoptium). Visit https://adoptium.net and download the Windows x64 JDK 21 installer, or use your preferred distribution.

Optional via winget (if you use Windows Package Manager):

```powershell
# Run as a normal user in PowerShell (may prompt for elevation depending on package)
winget search temurin
# If you find the Temurin 21 package id, install it, for example:
# winget install --id Eclipse.Adoptium.Temurin.21.JDK -e
```

If you install via the installer, note the install path (e.g. `C:\Program Files\Eclipse Adoptium\jdk-21.x.x`).

## 2) Verify installation
Open a new PowerShell session and run:

```powershell
# Replace with your actual install path if you set JAVA_HOME system-wide
$env:JAVA_HOME = 'C:\Program Files\Eclipse Adoptium\jdk-21'
$env:PATH = "$env:JAVA_HOME\bin;$env:PATH"
java -version
javac -version
```

You should see Java 21 reported.

## 3) Compile & run this project
From the project root run the helper script (created at `scripts\compile_and_run.ps1`):

```powershell
# run in repository root
.\scripts\compile_and_run.ps1 -JdkPath 'C:\Program Files\Eclipse Adoptium\jdk-21'
```

Or run directly:

```powershell
javac -d bin src\AnimalCollectionFE.java
java -cp bin AnimalCollectionFE
```

## Notes
- If you have a build system (Maven/Gradle), update the Java toolchain/`maven-compiler-plugin` to `21` or set the Gradle `sourceCompatibility`/`targetCompatibility` to `21`.
- If you want, I can (a) attempt to run the automated upgrade tools once you enable the required Copilot plan features, or (b) help update a Maven/Gradle build file if you add one to the repo.

---
Created helper script: `scripts\compile_and_run.ps1` — see it for an actionable compile-and-run flow.
