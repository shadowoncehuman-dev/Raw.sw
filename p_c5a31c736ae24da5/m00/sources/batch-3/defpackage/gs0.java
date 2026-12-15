package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class gs0 extends vx {
    public final int L;
    public final long M;
    public final q70 N;
    public long O;
    public volatile boolean P;
    public boolean Q;

    public gs0(w21 w21Var, f31 f31Var, ue2 ue2Var, int i, Object obj, long j, long j2, long j3, long j4, long j5, int i2, long j6, q70 q70Var) {
        super(w21Var, f31Var, ue2Var, i, obj, j, j2, j3, j4, j5);
        this.L = i2;
        this.M = j6;
        this.N = q70Var;
    }

    public final long a() {
        return ((d44) this).G + ((long) this.L);
    }

    public final void b() {
        d68 d68Var = this.J;
        d68Var.getClass();
        if (this.O == 0) {
            long j = this.M;
            for (rc6 rc6Var : (rc6[]) d68Var.z) {
                if (rc6Var.F != j) {
                    rc6Var.F = j;
                    rc6Var.z = true;
                }
            }
            q70 q70Var = this.N;
            long j2 = this.H;
            long j3 = j2 == -9223372036854775807L ? -9223372036854775807L : j2 - this.M;
            long j4 = this.I;
            q70Var.b(d68Var, j3, j4 != -9223372036854775807L ? j4 - this.M : -9223372036854775807L);
        }
        try {
            f31 f31VarC = ((og0) this).y.c(this.O);
            h07 h07Var = ((og0) this).F;
            q81 q81Var = new q81(h07Var, f31VarC.f, h07Var.e(f31VarC));
            while (!this.P) {
                try {
                    int iB = this.N.x.b(q81Var, q70.H);
                    t78.s(iB != 1);
                    if (!(iB == 0)) {
                        break;
                    }
                } catch (Throwable th) {
                    this.O = q81Var.A - ((og0) this).y.f;
                    throw th;
                }
            }
            ue2 ue2Var = ((og0) this).A;
            String str = ue2Var.m;
            int i = ue2Var.M;
            int i2 = ue2Var.N;
            if (je4.m(str) && ((i > 1 || i2 > 1) && i != -1 && i2 != -1)) {
                pd7 pd7VarH = d68Var.H(4);
                int i3 = i * i2;
                long j5 = (((og0) this).E - ((og0) this).D) / ((long) i3);
                for (int i4 = 1; i4 < i3; i4++) {
                    pd7VarH.e(0, new y05());
                    pd7VarH.a(((long) i4) * j5, 0, 0, 0, null);
                }
            }
            this.O = q81Var.A - ((og0) this).y.f;
            q58.y(((og0) this).F);
            this.Q = !this.P;
        } catch (Throwable th2) {
            q58.y(((og0) this).F);
            throw th2;
        }
    }

    public final void c() {
        this.P = true;
    }

    public final boolean d() {
        return this.Q;
    }
}
