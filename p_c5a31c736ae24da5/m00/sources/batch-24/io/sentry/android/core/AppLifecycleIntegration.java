package io.sentry.android.core;

import io.sentry.ILogger;
import io.sentry.r5;
import java.io.Closeable;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class AppLifecycleIntegration implements io.sentry.w1, Closeable {
    public final io.sentry.util.a x = new io.sentry.util.a();
    public volatile h1 y;
    public SentryAndroidOptions z;

    @Override // io.sentry.w1
    public final void Z(SentryAndroidOptions sentryAndroidOptions) {
        this.z = sentryAndroidOptions;
        ILogger logger = sentryAndroidOptions.getLogger();
        r5 r5Var = r5.DEBUG;
        logger.t(r5Var, "enableSessionTracking enabled: %s", Boolean.valueOf(this.z.isEnableAutoSessionTracking()));
        this.z.getLogger().t(r5Var, "enableAppLifecycleBreadcrumbs enabled: %s", Boolean.valueOf(this.z.isEnableAppLifecycleBreadcrumbs()));
        if (this.z.isEnableAutoSessionTracking() || this.z.isEnableAppLifecycleBreadcrumbs()) {
            io.sentry.util.a aVar = this.x;
            aVar.e();
            try {
                if (this.y != null) {
                    aVar.close();
                    return;
                }
                this.y = new h1(this.z.isEnableAutoSessionTracking(), this.z.isEnableAppLifecycleBreadcrumbs(), this.z.getSessionTrackingIntervalMillis());
                h0.B.e(this.y);
                aVar.close();
                sentryAndroidOptions.getLogger().t(r5Var, "AppLifecycleIntegration installed.", new Object[0]);
                io.sentry.util.c.a("AppLifecycle");
            } catch (Throwable th) {
                try {
                    aVar.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        io.sentry.util.a aVar = this.x;
        aVar.e();
        try {
            h1 h1Var = this.y;
            this.y = null;
            aVar.close();
            if (h1Var != null) {
                h0.B.q(h1Var);
                SentryAndroidOptions sentryAndroidOptions = this.z;
                if (sentryAndroidOptions != null) {
                    sentryAndroidOptions.getLogger().t(r5.DEBUG, "AppLifecycleIntegration removed.", new Object[0]);
                }
            }
            h0.B.w();
        } catch (Throwable th) {
            try {
                aVar.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }
}
