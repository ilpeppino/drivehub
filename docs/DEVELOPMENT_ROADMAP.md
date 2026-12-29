# Approval gates

0.0.1 ends with this investigation. Baseline tagged v0.0.1.

1. **0.0.2 investigated, wireless mode pending** — read-only compatibility inventory. With devices available record actual version, package, visible wireless mode, API, ABI, page size, display and sensor availability. Compare manifest identifiers against installed state. Deliver a coexistence matrix and stop. No build or device changes.
2. 0.0.3 — reproduce upstream build in isolation after approved toolchain provisioning.
3. 0.0.4 — establish independent package identity and inspect merged manifest.
4. 0.0.5 — remove tablet Play Services dependency and verify dependency graph.
5. 0.0.6 — validate receiver baseline on separately approved hardware including audio.
6. 0.0.7 — mock toolbar and projection geometry.
7. Subsequent independent gates cover panel continuity, navigation, media, sensors, optional phone control and parked audio in turn. Video remains blocked pending safety evidence.

Commit and tag each accepted result with its test evidence.
