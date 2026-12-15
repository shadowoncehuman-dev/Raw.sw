package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ya7 implements k64, j64 {
    public final k64 x;
    public final long y;
    public j64 z;

    public ya7(k64 k64Var, long j) {
        this.x = k64Var;
        this.y = j;
    }

    public final void b(k64 k64Var) {
        j64 j64Var = this.z;
        j64Var.getClass();
        j64Var.b(this);
    }

    public final long c(long j, ai6 ai6Var) {
        long j2 = this.y;
        return this.x.c(j - j2, ai6Var) + j2;
    }

    public final boolean d() {
        return this.x.d();
    }

    public final long f(jy1[] jy1VarArr, boolean[] zArr, tc6[] tc6VarArr, boolean[] zArr2, long j) {
        tc6[] tc6VarArr2 = new tc6[tc6VarArr.length];
        int i = 0;
        while (true) {
            tc6 tc6Var = null;
            if (i >= tc6VarArr.length) {
                break;
            }
            xa7 xa7Var = (xa7) tc6VarArr[i];
            if (xa7Var != null) {
                tc6Var = xa7Var.x;
            }
            tc6VarArr2[i] = tc6Var;
            i++;
        }
        k64 k64Var = this.x;
        long j2 = this.y;
        long jF = k64Var.f(jy1VarArr, zArr, tc6VarArr2, zArr2, j - j2);
        for (int i2 = 0; i2 < tc6VarArr.length; i2++) {
            tc6 tc6Var2 = tc6VarArr2[i2];
            if (tc6Var2 == null) {
                tc6VarArr[i2] = null;
            } else {
                tc6 tc6Var3 = tc6VarArr[i2];
                if (tc6Var3 == null || ((xa7) tc6Var3).x != tc6Var2) {
                    tc6VarArr[i2] = new xa7(tc6Var2, j2);
                }
            }
        }
        return jF + j2;
    }

    public final long g() {
        long jG = this.x.g();
        if (jG == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return jG + this.y;
    }

    public final void h(gj6 gj6Var) {
        j64 j64Var = this.z;
        j64Var.getClass();
        j64Var.h(this);
    }

    public final void i() {
        this.x.i();
    }

    public final long k(long j) {
        long j2 = this.y;
        return this.x.k(j - j2) + j2;
    }

    public final long n() {
        long jN = this.x.n();
        if (jN == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return jN + this.y;
    }

    public final void p(j64 j64Var, long j) {
        this.z = j64Var;
        this.x.p(this, j - this.y);
    }

    public final nd7 q() {
        return this.x.q();
    }

    public final boolean r(hv3 hv3Var) {
        gv3 gv3Var = new gv3();
        long j = hv3Var.a;
        gv3Var.b = hv3Var.b;
        gv3Var.c = hv3Var.c;
        gv3Var.a = j - this.y;
        return this.x.r(new hv3(gv3Var));
    }

    public final long s() {
        long jS = this.x.s();
        if (jS == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return jS + this.y;
    }

    public final void t(long j, boolean z) {
        this.x.t(j - this.y, z);
    }

    public final void x(long j) {
        this.x.x(j - this.y);
    }
}
