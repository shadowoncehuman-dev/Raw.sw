package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class k43 implements zh6 {
    public final sw a;
    public final sw b;
    public long c;

    public k43(long j, long[] jArr, long[] jArr2) {
        t78.g(jArr.length == jArr2.length);
        int length = jArr2.length;
        if (length <= 0 || jArr2[0] <= 0) {
            this.a = new sw(length);
            this.b = new sw(length);
        } else {
            int i = length + 1;
            sw swVar = new sw(i);
            this.a = swVar;
            sw swVar2 = new sw(i);
            this.b = swVar2;
            swVar.d(0L);
            swVar2.d(0L);
        }
        this.a.p(jArr);
        this.b.p(jArr2);
        this.c = j;
    }

    public final boolean b() {
        return this.b.y > 0;
    }

    public final yh6 d(long j) {
        sw swVar = this.b;
        if (swVar.y == 0) {
            bi6 bi6Var = bi6.c;
            return new yh6(bi6Var, bi6Var);
        }
        int iC = sq7.c(swVar, j);
        long jS = swVar.s(iC);
        sw swVar2 = this.a;
        bi6 bi6Var2 = new bi6(jS, swVar2.s(iC));
        if (jS == j || iC == swVar.y - 1) {
            return new yh6(bi6Var2, bi6Var2);
        }
        int i = iC + 1;
        return new yh6(bi6Var2, new bi6(swVar.s(i), swVar2.s(i)));
    }

    public final long f() {
        return this.c;
    }
}
