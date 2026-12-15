package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ws6 {
    public final int a;
    public final int b;
    public final float c;
    public final float d;
    public final float e;
    public final int f;
    public final int g;
    public final int h;
    public final vs6 i;
    public int j;
    public int k;
    public int l;
    public int m;
    public int n;
    public int o;
    public int p;
    public double q;

    public ws6(int i, int i2, float f, float f2, int i3, boolean z) {
        this.a = i;
        this.b = i2;
        this.c = f;
        this.d = f2;
        this.e = i / i3;
        this.f = i / 400;
        int i4 = i / 65;
        this.g = i4;
        this.h = i4 * 2;
        this.i = z ? new us6(this) : new vl6(this);
    }

    public final void a(int i, int i2) {
        vs6 vs6Var = this.i;
        vs6Var.h(i2);
        Object objE = vs6Var.e();
        int i3 = this.b;
        System.arraycopy(objE, i * i3, vs6Var.f(), this.k * i3, i3 * i2);
        this.k += i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b() {
        float f;
        int iQ;
        double d;
        int iRound;
        int iRound2;
        int i;
        int i2;
        long j;
        long j2;
        int i3 = this.k;
        float f2 = this.c;
        float f3 = this.d;
        double d2 = f2 / f3;
        float f4 = this.e * f3;
        int i4 = this.a;
        int i5 = 1;
        vs6 vs6Var = this.i;
        int i6 = this.b;
        if (d2 > 1.0000100135803223d || d2 < 0.9999899864196777d) {
            int i7 = this.j;
            int i8 = this.h;
            if (i7 >= i8) {
                int i9 = 0;
                while (true) {
                    int i10 = this.o;
                    if (i10 > 0) {
                        int iMin = Math.min(i8, i10);
                        a(i9, iMin);
                        this.o -= iMin;
                        i9 += iMin;
                        f = f4;
                        d = d2;
                        i8 = i8;
                    } else {
                        int i11 = i4 > 4000 ? i4 / 4000 : i5;
                        int i12 = this.g;
                        int i13 = this.f;
                        if (i6 == i5 && i11 == i5) {
                            iQ = vs6Var.c(i9, i13, i12);
                            f = f4;
                        } else {
                            vs6Var.b(i9, i11);
                            f = f4;
                            int iQ2 = vs6Var.q(i13 / i11, i12 / i11);
                            if (i11 != i5) {
                                int i14 = iQ2 * i11;
                                int i15 = i11 * 4;
                                int i16 = i14 - i15;
                                int i17 = i14 + i15;
                                if (i16 >= i13) {
                                    i13 = i16;
                                }
                                if (i17 <= i12) {
                                    i12 = i17;
                                }
                                if (i6 == i5) {
                                    iQ = vs6Var.c(i9, i13, i12);
                                } else {
                                    vs6Var.b(i9, i5);
                                    iQ = vs6Var.q(i13, i12);
                                }
                            } else {
                                iQ = iQ2;
                            }
                        }
                        int i18 = vs6Var.i() ? this.p : iQ;
                        vs6Var.d();
                        this.p = iQ;
                        double d3 = this.q;
                        if (d2 > 1.0d) {
                            if (d2 >= 2.0d) {
                                double d4 = (((double) i18) / (d2 - 1.0d)) + d3;
                                iRound2 = (int) Math.round(d4);
                                d = d2;
                                this.q = d4 - ((double) iRound2);
                                vs6Var = vs6Var;
                            } else {
                                d = d2;
                                double d5 = (((2.0d - d) * ((double) i18)) / (d - 1.0d)) + d3;
                                int iRound3 = (int) Math.round(d5);
                                this.o = iRound3;
                                this.q = d5 - ((double) iRound3);
                                iRound2 = i18;
                            }
                            vs6Var.h(iRound2);
                            int i19 = i8;
                            int i20 = iRound2;
                            vs6Var.k(i20, this.b, this.k, i9, i9 + i18);
                            this.k += i20;
                            i9 = i18 + i20 + i9;
                            i8 = i19;
                        } else {
                            d = d2;
                            if (d < 0.5d) {
                                double d6 = ((((double) i18) * d) / (1.0d - d)) + d3;
                                iRound = (int) Math.round(d6);
                                this.q = d6 - ((double) iRound);
                            } else {
                                double d7 = ((((2.0d * d) - 1.0d) * ((double) i18)) / (1.0d - d)) + d3;
                                int iRound4 = (int) Math.round(d7);
                                this.o = iRound4;
                                this.q = d7 - ((double) iRound4);
                                iRound = i18;
                            }
                            int i21 = i18 + iRound;
                            vs6Var.h(i21);
                            System.arraycopy(vs6Var.e(), i9 * i6, vs6Var.f(), this.k * i6, i18 * i6);
                            int i22 = i9;
                            vs6Var.k(iRound, this.b, this.k + i18, i18 + i9, i22);
                            this.k += i21;
                            i9 = i22 + iRound;
                        }
                    }
                    if (i9 + i8 > i7) {
                        break;
                    }
                    i8 = i8;
                    f4 = f;
                    i5 = i5;
                    d2 = d;
                }
                int i23 = this.j - i9;
                System.arraycopy(vs6Var.e(), i9 * i6, vs6Var.e(), 0, i23 * i6);
                this.j = i23;
            }
            if (f != 1.0f || this.k == i3) {
            }
            long j3 = (long) (i4 / f);
            long j4 = i4;
            while (j3 != 0 && j4 != 0 && j3 % 2 == 0 && j4 % 2 == 0) {
                j3 /= 2;
                j4 /= 2;
            }
            int i24 = this.k - i3;
            vs6Var.m(i24);
            System.arraycopy(vs6Var.f(), i3 * i6, vs6Var.j(), this.l * i6, i24 * i6);
            this.k = i3;
            this.l += i24;
            int i25 = 0;
            while (true) {
                i = this.l - 1;
                if (i25 >= i) {
                    break;
                }
                while (true) {
                    i2 = this.m + 1;
                    j = i2;
                    long j5 = j * j3;
                    j2 = this.n;
                    if (j5 <= j2 * j4) {
                        break;
                    }
                    int i26 = i5;
                    vs6Var.h(i26);
                    vs6Var.g(j4, j3, i25);
                    this.n += i26;
                    this.k += i26;
                }
                int i27 = i5;
                this.m = i2;
                if (j == j4) {
                    this.m = 0;
                    t78.s(j2 == j3 ? i27 : 0);
                    this.n = 0;
                }
                i25++;
                i5 = i27;
            }
            if (i == 0) {
                return;
            }
            System.arraycopy(vs6Var.j(), i * i6, vs6Var.j(), 0, (this.l - i) * i6);
            this.l -= i;
            return;
        }
        a(0, this.j);
        this.j = 0;
        f = f4;
        i5 = 1;
        if (f != 1.0f) {
        }
    }
}
