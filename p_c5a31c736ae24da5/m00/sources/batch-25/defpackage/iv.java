package defpackage;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class iv extends n0 {
    public final void h(no2 no2Var, boolean z) {
        no2Var.k0(z, 48, this.x);
    }

    public final int j(boolean z) {
        int iJ = z ? 4 : 3;
        int length = this.x.length;
        for (int i = 0; i < length; i++) {
            iJ += this.x[i].b().j(true);
        }
        return iJ;
    }

    @Override // defpackage.n0
    public final v t() {
        return new dv(o());
    }

    @Override // defpackage.n0
    public final i0 u() {
        i0[] i0VarArrR = r();
        return new gv(gv.o(i0VarArrR), i0VarArrR);
    }

    @Override // defpackage.n0
    public final o0 v() {
        return new kv(false, this.x);
    }
}
