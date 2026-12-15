package defpackage;

import android.os.SystemClock;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class v45 {
    public static final z84 u = new z84(new Object());
    public final kb7 a;
    public final z84 b;
    public final long c;
    public final long d;
    public final int e;
    public final fx1 f;
    public final boolean g;
    public final nd7 h;
    public final wd7 i;
    public final List j;
    public final z84 k;
    public final boolean l;
    public final int m;
    public final int n;
    public final b55 o;
    public final boolean p;
    public volatile long q;
    public volatile long r;
    public volatile long s;
    public volatile long t;

    public v45(kb7 kb7Var, z84 z84Var, long j, long j2, int i, fx1 fx1Var, boolean z, nd7 nd7Var, wd7 wd7Var, List list, z84 z84Var2, boolean z2, int i2, int i3, b55 b55Var, long j3, long j4, long j5, long j6, boolean z3) {
        this.a = kb7Var;
        this.b = z84Var;
        this.c = j;
        this.d = j2;
        this.e = i;
        this.f = fx1Var;
        this.g = z;
        this.h = nd7Var;
        this.i = wd7Var;
        this.j = list;
        this.k = z84Var2;
        this.l = z2;
        this.m = i2;
        this.n = i3;
        this.o = b55Var;
        this.q = j3;
        this.r = j4;
        this.s = j5;
        this.t = j6;
        this.p = z3;
    }

    public static v45 k(wd7 wd7Var) {
        gb7 gb7Var = kb7.a;
        nd7 nd7Var = nd7.d;
        g06 g06Var = g06.B;
        b55 b55Var = b55.d;
        z84 z84Var = u;
        return new v45(gb7Var, z84Var, -9223372036854775807L, 0L, 1, null, false, nd7Var, wd7Var, g06Var, z84Var, false, 1, 0, b55Var, 0L, 0L, 0L, 0L, false);
    }

    public final v45 a() {
        return new v45(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, l(), SystemClock.elapsedRealtime(), this.p);
    }

    public final v45 b(boolean z) {
        return new v45(this.a, this.b, this.c, this.d, this.e, this.f, z, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final v45 c(z84 z84Var) {
        return new v45(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, z84Var, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final v45 d(z84 z84Var, long j, long j2, long j3, long j4, nd7 nd7Var, wd7 wd7Var, List list) {
        return new v45(this.a, z84Var, j2, j3, this.e, this.f, this.g, nd7Var, wd7Var, list, this.k, this.l, this.m, this.n, this.o, this.q, j4, j, SystemClock.elapsedRealtime(), this.p);
    }

    public final v45 e(int i, int i2, boolean z) {
        return new v45(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, z, i, i2, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final v45 f(fx1 fx1Var) {
        return new v45(this.a, this.b, this.c, this.d, this.e, fx1Var, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final v45 g(b55 b55Var) {
        return new v45(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, b55Var, this.q, this.r, this.s, this.t, this.p);
    }

    public final v45 h(int i) {
        return new v45(this.a, this.b, this.c, this.d, i, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final v45 i(boolean z) {
        return new v45(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, z);
    }

    public final v45 j(kb7 kb7Var) {
        return new v45(kb7Var, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final long l() {
        long j;
        long j2;
        if (!m()) {
            return this.s;
        }
        do {
            j = this.t;
            j2 = this.s;
        } while (j != this.t);
        return sq7.O(sq7.c0(j2) + ((long) ((SystemClock.elapsedRealtime() - j) * this.o.a)));
    }

    public final boolean m() {
        return this.e == 3 && this.l && this.n == 0;
    }
}
