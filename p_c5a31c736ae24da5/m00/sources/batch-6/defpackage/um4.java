package defpackage;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Trace;
import android.util.Log;
import com.facebook.react.bridge.ReactApplicationContext;
import java.util.LinkedHashMap;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0007B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lum4;", "Lhf4;", "<init>", "()V", "Lmf4;", "definition", "()Lmf4;", "rm4", "expo-network_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class um4 extends hf4 {
    public boolean c;
    public final Handler a = new Handler(Looper.getMainLooper());
    public final int b = 250;
    public final lt1 d = new lt1(26, this);
    public final km4 e = new km4(1, this);

    public final void a() {
        try {
            sendEvent("onNetworkStateChanged", b());
        } catch (SecurityException e) {
            Log.w(vm4.a, "expo-network could not read network state: missing ACCESS_NETWORK_STATE permission", e);
        } catch (Exception e2) {
            Log.w(vm4.a, "expo-network dropped a delayed network state update during teardown (the module or React context is no longer available)", e2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0086 */
    public final Bundle b() {
        rm4 rm4Var;
        Bundle bundle = new Bundle();
        try {
            Network activeNetwork = c().getActiveNetwork();
            boolean zA = xn4.a(c());
            boolean z = true;
            if (activeNetwork != null) {
                NetworkCapabilities networkCapabilities = c().getNetworkCapabilities(activeNetwork);
                rm4Var = rm4.y;
                if (networkCapabilities != null) {
                    if (networkCapabilities.hasTransport(0)) {
                        rm4Var = rm4.z;
                    } else if (networkCapabilities.hasTransport(1) || networkCapabilities.hasTransport(5)) {
                        rm4Var = rm4.A;
                    } else if (networkCapabilities.hasTransport(2)) {
                        rm4Var = rm4.B;
                    } else if (networkCapabilities.hasTransport(3)) {
                        rm4Var = rm4.C;
                    } else if (networkCapabilities.hasTransport(4)) {
                        rm4Var = rm4.D;
                    }
                }
            } else {
                rm4Var = null;
            }
            bundle.putString("type", rm4Var != null ? rm4Var.x : "NONE");
            bundle.putBoolean("isInternetReachable", zA);
            if (rm4Var != null) {
                String str = rm4Var.x;
                if (str.equals("NONE") || str.equals("UNKNOWN")) {
                    z = false;
                }
            } else {
                z = false;
            }
            bundle.putBoolean("isConnected", z);
            return bundle;
        } catch (Exception unused) {
            bundle.putString("type", "UNKNOWN");
            bundle.putBoolean("isInternetReachable", false);
            bundle.putBoolean("isConnected", false);
            return bundle;
        }
    }

    public final ConnectivityManager c() {
        ReactApplicationContext reactApplicationContextF = getAppContext().b.f();
        if (reactApplicationContextF == null) {
            of7.o();
            return null;
        }
        Object systemService = reactApplicationContextF.getSystemService("connectivity");
        systemService.getClass();
        return (ConnectivityManager) systemService;
    }

    public final mf4 definition() {
        Class cls;
        tw j30Var;
        tw j30Var2;
        bv0.u(".ModuleDefinition", "[ExpoModulesCore] ", um4.class);
        try {
            lf4 lf4Var = new lf4(this, false);
            LinkedHashMap linkedHashMap = ((ru4) lf4Var).f;
            LinkedHashMap linkedHashMap2 = lf4Var.n;
            lf4Var.l = "ExpoNetwork";
            lf4Var.b(new String[]{"onNetworkStateChanged"});
            fv1 fv1Var = fv1.x;
            linkedHashMap2.put(fv1Var, new fz(fv1Var, new tm4(this, 0)));
            fv1 fv1Var2 = fv1.y;
            linkedHashMap2.put(fv1Var2, new fz(fv1Var2, new tm4(this, 1)));
            linkedHashMap.put("getNetworkStateAsync", new im("getNetworkStateAsync", new kd[0], new sm4(this, 2), 1));
            kd[] kdVarArr = new kd[0];
            sm4 sm4Var = new sm4(this, 0);
            Class cls2 = Integer.TYPE;
            boolean zEquals = String.class.equals(cls2);
            Class cls3 = Float.TYPE;
            Class cls4 = Double.TYPE;
            Class cls5 = Boolean.TYPE;
            if (zEquals) {
                cls = cls5;
                j30Var = new j30("getIpAddressAsync", kdVarArr, sm4Var, false, 3);
            } else {
                cls = cls5;
                if (String.class.equals(cls)) {
                    j30Var = new j30("getIpAddressAsync", kdVarArr, sm4Var, false, 0);
                } else if (String.class.equals(cls4)) {
                    j30Var = new j30("getIpAddressAsync", kdVarArr, sm4Var, false, 1);
                } else if (String.class.equals(cls3)) {
                    j30Var = new j30("getIpAddressAsync", kdVarArr, sm4Var, false, 2);
                } else {
                    j30Var = String.class.equals(String.class) ? new j30("getIpAddressAsync", kdVarArr, sm4Var, false, 4) : new im("getIpAddressAsync", kdVarArr, sm4Var, 1);
                }
            }
            linkedHashMap.put("getIpAddressAsync", j30Var);
            kd[] kdVarArr2 = new kd[0];
            sm4 sm4Var2 = new sm4(this, 1);
            if (Boolean.class.equals(cls2)) {
                j30Var2 = new j30("isAirplaneModeEnabledAsync", kdVarArr2, sm4Var2, false, 3);
            } else if (Boolean.class.equals(cls)) {
                j30Var2 = new j30("isAirplaneModeEnabledAsync", kdVarArr2, sm4Var2, false, 0);
            } else if (Boolean.class.equals(cls4)) {
                j30Var2 = new j30("isAirplaneModeEnabledAsync", kdVarArr2, sm4Var2, false, 1);
            } else if (Boolean.class.equals(cls3)) {
                j30Var2 = new j30("isAirplaneModeEnabledAsync", kdVarArr2, sm4Var2, false, 2);
            } else {
                j30Var2 = Boolean.class.equals(String.class) ? new j30("isAirplaneModeEnabledAsync", kdVarArr2, sm4Var2, false, 4) : new im("isAirplaneModeEnabledAsync", kdVarArr2, sm4Var2, 1);
            }
            linkedHashMap.put("isAirplaneModeEnabledAsync", j30Var2);
            return lf4Var.m();
        } finally {
            Trace.endSection();
        }
    }
}
