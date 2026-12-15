package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class pj0 implements k64, j64 {
    public long A;
    public long B;
    public long C;
    public long D;
    public sj0 E;
    public final k64 x;
    public j64 y;
    public oj0[] z = new oj0[0];

    public pj0(k64 k64Var, boolean z, long j, long j2) {
        this.x = k64Var;
        this.A = z ? j : -9223372036854775807L;
        this.B = -9223372036854775807L;
        this.C = j;
        this.D = j2;
    }

    public final boolean a() {
        return this.A != -9223372036854775807L;
    }

    public final void b(k64 k64Var) {
        if (this.E != null) {
            return;
        }
        j64 j64Var = this.y;
        j64Var.getClass();
        j64Var.b(this);
    }

    public final long c(long j, ai6 ai6Var) {
        long j2 = this.C;
        if (j == j2) {
            return j2;
        }
        long jK = sq7.k(ai6Var.a, 0L, j - j2);
        long j3 = ai6Var.b;
        long j4 = this.D;
        long jK2 = sq7.k(j3, 0L, j4 == Long.MIN_VALUE ? Long.MAX_VALUE : j4 - j);
        if (jK != ai6Var.a || jK2 != ai6Var.b) {
            ai6Var = new ai6(jK, jK2);
        }
        return this.x.c(j, ai6Var);
    }

    public final boolean d() {
        return this.x.d();
    }

    public final long f(jy1[] jy1VarArr, boolean[] zArr, tc6[] tc6VarArr, boolean[] zArr2, long j) {
        long j2;
        this.z = new oj0[tc6VarArr.length];
        tc6[] tc6VarArr2 = new tc6[tc6VarArr.length];
        for (int i = 0; i < tc6VarArr.length; i++) {
            oj0[] oj0VarArr = this.z;
            oj0 oj0Var = (oj0) tc6VarArr[i];
            oj0VarArr[i] = oj0Var;
            tc6VarArr2[i] = oj0Var != null ? oj0Var.x : null;
        }
        long jF = this.x.f(jy1VarArr, zArr, tc6VarArr2, zArr2, j);
        long j3 = this.D;
        long jMax = Math.max(jF, j);
        if (j3 != Long.MIN_VALUE) {
            jMax = Math.min(jMax, j3);
        }
        if (a()) {
            if (jF >= j) {
                if (jF != 0) {
                    int length = jy1VarArr.length;
                    int i2 = 0;
                    while (true) {
                        if (i2 < length) {
                            jy1 jy1Var = jy1VarArr[i2];
                            if (jy1Var != null) {
                                ue2 ue2VarL = jy1Var.l();
                                if (!je4.a(ue2VarL.n, ue2VarL.k)) {
                                }
                            }
                            i2++;
                        }
                    }
                }
                j2 = -9223372036854775807L;
            }
            j2 = jMax;
        } else {
            j2 = -9223372036854775807L;
        }
        this.A = j2;
        for (int i3 = 0; i3 < tc6VarArr.length; i3++) {
            tc6 tc6Var = tc6VarArr2[i3];
            oj0[] oj0VarArr2 = this.z;
            if (tc6Var == null) {
                oj0VarArr2[i3] = null;
            } else {
                oj0 oj0Var2 = oj0VarArr2[i3];
                if (oj0Var2 == null || oj0Var2.x != tc6Var) {
                    oj0VarArr2[i3] = new oj0(this, tc6Var);
                }
            }
            tc6VarArr[i3] = oj0VarArr2[i3];
        }
        return jMax;
    }

    public final long g() {
        long jG = this.x.g();
        if (jG != Long.MIN_VALUE) {
            long j = this.D;
            if (j == Long.MIN_VALUE || jG < j) {
                return jG;
            }
        }
        return Long.MIN_VALUE;
    }

    public final void h(gj6 gj6Var) {
        j64 j64Var = this.y;
        j64Var.getClass();
        j64Var.h(this);
    }

    public final void i() throws sj0 {
        sj0 sj0Var = this.E;
        if (sj0Var != null) {
            throw sj0Var;
        }
        this.x.i();
    }

    public final long k(long j) {
        this.A = -9223372036854775807L;
        for (oj0 oj0Var : this.z) {
            if (oj0Var != null) {
                oj0Var.y = false;
            }
        }
        long jK = this.x.k(j);
        long j2 = this.C;
        long j3 = this.D;
        long jMax = Math.max(jK, j2);
        return j3 != Long.MIN_VALUE ? Math.min(jMax, j3) : jMax;
    }

    public final long n() {
        if (a()) {
            long j = this.A;
            this.A = -9223372036854775807L;
            this.B = j;
            long jN = n();
            return jN != -9223372036854775807L ? jN : j;
        }
        long jN2 = this.x.n();
        if (jN2 != -9223372036854775807L) {
            long j2 = this.C;
            long j3 = this.D;
            long jMax = Math.max(jN2, j2);
            if (j3 != Long.MIN_VALUE) {
                jMax = Math.min(jMax, j3);
            }
            if (jMax != this.B) {
                this.B = jMax;
                return jMax;
            }
        }
        return -9223372036854775807L;
    }

    public final void p(j64 j64Var, long j) {
        this.y = j64Var;
        this.x.p(this, j);
    }

    public final nd7 q() {
        return this.x.q();
    }

    public final boolean r(hv3 hv3Var) {
        return this.x.r(hv3Var);
    }

    public final long s() {
        long jS = this.x.s();
        if (jS != Long.MIN_VALUE) {
            long j = this.D;
            if (j == Long.MIN_VALUE || jS < j) {
                return jS;
            }
        }
        return Long.MIN_VALUE;
    }

    public final void t(long j, boolean z) {
        this.x.t(j, z);
    }

    public final void x(long j) {
        this.x.x(j);
    }
}
