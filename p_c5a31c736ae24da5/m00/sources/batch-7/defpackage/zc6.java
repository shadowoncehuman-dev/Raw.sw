package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class zc6 implements br3, AutoCloseable {
    public final String x;
    public final yc6 y;
    public boolean z;

    public zc6(String str, yc6 yc6Var) {
        this.x = str;
        this.y = yc6Var;
    }

    public final void e(gr3 gr3Var, uq3 uq3Var) {
        if (uq3Var == uq3.ON_DESTROY) {
            this.z = false;
            gr3Var.j().f(this);
        }
    }

    public final void i(ir3 ir3Var, d74 d74Var) {
        d74Var.getClass();
        ir3Var.getClass();
        if (this.z) {
            a66.m("Already attached to lifecycleOwner");
            return;
        }
        this.z = true;
        ir3Var.a(this);
        d74Var.Z(this.x, (cg2) this.y.a.C);
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
    }
}
