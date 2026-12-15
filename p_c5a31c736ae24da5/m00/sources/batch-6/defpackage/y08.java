package defpackage;

import java.math.RoundingMode;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class y08 implements zh6 {
    public final a50 a;
    public final int b;
    public final long c;
    public final long d;
    public final long e;

    public y08(a50 a50Var, int i, long j, long j2) {
        this.a = a50Var;
        this.b = i;
        this.c = j;
        long j3 = (j2 - j) / ((long) a50Var.z);
        this.d = j3;
        this.e = g(j3);
    }

    public final boolean b() {
        return true;
    }

    public final yh6 d(long j) {
        a50 a50Var = this.a;
        long j2 = (((long) a50Var.y) * j) / (((long) this.b) * 1000000);
        long j3 = this.d - 1;
        long jK = sq7.k(j2, 0L, j3);
        int i = a50Var.z;
        long j4 = this.c;
        long jG = g(jK);
        bi6 bi6Var = new bi6(jG, (((long) i) * jK) + j4);
        if (jG >= j || jK == j3) {
            return new yh6(bi6Var, bi6Var);
        }
        long j5 = jK + 1;
        return new yh6(bi6Var, new bi6(g(j5), (((long) i) * j5) + j4));
    }

    public final long f() {
        return this.e;
    }

    public final long g(long j) {
        long j2 = j * ((long) this.b);
        long j3 = this.a.y;
        String str = sq7.a;
        return sq7.W(j2, 1000000L, j3, RoundingMode.DOWN);
    }
}
