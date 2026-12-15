package defpackage;

import io.sentry.a2;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class gq2 implements rp1 {
    public static final float[] l = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 1.0f};
    public final ri6 a;
    public final y05 b;
    public final boolean[] c = new boolean[4];
    public final eq2 d;
    public final by1 e;
    public fq2 f;
    public long g;
    public String h;
    public pd7 i;
    public boolean j;
    public long k;

    public gq2(ri6 ri6Var) {
        this.a = ri6Var;
        eq2 eq2Var = new eq2();
        eq2Var.e = new byte[128];
        this.d = eq2Var;
        this.k = -9223372036854775807L;
        this.e = new by1(178);
        this.b = new y05();
    }

    /* JADX WARN: Code duplicated, block: B:97:0x0236 */
    public final void a(y05 y05Var) {
        int i;
        int i2;
        boolean z;
        int i3;
        int i4;
        float f;
        this.f.getClass();
        this.i.getClass();
        int i5 = y05Var.b;
        int i6 = y05Var.c;
        byte[] bArr = y05Var.a;
        this.g += (long) y05Var.a();
        this.i.e(y05Var.a(), y05Var);
        while (true) {
            int iL = ej2.l(bArr, i5, i6, this.c);
            eq2 eq2Var = this.d;
            by1 by1Var = this.e;
            if (iL == i6) {
                if (!this.j) {
                    eq2Var.b(bArr, i5, i6);
                }
                this.f.a(bArr, i5, i6);
                if (by1Var != null) {
                    by1Var.a(bArr, i5, i6);
                    return;
                }
                return;
            }
            int i7 = iL + 3;
            byte b = y05Var.a[i7];
            int i8 = b & 255;
            int i9 = iL - i5;
            if (this.j) {
                i = i6;
                i2 = i7;
            } else {
                if (i9 > 0) {
                    eq2Var.b(bArr, i5, iL);
                }
                int i10 = i9 < 0 ? -i9 : 0;
                int i11 = eq2Var.a;
                if (i11 != 0) {
                    i = i6;
                    if (i11 == 1) {
                        i2 = i7;
                        i4 = 0;
                        if (i8 != 181) {
                            q40.I("H263Reader", "Unexpected start code value");
                            eq2Var.b = false;
                            eq2Var.c = 0;
                            eq2Var.a = 0;
                        } else {
                            eq2Var.a = 2;
                        }
                    } else if (i11 != 2) {
                        i2 = i7;
                        if (i11 != 3) {
                            if (i11 != 4) {
                                a2.f();
                                return;
                            }
                            if (i8 == 179 || i8 == 181) {
                                eq2Var.c -= i10;
                                eq2Var.b = false;
                                pd7 pd7Var = this.i;
                                int i12 = eq2Var.d;
                                String str = this.h;
                                str.getClass();
                                byte[] bArrCopyOf = Arrays.copyOf((byte[]) eq2Var.e, eq2Var.c);
                                be0 be0Var = new be0(bArrCopyOf, bArrCopyOf.length);
                                be0Var.u(i12);
                                be0Var.u(4);
                                be0Var.s();
                                be0Var.t(8);
                                if (be0Var.h()) {
                                    be0Var.t(4);
                                    be0Var.t(3);
                                }
                                int i13 = be0Var.i(4);
                                if (i13 == 15) {
                                    int i14 = be0Var.i(8);
                                    int i15 = be0Var.i(8);
                                    if (i15 == 0) {
                                        q40.I("H263Reader", "Invalid aspect ratio");
                                        f = 1.0f;
                                    } else {
                                        f = i14 / i15;
                                    }
                                } else if (i13 < 7) {
                                    f = l[i13];
                                } else {
                                    q40.I("H263Reader", "Invalid aspect ratio");
                                    f = 1.0f;
                                }
                                if (be0Var.h()) {
                                    be0Var.t(2);
                                    be0Var.t(1);
                                    if (be0Var.h()) {
                                        be0Var.t(15);
                                        be0Var.s();
                                        be0Var.t(15);
                                        be0Var.s();
                                        be0Var.t(15);
                                        be0Var.s();
                                        be0Var.t(3);
                                        be0Var.t(11);
                                        be0Var.s();
                                        be0Var.t(15);
                                        be0Var.s();
                                    }
                                }
                                if (be0Var.i(2) != 0) {
                                    q40.I("H263Reader", "Unhandled video object layer shape");
                                }
                                be0Var.s();
                                int i16 = be0Var.i(16);
                                be0Var.s();
                                if (be0Var.h()) {
                                    if (i16 == 0) {
                                        q40.I("H263Reader", "Invalid vop_increment_time_resolution");
                                    } else {
                                        int i17 = 0;
                                        for (int i18 = i16 - 1; i18 > 0; i18 >>= 1) {
                                            i17++;
                                        }
                                        be0Var.t(i17);
                                    }
                                }
                                be0Var.s();
                                int i19 = be0Var.i(13);
                                be0Var.s();
                                int i20 = be0Var.i(13);
                                be0Var.s();
                                be0Var.s();
                                te2 te2Var = new te2();
                                te2Var.a = str;
                                te2Var.l = je4.p("video/mp2t");
                                te2Var.m = je4.p("video/mp4v-es");
                                te2Var.t = i19;
                                te2Var.u = i20;
                                te2Var.z = f;
                                te2Var.p = Collections.singletonList(bArrCopyOf);
                                d37.m(te2Var, pd7Var);
                                this.j = true;
                            } else {
                                i4 = 0;
                            }
                        } else if ((b & 240) != 32) {
                            q40.I("H263Reader", "Unexpected start code value");
                            i4 = 0;
                            eq2Var.b = false;
                            eq2Var.c = 0;
                            eq2Var.a = 0;
                        } else {
                            i4 = 0;
                            eq2Var.d = eq2Var.c;
                            eq2Var.a = 4;
                        }
                    } else {
                        i2 = i7;
                        i4 = 0;
                        if (i8 > 31) {
                            q40.I("H263Reader", "Unexpected start code value");
                            eq2Var.b = false;
                            eq2Var.c = 0;
                            eq2Var.a = 0;
                        } else {
                            eq2Var.a = 3;
                        }
                    }
                } else {
                    i = i6;
                    i2 = i7;
                    i4 = 0;
                    if (i8 == 176) {
                        eq2Var.a = 1;
                        eq2Var.b = true;
                    }
                }
                eq2Var.b(eq2.f, i4, 3);
            }
            this.f.a(bArr, i5, iL);
            if (by1Var == null) {
                z = true;
            } else {
                if (i9 > 0) {
                    by1Var.a(bArr, i5, iL);
                    i3 = 0;
                } else {
                    i3 = -i9;
                }
                if (by1Var.d(i3)) {
                    int iN = ej2.N((byte[]) by1Var.f, by1Var.c);
                    String str2 = sq7.a;
                    byte[] bArr2 = (byte[]) by1Var.f;
                    y05 y05Var2 = this.b;
                    y05Var2.L(bArr2, iN);
                    this.a.a(this.k, y05Var2);
                }
                if (i8 == 178) {
                    z = true;
                    if (y05Var.a[iL + 2] == 1) {
                        by1Var.g(i8);
                    }
                } else {
                    z = true;
                }
            }
            int i21 = i - iL;
            this.f.b(i21, this.g - ((long) i21), this.j);
            fq2 fq2Var = this.f;
            long j = this.k;
            fq2Var.e = i8;
            fq2Var.d = false;
            fq2Var.b = (i8 == 182 || i8 == 179) ? z : false;
            fq2Var.c = i8 == 182 ? z : false;
            fq2Var.f = 0;
            fq2Var.h = j;
            i6 = i;
            i5 = i2;
        }
    }

    public final void b() {
        ej2.f(this.c);
        eq2 eq2Var = this.d;
        eq2Var.b = false;
        eq2Var.c = 0;
        eq2Var.a = 0;
        fq2 fq2Var = this.f;
        if (fq2Var != null) {
            fq2Var.b = false;
            fq2Var.c = false;
            fq2Var.d = false;
            fq2Var.e = -1;
        }
        by1 by1Var = this.e;
        if (by1Var != null) {
            by1Var.f();
        }
        this.g = 0L;
        this.k = -9223372036854775807L;
    }

    public final void c(c12 c12Var, yt5 yt5Var) {
        yt5Var.a();
        yt5Var.b();
        this.h = (String) yt5Var.b;
        yt5Var.b();
        pd7 pd7VarU = c12Var.u(yt5Var.e, 2);
        this.i = pd7VarU;
        this.f = new fq2(pd7VarU);
        this.a.b(c12Var, yt5Var);
    }

    public final void d(boolean z) {
        this.f.getClass();
        if (z) {
            this.f.b(0, this.g, this.j);
            fq2 fq2Var = this.f;
            fq2Var.b = false;
            fq2Var.c = false;
            fq2Var.d = false;
            fq2Var.e = -1;
        }
    }

    public final void e(int i, long j) {
        this.k = j;
    }
}
