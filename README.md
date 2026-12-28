# NeuroScale

Fabric 1.20.1 client mod for experimenting with lower-resolution world rendering on Android devices.

## Current features (0.2.0)

- **Actual spatial render scaling:** renders the 3D world into a smaller color/depth framebuffer and linearly upscales it to the window framebuffer.
- **Native-resolution HUD:** the normal Minecraft HUD is drawn after the world upscale.
- **Live FPS overlay:** shows current FPS and active render scale in the top-left corner.
- **Scale cycle key:** press **O** to cycle 100%, 85%, 70%, and 55%.
- **Persistent setting:** scale is saved in `config/neuroscale.json`.

The default scale is 70%. Lower scales reduce the number of pixels shaded, which can improve GPU-limited performance, but image quality becomes softer. This is spatial bilinear upscaling, **not DLSS, FSR 2, or temporal AI reconstruction**.

## Important compatibility notes

The framebuffer path uses Fabric's world-render events and a separate framebuffer. It is an initial vanilla/Fabric implementation. It has **not yet been tested on the POCO F1, Zalith, Sodium, Iris, or MobileGlues**. Iris shader packs and Sodium may manage render targets differently; if you use them, test first with shaders disabled and keep a backup of your instance. If the graphics backend rejects the framebuffer, NeuroScale attempts to restore the normal framebuffer.

No guaranteed FPS gain: the benefit depends on whether GPU pixel shading is the bottleneck. CPU/chunk-generation limits will not be fixed by lowering render scale.

## Build

GitHub Actions builds on pushes to `main` and can also be started manually from the Actions tab. Download the JAR from the successful workflow's artifact.

## Target

Minecraft 1.20.1, Fabric Loader 0.15+, Fabric API, Java 17. Android/Zalith is a target for testing, not a compatibility guarantee.
