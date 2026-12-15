package defpackage;

import android.os.Looper;
import android.os.SystemClock;
import android.util.SparseArray;
import java.io.IOException;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class y61 implements o55, g94, xm1 {
    public final sa6 A;
    public final SparseArray B;
    public pt3 C;
    public q55 D;
    public p57 E;
    public boolean F;
    public final j57 x;
    public final hb7 y;
    public final jb7 z;

    public y61(j57 j57Var) {
        j57Var.getClass();
        this.x = j57Var;
        String str = sq7.a;
        Looper looperMyLooper = Looper.myLooper();
        this.C = new pt3((looperMyLooper == null ? Looper.getMainLooper() : looperMyLooper).getThread());
        hb7 hb7Var = new hb7();
        this.y = hb7Var;
        this.z = new jb7();
        this.A = new sa6(hb7Var);
        this.B = new SparseArray();
    }

    public final void A(zd7 zd7Var) {
        W(R(), 2, new u61(0));
    }

    public final void B(u45 u45Var) {
        z84 z84Var;
        W((!(u45Var instanceof fx1) || (z84Var = ((fx1) u45Var).L) == null) ? R() : S(z84Var), 10, new q80(24));
    }

    public final void C(int i, p55 p55Var, p55 p55Var2) {
        if (i == 1) {
            this.F = false;
        }
        q55 q55Var = this.D;
        q55Var.getClass();
        sa6 sa6Var = this.A;
        sa6Var.B = sa6.V(q55Var, (e33) sa6Var.z, (z84) sa6Var.C, (hb7) sa6Var.y);
        y9 y9VarR = R();
        W(y9VarR, 11, new t61(y9VarR, i, p55Var, p55Var2));
    }

    public final void D(d64 d64Var) {
        W(R(), 14, new u61(18));
    }

    public final void E(d64 d64Var) {
        W(R(), 15, new x61(0));
    }

    public final void F(kb7 kb7Var, int i) {
        q55 q55Var = this.D;
        q55Var.getClass();
        sa6 sa6Var = this.A;
        sa6Var.B = sa6.V(q55Var, (e33) sa6Var.z, (z84) sa6Var.C, (hb7) sa6Var.y);
        sa6Var.O0(q55Var.y0());
        W(R(), 0, new x61(6));
    }

    public final void H(boolean z) {
        W(V(), 23, new u61(25));
    }

    public final void I(List list) {
        y9 y9VarR = R();
        W(y9VarR, 27, new s61(y9VarR, list));
    }

    public final void J(int i, boolean z) {
        W(R(), -1, new q80(17));
    }

    public final void K(int i, z84 z84Var) {
        W(U(i, z84Var), 1027, new u61(23));
    }

    public final void L(b55 b55Var) {
        W(R(), 12, new q80(23));
    }

    public final void M(m55 m55Var) {
        W(R(), 13, new x61(5));
    }

    public final void N(jd4 jd4Var) {
        W(R(), 28, new q80(18));
    }

    public final void O(int i, int i2) {
        W(V(), 24, new u61(5));
    }

    public final void P(int i, z84 z84Var, au3 au3Var, b64 b64Var, int i2) {
        W(U(i, z84Var), 1000, new u61(6));
    }

    public final void Q(boolean z) {
        W(R(), 7, new q80(19));
    }

    public final y9 R() {
        return S((z84) this.A.B);
    }

    public final y9 S(z84 z84Var) {
        this.D.getClass();
        kb7 kb7Var = z84Var == null ? null : (kb7) ((l06) this.A.A).get(z84Var);
        if (z84Var != null && kb7Var != null) {
            return T(kb7Var, kb7Var.g(z84Var.a, this.y).c, z84Var);
        }
        int iL0 = this.D.l0();
        kb7 kb7VarY0 = this.D.y0();
        if (iL0 >= kb7VarY0.o()) {
            kb7VarY0 = kb7.a;
        }
        return T(kb7VarY0, iL0, null);
    }

    public final y9 T(kb7 kb7Var, int i, z84 z84Var) {
        z84 z84Var2 = kb7Var.p() ? null : z84Var;
        this.x.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = kb7Var.equals(this.D.y0()) && i == this.D.l0();
        long jC0 = 0;
        if (z84Var2 == null || !z84Var2.b()) {
            if (z) {
                jC0 = this.D.V();
            } else if (!kb7Var.p()) {
                jC0 = sq7.c0(kb7Var.m(i, this.z, 0L).k);
            }
        } else if (z && this.D.k0() == z84Var2.b && this.D.G() == z84Var2.c) {
            jC0 = this.D.Q0();
        }
        return new y9(jElapsedRealtime, kb7Var, i, z84Var2, jC0, this.D.y0(), this.D.l0(), (z84) this.A.B, this.D.Q0(), this.D.i());
    }

    public final y9 U(int i, z84 z84Var) {
        this.D.getClass();
        if (z84Var != null) {
            return ((kb7) ((l06) this.A.A).get(z84Var)) != null ? S(z84Var) : T(kb7.a, i, z84Var);
        }
        kb7 kb7VarY0 = this.D.y0();
        if (i >= kb7VarY0.o()) {
            kb7VarY0 = kb7.a;
        }
        return T(kb7VarY0, i, null);
    }

    public final y9 V() {
        return S((z84) this.A.D);
    }

    public final void W(y9 y9Var, int i, mt3 mt3Var) {
        this.B.put(i, y9Var);
        this.C.f(i, mt3Var);
    }

    public final void X(wx1 wx1Var, Looper looper) {
        t78.s(this.D == null || ((e33) this.A.z).isEmpty());
        wx1Var.getClass();
        this.D = wx1Var;
        this.E = this.x.a(looper, null);
        pt3 pt3Var = this.C;
        m60 m60Var = new m60(this, 2, wx1Var);
        pt3Var.getClass();
        j57 j57Var = this.x;
        t78.s(j57Var != null);
        this.C = new pt3(pt3Var.d, looper, looper.getThread(), j57Var, m60Var, pt3Var.i);
    }

    public final void a(nv7 nv7Var) {
        y9 y9VarV = V();
        W(y9VarV, 25, new v61(y9VarV, nv7Var));
    }

    public final void c(u45 u45Var) {
        z84 z84Var;
        y9 y9VarR = (!(u45Var instanceof fx1) || (z84Var = ((fx1) u45Var).L) == null) ? R() : S(z84Var);
        W(y9VarR, 10, new js(y9VarR, u45Var, 8));
    }

    public final void d(int i) {
        W(R(), 8, new u61(1));
    }

    public final void e(int i) {
        W(R(), 6, new q80(21));
    }

    public final void h(int i, z84 z84Var, Exception exc) {
        W(U(i, z84Var), 1024, new u61(15));
    }

    public final void i(int i, z84 z84Var, b64 b64Var) {
        y9 y9VarU = U(i, z84Var);
        W(y9VarU, 1004, new m60(y9VarU, 3, b64Var));
    }

    public final void j(int i, z84 z84Var, b64 b64Var) {
        W(U(i, z84Var), 1005, new u61(22));
    }

    public final void k(yn ynVar) {
        W(V(), 20, new u61(27));
    }

    public final void l(vd7 vd7Var) {
        W(R(), 19, new u61(26));
    }

    public final void m(int i, z84 z84Var, int i2) {
        W(U(i, z84Var), 1022, new u61(14));
    }

    public final void n(boolean z) {
        W(R(), 3, new x61(3));
    }

    public final void o(int i, boolean z) {
        W(R(), 5, new q80(25));
    }

    public final void p(float f) {
        W(V(), 22, new q80(15));
    }

    public final void q(int i, y54 y54Var) {
        W(R(), 1, new q80(14));
    }

    public final void r(int i, z84 z84Var, au3 au3Var, b64 b64Var) {
        W(U(i, z84Var), 1002, new u61(12));
    }

    public final void s(int i) {
        W(V(), 21, new u61(19));
    }

    public final void t(int i, z84 z84Var, s9 s9Var) {
        W(U(i, z84Var), 1023, new u61(28));
    }

    public final void u(int i) {
        W(R(), 4, new q80(28));
    }

    public final void v(int i, z84 z84Var, au3 au3Var, b64 b64Var) {
        W(U(i, z84Var), 1001, new u61(16));
    }

    public final void w(boolean z) {
        W(R(), 9, new u61(4));
    }

    public final void x(int i, z84 z84Var, au3 au3Var, b64 b64Var, IOException iOException, boolean z) {
        y9 y9VarU = U(i, z84Var);
        W(y9VarU, 1003, new js(y9VarU, au3Var, b64Var, iOException, z));
    }

    public final void y(my0 my0Var) {
        W(R(), 27, new u61(9));
    }

    public final void z(int i, z84 z84Var) {
        W(U(i, z84Var), 1025, new u61(29));
    }

    public final void G() {
    }

    public final void b(int i) {
    }

    public final void f(n55 n55Var) {
    }

    public final void g(boolean z) {
    }
}
