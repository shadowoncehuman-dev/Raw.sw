package io.sentry.android.core;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class z1 implements io.sentry.a1 {
    public final SentryAndroidOptions a;
    public final long b;

    public z1(SentryAndroidOptions sentryAndroidOptions, long j) {
        this.a = sentryAndroidOptions;
        this.b = j;
    }

    @Override // io.sentry.a1
    public final void g(String str) {
        io.sentry.cache.a.d(this.a, Long.toString(this.b), ".options-cache", "app-last-update-time.json");
    }

    @Override // io.sentry.a1
    public final void a(Map map) {
    }

    @Override // io.sentry.a1
    public final void b(io.sentry.protocol.u uVar) {
    }

    @Override // io.sentry.a1
    public final void c(String str) {
    }

    @Override // io.sentry.a1
    public final void d(Double d) {
    }

    @Override // io.sentry.a1
    public final void e(String str) {
    }

    @Override // io.sentry.a1
    public final void f(String str) {
    }
}
