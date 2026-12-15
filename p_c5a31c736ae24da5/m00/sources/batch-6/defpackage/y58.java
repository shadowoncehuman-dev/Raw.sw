package defpackage;

import androidx.work.OverwritingInputMerger;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class y58 {
    public final String a;
    public int b;
    public final String c;
    public final String d;
    public a21 e;
    public final a21 f;
    public final long g;
    public final long h;
    public final long i;
    public rr0 j;
    public final int k;
    public final int l;
    public final long m;
    public long n;
    public final long o;
    public final long p;
    public boolean q;
    public final int r;
    public final int s;
    public final int t;
    public final long u;
    public final int v;
    public final int w;

    static {
        fa2.r("WorkSpec");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ y58(String str, int i, String str2, String str3, a21 a21Var, a21 a21Var2, long j, long j2, long j3, rr0 rr0Var, int i2, int i3, long j4, long j5, long j6, long j7, boolean z, int i4, int i5, long j8, int i6, int i7, int i8) {
        a21 a21Var3;
        a21 a21Var4;
        int i9 = (i8 & 2) != 0 ? 1 : i;
        String name = (i8 & 8) != 0 ? OverwritingInputMerger.class.getName() : str3;
        if ((i8 & 16) != 0) {
            a21 a21Var5 = a21.c;
            a21Var5.getClass();
            a21Var3 = a21Var5;
        } else {
            a21Var3 = a21Var;
        }
        if ((i8 & 32) != 0) {
            a21 a21Var6 = a21.c;
            a21Var6.getClass();
            a21Var4 = a21Var6;
        } else {
            a21Var4 = a21Var2;
        }
        this(str, i9, str2, name, a21Var3, a21Var4, (i8 & 64) != 0 ? 0L : j, (i8 & 128) != 0 ? 0L : j2, (i8 & 256) != 0 ? 0L : j3, (i8 & 512) != 0 ? rr0.i : rr0Var, (i8 & 1024) != 0 ? 0 : i2, (i8 & 2048) != 0 ? 1 : i3, (i8 & 4096) != 0 ? 30000L : j4, (i8 & 8192) != 0 ? -1L : j5, (i8 & 16384) == 0 ? j6 : 0L, (32768 & i8) != 0 ? -1L : j7, (65536 & i8) != 0 ? false : z, (131072 & i8) != 0 ? 1 : i4, (262144 & i8) != 0 ? 0 : i5, 0, (1048576 & i8) != 0 ? Long.MAX_VALUE : j8, (2097152 & i8) != 0 ? 0 : i6, (i8 & 4194304) != 0 ? -256 : i7);
    }

    public final long a() {
        int i = this.b;
        int i2 = this.k;
        boolean z = i == 1 && i2 > 0;
        long j = this.n;
        boolean zC = c();
        int i3 = this.l;
        if (i3 == 0) {
            throw null;
        }
        long j2 = this.u;
        int i4 = this.s;
        if (j2 != Long.MAX_VALUE && zC) {
            if (i4 != 0) {
                long j3 = j + 900000;
                if (j2 < j3) {
                    return j3;
                }
            }
            return j2;
        }
        if (z) {
            long j4 = this.m;
            long jScalb = i3 == 2 ? j4 * ((long) i2) : (long) Math.scalb(j4, i2 - 1);
            if (jScalb > 18000000) {
                jScalb = 18000000;
            }
            return j + jScalb;
        }
        long j5 = this.g;
        if (!zC) {
            if (j == -1) {
                return Long.MAX_VALUE;
            }
            return j + j5;
        }
        long j6 = this.h;
        long j7 = i4 == 0 ? j + j5 : j + j6;
        long j8 = this.i;
        return (j8 == j6 || i4 != 0) ? j7 : (j6 - j8) + j7;
    }

    public final boolean b() {
        return !t73.d(rr0.i, this.j);
    }

    public final boolean c() {
        return this.h != 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y58)) {
            return false;
        }
        y58 y58Var = (y58) obj;
        return t73.d(this.a, y58Var.a) && this.b == y58Var.b && t73.d(this.c, y58Var.c) && t73.d(this.d, y58Var.d) && t73.d(this.e, y58Var.e) && t73.d(this.f, y58Var.f) && this.g == y58Var.g && this.h == y58Var.h && this.i == y58Var.i && t73.d(this.j, y58Var.j) && this.k == y58Var.k && this.l == y58Var.l && this.m == y58Var.m && this.n == y58Var.n && this.o == y58Var.o && this.p == y58Var.p && this.q == y58Var.q && this.r == y58Var.r && this.s == y58Var.s && this.t == y58Var.t && this.u == y58Var.u && this.v == y58Var.v && this.w == y58Var.w;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v19, types: [int] */
    /* JADX WARN: Type inference failed for: r2v24, types: [int] */
    /* JADX WARN: Type inference failed for: r2v32 */
    /* JADX WARN: Type inference failed for: r2v33 */
    public final int hashCode() {
        int iF = d37.f(d37.f(d37.f(d37.f((bv0.y(this.l) + d37.d(this.k, (this.j.hashCode() + d37.f(d37.f(d37.f((this.f.hashCode() + ((this.e.hashCode() + dr0.c(dr0.c((bv0.y(this.b) + (this.a.hashCode() * 31)) * 31, 31, this.c), 31, this.d)) * 31)) * 31, 31, this.g), 31, this.h), 31, this.i)) * 31, 31)) * 31, 31, this.m), 31, this.n), 31, this.o), 31, this.p);
        boolean z = this.q;
        ?? r2 = z;
        if (z) {
            r2 = 1;
        }
        return Integer.hashCode(this.w) + d37.d(this.v, d37.f(d37.d(this.t, d37.d(this.s, (bv0.y(this.r) + ((iF + r2) * 31)) * 31, 31), 31), 31, this.u), 31);
    }

    public final String toString() {
        return d37.k(new StringBuilder("{WorkSpec: "), this.a, '}');
    }

    public y58(String str, int i, String str2, String str3, a21 a21Var, a21 a21Var2, long j, long j2, long j3, rr0 rr0Var, int i2, int i3, long j4, long j5, long j6, long j7, boolean z, int i4, int i5, int i6, long j8, int i7, int i8) {
        str.getClass();
        if (i == 0) {
            throw null;
        }
        str2.getClass();
        str3.getClass();
        a21Var.getClass();
        a21Var2.getClass();
        rr0Var.getClass();
        if (i3 != 0 && i4 != 0) {
            this.a = str;
            this.b = i;
            this.c = str2;
            this.d = str3;
            this.e = a21Var;
            this.f = a21Var2;
            this.g = j;
            this.h = j2;
            this.i = j3;
            this.j = rr0Var;
            this.k = i2;
            this.l = i3;
            this.m = j4;
            this.n = j5;
            this.o = j6;
            this.p = j7;
            this.q = z;
            this.r = i4;
            this.s = i5;
            this.t = i6;
            this.u = j8;
            this.v = i7;
            this.w = i8;
            return;
        }
        throw null;
    }
}
