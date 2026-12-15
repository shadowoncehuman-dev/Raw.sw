package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class pq6 extends vx {
    public final int L;
    public final ue2 M;
    public long N;
    public boolean O;

    public pq6(w21 w21Var, f31 f31Var, ue2 ue2Var, int i, Object obj, long j, long j2, long j3, int i2, ue2 ue2Var2) {
        super(w21Var, f31Var, ue2Var, i, obj, j, j2, -9223372036854775807L, -9223372036854775807L, j3);
        this.L = i2;
        this.M = ue2Var2;
    }

    public final void b() {
        h07 h07Var = ((og0) this).F;
        d68 d68Var = ((vx) this).J;
        d68Var.getClass();
        int iF = 0;
        for (rc6 rc6Var : (rc6[]) d68Var.z) {
            if (rc6Var.F != 0) {
                rc6Var.F = 0L;
                rc6Var.z = true;
            }
        }
        pd7 pd7VarH = d68Var.H(this.L);
        pd7VarH.g(this.M);
        try {
            long jE = h07Var.e(((og0) this).y.c(this.N));
            if (jE != -1) {
                jE += this.N;
            }
            q81 q81Var = new q81(((og0) this).F, this.N, jE);
            while (true) {
                long j = this.N;
                if (iF == -1) {
                    pd7VarH.a(((og0) this).D, 1, (int) j, 0, null);
                    q58.y(h07Var);
                    this.O = true;
                    return;
                }
                this.N = j + ((long) iF);
                iF = pd7VarH.f(q81Var, Integer.MAX_VALUE, true);
            }
        } catch (Throwable th) {
            q58.y(h07Var);
            throw th;
        }
    }

    public final boolean d() {
        return this.O;
    }

    public final void c() {
    }
}
