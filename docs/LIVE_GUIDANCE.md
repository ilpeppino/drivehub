# 0.0.9 · Live navigation candidate

Apply patches/0009-live-guidance.patch after 0007 to the derivative. The working copy already includes it. AapNavigationHelper publishes the receiver's parsed navigation snapshot through AapMessageHandlerType into NightOverlayState. AapProjectionActivity collects the session state while started, independently of night overlay visibility. DriveHubBar renders the latest turn on VLC, radio and sensor panels. Projection keeps the mock media row.

The shared maneuver drawable and NightOverlayDistance formatter follow upstream receiver conventions. Missing icons fall back to maneuver text. Negative or absent distances are omitted. Zero is valid. Empty guidance shows “No turn guidance”. Navigation relies on the phone sending cluster updates and the receiver publishing changes. Session close clears the state. No additional permission, external broadcast subscription or phone companion is required.

## Evidence

GithubDebug assembly passed. 17 tests passed across DriveHubGuidanceTest, NightOverlayNavigationTest, NightOverlayDistanceTest and NightOverlayStateTest. Coverage includes changing directions, 0 m, missing and negative distances, stop, media retention and reconnect. The existing D8 AndroidX Navigation warning remains. Patch checked against the indexed 0.0.7 derivative. Verified the same signer as 0.0.7. Local APK upstream/drivehub-009-debug.apk is ignored.

## Tablet checks pending

After USB reconnection, verified the installed 0.0.7 checksum and matching signer. In-place update succeeded. Installed SHA-256 matched the candidate (0a2a7aa8e90b0154a1feb9bb5b6a07e811e4d49b9d4504ec6a55c9ea7cc48a32). MainActivity reached foreground after a 2296 ms cold start. While stationary, start with no route and verify the empty state. Start a phone route with a known turn. Compare direction, distance and road against projection on each panel. Use a second route to check the arrow changes. Cancel guidance while a panel is visible and verify it clears. Disconnect and reconnect to check that old directions stay cleared. Leave the phase open until the hardware results are reviewed.

## 0.0.9b · Road-only guidance investigation

Owner photo showed a road instruction without distance or icon on the sensor panel. No usable event fields were available from the tablet log. The cause remains unconfirmed. Updated the 0009 patch to accept numeric step display values with explicit units when meters are absent and to preserve a legacy turn if the modern type is missing. Road name changes alone do not establish a turn. Never use destination distance as a step estimate. DriveHubNav logs field presence and icon type only.

Debug build passed with 18 focused tests and matching 0.0.9 signer. Candidate upstream/drivehub-009b-debug.apk. Verify a known left or right maneuver on the tablet before accepting.

## 0.0.9c · Two-step guidance

The 0009 patch supersedes the earlier guidance candidates and applies after 0007. Active guidance takes priority on projection and local panels. Distance belongs to the first step. The smaller following arrow requires an explicit second step and a known first icon. Clear it on shorter routes and never skip an unknown intermediate step.

Build and 19 focused tests passed. Verified matching signer and in-place update from 009b. Installed SHA-256 58802d341edcecdbe103f500094a27ec93f8b8ad9056e9ef5ac5b80f052ac0fa matched upstream/drivehub-009c-debug.apk. Projection resumed. DriveHubNav reported DEPART with formatted distance and TURN_RIGHT with meters. All four sampled updates had following=null. The live view hierarchy showed a visible 60 × 60 px primary icon and visible distance, with the following icon hidden. User visual confirmation and a two-step live sample remain pending.

## 0.0.9d · Right-aligned guidance

Updated the cumulative 0009 patch. Build and 19 focused tests passed. In-place installation and checksum verification passed (cc7ddfda76903979d1c4842eb0f6ef23ef2641f76ea6df1a8c1c19788c8c095c). Projection resumed on the tablet. At 1920 px width the selectors ended at x=399. The primary arrow occupied x=1410–1470, distance x=1470–1541 and road x=1541–1905. The 15 px end padding matches the design. This sample carried DEPART and formatted distance with no following maneuver. Dual-arrow layout remains pending a live second step.

## Validation checkpoint

Owner confirmed primary icon, distance, road and clearing after cancellation on 009d. Following arrow still needs a two-step hardware sample. See the [validation report](VALIDATION_0.0.9.md) for evidence and outstanding regressions. Candidate patches 0009a and 0009b are host-only.
