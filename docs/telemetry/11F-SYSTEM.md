# System diagnostics candidate

Public API snapshot at most every five seconds while dashboard visible. System shows battery percentage, charging, battery temperature, thermal code, available memory, process PSS, default network, Wi-Fi frequency/RSSI where permitted, Bluetooth adapter state and projection connection state. No phone name, address, SSID, route or media data logged.

Configured resolution/FPS and mode come from Settings. Decoder output dimensions, codec, rendered rate, dropped and skipped counters come from existing VideoDecoder.sessionHealth/videoSize. MediaCodec backend does not imply hardware decoding, so hardware classification remains unavailable. Configured native strategy is not proof of actual negotiated network. Default Wi-Fi may differ from Wi-Fi Direct. Reconnection/session duration counters are observations since this dashboard instance, not a persistent receiver audit. No receiver instrumentation added.

Runtime SensorManager inventory and capabilities dialog expose names, vendors, types, reporting modes, ranges, resolution, min/max delay and power. These establish availability, not sensor accuracy. Battery temperature is not outside temperature. PSS and frame snapshots add diagnostic overhead. Receiver and hardware validation pending.

Source reconciliation found resolutionId 3 maps to 1080p in the pinned source; 1440p maps to ID 4. The owner describes 1440p/30 FPS. No setting was changed. Display actual configured labels so this discrepancy can be verified before any change.
