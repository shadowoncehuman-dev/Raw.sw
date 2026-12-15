package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ib7 extends kb7 {
    public final e33 e;
    public final e33 f;
    public final int[] g;
    public final int[] h;

    public ib7(g06 g06Var, g06 g06Var2, int[] iArr) {
        t78.g(g06Var.A == iArr.length);
        this.e = g06Var;
        this.f = g06Var2;
        this.g = iArr;
        this.h = new int[iArr.length];
        for (int i = 0; i < iArr.length; i++) {
            this.h[iArr[i]] = i;
        }
    }

    public final int a(boolean z) {
        if (p()) {
            return -1;
        }
        if (z) {
            return this.g[0];
        }
        return 0;
    }

    public final int b(Object obj) {
        throw new UnsupportedOperationException();
    }

    public final int c(boolean z) {
        if (p()) {
            return -1;
        }
        e33 e33Var = this.e;
        if (!z) {
            return e33Var.size() - 1;
        }
        return this.g[e33Var.size() - 1];
    }

    public final int e(int i, int i2, boolean z) {
        if (i2 == 1) {
            return i;
        }
        if (i == c(z)) {
            if (i2 == 2) {
                return a(z);
            }
            return -1;
        }
        if (!z) {
            return i + 1;
        }
        return this.g[this.h[i] + 1];
    }

    public final hb7 f(int i, hb7 hb7Var, boolean z) {
        hb7 hb7Var2 = (hb7) this.f.get(i);
        hb7Var.h(hb7Var2.a, hb7Var2.b, hb7Var2.c, hb7Var2.d, hb7Var2.e, hb7Var2.g, hb7Var2.f);
        return hb7Var;
    }

    public final int h() {
        return this.f.size();
    }

    public final int k(int i, int i2, boolean z) {
        if (i2 == 1) {
            return i;
        }
        if (i == a(z)) {
            if (i2 == 2) {
                return c(z);
            }
            return -1;
        }
        if (!z) {
            return i - 1;
        }
        return this.g[this.h[i] - 1];
    }

    public final Object l(int i) {
        throw new UnsupportedOperationException();
    }

    public final jb7 m(int i, jb7 jb7Var, long j) {
        jb7 jb7Var2 = (jb7) this.e.get(i);
        jb7Var.b(jb7Var2.a, jb7Var2.b, jb7Var2.c, jb7Var2.d, jb7Var2.e, jb7Var2.f, jb7Var2.g, jb7Var2.h, jb7Var2.i, jb7Var2.k, jb7Var2.l, jb7Var2.m, jb7Var2.n, jb7Var2.o);
        jb7Var.j = jb7Var2.j;
        return jb7Var;
    }

    public final int o() {
        return this.e.size();
    }
}
