package io.sentry.android.core;

import io.sentry.ILogger;
import io.sentry.r5;
import java.io.Closeable;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class NdkIntegration implements io.sentry.w1, Closeable {
    public final Class x;
    public SentryAndroidOptions y;

    public NdkIntegration(Class cls) {
        this.x = cls;
    }

    public static void e(SentryAndroidOptions sentryAndroidOptions) {
        sentryAndroidOptions.setEnableNdk(false);
        sentryAndroidOptions.setEnableScopeSync(false);
    }

    @Override // io.sentry.w1
    public final void Z(SentryAndroidOptions sentryAndroidOptions) {
        Class cls;
        this.y = sentryAndroidOptions;
        boolean zIsEnableNdk = sentryAndroidOptions.isEnableNdk();
        ILogger logger = this.y.getLogger();
        r5 r5Var = r5.DEBUG;
        logger.t(r5Var, "NdkIntegration enabled: %s", Boolean.valueOf(zIsEnableNdk));
        if (!zIsEnableNdk || (cls = this.x) == null) {
            e(this.y);
            return;
        }
        if (this.y.getCacheDirPath() == null) {
            this.y.getLogger().t(r5.ERROR, "No cache dir path is defined in options.", new Object[0]);
            e(this.y);
            return;
        }
        try {
            cls.getMethod("init", SentryAndroidOptions.class).invoke(null, this.y);
            this.y.getLogger().t(r5Var, "NdkIntegration installed.", new Object[0]);
            io.sentry.util.c.a("Ndk");
        } catch (NoSuchMethodException e) {
            e(this.y);
            this.y.getLogger().m(r5.ERROR, "Failed to invoke the SentryNdk.init method.", e);
        } catch (Throwable th) {
            e(this.y);
            this.y.getLogger().m(r5.ERROR, "Failed to initialize SentryNdk.", th);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        SentryAndroidOptions sentryAndroidOptions = this.y;
        if (sentryAndroidOptions == null || !sentryAndroidOptions.isEnableNdk()) {
            return;
        }
        Class cls = this.x;
        try {
            if (cls != null) {
                cls.getMethod("close", null).invoke(null, null);
                this.y.getLogger().t(r5.DEBUG, "NdkIntegration removed.", new Object[0]);
            }
        } catch (NoSuchMethodException e) {
            this.y.getLogger().m(r5.ERROR, "Failed to invoke the SentryNdk.close method.", e);
        } catch (Throwable th) {
            this.y.getLogger().m(r5.ERROR, "Failed to close SentryNdk.", th);
        } finally {
            e(this.y);
        }
    }
}
