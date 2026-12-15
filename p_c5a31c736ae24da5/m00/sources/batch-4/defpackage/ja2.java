package defpackage;

import io.sentry.a2;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ja2 implements a12 {
    public c12 e;
    public pd7 f;
    public jd4 h;
    public ma2 i;
    public int j;
    public int k;
    public ia2 l;
    public int m;
    public long n;
    public final byte[] a = new byte[42];
    public final y05 b = new y05(new byte[32768], 0);
    public final boolean c = false;
    public final ka2 d = new ka2(0);
    public int g = 0;

    public final int b(b12 b12Var, ka2 ka2Var) throws b15 {
        ma2 ma2Var;
        zh6 tuVar;
        long j;
        long j2;
        boolean zD;
        int i = this.g;
        jd4 jd4Var = null;
        boolean z = true;
        int i2 = 0;
        if (i == 0) {
            b12Var.r();
            long jI = b12Var.i();
            jd4 jd4VarY = new r21(17).y(b12Var, !this.c ? null : sy2.q, 0);
            if (jd4VarY != null && jd4VarY.a.length != 0) {
                jd4Var = jd4VarY;
            }
            b12Var.t((int) (b12Var.i() - jI));
            this.h = jd4Var;
            this.g = 1;
            return 0;
        }
        byte[] bArr = this.a;
        if (i == 1) {
            b12Var.x(bArr, 0, bArr.length);
            b12Var.r();
            this.g = 2;
            return 0;
        }
        int i3 = 4;
        int i4 = 3;
        if (i == 2) {
            y05 y05Var = new y05(4);
            b12Var.readFully(y05Var.a, 0, 4);
            if (y05Var.C() != 1716281667) {
                throw b15.a(null, "Failed to read FLAC stream marker.");
            }
            this.g = 3;
            return 0;
        }
        int i5 = 7;
        int i6 = 6;
        if (i == 3) {
            int i7 = 0;
            ma2 ma2Var2 = this.i;
            boolean z2 = false;
            while (!z2) {
                b12Var.r();
                byte[] bArr2 = new byte[i3];
                be0 be0Var = new be0(bArr2, i3);
                int i8 = i7;
                b12Var.x(bArr2, i8, i3);
                boolean zH = be0Var.h();
                int i9 = be0Var.i(i5);
                int i10 = be0Var.i(24) + i3;
                if (i9 == 0) {
                    byte[] bArr3 = new byte[38];
                    b12Var.readFully(bArr3, i8, 38);
                    ma2Var2 = new ma2(bArr3, i3);
                } else {
                    if (ma2Var2 == null) {
                        a66.i();
                        return 0;
                    }
                    jd4 jd4Var2 = ma2Var2.l;
                    if (i9 == i4) {
                        y05 y05Var2 = new y05(i10);
                        b12Var.readFully(y05Var2.a, i8, i10);
                        ma2Var2 = new ma2(ma2Var2.a, ma2Var2.b, ma2Var2.c, ma2Var2.d, ma2Var2.e, ma2Var2.g, ma2Var2.h, ma2Var2.j, hm5.b0(y05Var2), ma2Var2.l);
                    } else if (i9 == i3) {
                        y05 y05Var3 = new y05(i10);
                        b12Var.readFully(y05Var3.a, 0, i10);
                        y05Var3.O(i3);
                        jd4 jd4VarC = u53.C(Arrays.asList(u53.E(y05Var3, false, false).a));
                        if (jd4Var2 != null) {
                            jd4VarC = jd4Var2.b(jd4VarC);
                        }
                        ma2Var = new ma2(ma2Var2.a, ma2Var2.b, ma2Var2.c, ma2Var2.d, ma2Var2.e, ma2Var2.g, ma2Var2.h, ma2Var2.j, ma2Var2.k, jd4VarC);
                        ma2Var2 = ma2Var;
                    } else if (i9 == i6) {
                        y05 y05Var4 = new y05(i10);
                        b12Var.readFully(y05Var4.a, 0, i10);
                        y05Var4.O(4);
                        jd4 jd4Var3 = new jd4(e33.o(r35.d(y05Var4)));
                        if (jd4Var2 != null) {
                            jd4Var3 = jd4Var2.b(jd4Var3);
                        }
                        ma2Var = new ma2(ma2Var2.a, ma2Var2.b, ma2Var2.c, ma2Var2.d, ma2Var2.e, ma2Var2.g, ma2Var2.h, ma2Var2.j, ma2Var2.k, jd4Var3);
                        ma2Var2 = ma2Var;
                    } else {
                        b12Var.t(i10);
                    }
                }
                String str = sq7.a;
                this.i = ma2Var2;
                z2 = zH;
                i3 = 4;
                i4 = 3;
                i5 = 7;
                i6 = 6;
                i7 = 0;
            }
            this.i.getClass();
            this.j = Math.max(this.i.c, 6);
            ue2 ue2VarC = this.i.c(bArr, this.h);
            pd7 pd7Var = this.f;
            te2 te2VarA = ue2VarC.a();
            te2VarA.l = je4.p("audio/flac");
            d37.m(te2VarA, pd7Var);
            this.f.d(this.i.b());
            this.g = 4;
            return 0;
        }
        long j3 = 0;
        if (i == 4) {
            b12Var.r();
            y05 y05Var5 = new y05(2);
            b12Var.x(y05Var5.a, 0, 2);
            int iH = y05Var5.H();
            if ((iH >> 2) != 16382) {
                b12Var.r();
                throw b15.a(null, "First frame does not start with sync code.");
            }
            b12Var.r();
            this.k = iH;
            c12 c12Var = this.e;
            String str2 = sq7.a;
            long position = b12Var.getPosition();
            long length = b12Var.getLength();
            this.i.getClass();
            ma2 ma2Var3 = this.i;
            ba5 ba5Var = ma2Var3.k;
            if (ba5Var != null && ((long[]) ba5Var.x).length > 0) {
                tuVar = new tu(ma2Var3, position, 1);
                i2 = 0;
            } else if (length == -1 || ma2Var3.j <= 0) {
                i2 = 0;
                tuVar = new tu(ma2Var3.b());
            } else {
                int i11 = this.k;
                int i12 = ma2Var3.c;
                js jsVar = new js(18, ma2Var3);
                ha2 ha2Var = new ha2(ma2Var3, i11);
                long jB = ma2Var3.b();
                long j4 = ma2Var3.j;
                int i13 = ma2Var3.d;
                if (i13 > 0) {
                    j = ((((long) i13) + ((long) i12)) / 2) + 1;
                } else {
                    int i14 = ma2Var3.a;
                    j = 64 + (((((i14 != ma2Var3.b || i14 <= 0) ? 4096L : i14) * ((long) ma2Var3.g)) * ((long) ma2Var3.h)) / 8);
                }
                ia2 ia2Var = new ia2(jsVar, ha2Var, jB, j4, position, length, j, Math.max(6, i12));
                this.l = ia2Var;
                tuVar = ia2Var.a;
            }
            c12Var.v(tuVar);
            this.g = 5;
            return i2;
        }
        if (i != 5) {
            a2.f();
            return 0;
        }
        this.f.getClass();
        this.i.getClass();
        ia2 ia2Var2 = this.l;
        if (ia2Var2 != null && ia2Var2.c != null) {
            return ia2Var2.b(b12Var, ka2Var);
        }
        if (this.n == -1) {
            ma2 ma2Var4 = this.i;
            b12Var.r();
            b12Var.k(1);
            byte[] bArr4 = new byte[1];
            b12Var.x(bArr4, 0, 1);
            boolean z3 = (bArr4[0] & 1) == 1;
            b12Var.k(2);
            i5 = z3 ? 7 : 6;
            y05 y05Var6 = new y05(i5);
            byte[] bArr5 = y05Var6.a;
            int i15 = 0;
            while (i15 < i5) {
                int iP = b12Var.p(bArr5, i15, i5 - i15);
                if (iP == -1) {
                    break;
                }
                i15 += iP;
            }
            y05Var6.M(i15);
            b12Var.r();
            try {
                long jI2 = y05Var6.I();
                if (!z3) {
                    jI2 *= (long) ma2Var4.b;
                }
                long j5 = ma2Var4.j;
                if (j5 == 0 || jI2 <= j5) {
                    j3 = jI2;
                } else {
                    z = false;
                }
            } catch (NumberFormatException unused) {
            }
            if (!z) {
                throw b15.a(null, null);
            }
            this.n = j3;
        } else {
            y05 y05Var7 = this.b;
            int i16 = y05Var7.c;
            if (i16 < 32768) {
                int i17 = b12Var.read(y05Var7.a, i16, 32768 - i16);
                z = i17 == -1;
                if (!z) {
                    y05Var7.M(i16 + i17);
                } else if (y05Var7.a() == 0) {
                    long j6 = this.n * 1000000;
                    ma2 ma2Var5 = this.i;
                    String str3 = sq7.a;
                    this.f.a(j6 / ((long) ma2Var5.e), 1, this.m, 0, null);
                    return -1;
                }
            } else {
                z = false;
            }
            int i18 = y05Var7.b;
            int i19 = this.m;
            int i20 = this.j;
            if (i19 < i20) {
                y05Var7.O(Math.min(i20 - i19, y05Var7.a()));
            }
            this.i.getClass();
            int i21 = y05Var7.b;
            while (true) {
                int i22 = y05Var7.c - 16;
                ka2 ka2Var2 = this.d;
                if (i21 > i22) {
                    if (z) {
                        while (true) {
                            int i23 = y05Var7.c;
                            if (i21 <= i23 - this.j) {
                                y05Var7.N(i21);
                                try {
                                    zD = v05.D(y05Var7, this.i, this.k, ka2Var2);
                                } catch (IndexOutOfBoundsException unused2) {
                                    zD = false;
                                }
                                if (y05Var7.b > y05Var7.c) {
                                    zD = false;
                                }
                                if (zD) {
                                    y05Var7.N(i21);
                                    j2 = ka2Var2.b;
                                    break;
                                }
                                i21++;
                            } else {
                                y05Var7.N(i23);
                            }
                        }
                    } else {
                        y05Var7.N(i21);
                    }
                    j2 = -1;
                    break;
                }
                y05Var7.N(i21);
                if (v05.D(y05Var7, this.i, this.k, ka2Var2)) {
                    y05Var7.N(i21);
                    j2 = ka2Var2.b;
                    break;
                }
                i21++;
            }
            int i24 = y05Var7.b - i18;
            y05Var7.N(i18);
            this.f.e(i24, y05Var7);
            int i25 = this.m + i24;
            this.m = i25;
            if (j2 != -1) {
                long j7 = this.n * 1000000;
                ma2 ma2Var6 = this.i;
                String str4 = sq7.a;
                this.f.a(j7 / ((long) ma2Var6.e), 1, i25, 0, null);
                this.m = 0;
                this.n = j2;
            }
            int length2 = y05Var7.a.length - y05Var7.c;
            if (y05Var7.a() < 16 && length2 < 16) {
                int iA = y05Var7.a();
                byte[] bArr6 = y05Var7.a;
                System.arraycopy(bArr6, y05Var7.b, bArr6, 0, iA);
                y05Var7.N(0);
                y05Var7.M(iA);
            }
        }
        return 0;
    }

    public final boolean c(b12 b12Var) {
        jd4 jd4VarY = new r21(17).y(b12Var, sy2.q, 0);
        if (jd4VarY != null) {
            int length = jd4VarY.a.length;
        }
        y05 y05Var = new y05(4);
        ((q81) b12Var).h(y05Var.a, 0, 4, false);
        return y05Var.C() == 1716281667;
    }

    public final void d(long j, long j2) {
        if (j == 0) {
            this.g = 0;
        } else {
            ia2 ia2Var = this.l;
            if (ia2Var != null) {
                ia2Var.d(j2);
            }
        }
        this.n = j2 != 0 ? -1L : 0L;
        this.m = 0;
        this.b.K(0);
    }

    public final void f(c12 c12Var) {
        this.e = c12Var;
        this.f = c12Var.u(0, 1);
        c12Var.o();
    }

    public final void a() {
    }
}
