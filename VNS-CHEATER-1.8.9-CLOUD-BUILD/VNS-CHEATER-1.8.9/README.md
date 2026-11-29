# VNS CHEATER — Minecraft Java 1.8.9 (Training Edition)

A Forge 1.8.9 client-side practice mod with a purple-neon menu.

## Included
- Right Shift menu
- ESP-style bounding-box visualizer for player entities in the current local world
- Chams-style translucent outline highlight
- Hitbox preview (visual expansion only; does not change collision or hit registration)
- CPS counter (counts physical left clicks; does not generate clicks)
- Target CPS / rate settings for practice display
- Private-world training HUD

## Important scope
This build intentionally does **not** generate automated clicks, modify reach, change server hit registration, bypass anti-cheat, or automate combat. The 40 CPS value is a training target/display setting only. Use the visual tools in your own local world or an environment where you have permission.

## Requirements
- Java JDK 8
- Minecraft Forge 1.8.9 MDK / ForgeGradle 2.1
- Gradle wrapper (recommended)

## Build
Open a terminal in this folder and run:
```bash
gradlew setupDecompWorkspace
gradlew build
```
On Windows use `gradlew.bat` instead of `gradlew`.

The mod jar is generated in:
`build/libs/VNS-CHEATER-1.8.9-1.0.0.jar`

Copy the jar into `.minecraft/mods/` for a Forge 1.8.9 installation.

## Controls
- Right Shift: open/close menu
- Menu buttons: toggle ESP, Chams visual, Hitbox preview, Crosshair toggle, CPS counter and Rhythm Trainer
- CPS counter observes physical clicks only

## Notes
This is a source project, not a precompiled or tested jar. Legacy ForgeGradle 2.1 builds may require an older Gradle/JDK setup. Use JDK 8 for this Minecraft version.

## Build sem instalar JDK 8 no seu computador

O repositório inclui um workflow do GitHub Actions em `.github/workflows/build.yml`.
Ele configura Java 8 e Gradle 2.14.1 em um runner temporário do GitHub, sem alterar
seu Java local:

1. Crie um repositório no GitHub e envie todos os arquivos desta pasta.
2. Abra a aba **Actions** do repositório.
3. Selecione **Build VNS CHEATER 1.8.9** e clique em **Run workflow**.
4. Quando terminar, abra a execução e baixe o artefato **VNS-CHEATER-Minecraft-1.8.9**.
5. Extraia o artefato e coloque o `.jar` em `%appdata%\\.minecraft\\mods`.

O workflow ainda precisa ser executado para confirmar se as dependências antigas do
Forge estão disponíveis e se o projeto compila. Nenhum JAR pré-compilado é incluído
neste pacote.
