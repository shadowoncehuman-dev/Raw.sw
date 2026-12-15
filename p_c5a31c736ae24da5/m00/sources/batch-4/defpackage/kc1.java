package defpackage;

import android.view.Surface;
import io.sentry.a2;
import java.util.ArrayDeque;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class kc1 implements lv7 {
    public final zt7 a;
    public final au7 b;
    public final fu7 c;
    public final ArrayDeque d;
    public Surface e;
    public ue2 f;
    public long g;
    public jv7 h;
    public Executor i;
    public xt7 j;

    public kc1(zt7 zt7Var, au7 au7Var, j57 j57Var) {
        this.a = zt7Var;
        this.b = au7Var;
        zt7Var.l = j57Var;
        this.c = new fu7(new s58(this), zt7Var, au7Var);
        this.d = new ArrayDeque();
        this.f = new ue2(new te2());
        this.g = -9223372036854775807L;
        this.h = jv7.a;
        this.i = new wj(1);
        this.j = new ic1();
    }

    public final boolean b() {
        return true;
    }

    public final void c(float f) {
        this.a.h(f);
    }

    public final Surface d() {
        Surface surface = this.e;
        surface.getClass();
        return surface;
    }

    public final void e(Surface surface, zq6 zq6Var) {
        this.e = surface;
        this.a.g(surface);
    }

    public final boolean f() {
        fu7 fu7Var = this.c;
        long j = fu7Var.j;
        return j != -9223372036854775807L && fu7Var.i == j;
    }

    public final void g() {
        this.b.b();
        zt7 zt7Var = this.a;
        zt7Var.d = false;
        zt7Var.i = -9223372036854775807L;
        eu7 eu7Var = zt7Var.b;
        eu7Var.d = false;
        bu7 bu7Var = eu7Var.c;
        if (bu7Var != null) {
            bu7Var.b();
        }
        eu7Var.a();
    }

    public final void h() {
        this.b.b();
        this.a.d();
    }

    public final void i(ue2 ue2Var, long j, int i, List list) {
        t78.s(list.isEmpty());
        int i2 = ue2Var.u;
        int i3 = ue2Var.v;
        ue2 ue2Var2 = this.f;
        int i4 = ue2Var2.u;
        fu7 fu7Var = this.c;
        if (i2 != i4 || i3 != ue2Var2.v) {
            z40 z40Var = fu7Var.d;
            long j2 = fu7Var.h;
            z40Var.f(j2 == -9223372036854775807L ? 0L : j2 + 1, new nv7(i2, i3));
        }
        float f = ue2Var.y;
        if (f != this.f.y) {
            this.a.f(f);
        }
        this.f = ue2Var;
        if (j != this.g) {
            if (fu7Var.f.z == 0) {
                fu7Var.b.e(i);
                fu7Var.l = j;
            } else {
                z40 z40Var2 = fu7Var.e;
                long j3 = fu7Var.h;
                z40Var2.f(j3 == -9223372036854775807L ? -4611686018427387904L : j3 + 1, Long.valueOf(j));
            }
            this.g = j;
        }
    }

    public final void j(long j) {
        throw new UnsupportedOperationException();
    }

    public final void k() {
        fu7 fu7Var = this.c;
        if (fu7Var.h == -9223372036854775807L) {
            fu7Var.h = Long.MIN_VALUE;
            fu7Var.i = Long.MIN_VALUE;
        }
        fu7Var.j = fu7Var.h;
    }

    public final void l(int i) {
        eu7 eu7Var = this.a.b;
        if (eu7Var.j == i) {
            return;
        }
        eu7Var.j = i;
        eu7Var.d(true);
    }

    public final void m() {
        this.e = null;
        this.a.g(null);
    }

    public final void n(u44 u44Var) {
        this.h = u44Var;
        this.i = zh1.x;
    }

    public final boolean o(long j, v44 v44Var) {
        this.d.add(v44Var);
        fu7 fu7Var = this.c;
        a50 a50Var = fu7Var.f;
        int i = a50Var.z;
        long[] jArr = (long[]) a50Var.B;
        if (i == jArr.length) {
            int length = jArr.length << 1;
            if (length < 0) {
                a2.f();
                return false;
            }
            long[] jArr2 = new long[length];
            int length2 = jArr.length;
            int i2 = a50Var.x;
            int i3 = length2 - i2;
            System.arraycopy(jArr, i2, jArr2, 0, i3);
            System.arraycopy((long[]) a50Var.B, 0, jArr2, i3, i2);
            a50Var.x = 0;
            a50Var.y = a50Var.z - 1;
            a50Var.B = jArr2;
            a50Var.A = length - 1;
        }
        int i4 = (a50Var.y + 1) & a50Var.A;
        a50Var.y = i4;
        ((long[]) a50Var.B)[i4] = j;
        a50Var.z++;
        fu7Var.h = j;
        fu7Var.j = -9223372036854775807L;
        this.i.execute(new ta(22, this));
        return true;
    }

    public final boolean p(ue2 ue2Var) {
        return true;
    }

    public final void q(boolean z) {
        if (z) {
            zt7 zt7Var = this.a;
            zt7Var.b.b();
            zt7Var.h = -9223372036854775807L;
            zt7Var.f = -9223372036854775807L;
            zt7Var.e = Math.min(zt7Var.e, 1);
            zt7Var.i = -9223372036854775807L;
        }
        this.b.b();
        fu7 fu7Var = this.c;
        z40 z40Var = fu7Var.d;
        a50 a50Var = fu7Var.f;
        a50Var.x = 0;
        a50Var.y = -1;
        a50Var.z = 0;
        fu7Var.h = -9223372036854775807L;
        fu7Var.i = -9223372036854775807L;
        fu7Var.j = -9223372036854775807L;
        z40 z40Var2 = fu7Var.e;
        if (z40Var2.P() > 0) {
            t78.g(z40Var2.P() > 0);
            while (z40Var2.P() > 1) {
                z40Var2.K();
            }
            Object objK = z40Var2.K();
            objK.getClass();
            fu7Var.l = ((Long) objK).longValue();
        }
        if (z40Var.P() > 0) {
            t78.g(z40Var.P() > 0);
            while (z40Var.P() > 1) {
                z40Var.K();
            }
            Object objK2 = z40Var.K();
            objK2.getClass();
            z40Var.f(0L, (nv7) objK2);
        }
        this.d.clear();
    }

    public final void r(List list) {
        throw new UnsupportedOperationException();
    }

    public final void s(long j, long j2) throws kv7 {
        try {
            this.c.a(j, j2);
        } catch (fx1 e) {
            throw new kv7(e, this.f);
        }
    }

    public final void t(boolean z) {
        this.a.c(z);
    }

    public final boolean u(boolean z) {
        return this.a.b(z);
    }

    public final void v(xt7 xt7Var) {
        this.j = xt7Var;
    }

    public final void w() {
        throw new UnsupportedOperationException();
    }

    public final void x() {
        zt7 zt7Var = this.a;
        if (zt7Var.e == 0) {
            zt7Var.e = 1;
        }
    }

    public final void a() {
    }
}
