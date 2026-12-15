package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class rj0 extends kf2 {
    public final long f;
    public final long g;
    public final long h;
    public final boolean i;

    public rj0(kb7 kb7Var, long j, long j2, boolean z) throws sj0 {
        super(kb7Var);
        if (j2 != Long.MIN_VALUE && j2 < j) {
            throw new sj0(j, j2, 2);
        }
        boolean z2 = false;
        if (kb7Var.h() != 1) {
            throw new sj0(0);
        }
        jb7 jb7VarM = kb7Var.m(0, new jb7(), 0L);
        long jMax = Math.max(0L, j);
        if (!z && !jb7VarM.j && jMax != 0 && !jb7VarM.g) {
            throw new sj0(1);
        }
        long jMax2 = j2 == Long.MIN_VALUE ? jb7VarM.l : Math.max(0L, j2);
        long j3 = jb7VarM.l;
        if (j3 != -9223372036854775807L) {
            jMax2 = jMax2 > j3 ? j3 : jMax2;
            if (jMax > jMax2) {
                jMax = jMax2;
            }
        }
        this.f = jMax;
        this.g = jMax2;
        this.h = jMax2 != -9223372036854775807L ? jMax2 - jMax : -9223372036854775807L;
        if (jb7VarM.h && (jMax2 == -9223372036854775807L || (j3 != -9223372036854775807L && jMax2 == j3))) {
            z2 = true;
        }
        this.i = z2;
    }

    public final hb7 f(int i, hb7 hb7Var, boolean z) {
        ((kf2) this).e.f(0, hb7Var, z);
        long j = hb7Var.e - this.f;
        long j2 = this.h;
        hb7Var.h(hb7Var.a, hb7Var.b, 0, j2 != -9223372036854775807L ? j2 - j : -9223372036854775807L, j, f8.c, false);
        return hb7Var;
    }

    public final jb7 m(int i, jb7 jb7Var, long j) {
        ((kf2) this).e.m(0, jb7Var, 0L);
        long j2 = jb7Var.o;
        long j3 = this.f;
        jb7Var.o = j2 + j3;
        jb7Var.l = this.h;
        jb7Var.h = this.i;
        long j4 = jb7Var.k;
        if (j4 != -9223372036854775807L) {
            long jMax = Math.max(j4, j3);
            jb7Var.k = jMax;
            long j5 = this.g;
            if (j5 != -9223372036854775807L) {
                jMax = Math.min(jMax, j5);
            }
            jb7Var.k = jMax - j3;
        }
        long jC0 = sq7.c0(j3);
        long j6 = jb7Var.d;
        if (j6 != -9223372036854775807L) {
            jb7Var.d = j6 + jC0;
        }
        long j7 = jb7Var.e;
        if (j7 != -9223372036854775807L) {
            jb7Var.e = j7 + jC0;
        }
        return jb7Var;
    }
}
