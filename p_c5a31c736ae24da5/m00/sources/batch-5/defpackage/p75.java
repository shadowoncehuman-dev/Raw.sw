package defpackage;

import android.os.Looper;
import android.os.SystemClock;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class p75 extends ef2 {
    public final yn A() {
        Y0();
        return ((ef2) this).b.A();
    }

    public final void A0(int i, y54 y54Var) {
        Y0();
        super.A0(i, y54Var);
    }

    public final void B(int i, boolean z) {
        Y0();
        super.B(i, z);
    }

    public final vg1 C() {
        Y0();
        return ((ef2) this).b.C();
    }

    public final void C0() {
        Y0();
        super.C0();
    }

    public final void D() {
        Y0();
        super.D();
    }

    public final void D0(y54 y54Var) {
        Y0();
        super.D0(y54Var);
    }

    public final void E(int i, int i2) {
        Y0();
        super.E(i, i2);
    }

    public final void E0() {
        Y0();
        super.E0();
    }

    public final void F(int i) {
        Y0();
        super.F(i);
    }

    public final boolean F0() {
        Y0();
        return super.F0();
    }

    public final int G() {
        Y0();
        return super.G();
    }

    public final vd7 G0() {
        Y0();
        return super.G0();
    }

    public final void H(SurfaceView surfaceView) {
        Y0();
        super.H(surfaceView);
    }

    public final long H0() {
        Y0();
        return super.H0();
    }

    public final void I(int i, int i2, List list) {
        Y0();
        super.I(i, i2, list);
    }

    public final void I0(int i, long j, List list) {
        Y0();
        super.I0(i, j, list);
    }

    public final void J(vd7 vd7Var) {
        Y0();
        super.J(vd7Var);
    }

    public final void J0(int i) {
        Y0();
        super.J0(i);
    }

    public final void K0() {
        Y0();
        super.K0();
    }

    public final void L(int i) {
        Y0();
        super.L(i);
    }

    public final void L0() {
        Y0();
        super.L0();
    }

    public final void M(long j) {
        Y0();
        super.M(j);
    }

    public final void M0(TextureView textureView) {
        Y0();
        super.M0(textureView);
    }

    public final void N(int i, int i2) {
        Y0();
        super.N(i, i2);
    }

    public final void N0() {
        Y0();
        super.N0();
    }

    public final void O(SurfaceHolder surfaceHolder) {
        Y0();
        super.O(surfaceHolder);
    }

    public final d64 O0() {
        Y0();
        return ((ef2) this).b.O0();
    }

    public final void P(float f) {
        Y0();
        super.P(f);
    }

    public final void P0(List list) {
        Y0();
        super.P0(list);
    }

    public final void Q() {
        Y0();
        super.Q();
    }

    public final long Q0() {
        Y0();
        return super.Q0();
    }

    public final u45 R() {
        Y0();
        return super.R();
    }

    public final long R0() {
        Y0();
        return super.R0();
    }

    public final void S(boolean z) {
        Y0();
        super.S(z);
    }

    public final boolean S0() {
        Y0();
        return ((ef2) this).b.S0();
    }

    public final void T(int i) {
        Y0();
        super.T(i);
    }

    public final p55 T0() {
        boolean zM0 = m0(16);
        boolean zM1 = m0(17);
        int iL0 = zM1 ? l0() : 0;
        t78.s(iL0 >= 0);
        int iU = zM1 ? u() : 0;
        t78.s(iU >= 0);
        if (zM1) {
            kb7 kb7VarY0 = y0();
            if (!kb7VarY0.p()) {
                t78.s(iL0 < kb7VarY0.o());
                jb7 jb7VarM = kb7VarY0.m(iL0, new jb7(), 0L);
                t78.s(iU == sq7.j(iU, jb7VarM.m, jb7VarM.n));
            }
        }
        long jV = 0;
        y54 y54VarO = zM0 ? o() : null;
        long jQ0 = zM0 ? Q0() : 0L;
        if (zM0) {
            jV = V();
        }
        return new p55(null, iL0, y54VarO, null, iU, jQ0, jV, zM0 ? k0() : -1, zM0 ? G() : -1);
    }

    public final long U() {
        Y0();
        return super.U();
    }

    public final uk6 U0() {
        boolean zM0 = m0(16);
        return new uk6(T0(), zM0 && g(), SystemClock.elapsedRealtime(), zM0 ? getDuration() : -9223372036854775807L, zM0 ? Y() : 0L, zM0 ? q() : 0, zM0 ? i() : 0L, zM0 ? h() : -9223372036854775807L, zM0 ? t() : -9223372036854775807L, zM0 ? H0() : 0L);
    }

    public final long V() {
        Y0();
        return super.V();
    }

    public final y54 V0() {
        if (m0(16)) {
            return o();
        }
        return null;
    }

    public final void W(int i, List list) {
        Y0();
        super.W(i, list);
    }

    public final kb7 W0() {
        if (m0(17)) {
            return y0();
        }
        return V0() != null ? new o75(this) : kb7.a;
    }

    public final void X() {
        Y0();
        super.X();
    }

    public final d64 X0() {
        return m0(18) ? O0() : d64.K;
    }

    public final long Y() {
        Y0();
        return super.Y();
    }

    public final void Y0() {
        t78.s(Looper.myLooper() == ((ef2) this).b.B0());
    }

    public final boolean Z() {
        Y0();
        return ((ef2) this).b.Z();
    }

    public final void a(b55 b55Var) {
        Y0();
        super.a(b55Var);
    }

    public final void a0() {
        Y0();
        super.a0();
    }

    public final void b() {
        Y0();
        super.b();
    }

    public final int b0() {
        Y0();
        return super.b0();
    }

    public final void c(float f) {
        Y0();
        super.c(f);
    }

    public final void c0(int i) {
        Y0();
        super.c0(i);
    }

    public final boolean d() {
        Y0();
        return ((ef2) this).b.d();
    }

    public final zd7 d0() {
        Y0();
        return super.d0();
    }

    public final b55 e() {
        Y0();
        return super.e();
    }

    public final d64 e0() {
        Y0();
        return ((ef2) this).b.e0();
    }

    public final int f() {
        Y0();
        return ((ef2) this).b.f();
    }

    public final boolean f0() {
        Y0();
        return super.f0();
    }

    public final boolean g() {
        Y0();
        return super.g();
    }

    public final my0 g0() {
        Y0();
        return super.g0();
    }

    public final long getDuration() {
        Y0();
        return super.getDuration();
    }

    public final long h() {
        Y0();
        return super.h();
    }

    public final long i() {
        Y0();
        return super.i();
    }

    public final void i0(d64 d64Var) {
        Y0();
        super.i0(d64Var);
    }

    public final void j(int i, long j) {
        Y0();
        super.j(i, j);
    }

    public final void j0() {
        Y0();
        super.j0();
    }

    public final m55 k() {
        Y0();
        return ((ef2) this).b.k();
    }

    public final int k0() {
        Y0();
        return super.k0();
    }

    public final void l(y54 y54Var, long j) {
        Y0();
        super.l(y54Var, j);
    }

    public final int l0() {
        Y0();
        return super.l0();
    }

    public final boolean m() {
        Y0();
        return super.m();
    }

    public final boolean m0(int i) {
        Y0();
        return ((ef2) this).b.m0(i);
    }

    public final void n() {
        Y0();
        super.n();
    }

    public final void n0(int i) {
        Y0();
        super.n0(i);
    }

    public final y54 o() {
        Y0();
        return ((ef2) this).b.o();
    }

    public final void o0(boolean z) {
        Y0();
        super.o0(z);
    }

    public final void p(boolean z) {
        Y0();
        super.p(z);
    }

    public final void p0(o55 o55Var) {
        Y0();
        super.p0(o55Var);
    }

    public final void pause() {
        Y0();
        super.pause();
    }

    public final int q() {
        Y0();
        return ((ef2) this).b.q();
    }

    public final void q0(y54 y54Var) {
        Y0();
        super.q0(y54Var);
    }

    public final long r() {
        Y0();
        return super.r();
    }

    public final void r0(SurfaceView surfaceView) {
        Y0();
        super.r0(surfaceView);
    }

    public final void s(o55 o55Var) {
        Y0();
        super.s(o55Var);
    }

    public final void s0(int i, int i2) {
        Y0();
        super.s0(i, i2);
    }

    public final void stop() {
        Y0();
        super.stop();
    }

    public final long t() {
        Y0();
        return ((ef2) this).b.t();
    }

    public final void t0(int i, int i2, int i3) {
        Y0();
        super.t0(i, i2, i3);
    }

    public final int u() {
        Y0();
        return super.u();
    }

    public final boolean u0() {
        Y0();
        return ((ef2) this).b.u0();
    }

    public final void v(TextureView textureView) {
        Y0();
        super.v(textureView);
    }

    public final int v0() {
        Y0();
        return super.v0();
    }

    public final nv7 w() {
        Y0();
        return super.w();
    }

    public final void w0(List list) {
        Y0();
        super.w0(list);
    }

    public final void x() {
        Y0();
        super.x();
    }

    public final int x0() {
        Y0();
        return super.x0();
    }

    public final float y() {
        Y0();
        return super.y();
    }

    public final kb7 y0() {
        Y0();
        return super.y0();
    }

    public final void z() {
        Y0();
        super.z();
    }

    public final boolean z0() {
        Y0();
        return super.z0();
    }
}
