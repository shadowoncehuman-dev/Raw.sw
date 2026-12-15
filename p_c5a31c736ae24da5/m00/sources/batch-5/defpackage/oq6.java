package defpackage;

import io.sentry.a2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class oq6 implements a12 {
    public final int a;
    public final int b;
    public final String c;
    public int d;
    public int e;
    public c12 f;
    public pd7 g;

    public oq6(int i, int i2, String str) {
        this.a = i;
        this.b = i2;
        this.c = str;
    }

    public final int b(b12 b12Var, ka2 ka2Var) {
        int i = this.e;
        if (i != 1) {
            if (i == 2) {
                return -1;
            }
            a2.f();
            return 0;
        }
        pd7 pd7Var = this.g;
        pd7Var.getClass();
        int iF = pd7Var.f(b12Var, 1024, true);
        if (iF != -1) {
            this.d += iF;
            return 0;
        }
        this.e = 2;
        this.g.a(0L, 1, this.d, 0, null);
        this.d = 0;
        return 0;
    }

    public final boolean c(b12 b12Var) {
        int i = this.b;
        int i2 = this.a;
        t78.s((i2 == -1 || i == -1) ? false : true);
        y05 y05Var = new y05(i);
        ((q81) b12Var).h(y05Var.a, 0, i, false);
        return y05Var.H() == i2;
    }

    public final void d(long j, long j2) {
        if (j == 0 || this.e == 1) {
            this.e = 1;
            this.d = 0;
        }
    }

    public final void f(c12 c12Var) {
        this.f = c12Var;
        pd7 pd7VarU = c12Var.u(1024, 4);
        this.g = pd7VarU;
        te2 te2Var = new te2();
        String str = this.c;
        te2Var.l = je4.p(str);
        te2Var.m = je4.p(str);
        d37.m(te2Var, pd7VarU);
        this.f.o();
        this.f.v(new uq6());
        this.e = 1;
    }

    public final void a() {
    }
}
