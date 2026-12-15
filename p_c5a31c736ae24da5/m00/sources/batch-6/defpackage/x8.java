package defpackage;

import io.sentry.a2;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class x8 implements rp1 {
    public static final byte[] x = {73, 68, 51};
    public final boolean a;
    public final String d;
    public final int e;
    public final String f;
    public String g;
    public pd7 h;
    public pd7 i;
    public boolean m;
    public boolean n;
    public int q;
    public boolean r;
    public int t;
    public pd7 v;
    public long w;
    public final be0 b = new be0(new byte[7], 7);
    public final y05 c = new y05(Arrays.copyOf(x, 10));
    public int o = -1;
    public int p = -1;
    public long s = -9223372036854775807L;
    public long u = -9223372036854775807L;
    public int j = 0;
    public int k = 0;
    public int l = 256;

    public x8(int i, String str, String str2, boolean z) {
        this.a = z;
        this.d = str;
        this.e = i;
        this.f = str2;
    }

    /* JADX WARN: Code duplicated, block: B:62:0x01f2 */
    /* JADX WARN: Multi-variable type inference failed */
    public final void a(y05 y05Var) {
        byte b;
        int i;
        int i2;
        char c;
        int i3;
        char c2;
        int i4;
        int i5;
        int i6;
        this.h.getClass();
        String str = sq7.a;
        while (y05Var.a() > 0) {
            int i7 = this.j;
            byte b2 = -1;
            y05 y05Var2 = this.c;
            int i8 = 3;
            be0 be0Var = this.b;
            int i9 = 0;
            int i10 = 4;
            int i11 = 1;
            if (i7 == 0) {
                byte[] bArr = y05Var.a;
                int i12 = y05Var.b;
                int i13 = y05Var.c;
                while (true) {
                    if (i12 < i13) {
                        int i14 = i12 + 1;
                        int i15 = i8;
                        byte b3 = bArr[i12];
                        int i16 = b3 & 255;
                        if (this.l == 512 && (((65280 | (((byte) i16) & 255 ? 1 : 0) ? 1 : 0) & 65526) ? 1 : 0) == 65520) {
                            if (!this.n) {
                                int i17 = i12 - 1;
                                y05Var.N(i12);
                                byte[] bArr2 = be0Var.b;
                                if (y05Var.a() < i11) {
                                    b = -1;
                                } else {
                                    y05Var.k(bArr2, i9, i11);
                                    be0Var.q(i10);
                                    int i18 = be0Var.i(i11);
                                    int i19 = this.o;
                                    if (i19 == -1 || i18 == i19) {
                                        if (this.p != -1) {
                                            byte[] bArr3 = be0Var.b;
                                            if (y05Var.a() >= i11) {
                                                y05Var.k(bArr3, i9, i11);
                                                be0Var.q(2);
                                                i4 = 4;
                                                if (be0Var.i(4) != this.p) {
                                                    b = -1;
                                                } else {
                                                    y05Var.N(i14);
                                                }
                                            }
                                        } else {
                                            i4 = 4;
                                        }
                                        byte[] bArr4 = be0Var.b;
                                        if (y05Var.a() >= i4) {
                                            y05Var.k(bArr4, i9, i4);
                                            be0Var.q(14);
                                            int i20 = be0Var.i(13);
                                            if (i20 < 7) {
                                                b = -1;
                                            } else {
                                                byte[] bArr5 = y05Var.a;
                                                int i21 = y05Var.c;
                                                int i22 = i17 + i20;
                                                if (i22 < i21) {
                                                    byte b4 = bArr5[i22];
                                                    b = -1;
                                                    if (b4 == -1) {
                                                        int i23 = i22 + 1;
                                                        if (i23 != i21) {
                                                            byte b5 = bArr5[i23];
                                                            if ((((65280 | (b5 & 255 ? 1 : 0) ? 1 : 0) & 65526) ? 1 : 0) == 65520 && ((b5 & 8) >> 3) == i18) {
                                                            }
                                                        }
                                                    } else if (b4 == 73 && ((i5 = i22 + 1) == i21 || (bArr5[i5] == 68 && ((i6 = i22 + 2) == i21 || bArr5[i6] == 51)))) {
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        b = -1;
                                    }
                                }
                                i = 1;
                            }
                            this.q = (b3 & 8) >> 3;
                            this.m = ((b3 & 1) ? 1 : 0) == 0;
                            if (this.n) {
                                this.j = i15;
                                this.k = 0;
                            } else {
                                this.j = 1;
                                this.k = 0;
                            }
                            y05Var.N(i14);
                        } else {
                            b = b2;
                            i = i11;
                        }
                        int i24 = this.l;
                        int i25 = i16 | i24;
                        if (i25 == 329) {
                            i2 = 3;
                            c = 256;
                            i3 = 0;
                            c2 = 2;
                            this.l = 768;
                        } else if (i25 == 511) {
                            i2 = 3;
                            c = 256;
                            i3 = 0;
                            c2 = 2;
                            this.l = 512;
                        } else if (i25 == 836) {
                            i2 = 3;
                            c = 256;
                            i3 = 0;
                            c2 = 2;
                            this.l = 1024;
                        } else if (i25 != 1075) {
                            c = 256;
                            if (i24 != 256) {
                                this.l = 256;
                                i2 = 3;
                                i3 = 0;
                                c2 = 2;
                            } else {
                                i2 = 3;
                                i3 = 0;
                                c2 = 2;
                            }
                            i11 = i;
                            b2 = b;
                            i10 = 4;
                            i9 = i3;
                            i8 = i2;
                        } else {
                            this.j = 2;
                            this.k = 3;
                            this.t = 0;
                            y05Var2.N(0);
                            y05Var.N(i14);
                        }
                        i12 = i14;
                        i11 = i;
                        b2 = b;
                        i10 = 4;
                        i9 = i3;
                        i8 = i2;
                    } else {
                        y05Var.N(i12);
                    }
                }
            } else if (i7 != 1) {
                if (i7 == 2) {
                    byte[] bArr6 = y05Var2.a;
                    int iMin = Math.min(y05Var.a(), 10 - this.k);
                    y05Var.k(bArr6, this.k, iMin);
                    int i26 = this.k + iMin;
                    this.k = i26;
                    if (i26 == 10) {
                        this.i.e(10, y05Var2);
                        y05Var2.N(6);
                        pd7 pd7Var = this.i;
                        int iZ = y05Var2.z() + 10;
                        this.j = 4;
                        this.k = 10;
                        this.v = pd7Var;
                        this.w = 0L;
                        this.t = iZ;
                    }
                } else if (i7 == 3) {
                    int i27 = this.m ? 7 : 5;
                    byte[] bArr7 = be0Var.b;
                    int iMin2 = Math.min(y05Var.a(), i27 - this.k);
                    y05Var.k(bArr7, this.k, iMin2);
                    int i28 = this.k + iMin2;
                    this.k = i28;
                    if (i28 == i27) {
                        be0Var.q(0);
                        if (this.r) {
                            be0Var.t(10);
                        } else {
                            int i29 = be0Var.i(2) + 1;
                            if (i29 != 2) {
                                q40.I("AdtsReader", "Detected audio object type: " + i29 + ", but assuming AAC LC.");
                                i29 = 2;
                            }
                            be0Var.t(5);
                            byte[] bArrF = q40.f(i29, this.p, be0Var.i(3));
                            u0 u0VarZ = q40.z(new be0(bArrF, 2), false);
                            te2 te2Var = new te2();
                            te2Var.a = this.g;
                            te2Var.l = je4.p(this.f);
                            te2Var.m = je4.p("audio/mp4a-latm");
                            te2Var.j = u0VarZ.a;
                            te2Var.E = u0VarZ.c;
                            te2Var.F = u0VarZ.b;
                            te2Var.p = Collections.singletonList(bArrF);
                            te2Var.d = this.d;
                            te2Var.f = this.e;
                            ue2 ue2Var = new ue2(te2Var);
                            this.s = 1024000000 / ((long) ue2Var.G);
                            this.h.g(ue2Var);
                            this.r = true;
                        }
                        be0Var.t(4);
                        int i30 = be0Var.i(13);
                        int i31 = i30 - 7;
                        if (this.m) {
                            i31 = i30 - 9;
                        }
                        pd7 pd7Var2 = this.h;
                        long j = this.s;
                        this.j = 4;
                        this.k = 0;
                        this.v = pd7Var2;
                        this.w = j;
                        this.t = i31;
                    }
                } else {
                    if (i7 != 4) {
                        a2.f();
                        return;
                    }
                    int iMin3 = Math.min(y05Var.a(), this.t - this.k);
                    this.v.e(iMin3, y05Var);
                    int i32 = this.k + iMin3;
                    this.k = i32;
                    if (i32 == this.t) {
                        t78.s(this.u != -9223372036854775807L);
                        this.v.a(this.u, 1, this.t, 0, null);
                        this.u += this.w;
                        this.j = 0;
                        this.k = 0;
                        this.l = 256;
                    }
                }
            } else if (y05Var.a() != 0) {
                be0Var.b[0] = y05Var.a[y05Var.b];
                be0Var.q(2);
                int i33 = be0Var.i(4);
                int i34 = this.p;
                if (i34 == -1 || i33 == i34) {
                    if (!this.n) {
                        this.n = true;
                        this.o = this.q;
                        this.p = i33;
                    }
                    this.j = 3;
                    this.k = 0;
                } else {
                    this.n = false;
                    this.j = 0;
                    this.k = 0;
                    this.l = 256;
                }
            }
        }
    }

    public final void b() {
        this.u = -9223372036854775807L;
        this.n = false;
        this.j = 0;
        this.k = 0;
        this.l = 256;
    }

    public final void c(c12 c12Var, yt5 yt5Var) {
        yt5Var.a();
        yt5Var.b();
        this.g = (String) yt5Var.b;
        yt5Var.b();
        pd7 pd7VarU = c12Var.u(yt5Var.e, 1);
        this.h = pd7VarU;
        this.v = pd7VarU;
        if (!this.a) {
            this.i = new ii1();
            return;
        }
        yt5Var.a();
        yt5Var.b();
        pd7 pd7VarU2 = c12Var.u(yt5Var.e, 5);
        this.i = pd7VarU2;
        te2 te2Var = new te2();
        yt5Var.b();
        te2Var.a = (String) yt5Var.b;
        te2Var.l = je4.p(this.f);
        te2Var.m = je4.p("application/id3");
        d37.m(te2Var, pd7VarU2);
    }

    public final void e(int i, long j) {
        this.u = j;
    }

    public final void d(boolean z) {
    }
}
