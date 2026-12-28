# NeuroScale

Experimental Fabric 1.20.1 client mod — foundation build 0.1.0.

## Important status

This is a compileable project foundation, **not a working DLSS/FSR replacement**. It currently provides Fabric initialization, a persistent config file, an O-key experimental toggle, a research GLSL asset, and a GitHub Actions build workflow.

It does **not** yet change Minecraft's render resolution, reconstruct frames, connect to Iris/Sodium, or improve FPS. The shader is not loaded by Minecraft; the toggle is only a development placeholder. This avoids claiming performance gains before renderer integration exists.

## Planned stages

1. Integrate a supported post-processing point and controlled render target.
2. Add spatial reconstruction with edge-aware filtering.
3. Add temporal accumulation with camera reprojection and motion rejection.
4. Add depth-aware anti-ghosting.
5. Add frame-time-based dynamic resolution with conservative limits.
6. Test vanilla rendering, then Sodium, Iris, and MobileGlues/OpenGL separately.

## Target

- Minecraft 1.20.1, Fabric Loader 0.15+, Fabric API, Java 17.
- Android / Zalith / POCO F1 is the target test environment, not a compatibility guarantee.
- Sodium, Iris, and MobileGlues are not yet integrated or verified.

## Build and install

GitHub Actions builds on pushes to main and can be started manually from the Actions tab using Build NeuroScale. Download the JAR from the workflow artifact named NeuroScale-commit, extract it, and place the JAR in the instance mods folder with Fabric API.

## License

MIT
