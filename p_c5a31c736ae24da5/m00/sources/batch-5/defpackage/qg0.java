package defpackage;

import java.math.RoundingMode;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class qg0 {
    public final wu a;
    public final pd7 b;
    public final int c;
    public final int d;
    public final long e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public int k;
    public long l;
    public long[] m;
    public int[] n;

    public qg0(int i, wu wuVar, pd7 pd7Var) {
        int i2 = wuVar.d;
        this.a = wuVar;
        int iA = wuVar.a();
        boolean z = true;
        if (iA != 1 && iA != 2) {
            z = false;
        }
        t78.g(z);
        int i3 = (((i % 10) + 48) << 8) | ((i / 10) + 48);
        this.c = (iA == 2 ? 1667497984 : 1651965952) | i3;
        long j = ((long) wuVar.b) * 1000000;
        long j2 = wuVar.c;
        String str = sq7.a;
        this.e = sq7.W(i2, j, j2, RoundingMode.DOWN);
        this.b = pd7Var;
        this.d = iA == 2 ? i3 | 1650720768 : -1;
        this.l = -1L;
        this.m = new long[512];
        this.n = new int[512];
        this.f = i2;
    }

    public final bi6 a(int i) {
        return new bi6((this.e / ((long) this.f)) * ((long) this.n[i]), this.m[i]);
    }

    public final yh6 b(long j) {
        if (this.k == 0) {
            bi6 bi6Var = new bi6(0L, this.l);
            return new yh6(bi6Var, bi6Var);
        }
        int i = (int) (j / (this.e / ((long) this.f)));
        int iE = sq7.e(this.n, i, true, true);
        if (this.n[iE] == i) {
            bi6 bi6VarA = a(iE);
            return new yh6(bi6VarA, bi6VarA);
        }
        bi6 bi6VarA2 = a(iE);
        int i2 = iE + 1;
        return i2 < this.m.length ? new yh6(bi6VarA2, a(i2)) : new yh6(bi6VarA2, bi6VarA2);
    }
}
