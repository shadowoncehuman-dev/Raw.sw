package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class rw4 implements uc0 {
    public final mw4 x;
    public final /* synthetic */ tw4 y;

    public rw4(tw4 tw4Var, mw4 mw4Var) {
        mw4Var.getClass();
        this.y = tw4Var;
        this.x = mw4Var;
    }

    @Override // defpackage.uc0
    public final void cancel() {
        tw4 tw4Var = this.y;
        dk dkVar = tw4Var.b;
        mw4 mw4Var = this.x;
        dkVar.remove(mw4Var);
        if (t73.d(tw4Var.c, mw4Var)) {
            mw4Var.a();
            tw4Var.c = null;
        }
        mw4Var.getClass();
        mw4Var.y.remove(this);
        pj2 pj2Var = mw4Var.z;
        if (pj2Var != null) {
            pj2Var.invoke();
        }
        mw4Var.z = null;
    }
}
