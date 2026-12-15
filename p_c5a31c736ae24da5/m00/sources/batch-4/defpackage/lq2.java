package defpackage;

import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class lq2 implements rp1 {
    public final ri6 a;
    public String b;
    public pd7 c;
    public kq2 d;
    public boolean e;
    public long l;
    public final boolean[] f = new boolean[3];
    public final by1 g = new by1(32);
    public final by1 h = new by1(33);
    public final by1 i = new by1(34);
    public final by1 j = new by1(39);
    public final by1 k = new by1(40);
    public long m = -9223372036854775807L;
    public final y05 n = new y05();

    public lq2(ri6 ri6Var) {
        this.a = ri6Var;
    }

    public final void a(y05 y05Var) {
        int i;
        this.c.getClass();
        String str = sq7.a;
        while (y05Var.a() > 0) {
            int i2 = y05Var.b;
            int i3 = y05Var.c;
            byte[] bArr = y05Var.a;
            this.l += (long) y05Var.a();
            this.c.e(y05Var.a(), y05Var);
            while (i2 < i3) {
                int iL = ej2.l(bArr, i2, i3, this.f);
                if (iL == i3) {
                    g(bArr, i2, i3);
                    return;
                }
                int i4 = (bArr[iL + 3] & 126) >> 1;
                if (iL <= 0 || bArr[iL - 1] != 0) {
                    i = 3;
                } else {
                    iL--;
                    i = 4;
                }
                int i5 = iL;
                int i6 = i;
                int i7 = i5 - i2;
                if (i7 > 0) {
                    g(bArr, i2, i5);
                }
                int i8 = i3 - i5;
                long j = this.l - ((long) i8);
                f(j, this.m, i8, i7 < 0 ? -i7 : 0);
                h(j, this.m, i8, i4);
                i2 = i5 + i6;
            }
        }
    }

    public final void b() {
        this.l = 0L;
        this.m = -9223372036854775807L;
        ej2.f(this.f);
        this.g.f();
        this.h.f();
        this.i.f();
        this.j.f();
        this.k.f();
        this.a.d.i(0);
        kq2 kq2Var = this.d;
        if (kq2Var != null) {
            kq2Var.f = false;
            kq2Var.g = false;
            kq2Var.h = false;
            kq2Var.i = false;
            kq2Var.j = false;
        }
    }

    public final void c(c12 c12Var, yt5 yt5Var) {
        yt5Var.a();
        yt5Var.b();
        this.b = (String) yt5Var.b;
        yt5Var.b();
        pd7 pd7VarU = c12Var.u(yt5Var.e, 2);
        this.c = pd7VarU;
        this.d = new kq2(pd7VarU);
        this.a.b(c12Var, yt5Var);
    }

    public final void d(boolean z) {
        this.c.getClass();
        String str = sq7.a;
        if (z) {
            this.a.d.i(0);
            f(this.l, this.m, 0, 0);
            h(this.l, this.m, 0, 48);
        }
    }

    public final void e(int i, long j) {
        this.m = j;
    }

    public final void f(long j, long j2, int i, int i2) {
        k8 k8Var = this.a.d;
        kq2 kq2Var = this.d;
        boolean z = this.e;
        if (kq2Var.j && kq2Var.g) {
            kq2Var.m = kq2Var.c;
            kq2Var.j = false;
        } else if (kq2Var.h || kq2Var.g) {
            if (z && kq2Var.i) {
                kq2Var.a(i + ((int) (j - kq2Var.b)));
            }
            kq2Var.k = kq2Var.b;
            kq2Var.l = kq2Var.e;
            kq2Var.m = kq2Var.c;
            kq2Var.i = true;
        }
        if (!this.e) {
            by1 by1Var = this.g;
            by1Var.d(i2);
            by1 by1Var2 = this.h;
            by1Var2.d(i2);
            by1 by1Var3 = this.i;
            by1Var3.d(i2);
            if (by1Var.e && by1Var2.e && by1Var3.e) {
                String str = this.b;
                int i3 = by1Var.c;
                byte[] bArr = new byte[by1Var2.c + i3 + by1Var3.c];
                System.arraycopy((byte[]) by1Var.f, 0, bArr, 0, i3);
                System.arraycopy((byte[]) by1Var2.f, 0, bArr, by1Var.c, by1Var2.c);
                System.arraycopy((byte[]) by1Var3.f, 0, bArr, by1Var.c + by1Var2.c, by1Var3.c);
                ri4 ri4VarG = ej2.G((byte[]) by1Var2.f, 3, by1Var2.c, null);
                pi4 pi4Var = ri4VarG.b;
                String strA = pi4Var != null ? mk0.a(pi4Var.a, pi4Var.b, pi4Var.c, pi4Var.d, pi4Var.e, pi4Var.f) : null;
                te2 te2Var = new te2();
                te2Var.a = str;
                te2Var.l = je4.p("video/mp2t");
                te2Var.m = je4.p("video/hevc");
                te2Var.j = strA;
                te2Var.t = ri4VarG.e;
                te2Var.u = ri4VarG.f;
                te2Var.v = ri4VarG.g;
                te2Var.w = ri4VarG.h;
                te2Var.C = new sl0(ri4VarG.k, ri4VarG.l, ri4VarG.m, null, ri4VarG.c + 8, ri4VarG.d + 8);
                te2Var.z = ri4VarG.i;
                te2Var.o = ri4VarG.j;
                te2Var.D = ri4VarG.a + 1;
                te2Var.p = Collections.singletonList(bArr);
                ue2 ue2Var = new ue2(te2Var);
                this.c.g(ue2Var);
                int i4 = ue2Var.p;
                t78.s(i4 != -1);
                k8Var.v(i4);
                this.e = true;
            }
        }
        by1 by1Var4 = this.j;
        boolean zD = by1Var4.d(i2);
        y05 y05Var = this.n;
        if (zD) {
            y05Var.L((byte[]) by1Var4.f, ej2.N((byte[]) by1Var4.f, by1Var4.c));
            y05Var.O(5);
            k8Var.a(j2, y05Var);
        }
        by1 by1Var5 = this.k;
        if (by1Var5.d(i2)) {
            y05Var.L((byte[]) by1Var5.f, ej2.N((byte[]) by1Var5.f, by1Var5.c));
            y05Var.O(5);
            k8Var.a(j2, y05Var);
        }
    }

    public final void g(byte[] bArr, int i, int i2) {
        kq2 kq2Var = this.d;
        if (kq2Var.f) {
            int i3 = kq2Var.d;
            int i4 = (i + 2) - i3;
            if (i4 < i2) {
                kq2Var.g = (bArr[i4] & 128) != 0;
                kq2Var.f = false;
            } else {
                kq2Var.d = (i2 - i) + i3;
            }
        }
        if (!this.e) {
            this.g.a(bArr, i, i2);
            this.h.a(bArr, i, i2);
            this.i.a(bArr, i, i2);
        }
        this.j.a(bArr, i, i2);
        this.k.a(bArr, i, i2);
    }

    public final void h(long j, long j2, int i, int i2) {
        kq2 kq2Var = this.d;
        boolean z = this.e;
        kq2Var.g = false;
        kq2Var.h = false;
        kq2Var.e = j2;
        kq2Var.d = 0;
        kq2Var.b = j;
        if (i2 >= 32 && i2 != 40) {
            if (kq2Var.i && !kq2Var.j) {
                if (z) {
                    kq2Var.a(i);
                }
                kq2Var.i = false;
            }
            if ((32 <= i2 && i2 <= 35) || i2 == 39) {
                kq2Var.h = !kq2Var.j;
                kq2Var.j = true;
            }
        }
        boolean z2 = i2 >= 16 && i2 <= 21;
        kq2Var.c = z2;
        kq2Var.f = z2 || i2 <= 9;
        if (!this.e) {
            this.g.g(i2);
            this.h.g(i2);
            this.i.g(i2);
        }
        this.j.g(i2);
        this.k.g(i2);
    }
}
