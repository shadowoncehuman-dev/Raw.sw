package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class qw4 implements br3, uc0 {
    public final /* synthetic */ tw4 A;
    public final ir3 x;
    public final mw4 y;
    public rw4 z;

    public qw4(tw4 tw4Var, ir3 ir3Var, mw4 mw4Var) {
        mw4Var.getClass();
        this.A = tw4Var;
        this.x = ir3Var;
        this.y = mw4Var;
        ir3Var.a(this);
    }

    @Override // defpackage.uc0
    public final void cancel() {
        this.x.f(this);
        mw4 mw4Var = this.y;
        mw4Var.getClass();
        mw4Var.y.remove(this);
        rw4 rw4Var = this.z;
        if (rw4Var != null) {
            rw4Var.cancel();
        }
        this.z = null;
    }

    public final void e(gr3 gr3Var, uq3 uq3Var) {
        if (uq3Var == uq3.ON_START) {
            this.z = this.A.b(this.y);
            return;
        }
        if (uq3Var != uq3.ON_STOP) {
            if (uq3Var == uq3.ON_DESTROY) {
                cancel();
            }
        } else {
            rw4 rw4Var = this.z;
            if (rw4Var != null) {
                rw4Var.cancel();
            }
        }
    }
}
