package io.sentry.android.core;

import io.sentry.r5;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class p extends io.sentry.logger.c implements e0 {
    @Override // io.sentry.logger.c, io.sentry.logger.a, io.sentry.metrics.a
    public final void a(boolean z) {
        h0.B.q(this);
        super.a(z);
    }

    @Override // io.sentry.android.core.e0
    public final void i() {
        SentryAndroidOptions sentryAndroidOptions = this.y;
        try {
            sentryAndroidOptions.getExecutorService().submit(new m(this, 1));
        } catch (Throwable th) {
            sentryAndroidOptions.getLogger().k(r5.ERROR, th, "Failed to submit metrics flush in onBackground()", new Object[0]);
        }
    }

    @Override // io.sentry.android.core.e0
    public final void e() {
    }
}
