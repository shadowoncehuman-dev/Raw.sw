package defpackage;

import android.util.Log;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class tm4 implements pj2 {
    public final /* synthetic */ int x;
    public final /* synthetic */ um4 y;

    public /* synthetic */ tm4(um4 um4Var, int i) {
        this.x = i;
        this.y = um4Var;
    }

    public final Object invoke() {
        int i = this.x;
        um4 um4Var = this.y;
        switch (i) {
            case 0:
                try {
                    um4Var.c().registerDefaultNetworkCallback(um4Var.e);
                    um4Var.c = true;
                    break;
                } catch (SecurityException e) {
                    Log.w(vm4.a, "expo-network cannot observe internet reachability: missing ACCESS_NETWORK_STATE permission", e);
                } catch (RuntimeException e2) {
                    Log.e(vm4.a, "expo-network cannot observe internet reachability, too many callbacks registered!", e2);
                }
                return Unit.INSTANCE;
            default:
                um4Var.a.removeCallbacks(um4Var.d);
                if (um4Var.c) {
                    try {
                        try {
                            um4Var.c().unregisterNetworkCallback(um4Var.e);
                        } finally {
                            um4Var.c = false;
                        }
                    } catch (SecurityException e3) {
                        Log.w(vm4.a, "expo-network could not unregister network callback: missing ACCESS_NETWORK_STATE permission", e3);
                    } catch (Exception e4) {
                        Log.w(vm4.a, "expo-network could not unregister network callback during teardown", e4);
                    }
                    break;
                }
                return Unit.INSTANCE;
        }
    }
}
