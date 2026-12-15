package defpackage;

import io.sentry.a2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class wr2 implements a12 {
    public c12 b;
    public b12 c;
    public eg0 d;
    public yg4 e;
    public int g;
    public long h;
    public int i;
    public final y05 a = new y05(16);
    public long j = -1L;
    public int f = 0;

    public final void a() {
        yg4 yg4Var = this.e;
        if (yg4Var != null) {
            yg4Var.getClass();
            this.e = null;
        }
    }

    public final int b(b12 b12Var, ka2 ka2Var) throws b15 {
        while (true) {
            int i = this.f;
            if (i == 0) {
                int i2 = this.i;
                y05 y05Var = this.a;
                if (i2 == 0) {
                    if (!b12Var.d(y05Var.a, 0, 8, true)) {
                        c12 c12Var = this.b;
                        c12Var.getClass();
                        c12Var.o();
                        this.b.v(new tu(-9223372036854775807L));
                        this.f = 4;
                        return -1;
                    }
                    this.i = 8;
                    y05Var.N(0);
                    this.h = y05Var.C();
                    this.g = y05Var.m();
                }
                if (this.h == 1) {
                    b12Var.readFully(y05Var.a, 8, 8);
                    this.i += 8;
                    this.h = y05Var.G();
                }
                if (this.g == 1836086884) {
                    long position = b12Var.getPosition();
                    this.j = position;
                    long j = this.i;
                    ng4 ng4Var = new ng4(0L, position - j, -9223372036854775807L, position, this.h - j);
                    c12 c12Var2 = this.b;
                    c12Var2.getClass();
                    pd7 pd7VarU = c12Var2.u(1024, 4);
                    te2 te2Var = new te2();
                    te2Var.l = je4.p("image/heic");
                    te2Var.k = new jd4(new fd4[]{ng4Var});
                    d37.m(te2Var, pd7VarU);
                    this.f = 2;
                } else {
                    this.f = 1;
                }
            } else if (i == 1) {
                b12Var.t((int) (this.h - ((long) this.i)));
                this.i = 0;
                this.f = 0;
            } else {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            return -1;
                        }
                        a2.f();
                        return 0;
                    }
                    if (this.d == null || b12Var != this.c) {
                        this.c = b12Var;
                        this.d = new eg0(b12Var, this.j);
                    }
                    yg4 yg4Var = this.e;
                    yg4Var.getClass();
                    int iB = yg4Var.b(this.d, ka2Var);
                    if (iB == 1) {
                        ka2Var.b += this.j;
                    }
                    return iB;
                }
                if (this.e == null) {
                    this.e = new yg4(t27.n, 8);
                }
                eg0 eg0Var = new eg0(b12Var, this.j);
                this.d = eg0Var;
                if (this.e.c(eg0Var)) {
                    yg4 yg4Var2 = this.e;
                    long j2 = this.j;
                    c12 c12Var3 = this.b;
                    c12Var3.getClass();
                    yg4Var2.f(new eg0(j2, c12Var3, 6));
                    this.f = 3;
                } else {
                    c12 c12Var4 = this.b;
                    c12Var4.getClass();
                    c12Var4.o();
                    this.b.v(new tu(-9223372036854775807L));
                    this.f = 4;
                }
            }
        }
    }

    public final boolean c(b12 b12Var) {
        return t73.I((q81) b12Var, true);
    }

    public final void d(long j, long j2) {
        if (j != 0) {
            if (this.f == 3) {
                yg4 yg4Var = this.e;
                yg4Var.getClass();
                yg4Var.d(j, j2);
                return;
            }
            return;
        }
        this.f = 0;
        this.i = 0;
        this.j = -1L;
        if (this.e != null) {
            this.e = null;
        }
    }

    public final void f(c12 c12Var) {
        this.b = c12Var;
    }
}
