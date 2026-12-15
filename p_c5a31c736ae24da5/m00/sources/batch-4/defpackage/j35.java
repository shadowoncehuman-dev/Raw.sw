package defpackage;

import io.sentry.a2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class j35 implements jg7 {
    public final rp1 a;
    public final be0 b = new be0(new byte[10], 10);
    public int c = 0;
    public int d;
    public qb7 e;
    public boolean f;
    public boolean g;
    public boolean h;
    public int i;
    public int j;
    public boolean k;
    public long l;

    public j35(rp1 rp1Var) {
        this.a = rp1Var;
    }

    @Override // defpackage.jg7
    public final void a(int i, y05 y05Var) {
        this.e.getClass();
        int i2 = i & 1;
        int i3 = -1;
        int i4 = 2;
        rp1 rp1Var = this.a;
        if (i2 != 0) {
            int i5 = this.c;
            if (i5 != 0 && i5 != 1) {
                if (i5 == 2) {
                    q40.I("PesReader", "Unexpected start indicator reading extended header");
                } else {
                    if (i5 != 3) {
                        a2.f();
                        return;
                    }
                    if (this.j != -1) {
                        q40.I("PesReader", "Unexpected start indicator: expected " + this.j + " more bytes");
                    }
                    rp1Var.d(y05Var.c == 0);
                }
            }
            this.c = 1;
            this.d = 0;
        }
        int i6 = i;
        while (y05Var.a() > 0) {
            int i7 = this.c;
            if (i7 != 0) {
                be0 be0Var = this.b;
                if (i7 != 1) {
                    if (i7 == i4) {
                        if (d(y05Var, be0Var.b, Math.min(10, this.i)) && d(y05Var, null, this.i)) {
                            be0Var.q(0);
                            this.l = -9223372036854775807L;
                            if (this.f) {
                                be0Var.t(4);
                                long jI = ((long) be0Var.i(3)) << 30;
                                be0Var.t(1);
                                long jI2 = ((long) (be0Var.i(15) << 15)) | jI;
                                be0Var.t(1);
                                long jI3 = jI2 | ((long) be0Var.i(15));
                                be0Var.t(1);
                                if (!this.h && this.g) {
                                    be0Var.t(4);
                                    long jI4 = ((long) be0Var.i(3)) << 30;
                                    be0Var.t(1);
                                    long jI5 = jI4 | ((long) (be0Var.i(15) << 15));
                                    be0Var.t(1);
                                    long jI6 = jI5 | ((long) be0Var.i(15));
                                    be0Var.t(1);
                                    this.e.b(jI6);
                                    this.h = true;
                                }
                                this.l = this.e.b(jI3);
                            }
                            i6 |= this.k ? 4 : 0;
                            rp1Var.e(i6, this.l);
                            this.c = 3;
                            this.d = 0;
                        }
                    } else {
                        if (i7 != 3) {
                            a2.f();
                            return;
                        }
                        int iA = y05Var.a();
                        int i8 = this.j;
                        int i9 = i8 == i3 ? 0 : iA - i8;
                        if (i9 > 0) {
                            iA -= i9;
                            y05Var.M(y05Var.b + iA);
                        }
                        rp1Var.a(y05Var);
                        int i10 = this.j;
                        if (i10 != i3) {
                            int i11 = i10 - iA;
                            this.j = i11;
                            if (i11 == 0) {
                                rp1Var.d(false);
                                this.c = 1;
                                this.d = 0;
                            }
                        }
                    }
                } else if (d(y05Var, be0Var.b, 9)) {
                    this.c = e() ? 2 : 0;
                    this.d = 0;
                }
            } else {
                y05Var.O(y05Var.a());
            }
            i3 = -1;
            i4 = 2;
        }
    }

    @Override // defpackage.jg7
    public final void b() {
        this.c = 0;
        this.d = 0;
        this.h = false;
        this.a.b();
    }

    @Override // defpackage.jg7
    public final void c(qb7 qb7Var, c12 c12Var, yt5 yt5Var) {
        this.e = qb7Var;
        this.a.c(c12Var, yt5Var);
    }

    public final boolean d(y05 y05Var, byte[] bArr, int i) {
        int iMin = Math.min(y05Var.a(), i - this.d);
        if (iMin <= 0) {
            return true;
        }
        if (bArr == null) {
            y05Var.O(iMin);
        } else {
            y05Var.k(bArr, this.d, iMin);
        }
        int i2 = this.d + iMin;
        this.d = i2;
        return i2 == i;
    }

    public final boolean e() {
        be0 be0Var = this.b;
        be0Var.q(0);
        int i = be0Var.i(24);
        if (i != 1) {
            bv0.t("Unexpected start code prefix: ", i, "PesReader");
            this.j = -1;
            return false;
        }
        be0Var.t(8);
        int i2 = be0Var.i(16);
        be0Var.t(5);
        this.k = be0Var.h();
        be0Var.t(2);
        this.f = be0Var.h();
        this.g = be0Var.h();
        be0Var.t(6);
        int i3 = be0Var.i(8);
        this.i = i3;
        if (i2 == 0) {
            this.j = -1;
            return true;
        }
        int i4 = (i2 - 3) - i3;
        this.j = i4;
        if (i4 < 0) {
            q40.I("PesReader", "Found negative packet payload size: " + this.j);
            this.j = -1;
        }
        return true;
    }
}
