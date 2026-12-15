package defpackage;

import io.sentry.a2;
import java.math.RoundingMode;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class un1 implements rp1 {
    public final y05 a;
    public final String c;
    public final int d;
    public String f;
    public pd7 g;
    public int i;
    public int j;
    public long k;
    public ue2 l;
    public int m;
    public int n;
    public int h = 0;
    public long q = -9223372036854775807L;
    public final AtomicInteger b = new AtomicInteger();
    public int o = -1;
    public int p = -1;
    public final String e = "video/mp2t";

    public un1(String str, int i, int i2) {
        this.a = new y05(new byte[i2]);
        this.c = str;
        this.d = i;
    }

    public final void a(y05 y05Var) throws b15 {
        int i;
        byte b;
        int i2;
        byte b2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        long jW;
        int i9;
        long jW2;
        int i10;
        int i11;
        int i12;
        int i13;
        this.g.getClass();
        while (y05Var.a() > 0) {
            int i14 = this.h;
            y05 y05Var2 = this.a;
            switch (i14) {
                case 0:
                    while (y05Var.a() > 0) {
                        int i15 = this.j << 8;
                        this.j = i15;
                        int iA = i15 | y05Var.A();
                        this.j = iA;
                        int iV = pb6.v(iA);
                        this.n = iV;
                        if (iV != 0) {
                            byte[] bArr = y05Var2.a;
                            int i16 = this.j;
                            bArr[0] = (byte) ((i16 >> 24) & 255);
                            bArr[1] = (byte) ((i16 >> 16) & 255);
                            bArr[2] = (byte) ((i16 >> 8) & 255);
                            bArr[3] = (byte) (i16 & 255);
                            this.i = 4;
                            this.j = 0;
                            if (iV != 3 && iV != 4) {
                                if (iV == 1) {
                                    this.h = 1;
                                } else {
                                    this.h = 2;
                                }
                            }
                            this.h = 4;
                        }
                        break;
                    }
                    break;
                case 1:
                    if (f(y05Var, y05Var2.a, 18)) {
                        byte[] bArr2 = y05Var2.a;
                        if (this.l == null) {
                            String str = this.f;
                            be0 be0VarW = pb6.w(bArr2);
                            be0VarW.t(60);
                            int i17 = pb6.a[be0VarW.i(6)];
                            int i18 = pb6.b[be0VarW.i(4)];
                            int i19 = be0VarW.i(5);
                            int i20 = i19 >= 29 ? -1 : (pb6.c[i19] * 1000) / 2;
                            be0VarW.t(10);
                            int i21 = i17 + (be0VarW.i(2) > 0 ? 1 : 0);
                            te2 te2Var = new te2();
                            te2Var.a = str;
                            te2Var.l = je4.p(this.e);
                            te2Var.m = je4.p("audio/vnd.dts");
                            te2Var.h = i20;
                            te2Var.E = i21;
                            te2Var.F = i18;
                            te2Var.q = null;
                            te2Var.d = this.c;
                            te2Var.f = this.d;
                            ue2 ue2Var = new ue2(te2Var);
                            this.l = ue2Var;
                            this.g.g(ue2Var);
                        }
                        this.m = pb6.t(bArr2);
                        byte b3 = bArr2[0];
                        if (b3 != -2) {
                            if (b3 == -1) {
                                i = (bArr2[4] & 7) << 4;
                                b2 = bArr2[7];
                            } else if (b3 != 31) {
                                i = (bArr2[4] & 1) << 6;
                                b = bArr2[5];
                            } else {
                                i = (bArr2[5] & 7) << 4;
                                b2 = bArr2[6];
                            }
                            i2 = b2 & 60;
                            this.k = ml6.c(sq7.U(this.l.G, (((i2 >> 2) | i) + 1) * 32));
                            y05Var2.N(0);
                            this.g.e(18, y05Var2);
                            this.h = 6;
                        } else {
                            i = (bArr2[5] & 1) << 6;
                            b = bArr2[4];
                        }
                        i2 = b & 252;
                        this.k = ml6.c(sq7.U(this.l.G, (((i2 >> 2) | i) + 1) * 32));
                        y05Var2.N(0);
                        this.g.e(18, y05Var2);
                        this.h = 6;
                        break;
                    }
                    break;
                case 2:
                    if (f(y05Var, y05Var2.a, 7)) {
                        be0 be0VarW2 = pb6.w(y05Var2.a);
                        be0VarW2.t(42);
                        this.o = be0VarW2.i(be0VarW2.h() ? 12 : 8) + 1;
                        this.h = 3;
                    }
                    break;
                case 3:
                    int i22 = 8;
                    if (f(y05Var, y05Var2.a, this.o)) {
                        be0 be0VarW3 = pb6.w(y05Var2.a);
                        be0VarW3.t(40);
                        int i23 = be0VarW3.i(2);
                        if (be0VarW3.h()) {
                            i3 = 20;
                            i4 = 12;
                        } else {
                            i3 = 16;
                            i4 = 8;
                        }
                        be0VarW3.t(i4);
                        int i24 = be0VarW3.i(i3) + 1;
                        boolean zH = be0VarW3.h();
                        if (zH) {
                            i5 = be0VarW3.i(2);
                            i6 = (be0VarW3.i(3) + 1) * 512;
                            if (be0VarW3.h()) {
                                be0VarW3.t(36);
                            }
                            int i25 = be0VarW3.i(3) + 1;
                            int i26 = be0VarW3.i(3) + 1;
                            if (i25 != 1 || i26 != 1) {
                                throw b15.c("Multiple audio presentations or assets not supported");
                            }
                            int i27 = i23 + 1;
                            int i28 = be0VarW3.i(i27);
                            int i29 = 0;
                            while (i29 < i27) {
                                if (((i28 >> i29) & 1) == 1) {
                                    be0VarW3.t(i22);
                                }
                                i29++;
                                i22 = 8;
                            }
                            if (be0VarW3.h()) {
                                be0VarW3.t(2);
                                int i30 = (be0VarW3.i(2) + 1) << 2;
                                int i31 = be0VarW3.i(2) + 1;
                                for (int i32 = 0; i32 < i31; i32++) {
                                    be0VarW3.t(i30);
                                }
                            }
                        } else {
                            i5 = -1;
                            i6 = 0;
                        }
                        be0VarW3.t(i3);
                        be0VarW3.t(12);
                        if (zH) {
                            if (be0VarW3.h()) {
                                be0VarW3.t(4);
                            }
                            if (be0VarW3.h()) {
                                be0VarW3.t(24);
                            }
                            if (be0VarW3.h()) {
                                be0VarW3.u(be0VarW3.i(10) + 1);
                            }
                            be0VarW3.t(5);
                            i8 = pb6.d[be0VarW3.i(4)];
                            i7 = be0VarW3.i(8) + 1;
                        } else {
                            i7 = -1;
                            i8 = -2147483647;
                        }
                        if (zH) {
                            if (i5 == 0) {
                                i9 = 32000;
                            } else if (i5 == 1) {
                                i9 = 44100;
                            } else {
                                if (i5 != 2) {
                                    throw b15.a(null, "Unsupported reference clock code in DTS HD header: " + i5);
                                }
                                i9 = 48000;
                            }
                            String str2 = sq7.a;
                            jW = sq7.W(i6, 1000000L, i9, RoundingMode.DOWN);
                        } else {
                            jW = -9223372036854775807L;
                        }
                        g(new u0(i7, i8, i24, jW, "audio/vnd.dts.hd;profile=lbr"));
                        this.m = i24;
                        this.k = jW == -9223372036854775807L ? 0L : jW;
                        y05Var2.N(0);
                        this.g.e(this.o, y05Var2);
                        this.h = 6;
                    } else {
                        continue;
                    }
                    break;
                case 4:
                    if (f(y05Var, y05Var2.a, 6)) {
                        be0 be0VarW4 = pb6.w(y05Var2.a);
                        be0VarW4.t(32);
                        int iL = pb6.L(be0VarW4, pb6.i) + 1;
                        this.p = iL;
                        int i33 = this.i;
                        if (i33 > iL) {
                            int i34 = i33 - iL;
                            this.i = i33 - i34;
                            y05Var.N(y05Var.b - i34);
                        }
                        this.h = 5;
                    }
                    break;
                case 5:
                    if (f(y05Var, y05Var2.a, this.p)) {
                        byte[] bArr3 = y05Var2.a;
                        be0 be0VarW5 = pb6.w(bArr3);
                        int i35 = be0VarW5.i(32) == 1078008818 ? 1 : 0;
                        int iL2 = pb6.L(be0VarW5, pb6.e);
                        int i36 = iL2 + 1;
                        if (i35 == 0) {
                            jW2 = -9223372036854775807L;
                            i10 = -2147483647;
                        } else {
                            if (!be0VarW5.h()) {
                                throw b15.c("Only supports full channel mask-based audio presentation");
                            }
                            int i37 = iL2 - 1;
                            int i38 = ((bArr3[i37] << 8) & 65535) | (bArr3[iL2] & 255);
                            String str3 = sq7.a;
                            int i39 = 65535;
                            for (int i40 = 0; i40 < i37; i40++) {
                                byte b4 = bArr3[i40];
                                int[] iArr = sq7.l;
                                int i41 = (iArr[(((b4 & 255) >> 4) ^ ((i39 >> 12) & 255)) & 255] ^ ((i39 << 4) & 65535)) & 65535;
                                i39 = (iArr[((b4 & 15) ^ ((i41 >> 12) & 255)) & 255] ^ ((i41 << 4) & 65535)) & 65535;
                            }
                            if (i38 != i39) {
                                throw b15.a(null, "CRC check failed");
                            }
                            int i42 = be0VarW5.i(2);
                            if (i42 != 0) {
                                if (i42 == 1) {
                                    i12 = 480;
                                } else {
                                    if (i42 != 2) {
                                        throw b15.a(null, "Unsupported base duration index in DTS UHD header: " + i42);
                                    }
                                    i12 = 384;
                                }
                                i11 = 3;
                            } else {
                                i11 = 3;
                                i12 = 512;
                            }
                            int i43 = (be0VarW5.i(i11) + 1) * i12;
                            int i44 = be0VarW5.i(2);
                            if (i44 == 0) {
                                i13 = 32000;
                            } else if (i44 == 1) {
                                i13 = 44100;
                            } else {
                                if (i44 != 2) {
                                    throw b15.a(null, "Unsupported clock rate index in DTS UHD header: " + i44);
                                }
                                i13 = 48000;
                            }
                            if (be0VarW5.h()) {
                                be0VarW5.t(36);
                            }
                            int i45 = i13 * (1 << be0VarW5.i(2));
                            jW2 = sq7.W(i43, 1000000L, i13, RoundingMode.DOWN);
                            i10 = i45;
                        }
                        int iL3 = 0;
                        for (int i46 = 0; i46 < i35; i46++) {
                            iL3 += pb6.L(be0VarW5, pb6.f);
                        }
                        AtomicInteger atomicInteger = this.b;
                        if (i35 != 0) {
                            atomicInteger.set(pb6.L(be0VarW5, pb6.g));
                        }
                        int iL4 = iL3 + (atomicInteger.get() != 0 ? pb6.L(be0VarW5, pb6.h) : 0) + i36;
                        u0 u0Var = new u0(2, i10, iL4, jW2, "audio/vnd.dts.uhd;profile=p2");
                        if (this.n == 3) {
                            g(u0Var);
                        }
                        this.m = iL4;
                        this.k = jW2 == -9223372036854775807L ? 0L : jW2;
                        y05Var2.N(0);
                        this.g.e(this.p, y05Var2);
                        this.h = 6;
                    } else {
                        continue;
                    }
                    break;
                case 6:
                    int iMin = Math.min(y05Var.a(), this.m - this.i);
                    this.g.e(iMin, y05Var);
                    int i47 = this.i + iMin;
                    this.i = i47;
                    if (i47 == this.m) {
                        t78.s(this.q != -9223372036854775807L);
                        this.g.a(this.q, this.n == 4 ? 0 : 1, this.m, 0, null);
                        this.q += this.k;
                        this.h = 0;
                    }
                    break;
                default:
                    a2.f();
                    return;
            }
        }
    }

    public final void b() {
        this.h = 0;
        this.i = 0;
        this.j = 0;
        this.q = -9223372036854775807L;
        this.b.set(0);
    }

    public final void c(c12 c12Var, yt5 yt5Var) {
        yt5Var.a();
        yt5Var.b();
        this.f = (String) yt5Var.b;
        yt5Var.b();
        this.g = c12Var.u(yt5Var.e, 1);
    }

    public final void e(int i, long j) {
        this.q = j;
    }

    public final boolean f(y05 y05Var, byte[] bArr, int i) {
        int iMin = Math.min(y05Var.a(), i - this.i);
        y05Var.k(bArr, this.i, iMin);
        int i2 = this.i + iMin;
        this.i = i2;
        return i2 == i;
    }

    public final void g(u0 u0Var) {
        int i = u0Var.b;
        String str = u0Var.a;
        int i2 = u0Var.c;
        if (i == -2147483647 || i2 == -1) {
            return;
        }
        ue2 ue2Var = this.l;
        if (ue2Var != null && i2 == ue2Var.F && i == ue2Var.G && str.equals(ue2Var.n)) {
            return;
        }
        ue2 ue2Var2 = this.l;
        te2 te2Var = ue2Var2 == null ? new te2() : ue2Var2.a();
        te2Var.a = this.f;
        te2Var.l = je4.p(this.e);
        te2Var.m = je4.p(str);
        te2Var.E = i2;
        te2Var.F = i;
        te2Var.d = this.c;
        te2Var.f = this.d;
        ue2 ue2Var3 = new ue2(te2Var);
        this.l = ue2Var3;
        this.g.g(ue2Var3);
    }

    public final void d(boolean z) {
    }
}
