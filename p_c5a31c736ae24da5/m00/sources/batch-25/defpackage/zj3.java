package defpackage;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class zj3 implements pj2 {
    public final /* synthetic */ int x;
    public final ak3 y;

    public /* synthetic */ zj3(ak3 ak3Var, int i) {
        this.x = i;
        this.y = ak3Var;
    }

    public final Object invoke() {
        int i = this.x;
        ak3 ak3Var = this.y;
        switch (i) {
            case 0:
                ud5 ud5VarB = ak3Var.w().x().b();
                return ud5VarB == null ? hl0.u(ak3Var.w().x(), pr2.y) : ud5VarB;
            default:
                return vj8.a(ak3Var, true);
        }
    }
}
