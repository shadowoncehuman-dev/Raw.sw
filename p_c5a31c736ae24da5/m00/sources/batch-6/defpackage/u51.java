package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class u51 extends y51 {
    @Override // defpackage.y51
    public final int k(or1 or1Var) {
        or1Var.getClass();
        return or1Var.B();
    }

    @Override // defpackage.y51
    public final q33 l() {
        q33 q33Var = new q33();
        q33Var.a = 0;
        q33Var.b = false;
        q33Var.c = false;
        return q33Var;
    }

    @Override // defpackage.y51
    public final synchronized boolean o(or1 or1Var, int i) {
        return (i & 1) == 1 ? this.h.e(or1Var, i) : false;
    }
}
