# DriveHub · Wireless startup and recovery investigation

**Keep Headunit Server with the Galaxy S24 hotspot as the working profile.** Native can avoid manual developer-server startup by using a different projection handshake. Automatic first connection and recovery on this phone/tablet pair remain unverified. If a separate test is approved, try Native Wi-Fi Direct first, then the tablet access point only if the Bluetooth negotiation worked and P2P failed.

## Evidence and limits

The owner reported Android Auto **18.2.664664-release** on the S24 Ultra. No authorized Samsung phone was visible to ADB during this review. A phone update since that report is possible. Verify from the phone's Android Auto settings under Version when convenient. DriveHub 4.2.3 and tablet API 37 describe different software. Neither identifies the phone build.

Reviewed the ignored derivative upstream/drivehub-004 against Open Headunit v.4.2.3 at dd8e61c35234, including the Nearby removal. Evidence is the pinned Kotlin, its README, [prior stationary validation](VALIDATION_0.0.9.md) and [owner reconnect observations](RECEIVER_BASELINE.md). No pairing, radio changes, receiver launch, helper installation, developer-server command, new dependency or change to the fallback during this investigation.

## Five independent observations

|Operation|Evidence that counts|Insufficient evidence|
|---|---|---|
|Network|Correct P2P group or AP association and a usable IP path between the two devices|Hotspot switch on or Internet access|
|Phone detection|Known receiver endpoint answered, or the expected paired phone completed the Bluetooth exchange|SSID, remembered pairing or network presence alone|
|Projection startup|New live Android Auto image and a responsive projected control|Discovery, handshake, listening port, service or projection activity alone|
|Developer server startup|Phone reports the developer server running after a confirmed stopped state|A hotspot, a wireless request, a receiver listener or resumed projection|
|Recovery|After confirmed loss, projection responds again. Record elapsed time, actions and whether server stayed up|Wi-Fi rejoined, socket reopened or launcher appeared|

Native often begins phone detection **before** the phone joins the projection network. These are separate observations, not a mandatory sequence. Restoring a usable dashboard may involve a new session. Session continuity requires independent evidence.

## Implementation and decision matrix

Paths below are relative to app/src/main/java/com/andrerinas/openheadunit/connection/wifi/ in the working derivative. Check WifiLauncherMode.kt for mode IDs, WifiLauncherSharedServices.kt for receiver lifecycle and endpoint dispatch, DiscoveryModePolicy.kt for probe selection and server/WirelessServer.kt for the incoming listener.

### A · Headunit Server and phone hotspot — working fallback

