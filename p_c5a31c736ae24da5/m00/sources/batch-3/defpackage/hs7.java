package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class hs7 implements ei6 {
    public final long[] a;
    public final long[] b;
    public final long c;
    public final long d;
    public final int e;

    public hs7(long[] jArr, long[] jArr2, long j, long j2, long j3, int i) {
        this.a = jArr;
        this.b = jArr2;
        this.c = j;
        this.d = j3;
        this.e = i;
    }

    public final long a() {
        return this.d;
    }

    public final boolean b() {
        return true;
    }

    public final long c(long j) {
        return this.a[sq7.f(this.b, j, true)];
    }

    public final yh6 d(long j) {
        long[] jArr = this.a;
        int iF = sq7.f(jArr, j, true);
        long j2 = jArr[iF];
        long[] jArr2 = this.b;
        bi6 bi6Var = new bi6(j2, jArr2[iF]);
        if (j2 >= j || iF == jArr.length - 1) {
            return new yh6(bi6Var, bi6Var);
        }
        int i = iF + 1;
        return new yh6(bi6Var, new bi6(jArr[i], jArr2[i]));
    }

    public final int e() {
        return this.e;
    }

    public final long f() {
        return this.c;
    }
}
