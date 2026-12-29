# Stable receiver source map

[Official stable tag](https://github.com/andreknieriem/open-headunit/releases/tag/v.4.2.3) at dd8e61c35234540858d68d0801ea8a129007ff7c. Static evidence only. Resolve each Kotlin path below under app/src/main/java/com/andrerinas/openheadunit/ in the reference clone. Filenames identify their classes unless specified.

|Responsibility|Path and entry point|Observed behavior|
|---|---|---|
|Wireless|aap/AapService.kt startWirelessForSettings, connection/wifi/server/WirelessServer.kt start, connection/projection/SocketProjectionConnection.kt connect|Mode selection, server listener and TCP connection respectively. Different modes use different paths. connection/wifi/modes/helper/NearbyManager.kt obtains Nearby.getConnectionsClient|
|Video|aap/AapProjectionActivity.kt recreateProjectionView, onSurfaceCreated, onSurfaceChanged, onSurfaceDestroyed, view/ProjectionView.kt surfaceCreated|Creates view and manages surface geometry and availability. decoder/video/VideoDecoder.kt beginPresentationSession tracks decoder generation|
|Touch|aap/AapProjectionActivity.kt dispatchTouchEvent, sendTouchEvent|Handles dispatch and maps projection input using configured geometry. Requires ready view|
|Session|aap/AapService.kt onStartCommand, launchAapProjectionActivity, onDestroy and aap/AapMessageHandlerType.kt close|Service launches projection and handles shutdown. Handler retires presentation before queued cleanup|
|Next turn|aap/AapNavigation.kt process, aap/AapNavigationHelper.kt sendFullNavigationBroadcast|Accumulates legacy turn detail and structured first-step maneuver, publishes snapshots subject to sharing policy|
|Turn distance|aap/AapNavigation.kt process, scheduleDebouncedBroadcast|Consumes distanceMeters and structured step distance. Destination distance is a separate field. Negative indicates missing|
|Title and artist|aap/AapMediaPlayback.kt process, aap/AapService.kt onAaMediaMetadataFromPhone, applyAaMediaMetadataToSession|Decodes phone metadata and maps it to local session fields subject to preferences|
|Playback|aap/AapMediaPlayback.kt processStatusPacket, aap/AapService.kt onAaPlaybackStatusFromPhone, resolveIsPlayingFromStatus|Handles phone status independently of track changes|
|Transport|aap/AapService.kt MediaSessionCompat.Callback onMediaButtonEvent, onPlay, onPause, onSkipToNext, onSkipToPrevious|Routes key actions via commManager.sendKey. No proof of arbitrary app selection|
|Session sync|aap/AapService.kt shouldActivateMediaSession, shouldSyncAaMediaMetadata, updateMediaSessionState, onAaPresentationClosed|Gates publication, sets playback state and handles retirement. Local mirror may be inactive|
|Night display|aap/AapMessageHandlerType.kt initializer, view/NightProjectionOverlay.kt render, show, hide|Feeds session-scoped NightOverlayState with navigation, metadata and playback. Renders overlay content|
|Audio sinks|aap/protocol/messages/ServiceDiscoveryResponse.kt around line 271, aap/protocol/messages/AudioSinkAnnouncementPolicy.kt announce|Chooses advertised sink channels during discovery. Phone routing requires measurement|
|Home and apps|main/HomeFragment.kt onViewCreated, inflateHomeContent, main/AppLauncher.kt launch|Inflates home controls and dispatches favorite targets|
|Lifecycle|main/MainActivity.kt onCreate, aap/AapService.kt onCreate, startForegroundWithCurrentTypes, onDestroy|Activity entry and foreground service ownership. app/src/main/AndroidManifest.xml also declares BootCompleteReceiver, WifiAutoStartReceiver, GpsLocationService and FloatingButtonService|

The separate contract/src/main/java/com/andrerinas/openheadunit/contract/HeadUnitIntent.kt defines NavigationUpdateIntent and key actions. The app manifest protects NAVIGATION_UPDATE at signature level. AapNavigationHelper sends additional package-specific copies where configured. Verify supported recipients before assuming delivery.
