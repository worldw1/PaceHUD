# PaceHUD

Originally developed privately, this project is now public.

Custom FPS, sprint key and sprint movement display.

[Download PaceHUD 1.1.0](https://github.com/worldw1/PaceHUD/raw/main/PaceHUD-1.1.0.jar) · Minecraft Java 1.21.11 · Fabric · Java 21

## New options

Set average=true for the average of up to 20 samples taken five client ticks apart. Set warnBelow=60 to tint the readout below 60 FPS. The default is 0, which disables this warning. Menus and spectator mode hide the readout.

Edit the config while Minecraft is closed. Existing installations can add the settings manually. Restart to apply.

## Install

Install Fabric Loader 0.18.4 or newer and [Fabric API for 1.21.11](https://modrinth.com/mod/fabric-api/versions?g=1.21.11). Put the linked JAR and Fabric API into your instance's mods folder. Launch the Fabric profile. Client only.

## Usage

After the first launch, close Minecraft and edit `config/pacehud.properties`. Set `x` and `y` in GUI pixels, `color` to a hex value such as `0x78E9CE`, and `fps`, `sprint` or `background` to true or false. Restart to apply. Toggle or Hold reflects the sprint key state. The final label reflects actual sprinting, including double-tap sprint. F1 hides the display.

## Build

Open this folder as a Gradle project with JDK 21 and Gradle 9.2.1. Run `gradle clean build` and use `build/libs/PaceHUD-1.1.0.jar`. The root contains the Java sources and Fabric metadata. The prebuilt JAR is excluded from the source set.

Built with Fabric Loom. In-game verification is pending. Report issues with your loader version and mod list, removing personal details from logs.

© worldw1. All rights reserved.
