package defpackage;

import android.util.Pair;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ve4 implements ei6 {
    public final long[] a;
    public final long[] b;
    public final long c;

    public ve4(long j, long[] jArr, long[] jArr2) {
        this.a = jArr;
        this.b = jArr2;
        this.c = j == -9223372036854775807L ? sq7.O(jArr2[jArr2.length - 1]) : j;
    }

    public static Pair g(long j, long[] jArr, long[] jArr2) {
        int iF = sq7.f(jArr, j, true);
        long j2 = jArr[iF];
        long j3 = jArr2[iF];
        int i = iF + 1;
        if (i == jArr.length) {
            return Pair.create(Long.valueOf(j2), Long.valueOf(j3));
        }
        long j4 = jArr[i];
        return Pair.create(Long.valueOf(j), Long.valueOf(((long) ((j4 == j2 ? 0.0d : (j - j2) / (j4 - j2)) * (jArr2[i] - j3))) + j3));
    }

    public final long a() {
        return -1L;
    }

    public final boolean b() {
        return true;
    }

    public final long c(long j) {
        return sq7.O(((Long) g(j, this.a, this.b).second).longValue());
    }

    public final yh6 d(long j) {
        Pair pairG = g(sq7.c0(sq7.k(j, 0L, this.c)), this.b, this.a);
        bi6 bi6Var = new bi6(sq7.O(((Long) pairG.first).longValue()), ((Long) pairG.second).longValue());
        return new yh6(bi6Var, bi6Var);
    }

    public final int e() {
        return -2147483647;
    }

    public final long f() {
        return this.c;
    }
}
