package io.sentry;

import java.util.concurrent.Future;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class e3 implements k1 {
    public static final e3 a = new e3();

    @Override // io.sentry.k1
    public final Future b(Runnable runnable, long j) {
        return new h();
    }

    @Override // io.sentry.k1
    public final boolean isClosed() {
        return false;
    }

    @Override // io.sentry.k1
    public final Future submit(Runnable runnable) {
        return new h();
    }

    @Override // io.sentry.k1
    public final void a(long j) {
    }
}
