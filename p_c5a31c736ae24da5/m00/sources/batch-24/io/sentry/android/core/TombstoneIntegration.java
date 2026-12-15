package io.sentry.android.core;

import android.content.Context;
import io.sentry.r5;
import java.io.Closeable;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class TombstoneIntegration implements io.sentry.w1, Closeable {
    public final Context x;
    public final io.sentry.transport.d y;
    public SentryAndroidOptions z;

    public TombstoneIntegration(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.x = applicationContext != null ? applicationContext : context;
        this.y = io.sentry.transport.d.x;
    }

    @Override // io.sentry.w1
    public final void Z(SentryAndroidOptions sentryAndroidOptions) {
        this.z = sentryAndroidOptions;
        sentryAndroidOptions.getLogger().t(r5.DEBUG, "TombstoneIntegration enabled: %s", Boolean.valueOf(this.z.isTombstoneEnabled()));
        if (this.z.isTombstoneEnabled()) {
            if (this.z.getCacheDirPath() == null) {
                this.z.getLogger().t(r5.INFO, "Cache dir is not set, unable to process Tombstones", new Object[0]);
                return;
            }
            try {
                io.sentry.k1 executorService = sentryAndroidOptions.getExecutorService();
                Context context = this.x;
                SentryAndroidOptions sentryAndroidOptions2 = this.z;
                executorService.submit(new n0(context, sentryAndroidOptions2, this.y, new m0(context, sentryAndroidOptions2)));
            } catch (Throwable th) {
                sentryAndroidOptions.getLogger().m(r5.DEBUG, "Failed to start tombstone processor.", th);
            }
            sentryAndroidOptions.getLogger().t(r5.DEBUG, "TombstoneIntegration installed.", new Object[0]);
            io.sentry.util.c.a("Tombstone");
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        SentryAndroidOptions sentryAndroidOptions = this.z;
        if (sentryAndroidOptions != null) {
            sentryAndroidOptions.getLogger().t(r5.DEBUG, "TombstoneIntegration removed.", new Object[0]);
        }
    }
}
