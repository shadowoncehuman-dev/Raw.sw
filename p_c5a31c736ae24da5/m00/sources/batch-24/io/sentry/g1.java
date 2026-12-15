package io.sentry;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public interface g1 {
    void a(boolean z);

    void b(long j);

    io.sentry.transport.p c();

    z0 clone();

    boolean d();

    void e(String str, Boolean bool);

    void f(g gVar, l0 l0Var);

    io.sentry.protocol.w g(io.sentry.internal.debugmeta.c cVar, l0 l0Var);

    io.sentry.protocol.w h(s3 s3Var);

    q1 i(n7 n7Var, o7 o7Var);

    boolean isEnabled();

    g1 j();

    Boolean k();

    r6 l();

    default boolean m() {
        return false;
    }

    q1 n();

    void o(j4 j4Var, h4 h4Var);

    io.sentry.protocol.w p(t6 t6Var, l0 l0Var);

    void q();

    void r();

    e1 s();

    y0 t();

    io.sentry.protocol.w u(io.sentry.exception.a aVar, l0 l0Var);

    io.sentry.protocol.w v(io.sentry.protocol.f0 f0Var, l7 l7Var, l0 l0Var, v3 v3Var);

    g1 w(String str);

    boolean x(g1 g1Var);

    io.sentry.protocol.w y(h5 h5Var, l0 l0Var);
}
