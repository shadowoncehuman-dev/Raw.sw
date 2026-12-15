package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class c76 implements qx, hs0 {
    public final oz3 a;
    public final tx b;
    public dm6 c;

    public c76(oz3 oz3Var, ux uxVar, b76 b76Var) {
        this.a = oz3Var;
        tx txVarK0 = b76Var.a.k0();
        this.b = txVarK0;
        uxVar.e(txVarK0);
        txVarK0.a(this);
    }

    public static int c(int i, int i2) {
        int i3 = i / i2;
        if ((i ^ i2) < 0 && i3 * i2 != i) {
            i3--;
        }
        return i - (i3 * i2);
    }

    @Override // defpackage.qx
    public final void a() {
        this.a.invalidateSelf();
    }

    @Override // defpackage.hs0
    public final void b(List list, List list2) {
    }
}
