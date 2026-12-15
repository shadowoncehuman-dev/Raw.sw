package io.sentry.android.core;

import android.content.Context;
import android.os.Build;
import io.sentry.r5;
import java.io.Closeable;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class MemoryLimiterIntegration implements io.sentry.w1, Closeable {
    public SentryAndroidOptions A;
    public final Context x;
    public final io.sentry.transport.d y;
    public final o0 z;

    public MemoryLimiterIntegration(Context context, o0 o0Var) {
        Context applicationContext = context.getApplicationContext();
        this.x = applicationContext != null ? applicationContext : context;
        this.y = io.sentry.transport.d.x;
        this.z = o0Var;
    }

    @Override // io.sentry.w1
    public final void Z(SentryAndroidOptions sentryAndroidOptions) {
        this.A = sentryAndroidOptions;
        sentryAndroidOptions.getLogger().t(r5.DEBUG, "MemoryLimiterIntegration enabled: %s", Boolean.valueOf(this.A.isMemoryLimiterEnabled()));
        if (this.A.isMemoryLimiterEnabled()) {
            this.z.getClass();
            int i = Build.VERSION.SDK_INT;
            SentryAndroidOptions sentryAndroidOptions2 = this.A;
            if (i < 37) {
                sentryAndroidOptions2.getLogger().t(r5.INFO, "MemoryLimiter is only supported on Android API 37 and above. Skipping registration.", new Object[0]);
                return;
            }
            if (sentryAndroidOptions2.getCacheDirPath() == null) {
                this.A.getLogger().t(r5.INFO, "Cache dir is not set, unable to process MemoryLimiter exits. Skipping registration.", new Object[0]);
                return;
            }
            try {
                io.sentry.k1 executorService = sentryAndroidOptions.getExecutorService();
                Context context = this.x;
                SentryAndroidOptions sentryAndroidOptions3 = this.A;
                executorService.submit(new n0(context, sentryAndroidOptions3, this.y, new y(sentryAndroidOptions3, 2)));
            } catch (Throwable th) {
                io.sentry.util.c.t(th);
                sentryAndroidOptions.getLogger().m(r5.DEBUG, "Failed to start MemoryLimiter processor.", th);
            }
            sentryAndroidOptions.getLogger().t(r5.DEBUG, "MemoryLimiterIntegration installed.", new Object[0]);
            io.sentry.util.c.a("MemoryLimiter");
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        SentryAndroidOptions sentryAndroidOptions = this.A;
        if (sentryAndroidOptions != null) {
            sentryAndroidOptions.getLogger().t(r5.DEBUG, "MemoryLimiterIntegration removed.", new Object[0]);
        }
    }
}
