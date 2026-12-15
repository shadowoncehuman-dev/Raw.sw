package defpackage;

import java.math.RoundingMode;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class w08 implements v08 {
    public final c12 a;
    public final pd7 b;
    public final a50 c;
    public final ue2 d;
    public final int e;
    public long f;
    public int g;
    public long h;

    public w08(c12 c12Var, pd7 pd7Var, a50 a50Var, String str, int i) throws b15 {
        this.a = c12Var;
        this.b = pd7Var;
        this.c = a50Var;
        int i2 = a50Var.x;
        int i3 = a50Var.y;
        int i4 = (a50Var.A * i2) / 8;
        int i5 = a50Var.z;
        if (i5 != i4) {
            throw b15.a(null, "Expected block size: " + i4 + "; got: " + i5);
        }
        int i6 = i3 * i4;
        int i7 = i6 * 8;
        int iMax = Math.max(i4, i6 / 10);
        this.e = iMax;
        te2 te2Var = new te2();
        te2Var.l = je4.p("audio/wav");
        te2Var.m = je4.p(str);
        te2Var.h = i7;
        te2Var.i = i7;
        te2Var.n = iMax;
        te2Var.E = i2;
        te2Var.F = i3;
        te2Var.G = i;
        this.d = new ue2(te2Var);
    }

    public final void a(long j) {
        this.f = j;
        this.g = 0;
        this.h = 0L;
    }

    public final boolean b(b12 b12Var, long j) {
        int i;
        int i2;
        long j2 = j;
        while (j2 > 0 && (i = this.g) < (i2 = this.e)) {
            int iF = this.b.f(b12Var, (int) Math.min(i2 - i, j2), true);
            if (iF == -1) {
                j2 = 0;
            } else {
                this.g += iF;
                j2 -= (long) iF;
            }
        }
        a50 a50Var = this.c;
        int i3 = a50Var.z;
        int i4 = this.g / i3;
        if (i4 > 0) {
            long j3 = this.f;
            long j4 = this.h;
            long j5 = a50Var.y;
            String str = sq7.a;
            long jW = j3 + sq7.W(j4, 1000000L, j5, RoundingMode.DOWN);
            int i5 = i4 * i3;
            int i6 = this.g - i5;
            this.b.a(jW, 1, i5, i6, null);
            this.h += (long) i4;
            this.g = i6;
        }
        return j2 <= 0;
    }

    public final void c(int i, long j) {
        y08 y08Var = new y08(this.c, 1, i, j);
        this.a.v(y08Var);
        ue2 ue2Var = this.d;
        pd7 pd7Var = this.b;
        pd7Var.g(ue2Var);
        pd7Var.d(y08Var.e);
    }
}
