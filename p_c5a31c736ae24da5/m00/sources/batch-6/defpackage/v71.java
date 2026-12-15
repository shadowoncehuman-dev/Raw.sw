package defpackage;

import android.content.Context;
import android.net.ConnectivityManager;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class v71 implements fq0 {
    public final Context x;
    public final y26 y;

    public v71(Context context, y26 y26Var) {
        this.x = context.getApplicationContext();
        this.y = y26Var;
    }

    public final void b() {
        wq6 wq6VarC = wq6.c(this.x);
        y26 y26Var = this.y;
        synchronized (wq6VarC) {
            ((HashSet) wq6VarC.z).remove(y26Var);
            if (wq6VarC.x && ((HashSet) wq6VarC.z).isEmpty()) {
                cj2 cj2Var = (cj2) wq6VarC.y;
                ((ConnectivityManager) ((ep2) cj2Var.A).get()).unregisterNetworkCallback((km4) cj2Var.B);
                wq6VarC.x = false;
            }
        }
    }

    public final void l() {
        wq6 wq6VarC = wq6.c(this.x);
        y26 y26Var = this.y;
        synchronized (wq6VarC) {
            ((HashSet) wq6VarC.z).add(y26Var);
            wq6VarC.e();
        }
    }

    public final void a() {
    }
}
