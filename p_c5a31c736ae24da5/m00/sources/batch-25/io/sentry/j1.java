package io.sentry;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public interface j1 {
    void a(boolean z);

    void b(long j);

    io.sentry.transport.p c();

    default boolean d() {
        return true;
    }

    void e(d7 d7Var, l0 l0Var);

    io.sentry.protocol.w f(io.sentry.protocol.k kVar, l0 l0Var, e1 e1Var);

    io.sentry.protocol.w g(io.sentry.internal.debugmeta.c cVar, l0 l0Var);

    io.sentry.protocol.w h(s3 s3Var);

    io.sentry.protocol.w i(t6 t6Var, e1 e1Var, l0 l0Var);

    boolean isEnabled();

    io.sentry.protocol.w j(io.sentry.protocol.f0 f0Var, l7 l7Var, e1 e1Var, l0 l0Var, v3 v3Var);

    io.sentry.protocol.w k(h5 h5Var, e1 e1Var, l0 l0Var);
}
