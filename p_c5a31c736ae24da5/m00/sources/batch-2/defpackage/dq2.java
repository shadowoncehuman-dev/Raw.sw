package defpackage;

import android.util.Pair;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class dq2 implements rp1 {
    public static final double[] r = {23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};
    public String a;
    public pd7 b;
    public final ri6 c;
    public final String d;
    public final y05 e;
    public final by1 f;
    public final boolean[] g = new boolean[4];
    public final cq2 h;
    public long i;
    public boolean j;
    public boolean k;
    public long l;
    public long m;
    public long n;
    public long o;
    public boolean p;
    public boolean q;

    public dq2(ri6 ri6Var, String str) {
        this.c = ri6Var;
        this.d = str;
        cq2 cq2Var = new cq2();
        cq2Var.d = new byte[128];
        this.h = cq2Var;
        if (ri6Var != null) {
            this.f = new by1(178);
            this.e = new y05();
        } else {
            this.f = null;
            this.e = null;
        }
        this.m = -9223372036854775807L;
        this.o = -9223372036854775807L;
    }

    /* JADX WARN: Code duplicated, block: B:45:0x0123 */
    /* JADX WARN: Code duplicated, block: B:64:0x0195 */
    /* JADX WARN: Code duplicated, block: B:79:0x01ce */
    public final void a(y05 y05Var) {
        cq2 cq2Var;
        by1 by1Var;
        int i;
        boolean z;
        boolean z2;
        boolean z3;
        int i2;
        float f;
        int i3;
        float f2;
        int i4;
        long j;
        this.b.getClass();
        int i5 = y05Var.b;
        int i6 = y05Var.c;
        byte[] bArr = y05Var.a;
        this.i += (long) y05Var.a();
        this.b.e(y05Var.a(), y05Var);
        while (true) {
            int iL = ej2.l(bArr, i5, i6, this.g);
            cq2Var = this.h;
            by1Var = this.f;
            if (iL == i6) {
                break;
            }
            int i7 = iL + 3;
            int i8 = y05Var.a[i7] & 255;
            int i9 = iL - i5;
            if (this.k) {
                i = i6;
            } else {
                if (i9 > 0) {
                    cq2Var.a(bArr, i5, iL);
                }
                int i10 = i9 < 0 ? -i9 : 0;
                if (cq2Var.a) {
                    int i11 = cq2Var.b - i10;
                    cq2Var.b = i11;
                    if (cq2Var.c == 0 && i8 == 181) {
                        cq2Var.c = i11;
                        i = i6;
                    } else {
                        cq2Var.a = false;
                        String str = this.a;
                        str.getClass();
                        byte[] bArrCopyOf = Arrays.copyOf(cq2Var.d, cq2Var.b);
                        int i12 = bArrCopyOf[4] & 255;
                        byte b = bArrCopyOf[5];
                        i = i6;
                        int i13 = ((b & 255) >> 4) | (i12 << 4);
                        int i14 = (bArrCopyOf[6] & 255) | ((b & 15) << 8);
                        int i15 = (bArrCopyOf[7] & 240) >> 4;
                        if (i15 == 2) {
                            f = i14 * 4;
                            i3 = i13 * 3;
                        } else if (i15 != 3) {
                            if (i15 != 4) {
                                f2 = 1.0f;
                            } else {
                                f = i14 * 121;
                                i3 = i13 * 100;
                            }
                            te2 te2Var = new te2();
                            te2Var.a = str;
                            te2Var.l = je4.p(this.d);
                            te2Var.m = je4.p("video/mpeg2");
                            te2Var.t = i13;
                            te2Var.u = i14;
                            te2Var.z = f2;
                            te2Var.p = Collections.singletonList(bArrCopyOf);
                            ue2 ue2Var = new ue2(te2Var);
                            i4 = (bArrCopyOf[7] & 15) - 1;
                            if (i4 >= 0 || i4 >= 8) {
                                j = 0;
                            } else {
                                double d = r[i4];
                                byte b2 = bArrCopyOf[cq2Var.c + 9];
                                int i16 = (b2 & 96) >> 5;
                                int i17 = b2 & 31;
                                if (i16 != i17) {
                                    d = ((((double) i16) + 1.0d) / ((double) (i17 + 1))) * d;
                                }
                                j = (long) (1000000.0d / d);
                            }
                            Pair pairCreate = Pair.create(ue2Var, Long.valueOf(j));
                            this.b.g((ue2) pairCreate.first);
                            this.l = ((Long) pairCreate.second).longValue();
                            this.k = true;
                        } else {
                            f = i14 * 16;
                            i3 = i13 * 9;
                        }
                        f2 = f / i3;
                        te2 te2Var2 = new te2();
                        te2Var2.a = str;
                        te2Var2.l = je4.p(this.d);
                        te2Var2.m = je4.p("video/mpeg2");
                        te2Var2.t = i13;
                        te2Var2.u = i14;
                        te2Var2.z = f2;
                        te2Var2.p = Collections.singletonList(bArrCopyOf);
                        ue2 ue2Var2 = new ue2(te2Var2);
                        i4 = (bArrCopyOf[7] & 15) - 1;
                        if (i4 >= 0) {
                            j = 0;
                        } else {
                            j = 0;
                        }
                        Pair pairCreate2 = Pair.create(ue2Var2, Long.valueOf(j));
                        this.b.g((ue2) pairCreate2.first);
                        this.l = ((Long) pairCreate2.second).longValue();
                        this.k = true;
                    }
                } else {
                    i = i6;
                    if (i8 == 179) {
                        cq2Var.a = true;
                    }
                }
                cq2Var.a(cq2.e, 0, 3);
            }
            if (by1Var == null) {
                z = true;
            } else {
                if (i9 > 0) {
                    by1Var.a(bArr, i5, iL);
                    i2 = 0;
                } else {
                    i2 = -i9;
                }
                if (by1Var.d(i2)) {
                    int iN = ej2.N((byte[]) by1Var.f, by1Var.c);
                    String str2 = sq7.a;
                    byte[] bArr2 = (byte[]) by1Var.f;
                    y05 y05Var2 = this.e;
                    y05Var2.L(bArr2, iN);
                    this.c.a(this.o, y05Var2);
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
            if (i8 == 0 || i8 == 179) {
                int i18 = i - iL;
                if (this.q && this.k) {
                    long j2 = this.o;
                    if (j2 != -9223372036854775807L) {
                        this.b.a(j2, this.p ? 1 : 0, ((int) (this.i - this.n)) - i18, i18, null);
                    }
                }
                if (!this.j || this.q) {
                    this.n = this.i - ((long) i18);
                    long j3 = this.m;
                    if (j3 == -9223372036854775807) {
                        long j4 = this.o;
                        j3 = j4 != -9223372036854775807 ? j4 + this.l : -9223372036854775807L;
                    }
                    this.o = j3;
                    z2 = false;
                    this.p = false;
                    this.m = -9223372036854775807L;
                    z3 = true;
                    this.j = true;
                } else {
                    z3 = true;
                    z2 = false;
                }
                this.q = i8 == 0 ? z3 : z2;
            } else if (i8 == 184) {
                this.p = z;
            }
            i5 = i7;
            i6 = i;
        }
        if (!this.k) {
            cq2Var.a(bArr, i5, i6);
        }
        if (by1Var != null) {
            by1Var.a(bArr, i5, i6);
        }
    }

    public final void b() {
        ej2.f(this.g);
        cq2 cq2Var = this.h;
        cq2Var.a = false;
        cq2Var.b = 0;
        cq2Var.c = 0;
        by1 by1Var = this.f;
        if (by1Var != null) {
            by1Var.f();
        }
        this.i = 0L;
        this.j = false;
        this.m = -9223372036854775807L;
        this.o = -9223372036854775807L;
    }

    public final void c(c12 c12Var, yt5 yt5Var) {
        yt5Var.a();
        yt5Var.b();
        this.a = (String) yt5Var.b;
        yt5Var.b();
        this.b = c12Var.u(yt5Var.e, 2);
        ri6 ri6Var = this.c;
        if (ri6Var != null) {
            ri6Var.b(c12Var, yt5Var);
        }
    }

    public final void d(boolean z) {
        this.b.getClass();
        if (z) {
            boolean z2 = this.p;
            this.b.a(this.o, z2 ? 1 : 0, (int) (this.i - this.n), 0, null);
        }
    }

    public final void e(int i, long j) {
        this.m = j;
    }
}
