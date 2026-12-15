package defpackage;

import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.truecaller.android.sdk.oAuth.TcSdkOptions;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class rd8 extends wc8 implements sd8 {
    public static sd8 asInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.measurement.api.internal.IAppMeasurementDynamiteService");
        return iInterfaceQueryLocalInterface instanceof sd8 ? (sd8) iInterfaceQueryLocalInterface : new qd8(iBinder, "com.google.android.gms.measurement.api.internal.IAppMeasurementDynamiteService", 3);
    }

    public final boolean a(int i, Parcel parcel, Parcel parcel2) {
        boolean z = false;
        ud8 td8Var = null;
        wd8 vd8Var = null;
        ud8 td8Var2 = null;
        ud8 td8Var3 = null;
        ud8 td8Var4 = null;
        ud8 td8Var5 = null;
        ie8 xd8Var = null;
        ie8 xd8Var2 = null;
        ie8 xd8Var3 = null;
        ud8 td8Var6 = null;
        ud8 td8Var7 = null;
        ud8 td8Var8 = null;
        ud8 td8Var9 = null;
        ud8 td8Var10 = null;
        ud8 td8Var11 = null;
        ke8 je8Var = null;
        ud8 td8Var12 = null;
        ud8 td8Var13 = null;
        ud8 td8Var14 = null;
        ud8 td8Var15 = null;
        ud8 td8Var16 = null;
        switch (i) {
            case 1:
                sw2 sw2VarL = yu4.L(parcel.readStrongBinder());
                le8 le8Var = (le8) yc8.a(parcel, le8.CREATOR);
                long j = parcel.readLong();
                yc8.d(parcel);
                initialize(sw2VarL, le8Var, j);
                break;
            case 2:
                String string = parcel.readString();
                String string2 = parcel.readString();
                Bundle bundle = (Bundle) yc8.a(parcel, Bundle.CREATOR);
                if (parcel.readInt() != 0) {
                    z = true;
                }
                boolean z2 = parcel.readInt() != 0;
                long j2 = parcel.readLong();
                yc8.d(parcel);
                logEvent(string, string2, bundle, z, z2, j2);
                break;
            case 3:
                String string3 = parcel.readString();
                String string4 = parcel.readString();
                Bundle bundle2 = (Bundle) yc8.a(parcel, Bundle.CREATOR);
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    td8Var = iInterfaceQueryLocalInterface instanceof ud8 ? (ud8) iInterfaceQueryLocalInterface : new td8(strongBinder);
                }
                ud8 ud8Var = td8Var;
                long j3 = parcel.readLong();
                yc8.d(parcel);
                logEventAndBundle(string3, string4, bundle2, ud8Var, j3);
                break;
            case 4:
                String string5 = parcel.readString();
                String string6 = parcel.readString();
                sw2 sw2VarL2 = yu4.L(parcel.readStrongBinder());
                ClassLoader classLoader = yc8.a;
                z = parcel.readInt() != 0;
                long j4 = parcel.readLong();
                yc8.d(parcel);
                setUserProperty(string5, string6, sw2VarL2, z, j4);
                break;
            case 5:
                String string7 = parcel.readString();
                String string8 = parcel.readString();
                ClassLoader classLoader2 = yc8.a;
                z = parcel.readInt() != 0;
                IBinder strongBinder2 = parcel.readStrongBinder();
                if (strongBinder2 != null) {
                    IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    td8Var16 = iInterfaceQueryLocalInterface2 instanceof ud8 ? (ud8) iInterfaceQueryLocalInterface2 : new td8(strongBinder2);
                }
                yc8.d(parcel);
                getUserProperties(string7, string8, z, td8Var16);
                break;
            case 6:
                String string9 = parcel.readString();
                IBinder strongBinder3 = parcel.readStrongBinder();
                if (strongBinder3 != null) {
                    IInterface iInterfaceQueryLocalInterface3 = strongBinder3.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    td8Var15 = iInterfaceQueryLocalInterface3 instanceof ud8 ? (ud8) iInterfaceQueryLocalInterface3 : new td8(strongBinder3);
                }
                yc8.d(parcel);
                getMaxUserProperties(string9, td8Var15);
                break;
            case 7:
                String string10 = parcel.readString();
                long j5 = parcel.readLong();
                yc8.d(parcel);
                setUserId(string10, j5);
                break;
            case 8:
                Bundle bundle3 = (Bundle) yc8.a(parcel, Bundle.CREATOR);
                long j6 = parcel.readLong();
                yc8.d(parcel);
                setConditionalUserProperty(bundle3, j6);
                break;
            case 9:
                String string11 = parcel.readString();
                String string12 = parcel.readString();
                Bundle bundle4 = (Bundle) yc8.a(parcel, Bundle.CREATOR);
                yc8.d(parcel);
                clearConditionalUserProperty(string11, string12, bundle4);
                break;
            case 10:
                String string13 = parcel.readString();
                String string14 = parcel.readString();
                IBinder strongBinder4 = parcel.readStrongBinder();
                if (strongBinder4 != null) {
                    IInterface iInterfaceQueryLocalInterface4 = strongBinder4.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    td8Var14 = iInterfaceQueryLocalInterface4 instanceof ud8 ? (ud8) iInterfaceQueryLocalInterface4 : new td8(strongBinder4);
                }
                yc8.d(parcel);
                getConditionalUserProperties(string13, string14, td8Var14);
                break;
            case 11:
                ClassLoader classLoader3 = yc8.a;
                z = parcel.readInt() != 0;
                long j7 = parcel.readLong();
                yc8.d(parcel);
                setMeasurementEnabled(z, j7);
                break;
            case 12:
                long j8 = parcel.readLong();
                yc8.d(parcel);
                resetAnalyticsData(j8);
                break;
            case 13:
                long j9 = parcel.readLong();
                yc8.d(parcel);
                setMinimumSessionDuration(j9);
                break;
            case 14:
                long j10 = parcel.readLong();
                yc8.d(parcel);
                setSessionTimeoutDuration(j10);
                break;
            case 15:
                sw2 sw2VarL3 = yu4.L(parcel.readStrongBinder());
                String string15 = parcel.readString();
                String string16 = parcel.readString();
                long j11 = parcel.readLong();
                yc8.d(parcel);
                setCurrentScreen(sw2VarL3, string15, string16, j11);
                break;
            case 16:
                IBinder strongBinder5 = parcel.readStrongBinder();
                if (strongBinder5 != null) {
                    IInterface iInterfaceQueryLocalInterface5 = strongBinder5.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    td8Var13 = iInterfaceQueryLocalInterface5 instanceof ud8 ? (ud8) iInterfaceQueryLocalInterface5 : new td8(strongBinder5);
                }
                yc8.d(parcel);
                getCurrentScreenName(td8Var13);
                break;
            case 17:
                IBinder strongBinder6 = parcel.readStrongBinder();
                if (strongBinder6 != null) {
                    IInterface iInterfaceQueryLocalInterface6 = strongBinder6.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    td8Var12 = iInterfaceQueryLocalInterface6 instanceof ud8 ? (ud8) iInterfaceQueryLocalInterface6 : new td8(strongBinder6);
                }
                yc8.d(parcel);
                getCurrentScreenClass(td8Var12);
                break;
            case TcSdkOptions.SDK_CONSENT_HEADING_MANAGE_YOUR_DETAILS_WITH /* 18 */:
                IBinder strongBinder7 = parcel.readStrongBinder();
                if (strongBinder7 != null) {
                    IInterface iInterfaceQueryLocalInterface7 = strongBinder7.queryLocalInterface("com.google.android.gms.measurement.api.internal.IStringProvider");
                    je8Var = iInterfaceQueryLocalInterface7 instanceof ke8 ? (ke8) iInterfaceQueryLocalInterface7 : new je8(strongBinder7, "com.google.android.gms.measurement.api.internal.IStringProvider", 3);
                }
                yc8.d(parcel);
                setInstanceIdProvider(je8Var);
                break;
            case TcSdkOptions.SDK_CONSENT_HEADING_LOGIN_TO_WITH_ONE_TAP /* 19 */:
                IBinder strongBinder8 = parcel.readStrongBinder();
                if (strongBinder8 != null) {
                    IInterface iInterfaceQueryLocalInterface8 = strongBinder8.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    td8Var11 = iInterfaceQueryLocalInterface8 instanceof ud8 ? (ud8) iInterfaceQueryLocalInterface8 : new td8(strongBinder8);
                }
                yc8.d(parcel);
                getCachedAppInstanceId(td8Var11);
                break;
            case TcSdkOptions.SDK_CONSENT_HEADING_SUBSCRIBE_TO /* 20 */:
                IBinder strongBinder9 = parcel.readStrongBinder();
                if (strongBinder9 != null) {
                    IInterface iInterfaceQueryLocalInterface9 = strongBinder9.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    td8Var10 = iInterfaceQueryLocalInterface9 instanceof ud8 ? (ud8) iInterfaceQueryLocalInterface9 : new td8(strongBinder9);
                }
                yc8.d(parcel);
                getAppInstanceId(td8Var10);
                break;
            case TcSdkOptions.SDK_CONSENT_HEADING_GET_UPDATES_FROM /* 21 */:
                IBinder strongBinder10 = parcel.readStrongBinder();
                if (strongBinder10 != null) {
                    IInterface iInterfaceQueryLocalInterface10 = strongBinder10.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    td8Var9 = iInterfaceQueryLocalInterface10 instanceof ud8 ? (ud8) iInterfaceQueryLocalInterface10 : new td8(strongBinder10);
                }
                yc8.d(parcel);
                getGmpAppId(td8Var9);
                break;
            case TcSdkOptions.SDK_CONSENT_HEADING_CONTINUE_READING_ON /* 22 */:
                IBinder strongBinder11 = parcel.readStrongBinder();
                if (strongBinder11 != null) {
                    IInterface iInterfaceQueryLocalInterface11 = strongBinder11.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    td8Var8 = iInterfaceQueryLocalInterface11 instanceof ud8 ? (ud8) iInterfaceQueryLocalInterface11 : new td8(strongBinder11);
                }
                yc8.d(parcel);
                generateEventId(td8Var8);
                break;
            case TcSdkOptions.SDK_CONSENT_HEADING_GET_NEW_UPDATES_FROM /* 23 */:
                String string17 = parcel.readString();
                long j12 = parcel.readLong();
                yc8.d(parcel);
                beginAdUnitExposure(string17, j12);
                break;
            case TcSdkOptions.SDK_CONSENT_HEADING_LOGIN_SIGNUP_WITH /* 24 */:
                String string18 = parcel.readString();
                long j13 = parcel.readLong();
                yc8.d(parcel);
                endAdUnitExposure(string18, j13);
                break;
            case 25:
                sw2 sw2VarL4 = yu4.L(parcel.readStrongBinder());
                long j14 = parcel.readLong();
                yc8.d(parcel);
                onActivityStarted(sw2VarL4, j14);
                break;
            case 26:
                sw2 sw2VarL5 = yu4.L(parcel.readStrongBinder());
                long j15 = parcel.readLong();
                yc8.d(parcel);
                onActivityStopped(sw2VarL5, j15);
                break;
            case 27:
                sw2 sw2VarL6 = yu4.L(parcel.readStrongBinder());
                Bundle bundle5 = (Bundle) yc8.a(parcel, Bundle.CREATOR);
                long j16 = parcel.readLong();
                yc8.d(parcel);
                onActivityCreated(sw2VarL6, bundle5, j16);
                break;
            case 28:
                sw2 sw2VarL7 = yu4.L(parcel.readStrongBinder());
                long j17 = parcel.readLong();
                yc8.d(parcel);
                onActivityDestroyed(sw2VarL7, j17);
                break;
            case 29:
                sw2 sw2VarL8 = yu4.L(parcel.readStrongBinder());
                long j18 = parcel.readLong();
                yc8.d(parcel);
                onActivityPaused(sw2VarL8, j18);
                break;
            case 30:
                sw2 sw2VarL9 = yu4.L(parcel.readStrongBinder());
                long j19 = parcel.readLong();
                yc8.d(parcel);
                onActivityResumed(sw2VarL9, j19);
                break;
            case 31:
                sw2 sw2VarL10 = yu4.L(parcel.readStrongBinder());
                IBinder strongBinder12 = parcel.readStrongBinder();
                if (strongBinder12 != null) {
                    IInterface iInterfaceQueryLocalInterface12 = strongBinder12.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    td8Var7 = iInterfaceQueryLocalInterface12 instanceof ud8 ? (ud8) iInterfaceQueryLocalInterface12 : new td8(strongBinder12);
                }
                long j20 = parcel.readLong();
                yc8.d(parcel);
                onActivitySaveInstanceState(sw2VarL10, td8Var7, j20);
                break;
            case 32:
                Bundle bundle6 = (Bundle) yc8.a(parcel, Bundle.CREATOR);
                IBinder strongBinder13 = parcel.readStrongBinder();
                if (strongBinder13 != null) {
                    IInterface iInterfaceQueryLocalInterface13 = strongBinder13.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    td8Var6 = iInterfaceQueryLocalInterface13 instanceof ud8 ? (ud8) iInterfaceQueryLocalInterface13 : new td8(strongBinder13);
                }
                long j21 = parcel.readLong();
                yc8.d(parcel);
                performAction(bundle6, td8Var6, j21);
                break;
            case 33:
                int i2 = parcel.readInt();
                String string19 = parcel.readString();
                sw2 sw2VarL11 = yu4.L(parcel.readStrongBinder());
                sw2 sw2VarL12 = yu4.L(parcel.readStrongBinder());
                sw2 sw2VarL13 = yu4.L(parcel.readStrongBinder());
                yc8.d(parcel);
                logHealthData(i2, string19, sw2VarL11, sw2VarL12, sw2VarL13);
                break;
            case 34:
                IBinder strongBinder14 = parcel.readStrongBinder();
                if (strongBinder14 != null) {
                    IInterface iInterfaceQueryLocalInterface14 = strongBinder14.queryLocalInterface("com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
                    xd8Var3 = iInterfaceQueryLocalInterface14 instanceof ie8 ? (ie8) iInterfaceQueryLocalInterface14 : new xd8(strongBinder14);
                }
                yc8.d(parcel);
                setEventInterceptor(xd8Var3);
                break;
            case 35:
                IBinder strongBinder15 = parcel.readStrongBinder();
                if (strongBinder15 != null) {
                    IInterface iInterfaceQueryLocalInterface15 = strongBinder15.queryLocalInterface("com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
                    xd8Var2 = iInterfaceQueryLocalInterface15 instanceof ie8 ? (ie8) iInterfaceQueryLocalInterface15 : new xd8(strongBinder15);
                }
                yc8.d(parcel);
                registerOnMeasurementEventListener(xd8Var2);
                break;
            case 36:
                IBinder strongBinder16 = parcel.readStrongBinder();
                if (strongBinder16 != null) {
                    IInterface iInterfaceQueryLocalInterface16 = strongBinder16.queryLocalInterface("com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
                    xd8Var = iInterfaceQueryLocalInterface16 instanceof ie8 ? (ie8) iInterfaceQueryLocalInterface16 : new xd8(strongBinder16);
                }
                yc8.d(parcel);
                unregisterOnMeasurementEventListener(xd8Var);
                break;
            case 37:
                HashMap hashMap = parcel.readHashMap(yc8.a);
                yc8.d(parcel);
                initForTests(hashMap);
                break;
            case 38:
                IBinder strongBinder17 = parcel.readStrongBinder();
                if (strongBinder17 != null) {
                    IInterface iInterfaceQueryLocalInterface17 = strongBinder17.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    td8Var5 = iInterfaceQueryLocalInterface17 instanceof ud8 ? (ud8) iInterfaceQueryLocalInterface17 : new td8(strongBinder17);
                }
                int i3 = parcel.readInt();
                yc8.d(parcel);
                getTestFlag(td8Var5, i3);
                break;
            case 39:
                ClassLoader classLoader4 = yc8.a;
                z = parcel.readInt() != 0;
                yc8.d(parcel);
                setDataCollectionEnabled(z);
                break;
            case 40:
                IBinder strongBinder18 = parcel.readStrongBinder();
                if (strongBinder18 != null) {
                    IInterface iInterfaceQueryLocalInterface18 = strongBinder18.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    td8Var4 = iInterfaceQueryLocalInterface18 instanceof ud8 ? (ud8) iInterfaceQueryLocalInterface18 : new td8(strongBinder18);
                }
                yc8.d(parcel);
                isDataCollectionEnabled(td8Var4);
                break;
            case 41:
            case 47:
            case 49:
            default:
                return false;
            case 42:
                Bundle bundle7 = (Bundle) yc8.a(parcel, Bundle.CREATOR);
                yc8.d(parcel);
                setDefaultEventParameters(bundle7);
                break;
            case 43:
                long j22 = parcel.readLong();
                yc8.d(parcel);
                clearMeasurementEnabled(j22);
                break;
            case 44:
                Bundle bundle8 = (Bundle) yc8.a(parcel, Bundle.CREATOR);
                long j23 = parcel.readLong();
                yc8.d(parcel);
                setConsent(bundle8, j23);
                break;
            case 45:
                Bundle bundle9 = (Bundle) yc8.a(parcel, Bundle.CREATOR);
                long j24 = parcel.readLong();
                yc8.d(parcel);
                setConsentThirdParty(bundle9, j24);
                break;
            case 46:
                IBinder strongBinder19 = parcel.readStrongBinder();
                if (strongBinder19 != null) {
                    IInterface iInterfaceQueryLocalInterface19 = strongBinder19.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    td8Var3 = iInterfaceQueryLocalInterface19 instanceof ud8 ? (ud8) iInterfaceQueryLocalInterface19 : new td8(strongBinder19);
                }
                yc8.d(parcel);
                getSessionId(td8Var3);
                break;
            case 48:
                Intent intent = (Intent) yc8.a(parcel, Intent.CREATOR);
                yc8.d(parcel);
                setSgtmDebugInfo(intent);
                break;
            case 50:
                me8 me8Var = (me8) yc8.a(parcel, me8.CREATOR);
                String string20 = parcel.readString();
                String string21 = parcel.readString();
                long j25 = parcel.readLong();
                yc8.d(parcel);
                setCurrentScreenByScionActivityInfo(me8Var, string20, string21, j25);
                break;
            case 51:
                me8 me8Var2 = (me8) yc8.a(parcel, me8.CREATOR);
                long j26 = parcel.readLong();
                yc8.d(parcel);
                onActivityStartedByScionActivityInfo(me8Var2, j26);
                break;
            case 52:
                me8 me8Var3 = (me8) yc8.a(parcel, me8.CREATOR);
                long j27 = parcel.readLong();
                yc8.d(parcel);
                onActivityStoppedByScionActivityInfo(me8Var3, j27);
                break;
            case 53:
                me8 me8Var4 = (me8) yc8.a(parcel, me8.CREATOR);
                Bundle bundle10 = (Bundle) yc8.a(parcel, Bundle.CREATOR);
                long j28 = parcel.readLong();
                yc8.d(parcel);
                onActivityCreatedByScionActivityInfo(me8Var4, bundle10, j28);
                break;
            case 54:
                me8 me8Var5 = (me8) yc8.a(parcel, me8.CREATOR);
                long j29 = parcel.readLong();
                yc8.d(parcel);
                onActivityDestroyedByScionActivityInfo(me8Var5, j29);
                break;
            case 55:
                me8 me8Var6 = (me8) yc8.a(parcel, me8.CREATOR);
                long j30 = parcel.readLong();
                yc8.d(parcel);
                onActivityPausedByScionActivityInfo(me8Var6, j30);
                break;
            case 56:
                me8 me8Var7 = (me8) yc8.a(parcel, me8.CREATOR);
                long j31 = parcel.readLong();
                yc8.d(parcel);
                onActivityResumedByScionActivityInfo(me8Var7, j31);
                break;
            case 57:
                me8 me8Var8 = (me8) yc8.a(parcel, me8.CREATOR);
                IBinder strongBinder20 = parcel.readStrongBinder();
                if (strongBinder20 != null) {
                    IInterface iInterfaceQueryLocalInterface20 = strongBinder20.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    td8Var2 = iInterfaceQueryLocalInterface20 instanceof ud8 ? (ud8) iInterfaceQueryLocalInterface20 : new td8(strongBinder20);
                }
                long j32 = parcel.readLong();
                yc8.d(parcel);
                onActivitySaveInstanceStateByScionActivityInfo(me8Var8, td8Var2, j32);
                break;
            case 58:
                IBinder strongBinder21 = parcel.readStrongBinder();
                if (strongBinder21 != null) {
                    IInterface iInterfaceQueryLocalInterface21 = strongBinder21.queryLocalInterface("com.google.android.gms.measurement.api.internal.IDynamiteUploadBatchesCallback");
                    vd8Var = iInterfaceQueryLocalInterface21 instanceof wd8 ? (wd8) iInterfaceQueryLocalInterface21 : new vd8(strongBinder21, "com.google.android.gms.measurement.api.internal.IDynamiteUploadBatchesCallback", 3);
                }
                yc8.d(parcel);
                retrieveAndUploadBatches(vd8Var);
                break;
        }
        parcel2.writeNoException();
        return true;
    }
}
