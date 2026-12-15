package defpackage;

import android.os.Bundle;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class qd8 extends w78 implements sd8 {
    public final void beginAdUnitExposure(String str, long j) {
        Parcel parcelI = I();
        parcelI.writeString(str);
        parcelI.writeLong(j);
        J(parcelI, 23);
    }

    public final void clearConditionalUserProperty(String str, String str2, Bundle bundle) {
        Parcel parcelI = I();
        parcelI.writeString(str);
        parcelI.writeString(str2);
        yc8.b(parcelI, bundle);
        J(parcelI, 9);
    }

    public final void endAdUnitExposure(String str, long j) {
        Parcel parcelI = I();
        parcelI.writeString(str);
        parcelI.writeLong(j);
        J(parcelI, 24);
    }

    public final void generateEventId(ud8 ud8Var) {
        Parcel parcelI = I();
        yc8.c(parcelI, ud8Var);
        J(parcelI, 22);
    }

    public final void getAppInstanceId(ud8 ud8Var) {
        Parcel parcelI = I();
        yc8.c(parcelI, ud8Var);
        J(parcelI, 20);
    }

    public final void getCachedAppInstanceId(ud8 ud8Var) {
        Parcel parcelI = I();
        yc8.c(parcelI, ud8Var);
        J(parcelI, 19);
    }

    public final void getConditionalUserProperties(String str, String str2, ud8 ud8Var) {
        Parcel parcelI = I();
        parcelI.writeString(str);
        parcelI.writeString(str2);
        yc8.c(parcelI, ud8Var);
        J(parcelI, 10);
    }

    public final void getCurrentScreenClass(ud8 ud8Var) {
        Parcel parcelI = I();
        yc8.c(parcelI, ud8Var);
        J(parcelI, 17);
    }

    public final void getCurrentScreenName(ud8 ud8Var) {
        Parcel parcelI = I();
        yc8.c(parcelI, ud8Var);
        J(parcelI, 16);
    }

    public final void getGmpAppId(ud8 ud8Var) {
        Parcel parcelI = I();
        yc8.c(parcelI, ud8Var);
        J(parcelI, 21);
    }

    public final void getMaxUserProperties(String str, ud8 ud8Var) {
        Parcel parcelI = I();
        parcelI.writeString(str);
        yc8.c(parcelI, ud8Var);
        J(parcelI, 6);
    }

    public final void getSessionId(ud8 ud8Var) {
        Parcel parcelI = I();
        yc8.c(parcelI, ud8Var);
        J(parcelI, 46);
    }

    public final void getUserProperties(String str, String str2, boolean z, ud8 ud8Var) {
        Parcel parcelI = I();
        parcelI.writeString(str);
        parcelI.writeString(str2);
        ClassLoader classLoader = yc8.a;
        parcelI.writeInt(z ? 1 : 0);
        yc8.c(parcelI, ud8Var);
        J(parcelI, 5);
    }

    public final void initialize(sw2 sw2Var, le8 le8Var, long j) {
        Parcel parcelI = I();
        yc8.c(parcelI, sw2Var);
        yc8.b(parcelI, le8Var);
        parcelI.writeLong(j);
        J(parcelI, 1);
    }

    public final void logEvent(String str, String str2, Bundle bundle, boolean z, boolean z2, long j) {
        Parcel parcelI = I();
        parcelI.writeString(str);
        parcelI.writeString(str2);
        yc8.b(parcelI, bundle);
        parcelI.writeInt(z ? 1 : 0);
        parcelI.writeInt(1);
        parcelI.writeLong(j);
        J(parcelI, 2);
    }

    public final void logHealthData(int i, String str, sw2 sw2Var, sw2 sw2Var2, sw2 sw2Var3) {
        Parcel parcelI = I();
        parcelI.writeInt(5);
        parcelI.writeString(str);
        yc8.c(parcelI, sw2Var);
        yc8.c(parcelI, sw2Var2);
        yc8.c(parcelI, sw2Var3);
        J(parcelI, 33);
    }

    public final void onActivityCreatedByScionActivityInfo(me8 me8Var, Bundle bundle, long j) {
        Parcel parcelI = I();
        yc8.b(parcelI, me8Var);
        yc8.b(parcelI, bundle);
        parcelI.writeLong(j);
        J(parcelI, 53);
    }

    public final void onActivityDestroyedByScionActivityInfo(me8 me8Var, long j) {
        Parcel parcelI = I();
        yc8.b(parcelI, me8Var);
        parcelI.writeLong(j);
        J(parcelI, 54);
    }

    public final void onActivityPausedByScionActivityInfo(me8 me8Var, long j) {
        Parcel parcelI = I();
        yc8.b(parcelI, me8Var);
        parcelI.writeLong(j);
        J(parcelI, 55);
    }

    public final void onActivityResumedByScionActivityInfo(me8 me8Var, long j) {
        Parcel parcelI = I();
        yc8.b(parcelI, me8Var);
        parcelI.writeLong(j);
        J(parcelI, 56);
    }

    public final void onActivitySaveInstanceStateByScionActivityInfo(me8 me8Var, ud8 ud8Var, long j) {
        Parcel parcelI = I();
        yc8.b(parcelI, me8Var);
        yc8.c(parcelI, ud8Var);
        parcelI.writeLong(j);
        J(parcelI, 57);
    }

    public final void onActivityStartedByScionActivityInfo(me8 me8Var, long j) {
        Parcel parcelI = I();
        yc8.b(parcelI, me8Var);
        parcelI.writeLong(j);
        J(parcelI, 51);
    }

    public final void onActivityStoppedByScionActivityInfo(me8 me8Var, long j) {
        Parcel parcelI = I();
        yc8.b(parcelI, me8Var);
        parcelI.writeLong(j);
        J(parcelI, 52);
    }

    public final void resetAnalyticsData(long j) {
        Parcel parcelI = I();
        parcelI.writeLong(j);
        J(parcelI, 12);
    }

    public final void retrieveAndUploadBatches(wd8 wd8Var) {
        Parcel parcelI = I();
        yc8.c(parcelI, wd8Var);
        J(parcelI, 58);
    }

    public final void setConditionalUserProperty(Bundle bundle, long j) {
        Parcel parcelI = I();
        yc8.b(parcelI, bundle);
        parcelI.writeLong(j);
        J(parcelI, 8);
    }

    public final void setConsentThirdParty(Bundle bundle, long j) {
        Parcel parcelI = I();
        yc8.b(parcelI, bundle);
        parcelI.writeLong(j);
        J(parcelI, 45);
    }

    public final void setCurrentScreenByScionActivityInfo(me8 me8Var, String str, String str2, long j) {
        Parcel parcelI = I();
        yc8.b(parcelI, me8Var);
        parcelI.writeString(str);
        parcelI.writeString(str2);
        parcelI.writeLong(j);
        J(parcelI, 50);
    }

    public final void setDataCollectionEnabled(boolean z) {
        Parcel parcelI = I();
        ClassLoader classLoader = yc8.a;
        parcelI.writeInt(z ? 1 : 0);
        J(parcelI, 39);
    }

    public final void setDefaultEventParameters(Bundle bundle) {
        Parcel parcelI = I();
        yc8.b(parcelI, bundle);
        J(parcelI, 42);
    }

    public final void setMeasurementEnabled(boolean z, long j) {
        Parcel parcelI = I();
        ClassLoader classLoader = yc8.a;
        parcelI.writeInt(z ? 1 : 0);
        parcelI.writeLong(j);
        J(parcelI, 11);
    }

    public final void setSessionTimeoutDuration(long j) {
        Parcel parcelI = I();
        parcelI.writeLong(j);
        J(parcelI, 14);
    }

    public final void setUserId(String str, long j) {
        Parcel parcelI = I();
        parcelI.writeString(str);
        parcelI.writeLong(j);
        J(parcelI, 7);
    }

    public final void setUserProperty(String str, String str2, sw2 sw2Var, boolean z, long j) {
        Parcel parcelI = I();
        parcelI.writeString(str);
        parcelI.writeString(str2);
        yc8.c(parcelI, sw2Var);
        parcelI.writeInt(z ? 1 : 0);
        parcelI.writeLong(j);
        J(parcelI, 4);
    }
}
