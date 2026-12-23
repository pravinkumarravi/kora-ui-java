# `kora-ui-java` — Flutter / Compose-Style Java UI Library for KoraVM

Pure Java guest UI library targeting `javac` + `jar`, lowered via `kbc-cli`, and executed on `kora-emu` / `KoraVM`. Zero AWT, Swing, JavaFX, reflection, lambdas (`invokedynamic`), or heavy JDK collections (`ArrayList`/`HashMap`).

## Build

```powershell
powershell -ExecutionPolicy Bypass -File d:\rust\kora-ui-java\build.ps1
```

Produces:
- `dist\kora-ui.jar` — full widget library (all `kora.ui.*` and `kora.host.*` classes).
- `dist\launcher-demo.jar` — `LauncherDemoApp` + `KoraHost` shim + reachable `kora.ui.*` classes for `kbc-cli` lowering.

## Lowering & Emulator Verification

```powershell
d:\rust\kbc\target\release\kbc-cli.exe compile --mode release dist\launcher-demo.jar --entry LauncherDemoApp.main -o dist\launcher-demo.kbc
d:\rust\kbc\target\release\kbc-cli.exe pack --mode release dist\launcher-demo.jar --manifest samples\manifest.json --entry LauncherDemoApp.main -o dist\launcher-demo.kpk
d:\rust\KoraVM\target\release\vm-cli.exe verify dist\launcher-demo.kbc
d:\rust\kora-emu\target\release\kora-emu-cli.exe run dist\launcher-demo.kpk --tier interp
d:\rust\kora-emu\target\release\kora-emu-cli.exe run dist\launcher-demo.kpk --tier auto --allow-display --ppm dist\frame0.ppm
```

## Pixel-Upload ABI Gap

Current `HOST_DISPLAY_IMPORT_BUFFER` (`0x0102`) passes buffer **metadata** (`vmoId`, `width`, `height`, `stride`) rather than uploading raw `UiCanvas` `byte[]`/`int[]` pixels across KEMF. `kora-ui-java` rasterizes into `UiCanvas` inside Java (using a compact `32×24` backing store with logical `320×240`, `stride = 1280` to fit KoraVM's 128 KiB IoT heap cap) and calls `displayCreateView` / `displayImportBuffer` / `displayPresent`. The host-side `DisplayCompositorStub` renders its test pattern into `Framebuffer` for PPM export (`frame0.ppm`). No fabricated host ABI IDs were added.
