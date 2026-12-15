package io.sentry.android.core;

import io.sentry.ILogger;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class a0 extends io.sentry.hints.c implements io.sentry.hints.b, io.sentry.hints.a {
    public final long A;
    public final boolean B;
    public final boolean C;

    public a0(long j, ILogger iLogger, long j2, boolean z, boolean z2) {
        super(j, iLogger);
        this.A = j2;
        this.B = z;
        this.C = z2;
    }

    @Override // io.sentry.hints.b
    public final boolean a() {
        return this.B;
    }

    @Override // io.sentry.hints.a
    public final Long b() {
        return Long.valueOf(this.A);
    }

    @Override // io.sentry.hints.a
    public final boolean c() {
        return false;
    }

    @Override // io.sentry.hints.a
    public final String e() {
        return this.C ? "anr_background" : "anr_foreground";
    }

    @Override // io.sentry.hints.c
    public final boolean f(io.sentry.protocol.w wVar) {
        return true;
    }

    @Override // io.sentry.hints.c
    public final void g(io.sentry.protocol.w wVar) {
    }
}
