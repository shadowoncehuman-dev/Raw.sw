package io.sentry.android.core;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import defpackage.gv7;
import io.sentry.ILogger;
import io.sentry.l4;
import io.sentry.r5;
import java.io.Closeable;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class AppComponentsBreadcrumbsIntegration implements io.sentry.w1, Closeable, ComponentCallbacks2 {
    public static final io.sentry.l0 B = new io.sentry.l0();
    public final io.sentry.android.core.internal.util.h A = new io.sentry.android.core.internal.util.h(60000L, 0);
    public final Context x;
    public l4 y;
    public SentryAndroidOptions z;

    public AppComponentsBreadcrumbsIntegration(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.x = applicationContext != null ? applicationContext : context;
    }

    @Override // io.sentry.w1
    public final void Z(SentryAndroidOptions sentryAndroidOptions) {
        this.y = l4.a;
        this.z = sentryAndroidOptions;
        ILogger logger = sentryAndroidOptions.getLogger();
        r5 r5Var = r5.DEBUG;
        logger.t(r5Var, "AppComponentsBreadcrumbsIntegration enabled: %s", Boolean.valueOf(this.z.isEnableAppComponentBreadcrumbs()));
        if (this.z.isEnableAppComponentBreadcrumbs()) {
            try {
                this.x.registerComponentCallbacks(this);
                sentryAndroidOptions.getLogger().t(r5Var, "AppComponentsBreadcrumbsIntegration installed.", new Object[0]);
                io.sentry.util.c.a("AppComponentsBreadcrumbs");
            } catch (Throwable th) {
                this.z.setEnableAppComponentBreadcrumbs(false);
                sentryAndroidOptions.getLogger().k(r5.INFO, th, "ComponentCallbacks2 is not available.", new Object[0]);
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        try {
            this.x.unregisterComponentCallbacks(this);
        } catch (Throwable th) {
            SentryAndroidOptions sentryAndroidOptions = this.z;
            if (sentryAndroidOptions != null) {
                sentryAndroidOptions.getLogger().k(r5.DEBUG, th, "It was not possible to unregisterComponentCallbacks", new Object[0]);
            }
        }
        SentryAndroidOptions sentryAndroidOptions2 = this.z;
        if (sentryAndroidOptions2 != null) {
            sentryAndroidOptions2.getLogger().t(r5.DEBUG, "AppComponentsBreadcrumbsIntegration removed.", new Object[0]);
        }
    }

    public final void e(Runnable runnable) {
        SentryAndroidOptions sentryAndroidOptions = this.z;
        if (sentryAndroidOptions != null) {
            try {
                sentryAndroidOptions.getExecutorService().submit(runnable);
            } catch (Throwable th) {
                this.z.getLogger().k(r5.ERROR, th, "Failed to submit app components breadcrumb task", new Object[0]);
            }
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        e(new gv7(this, System.currentTimeMillis(), configuration));
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(final int i) {
        if (i >= 40 && !this.A.a()) {
            final long jCurrentTimeMillis = System.currentTimeMillis();
            e(new Runnable() { // from class: io.sentry.android.core.d0
                @Override // java.lang.Runnable
                public final void run() {
                    AppComponentsBreadcrumbsIntegration appComponentsBreadcrumbsIntegration = this.x;
                    if (appComponentsBreadcrumbsIntegration.y != null) {
                        io.sentry.g gVar = new io.sentry.g(jCurrentTimeMillis);
                        gVar.B = "system";
                        gVar.D = "device.event";
                        gVar.A = "Low memory";
                        gVar.d("LOW_MEMORY", "action");
                        gVar.d(Integer.valueOf(i), "level");
                        gVar.F = r5.WARNING;
                        appComponentsBreadcrumbsIntegration.y.f(gVar, AppComponentsBreadcrumbsIntegration.B);
                    }
                }
            });
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
    }
}
