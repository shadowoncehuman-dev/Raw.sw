package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ec3 extends xc0 {
    public final hc3 H;

    public ec3(rt0 rt0Var, hc3 hc3Var) {
        super(1, rt0Var);
        this.H = hc3Var;
    }

    @Override // defpackage.xc0
    public final String A() {
        return "AwaitContinuation";
    }

    @Override // defpackage.xc0
    public final Throwable q(hc3 hc3Var) {
        Throwable thD;
        Object objF = this.H.F();
        if (!(objF instanceof gc3) || (thD = ((gc3) objF).d()) == null) {
            return objF instanceof fn0 ? ((fn0) objF).a : hc3Var.B();
        }
        return thD;
    }
}
