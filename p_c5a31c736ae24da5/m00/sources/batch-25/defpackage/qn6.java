package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class qn6 extends k4 {
    public long a;
    public xc0 b;

    @Override // defpackage.k4
    public final boolean a(j4 j4Var) {
        pn6 pn6Var = (pn6) j4Var;
        if (this.a >= 0) {
            return false;
        }
        long j = pn6Var.D;
        if (j < pn6Var.E) {
            pn6Var.E = j;
        }
        this.a = j;
        return true;
    }

    @Override // defpackage.k4
    public final rt0[] b(j4 j4Var) {
        long j = this.a;
        this.a = -1L;
        this.b = null;
        return ((pn6) j4Var).s(j);
    }
}
