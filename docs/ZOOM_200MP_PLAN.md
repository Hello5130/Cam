# Zoom and high-resolution export notes

## Zoom
- The app reads the maximum zoom advertised by Camera2 and caps the UI at 20x.
- A displayed value is a digital/Camera2 zoom ratio unless a separate physical telephoto lens is actually selected.
- This does not create a 20x optical lens. Optical zoom requires physical lens hardware.
- The existing LunaZoomSr enhancement path remains in place; it cannot recover scene detail that was never captured.

## 200 MP export
- 200 MP output is an upscale target, not native 200 MP sensor detail.
- Do not enable a full-frame 200 MP ARGB bitmap on mobile: its memory footprint is unsafe.
- A proper implementation needs bounded-memory tiled processing, overlap/seam handling, provenance metadata, and device-level memory/thermal testing.
- Keep current UP presets unchanged until tiled export is implemented and validated on target devices.
