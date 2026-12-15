package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class fc3 extends ac3 {
    public final hc3 E;
    public final gc3 F;
    public final dg0 G;
    public final Object H;

    public fc3(hc3 hc3Var, gc3 gc3Var, dg0 dg0Var, Object obj) {
        this.E = hc3Var;
        this.F = gc3Var;
        this.G = dg0Var;
        this.H = obj;
    }

    @Override // defpackage.ac3
    public final boolean r() {
        return false;
    }

    @Override // defpackage.ac3
    public final void s(Throwable th) {
        dg0 dg0Var = this.G;
        dg0 dg0VarQ = hc3.Q(dg0Var);
        hc3 hc3Var = this.E;
        gc3 gc3Var = this.F;
        Object obj = this.H;
        if (dg0VarQ == null || !hc3Var.e0(gc3Var, dg0VarQ, obj)) {
            gc3Var.x.d(new os3(2), 2);
            dg0 dg0VarQ2 = hc3.Q(dg0Var);
            if (dg0VarQ2 == null || !hc3Var.e0(gc3Var, dg0VarQ2, obj)) {
                hc3Var.d(hc3Var.x(gc3Var, obj));
            }
        }
    }
}
