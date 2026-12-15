package defpackage;

import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class db1 implements Runnable {
    public final /* synthetic */ int x;
    public final /* synthetic */ ut6 y;
    public final /* synthetic */ gb1 z;

    public /* synthetic */ db1(ut6 ut6Var, gb1 gb1Var, int i) {
        this.x = i;
        this.y = ut6Var;
        this.z = gb1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.x;
        gb1 gb1Var = this.z;
        ut6 ut6Var = this.y;
        switch (i) {
            case 0:
                if (kg2.L(2)) {
                    Log.v("FragmentManager", "Transition for operation " + ut6Var + " has completed");
                }
                ut6Var.c(gb1Var);
                break;
            default:
                if (kg2.L(2)) {
                    Log.v("FragmentManager", "Transition for operation " + ut6Var + " has completed");
                }
                ut6Var.c(gb1Var);
                break;
        }
    }
}
