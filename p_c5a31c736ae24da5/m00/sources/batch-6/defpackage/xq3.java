package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class xq3 implements br3, nv0 {
    public final ir3 x;
    public final fv0 y;

    public xq3(ir3 ir3Var, fv0 fv0Var) {
        fv0Var.getClass();
        this.x = ir3Var;
        this.y = fv0Var;
        if (ir3Var.d == vq3.x) {
            qx4.d(fv0Var, null);
        }
    }

    public final fv0 a() {
        return this.y;
    }

    public final void e(gr3 gr3Var, uq3 uq3Var) {
        ir3 ir3Var = this.x;
        if (ir3Var.d.compareTo(vq3.x) <= 0) {
            ir3Var.f(this);
            qx4.d(this.y, null);
        }
    }
}
