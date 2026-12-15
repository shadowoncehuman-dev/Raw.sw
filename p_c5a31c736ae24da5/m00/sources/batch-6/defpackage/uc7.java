package defpackage;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Bundle;
import android.os.PowerManager;
import android.util.Log;
import java.io.IOException;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class uc7 implements Runnable {
    public static final Object D = new Object();
    public static Boolean E;
    public static Boolean F;
    public final Object A;
    public final Object B;
    public final Object C;
    public final /* synthetic */ int x;
    public final long y;
    public final Object z;

    public uc7(sc7 sc7Var, Context context, hd4 hd4Var, long j) {
        this.x = 0;
        this.C = sc7Var;
        this.z = context;
        this.y = j;
        this.A = hd4Var;
        this.B = ((PowerManager) context.getSystemService("power")).newWakeLock(1, "wake:com.google.firebase.messaging");
    }

    public static boolean a(Context context) {
        boolean zBooleanValue;
        synchronized (D) {
            try {
                Boolean bool = F;
                Boolean boolValueOf = Boolean.valueOf(bool == null ? b(context, "android.permission.ACCESS_NETWORK_STATE", bool) : bool.booleanValue());
                F = boolValueOf;
                zBooleanValue = boolValueOf.booleanValue();
            } catch (Throwable th) {
                throw th;
            }
        }
        return zBooleanValue;
    }

    public static boolean b(Context context, String str, Boolean bool) {
        if (bool != null) {
            return bool.booleanValue();
        }
        boolean z = context.checkCallingOrSelfPermission(str) == 0;
        if (!z && Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Missing Permission: " + str + ". This permission should normally be included by the manifest merger, but may needed to be manually added to your manifest");
        }
        return z;
    }

    public static boolean c(Context context) {
        boolean zBooleanValue;
        synchronized (D) {
            try {
                Boolean bool = E;
                Boolean boolValueOf = Boolean.valueOf(bool == null ? b(context, "android.permission.WAKE_LOCK", bool) : bool.booleanValue());
                E = boolValueOf;
                zBooleanValue = boolValueOf.booleanValue();
            } catch (Throwable th) {
                throw th;
            }
        }
        return zBooleanValue;
    }

    public synchronized boolean d() {
        NetworkInfo activeNetworkInfo;
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) ((Context) this.z).getSystemService("connectivity");
            activeNetworkInfo = connectivityManager != null ? connectivityManager.getActiveNetworkInfo() : null;
        } catch (Throwable th) {
            throw th;
        }
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean zC;
        int i = this.x;
        long j = this.y;
        Object obj = this.B;
        Object obj2 = this.A;
        Object obj3 = this.z;
        Object obj4 = this.C;
        switch (i) {
            case 0:
                sc7 sc7Var = (sc7) obj4;
                PowerManager.WakeLock wakeLock = (PowerManager.WakeLock) obj;
                Context context = (Context) obj3;
                if (c(context)) {
                    wakeLock.acquire(180000L);
                }
                try {
                    sc7Var.e(true);
                    if (!((hd4) obj2).d()) {
                        sc7Var.e(false);
                        if (!zC) {
                            return;
                        }
                    } else if (!a(context) || d()) {
                        if (sc7Var.g()) {
                            sc7Var.e(false);
                        } else {
                            sc7Var.h(j);
                        }
                        if (!zC) {
                            return;
                        }
                    } else {
                        new tc7(this, this).a();
                        if (!zC) {
                            return;
                        }
                    }
                } catch (IOException e) {
                    Log.e("FirebaseMessaging", "Failed to sync topics. Won't retry sync. " + e.getMessage());
                    sc7Var.e(false);
                    if (!zC) {
                        return;
                    }
                } finally {
                    if (c(context)) {
                        try {
                            wakeLock.release();
                        } catch (RuntimeException unused) {
                            Log.i("FirebaseMessaging", "TopicsSyncTask's wakelock was already released due to timeout.");
                        }
                        break;
                    }
                }
                try {
                    return;
                } catch (RuntimeException unused2) {
                    return;
                }
            case 1:
                String str = (String) obj2;
                jj8 jj8Var = (jj8) obj4;
                String str2 = (String) obj3;
                if (str2 == null) {
                    fp8 fp8Var = jj8Var.g;
                    fp8Var.z().f1();
                    String str3 = fp8Var.d0;
                    if (str3 == null || str3.equals(str)) {
                        fp8Var.d0 = str;
                        fp8Var.c0 = null;
                        return;
                    }
                    return;
                }
                pl8 pl8Var = new pl8(j, (String) obj, str2);
                fp8 fp8Var2 = jj8Var.g;
                fp8Var2.z().f1();
                String str4 = fp8Var2.d0;
                if (str4 != null) {
                    str4.equals(str);
                }
                fp8Var2.d0 = str;
                fp8Var2.c0 = pl8Var;
                return;
            case 2:
                ((fl8) obj4).r1(this.y, this.B, (String) obj3, (String) obj2);
                return;
            default:
                wl8 wl8Var = (wl8) obj4;
                Bundle bundle = (Bundle) obj3;
                wl8Var.getClass();
                bundle.remove("screen_name");
                bundle.remove("screen_class");
                qp8 qp8Var = ((ni8) ((ko8) wl8Var).y).F;
                ni8.e(qp8Var);
                wl8Var.q1((pl8) obj2, (pl8) obj, this.y, true, qp8Var.o1("screen_view", bundle, null, false));
                return;
        }
    }

    public uc7(wl8 wl8Var, Bundle bundle, pl8 pl8Var, pl8 pl8Var2, long j) {
        this.x = 3;
        this.z = bundle;
        this.A = pl8Var;
        this.B = pl8Var2;
        this.y = j;
        Objects.requireNonNull(wl8Var);
        this.C = wl8Var;
    }

    public /* synthetic */ uc7(Object obj, String str, String str2, Object obj2, long j, int i) {
        this.x = i;
        this.z = str;
        this.A = str2;
        this.B = obj2;
        this.y = j;
        this.C = obj;
    }
}
