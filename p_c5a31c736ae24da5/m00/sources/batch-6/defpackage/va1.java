package defpackage;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class va1 implements Runnable {
    public final /* synthetic */ int x;
    public final /* synthetic */ ib1 y;
    public final /* synthetic */ ut6 z;

    public /* synthetic */ va1(ib1 ib1Var, ut6 ut6Var, int i) {
        this.x = i;
        this.y = ib1Var;
        this.z = ut6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.x;
        ut6 ut6Var = this.z;
        ib1 ib1Var = this.y;
        switch (i) {
            case 0:
                ib1Var.a(ut6Var);
                break;
            case 1:
                if (ib1Var.b.contains(ut6Var)) {
                    int i2 = ut6Var.a;
                    View view = ut6Var.c.e0;
                    view.getClass();
                    pa3.a(i2, view, ib1Var.a);
                }
                break;
            default:
                ib1Var.b.remove(ut6Var);
                ib1Var.c.remove(ut6Var);
                break;
        }
    }
}
