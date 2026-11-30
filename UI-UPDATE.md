# L1ghts Client UI update

Changes in this source update:
- Reworked the palette into translucent dark-violet glass surfaces with softer purple borders and highlights.
- Reduced the main window maximum size to 900x540 GUI units.
- Prioritized custom UI hit targets before vanilla widgets when processing mouse clicks.
- Added a Calculator tab powered by the existing `Calculator` engine. It supports arithmetic, percentages, stack units, k/m/b/t suffixes, ROI and profit functions.

## Build
Use JDK 25 (the project sets Java release 25):

```bash
./gradlew build -x test --no-daemon
```

The `-x test` option skips the current empty test discovery task. It does not fix or alter the test sources.

## Font note
The UI uses Minecraft's active font renderer. This update changes spacing, hierarchy and visual treatment, but does not bundle Apple's proprietary San Francisco font. A true custom font requires a separately licensed font asset and Minecraft font-provider integration.
