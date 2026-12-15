package io.sentry.android.core;

import android.content.Context;
import io.sentry.r5;
import java.io.Closeable;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class AnrV2Integration implements io.sentry.w1, Closeable {
    public final Context x;
    public final io.sentry.transport.d y;
    public SentryAndroidOptions z;

    public AnrV2Integration(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.x = applicationContext != null ? applicationContext : context;
        this.y = io.sentry.transport.d.x;
    }

    @Override // io.sentry.w1
    public final void Z(SentryAndroidOptions sentryAndroidOptions) {
        this.z = sentryAndroidOptions;
        sentryAndroidOptions.getLogger().t(r5.DEBUG, "AnrIntegration enabled: %s", Boolean.valueOf(this.z.isAnrEnabled()));
        String cacheDirPath = this.z.getCacheDirPath();
        SentryAndroidOptions sentryAndroidOptions2 = this.z;
        if (cacheDirPath == null) {
            sentryAndroidOptions2.getLogger().t(r5.INFO, "Cache dir is not set, unable to process ANRs", new Object[0]);
            return;
        }
        if (sentryAndroidOptions2.isAnrEnabled()) {
            try {
                io.sentry.k1 executorService = sentryAndroidOptions.getExecutorService();
                Context context = this.x;
                SentryAndroidOptions sentryAndroidOptions3 = this.z;
                executorService.submit(new n0(context, sentryAndroidOptions3, this.y, new y(sentryAndroidOptions3, 1)));
            } catch (Throwable th) {
                sentryAndroidOptions.getLogger().m(r5.DEBUG, "Failed to start ANR processor.", th);
            }
            sentryAndroidOptions.getLogger().t(r5.DEBUG, "AnrV2Integration installed.", new Object[0]);
            io.sentry.util.c.a("AnrV2");
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        SentryAndroidOptions sentryAndroidOptions = this.z;
        if (sentryAndroidOptions != null) {
            sentryAndroidOptions.getLogger().t(r5.DEBUG, "AnrV2Integration removed.", new Object[0]);
        }
    }
}
