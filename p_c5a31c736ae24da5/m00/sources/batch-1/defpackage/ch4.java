package defpackage;

import io.sentry.a2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ch4 implements rp1 {
    public final y05 a;
    public final dh4 b;
    public final String c;
    public final int d;
    public final String e;
    public pd7 f;
    public String g;
    public int h = 0;
    public int i;
    public boolean j;
    public boolean k;
    public long l;
    public int m;
    public long n;

    public ch4(String str, int i, String str2) {
        y05 y05Var = new y05(4);
        this.a = y05Var;
        y05Var.a[0] = -1;
        this.b = new dh4();
        this.n = -9223372036854775807L;
        this.c = str;
        this.d = i;
        this.e = str2;
    }

    @Override // defpackage.rp1
    public final void a(y05 y05Var) {
        this.f.getClass();
        while (y05Var.a() > 0) {
            int i = this.h;
            y05 y05Var2 = this.a;
            if (i == 0) {
                byte[] bArr = y05Var.a;
                int i2 = y05Var.b;
                int i3 = y05Var.c;
                while (true) {
                    if (i2 >= i3) {
                        y05Var.N(i3);
                        break;
                    }
                    byte b = bArr[i2];
                    boolean z = (b & 255) == 255;
                    boolean z2 = this.k && (b & 224) == 224;
                    this.k = z;
                    if (z2) {
                        y05Var.N(i2 + 1);
                        this.k = false;
                        y05Var2.a[1] = bArr[i2];
                        this.i = 2;
                        this.h = 1;
                        break;
                    }
                    i2++;
                }
            } else if (i == 1) {
                int iMin = Math.min(y05Var.a(), 4 - this.i);
                y05Var.k(y05Var2.a, this.i, iMin);
                int i4 = this.i + iMin;
                this.i = i4;
                if (i4 >= 4) {
                    y05Var2.N(0);
                    int iM = y05Var2.m();
                    dh4 dh4Var = this.b;
                    if (dh4Var.a(iM)) {
                        this.m = dh4Var.b;
                        if (!this.j) {
                            this.l = (((long) dh4Var.f) * 1000000) / ((long) dh4Var.c);
                            te2 te2Var = new te2();
                            te2Var.a = this.g;
                            te2Var.l = je4.p(this.e);
                            te2Var.m = je4.p((String) dh4Var.g);
                            te2Var.n = 4096;
                            te2Var.E = dh4Var.d;
                            te2Var.F = dh4Var.c;
                            te2Var.d = this.c;
                            te2Var.f = this.d;
                            this.f.g(new ue2(te2Var));
                            this.j = true;
                        }
                        y05Var2.N(0);
                        this.f.e(4, y05Var2);
                        this.h = 2;
                    } else {
                        this.i = 0;
                        this.h = 1;
                    }
                }
            } else {
                if (i != 2) {
                    a2.f();
                    return;
                }
                int iMin2 = Math.min(y05Var.a(), this.m - this.i);
                this.f.e(iMin2, y05Var);
                int i5 = this.i + iMin2;
                this.i = i5;
                if (i5 >= this.m) {
                    t78.s(this.n != -9223372036854775807L);
                    this.f.a(this.n, 1, this.m, 0, null);
                    this.n += this.l;
                    this.i = 0;
                    this.h = 0;
                }
            }
        }
    }

    @Override // defpackage.rp1
    public final void b() {
        this.h = 0;
        this.i = 0;
        this.k = false;
        this.n = -9223372036854775807L;
    }

    @Override // defpackage.rp1
    public final void c(c12 c12Var, yt5 yt5Var) {
        yt5Var.a();
        yt5Var.b();
        this.g = (String) yt5Var.b;
        yt5Var.b();
        this.f = c12Var.u(yt5Var.e, 1);
    }

    @Override // defpackage.rp1
    public final void e(int i, long j) {
        this.n = j;
    }

    @Override // defpackage.rp1
    public final void d(boolean z) {
    }
}
