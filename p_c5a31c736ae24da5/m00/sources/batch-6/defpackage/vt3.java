package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class vt3 extends wt3 implements br3 {
    public final gr3 B;
    public final /* synthetic */ gi4 C;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vt3(gi4 gi4Var, gr3 gr3Var, jv4 jv4Var) {
        super(gi4Var, jv4Var);
        this.C = gi4Var;
        this.B = gr3Var;
    }

    @Override // defpackage.wt3
    public final void b() {
        this.B.j().f(this);
    }

    @Override // defpackage.wt3
    public final boolean c(gr3 gr3Var) {
        return this.B == gr3Var;
    }

    @Override // defpackage.wt3
    public final boolean d() {
        return this.B.j().d.compareTo(vq3.A) >= 0;
    }

    public final void e(gr3 gr3Var, uq3 uq3Var) {
        gr3 gr3Var2 = this.B;
        vq3 vq3Var = gr3Var2.j().d;
        if (vq3Var == vq3.x) {
            this.C.h(this.x);
            return;
        }
        vq3 vq3Var2 = null;
        while (vq3Var2 != vq3Var) {
            a(d());
            vq3Var2 = vq3Var;
            vq3Var = gr3Var2.j().d;
        }
    }
}
