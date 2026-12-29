# Acceptance checks · pending approval

All runtime cases unexecuted. Use fixtures first and stationary hardware only. Record versions, mode, permissions, timings and failures without identifiers.

- Inventory with adb devices -l and scoped read-only package, display and sensor inspection. Stop for unauthorized or ambiguous targets. Verify existing package and launcher remain intact.
- Compare merged manifests, resolved dependencies and ARM64 libraries. Fail on identity conflict, required privileged access or Play Services. Exercise cold launch without GApps.
- Establish baseline using owner connection mode. Repeat ten connects and losses. Record reconnect time, first frame, stalls and unexpected foreground changes.
- Hit corners, edges, multitouch and bar at native resolution. Require correct projected coordinates and zero leaked toolbar events. Cycle instruments and media 20 times. Check session ID, frame recovery, touch and audio after each return. Compare CPU, PSS and frame timing against stock.
- Replay legacy and structured turns, destination versus step distances, reroutes, STOP, missing metadata and retired sessions. Require no stale arrow or title. Verify exactly one action per tap and disabled unsupported commands.
- Compare VLC, radio and guidance on Volvo Bluetooth with projection active and hidden. Check steering controls, interruptions and resume. Separately assess parked tablet Bluetooth with a benign local audio sample and verify phone recovery.
- Simulate absent sensors, permission loss, GPS drift, tunnel gaps, rotated axes and trip reset. Check known distance and average including stops.
- Test unknown, zero, movement, stale fix, restart, return from recents and lost parking evidence. Require no visible video in every uncertain case. Reject any external flow that can outlive authorization.
