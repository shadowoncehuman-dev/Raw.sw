package io.sentry;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class q0 implements z0 {
    public final k4 a;

    public q0(k4 k4Var) {
        this.a = k4Var;
    }

    public final void a(boolean z) {
        this.a.a(z);
    }

    public final void b(long j) {
        this.a.b(j);
    }

    public final io.sentry.transport.p c() {
        return this.a.c();
    }

    public final z0 clone() {
        return this.a.m4clone();
    }

    public final boolean d() {
        return this.a.d();
    }

    public final void e(String str, Boolean bool) {
        this.a.e(str, bool);
    }

    public final void f(g gVar, l0 l0Var) {
        this.a.f(gVar, l0Var);
    }

    public final io.sentry.protocol.w g(io.sentry.internal.debugmeta.c cVar, l0 l0Var) {
        return this.a.g(cVar, l0Var);
    }

    public final io.sentry.protocol.w h(s3 s3Var) {
        return this.a.h(s3Var);
    }

    public final q1 i(n7 n7Var, o7 o7Var) {
        return this.a.i(n7Var, o7Var);
    }

    public final boolean isEnabled() {
        return this.a.isEnabled();
    }

    public final g1 j() {
        return this.a.d;
    }

    public final Boolean k() {
        return this.a.k();
    }

    public final r6 l() {
        return this.a.l();
    }

    public final q1 n() {
        return this.a.n();
    }

    public final void o(j4 j4Var, h4 h4Var) {
        this.a.o(j4Var, h4Var);
    }

    public final io.sentry.protocol.w p(t6 t6Var, l0 l0Var) {
        return this.a.p(t6Var, l0Var);
    }

    public final void q() {
        this.a.q();
    }

    public final void r() {
        this.a.r();
    }

    public final e1 s() {
        return this.a.a;
    }

    public final y0 t() {
        return this.a.g;
    }

    public final io.sentry.protocol.w u(io.sentry.exception.a aVar, l0 l0Var) {
        return this.a.u(aVar, l0Var);
    }

    public final io.sentry.protocol.w v(io.sentry.protocol.f0 f0Var, l7 l7Var, l0 l0Var, v3 v3Var) {
        return this.a.v(f0Var, l7Var, l0Var, v3Var);
    }

    public final g1 w(String str) {
        return this.a.w("getCurrentScopes");
    }

    public final boolean x(g1 g1Var) {
        return this.a.x(g1Var);
    }

    public final io.sentry.protocol.w y(h5 h5Var, l0 l0Var) {
        return this.a.y(h5Var, l0Var);
    }

    /* JADX INFO: renamed from: clone, reason: collision with other method in class */
    public final Object m7clone() {
        return this.a.m4clone();
    }
}