1. **Network.** S24 hosts. The tablet joins as a Wi-Fi client. HeadunitServerNetwork.kt and WifiJoinKickPolicy.kt gate discovery on a suitable network join. Preserve the existing saved setup.
2. **Detection.** modes/WifiLauncherAuto.kt (mode 1) uses discovery. NetworkDiscovery.kt checks TCP 5277 on the phone and can preserve the connected socket. A saved address may be stale. AUTO does not require the helper probe.
3. **Projection.** WifiLauncherSharedServices.kt, onServiceFound branch 5277, hands the socket or endpoint to the connection manager. Android Auto negotiation, decoding and first usable frame must still succeed.
4. **Developer server.** Google describes starting this service on the phone from Android Auto settings in its [DHU instructions](https://developer.android.com/training/cars/testing/dhu). The documentation concerns the developer tool. The IP hotspot route is receiver behavior. No public supported remote start API was identified in the reviewed material. DriveHub's Wi-Fi action searches for a listener. It cannot be relied on to create the phone service.
5. **Recovery.** With the phone server already running, the owner reported ten successful hotspot cycles on the earlier receiver build, each within 30 s. The owner also saw failure with the server stopped. The stationary tablet-only restart on 009d returned projection foreground in 4.33 s, with first usable frame untimed. USB causation is unproven. After a phone restart, check the phone server separately.

### B · Native and Wi-Fi Direct — preferred candidate for a separate experiment

1. **Network.** modes/WifiLauncherNative.kt starts a quiet P2P group with the tablet as group owner. The S24 joins for projection. No phone hotspot is required by this path. Simultaneous hotspot and P2P operation is hardware-dependent.
2. **Detection.** Native disables server scanning. modes/nativeaa/NativeAaHandshakeManager.kt starts Bluetooth listeners, supports a paired-phone wake attempt and checks permissions. A saved Bluetooth bond alone cannot prove acceptance. Bluetooth hands-free negotiation may compete with the Volvo's phone link.
3. **Projection.** The receiver advertises access credentials and the projection endpoint through wireless negotiation. The optional WPP TCP 5299 handshake is distinct from the phone connecting to tablet TCP 5288. A successful handoff still needs protocol negotiation and a rendered frame.
4. **Developer server.** Native does not need to start it. A successful stationary cold connection with the phone server stopped throughout would demonstrate independence for this pair. Google's [wireless setup](https://support.google.com/androidauto/answer/6348029?hl=en) and [compatibility guidance](https://support.google.com/androidauto/answer/6348019?hl=en) cover Bluetooth setup and 5 GHz phone capability. They do not certify this LineageOS receiver.
5. **Recovery.** WifiLauncherNative.rearmAfterSessionEnd and reopenListeners rearm Bluetooth, verify the receiver listener and refresh network readiness. A phone-requested stop can suppress automatic wake. Stale credentials, a lost group, denied permissions or refusal by the phone can prevent recovery. Hardware status **NOT TESTED**.

### C · Native and head unit hotspot — alternative network for the same handshake

1. **Network.** Tablet hosts and S24 joins. NativeStrategy.HOTSPOT selects the AP route. LocalHotspotPolicy.source selects local-only on supported platforms unless the system source is selected. LocalOnlyHotspotHost uses WifiManager.startLocalOnlyHotspot. [Android's local-only AP](https://developer.android.com/develop/connectivity/wifi/localonlyhotspot) supplies local connectivity without Internet forwarding. Check phone cellular data and tablet Internet separately. The local-only AP band is platform-dependent. A system AP is conditional on device support and ordinary permissions.
2. **Detection.** Same Bluetooth checks as B. Switching from P2P to a tablet AP cannot repair an unavailable Bluetooth handshake.
3. **Projection.** The AP supplies network details for the Native exchange. The phone must accept those details and reach the tablet listener on 5288.
4. **Developer server.** Bypassed, just as in B. Enabling an AP alone cannot trigger projection.
5. **Recovery.** A recreated AP may rotate credentials. Recheck AP readiness and repeat handoff before judging projection. No assumption of concurrent client Wi-Fi, AP and Internet. Hardware status **NOT TESTED**.

### D · Wireless Helper — exclude from the current configuration

1. **Network.** modes/WifiLauncherHelper.kt supports shared Wi-Fi, Wi-Fi Direct, phone hotspot and receiver hotspot. The derivative removed Google Nearby. HelperStrategy keeps saved IDs 0, 1, 3 and 4.
2. **Detection.** Network-capable strategies can probe the phone companion at TCP 5289. Direct mode can wait for an incoming connection. Common Wi-Fi discovery and helper availability are different checks.
3. **Projection.** The 5289 path waits for the helper to request a phone launch and for a connection back to tablet TCP 5288. A reachable companion cannot prove Android Auto accepted startup.
4. **Developer server.** Waking a companion is independent of starting the developer server. Helper mode can also discover an already running 5277 listener. That success would confound a Helper-only test.
5. **Recovery.** Discovery or an inbound retry still depends on phone-side launch permission. The [upstream compatibility notice](https://github.com/andreknieriem/open-headunit/wiki/Wireless) identifies Android Auto 17.4 and later as restricting the legacy trigger. The reported 18.2 build is beyond that threshold. Treat automatic Helper startup as **BLOCKED** under the current constraints. No downgrade, privileged changes or companion installation proposed.

## Existing automated evidence

The existing debug XML results include 166 passing cases across DiscoveryModePolicyTest, DiscoverySubnetPolicyTest, HeadunitServerNetworkTest, WifiJoinKickPolicyTest, NativeAaHandshakeManagerTest, LocalHotspotPolicyTest, CredentialFreshnessPolicyTest, CredentialsHandoffTest, WirelessServerRestartPolicyTest, WifiLauncherRestartPolicyTest, UserExitHotspotPolicyTest and WirelessRearmPolicyTest. Host policy checks do not exercise Samsung radios or guarantee car audio. See the [full suite limitations](VALIDATION_0.0.9.md).

## Stationary comparison protocol · approval required before changing modes

- Preserve the working Auto profile and phone hotspot. Record receiver settings privately, confirm Audio Sink stays off, leave stock Open Headunit inactive and keep S24 → Volvo Bluetooth. Use a separate reversible profile or test receiver if the original settings cannot be restored safely. Do not copy secret material to the repo.
- Record an A control with the phone server already running. For B and C, confirm the phone developer server is stopped before and after each trial. Confirm product support, permissions, the Bluetooth pairing prompt and phone wireless eligibility. Avoid concurrent stale server sessions. Do not change the vehicle.
- With a warm pairing and then a cold receiver start, record network ready, phone detected, native handshake, first usable frame, first accurate touch and audio destination separately. Record any unlock, phone confirmation, receiver tap or manual launch. A manual server start invalidates a Native independence trial. A manual tap disproves unattended startup for that trial.
- Compare ten genuine interruptions per candidate, isolated from first pairing. Include phone lock, receiver restart and phone restart separately. Record median, maximum, failures and interventions without SSIDs, device addresses, credentials or route content. A working launch and a working reconnect are separate results.
- Reject any mode that steals Volvo music, guidance or calls, loses required Internet access or depends on privileged setup. Stop on repeated consent prompts or Bluetooth conflicts. To restore A, end the trial receiver, return to Headunit Server with phone hotspot, have the tablet rejoin, verify the phone server is running, and use the receiver Wi-Fi button if needed. Confirm projection and phone audio. No replacement until separately accepted.
