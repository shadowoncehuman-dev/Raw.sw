package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class qh6 implements jg7 {
    public final ph6 a;
    public final y05 b = new y05(32);
    public int c;
    public int d;
    public boolean e;
    public boolean f;

    public qh6(ph6 ph6Var) {
        this.a = ph6Var;
    }

    public final void a(int i, y05 y05Var) {
        int iA;
        boolean z = (i & 1) != 0;
        if (z) {
            iA = y05Var.b + y05Var.A();
        } else {
            iA = -1;
        }
        if (this.f) {
            if (!z) {
                return;
            }
            this.f = false;
            y05Var.N(iA);
            this.d = 0;
        }
        while (y05Var.a() > 0) {
            int i2 = this.d;
            y05 y05Var2 = this.b;
            if (i2 < 3) {
                if (i2 == 0) {
                    int iA2 = y05Var.A();
                    y05Var.N(y05Var.b - 1);
                    if (iA2 == 255) {
                        this.f = true;
                        return;
                    }
                }
                int iMin = Math.min(y05Var.a(), 3 - this.d);
                y05Var.k(y05Var2.a, this.d, iMin);
                int i3 = this.d + iMin;
                this.d = i3;
                if (i3 == 3) {
                    y05Var2.N(0);
                    y05Var2.M(3);
                    y05Var2.O(1);
                    int iA3 = y05Var2.A();
                    int iA4 = y05Var2.A();
                    this.e = (iA3 & 128) != 0;
                    int i4 = (((iA3 & 15) << 8) | iA4) + 3;
                    this.c = i4;
                    byte[] bArr = y05Var2.a;
                    if (bArr.length < i4) {
                        y05Var2.c(Math.min(4098, Math.max(i4, bArr.length * 2)));
                    }
                }
            } else {
                int iMin2 = Math.min(y05Var.a(), this.c - this.d);
                y05Var.k(y05Var2.a, this.d, iMin2);
                int i5 = this.d + iMin2;
                this.d = i5;
                int i6 = this.c;
                if (i5 != i6) {
                    continue;
                } else {
                    if (!this.e) {
                        y05Var2.M(i6);
                    } else {
                        if (sq7.o(0, i6, -1, y05Var2.a) != 0) {
                            this.f = true;
                            return;
                        }
                        y05Var2.M(this.c - 4);
                    }
                    y05Var2.N(0);
                    this.a.a(y05Var2);
                    this.d = 0;
                }
            }
        }
    }

    public final void b() {
        this.f = true;
    }

    public final void c(qb7 qb7Var, c12 c12Var, yt5 yt5Var) {
        this.a.c(qb7Var, c12Var, yt5Var);
        this.f = true;
    }
}
