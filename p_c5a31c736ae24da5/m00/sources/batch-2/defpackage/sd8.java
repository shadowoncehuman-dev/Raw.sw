package defpackage;

import android.content.Intent;
import android.os.Bundle;
import android.os.IInterface;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public interface sd8 extends IInterface {
    void beginAdUnitExposure(String str, long j);

    void clearConditionalUserProperty(String str, String str2, Bundle bundle);

    void clearMeasurementEnabled(long j);

    void endAdUnitExposure(String str, long j);

    void generateEventId(ud8 ud8Var);

    void getAppInstanceId(ud8 ud8Var);

    void getCachedAppInstanceId(ud8 ud8Var);

    void getConditionalUserProperties(String str, String str2, ud8 ud8Var);

    void getCurrentScreenClass(ud8 ud8Var);

    void getCurrentScreenName(ud8 ud8Var);

    void getGmpAppId(ud8 ud8Var);

    void getMaxUserProperties(String str, ud8 ud8Var);

    void getSessionId(ud8 ud8Var);

    void getTestFlag(ud8 ud8Var, int i);

    void getUserProperties(String str, String str2, boolean z, ud8 ud8Var);

    void initForTests(Map map);

    void initialize(sw2 sw2Var, le8 le8Var, long j);

    void isDataCollectionEnabled(ud8 ud8Var);

    void logEvent(String str, String str2, Bundle bundle, boolean z, boolean z2, long j);

    void logEventAndBundle(String str, String str2, Bundle bundle, ud8 ud8Var, long j);

    void logHealthData(int i, String str, sw2 sw2Var, sw2 sw2Var2, sw2 sw2Var3);

    void onActivityCreated(sw2 sw2Var, Bundle bundle, long j);

    void onActivityCreatedByScionActivityInfo(me8 me8Var, Bundle bundle, long j);

    void onActivityDestroyed(sw2 sw2Var, long j);

    void onActivityDestroyedByScionActivityInfo(me8 me8Var, long j);

    void onActivityPaused(sw2 sw2Var, long j);

    void onActivityPausedByScionActivityInfo(me8 me8Var, long j);

    void onActivityResumed(sw2 sw2Var, long j);

    void onActivityResumedByScionActivityInfo(me8 me8Var, long j);

    void onActivitySaveInstanceState(sw2 sw2Var, ud8 ud8Var, long j);

    void onActivitySaveInstanceStateByScionActivityInfo(me8 me8Var, ud8 ud8Var, long j);

    void onActivityStarted(sw2 sw2Var, long j);

    void onActivityStartedByScionActivityInfo(me8 me8Var, long j);

    void onActivityStopped(sw2 sw2Var, long j);

    void onActivityStoppedByScionActivityInfo(me8 me8Var, long j);

    void performAction(Bundle bundle, ud8 ud8Var, long j);

    void registerOnMeasurementEventListener(ie8 ie8Var);

    void resetAnalyticsData(long j);

    void retrieveAndUploadBatches(wd8 wd8Var);

    void setConditionalUserProperty(Bundle bundle, long j);

    void setConsent(Bundle bundle, long j);

    void setConsentThirdParty(Bundle bundle, long j);

    void setCurrentScreen(sw2 sw2Var, String str, String str2, long j);

    void setCurrentScreenByScionActivityInfo(me8 me8Var, String str, String str2, long j);

    void setDataCollectionEnabled(boolean z);

    void setDefaultEventParameters(Bundle bundle);

    void setEventInterceptor(ie8 ie8Var);

    void setInstanceIdProvider(ke8 ke8Var);

    void setMeasurementEnabled(boolean z, long j);

    void setMinimumSessionDuration(long j);

    void setSessionTimeoutDuration(long j);

    void setSgtmDebugInfo(Intent intent);

    void setUserId(String str, long j);

    void setUserProperty(String str, String str2, sw2 sw2Var, boolean z, long j);

    void unregisterOnMeasurementEventListener(ie8 ie8Var);
}
