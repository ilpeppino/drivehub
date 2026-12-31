# DriveHub 0.0.12 · Automated evidence

Full tablet test task and isolated pre-radio comparison. Both used the same SDK and Java 17 host. The baseline ran only the six affected classes.

Suite | Tests | Failed | Skipped | Errors
---|---:|---:|---:|---:
Tablet debug | 7632 | 16 | 2 | 0
11G comparison | 49 | 16 | 0 | 0

## Radio tests

- PASS · rejectsUnsafeInput
- PASS · liveHttps
- PASS · serviceLifetimeAndStop
- PASS · networkRestrictionsAndRecovery
- PASS · directoryPaginationFilteringAndReporting
- PASS · persistenceAndWrap
- PASS · cachedBrowseAndInvalidRows
- PASS · tabletViews

## Identical failures on both builds

The comparison matched class, test method and error type. It does not establish that all other paths are regression free.

- FAIL · FrameworkRestartWatchTest · a boot broadcast in the process that wrote the mark leaves it · AssertionError
- FAIL · FrameworkRestartWatchTest · a phone back before the boot broadcast does not hide the restart · NullPointerException
- FAIL · FrameworkRestartWatchTest · a phone on the group is marked with this process and time · NullPointerException
- FAIL · FrameworkRestartWatchTest · a restart raises the record once for the two boot broadcasts · NullPointerException
- FAIL · FrameworkRestartWatchTest · a vendor wake broadcast leaves the mark · NullPointerException
- FAIL · FrameworkRestartWatchTest · only a session still live after the window retires the record · AssertionError
- FAIL · FrameworkRestartWatchTest · the boot broadcast after a restart spends the mark · NullPointerException
- FAIL · CarPlayNativeManagerTest · aWholeSessionRunsFromAttachToUserExitAndClosesInOrder · AssertionError
- FAIL · LockdownClientTest · aNewiPhonePairsWaitsForTrustThenOpensTheCarkitService · UnsatisfiedLinkError
- FAIL · LockdownClientTest · aRecordTheIphoneRejectsIsReplacedByAFreshPair · UnsatisfiedLinkError
- FAIL · LockdownClientTest · aSavedRecordIsReusedAndNoPairGoesOut · UnsatisfiedLinkError
- FAIL · LockdownClientTest · aSecondOpenWorksAfterTheFirstClosed · UnsatisfiedLinkError
- FAIL · LockdownClientTest · aServiceEngineThatCannotBeMadeLeavesNoServiceStreamOpen · UnsatisfiedLinkError
- FAIL · ConscryptInitializerTest · theProviderBuiltDirectlyCarriesTheNameTheTlsSessionAsksFor · InvocationTargetException
- FAIL · SystemUIInsetsTest · classMethod · UnsupportedOperationException
- FAIL · ToastUsageTest · no source file raises a toast without going through ToastUtils · AssertionError
