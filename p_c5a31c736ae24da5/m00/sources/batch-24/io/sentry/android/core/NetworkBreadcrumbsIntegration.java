package io.sentry.android.core;

import android.content.Context;
import io.sentry.ILogger;
import io.sentry.r5;
import java.io.Closeable;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class NetworkBreadcrumbsIntegration implements io.sentry.w1, Closeable {
    public volatile p1 A;
    public final Context x;
    public final o0 y;
    public final io.sentry.util.a z = new io.sentry.util.a();

    public NetworkBreadcrumbsIntegration(Context context, o0 o0Var) {
        Context applicationContext = context.getApplicationContext();
        this.x = applicationContext != null ? applicationContext : context;
        this.y = o0Var;
    }

    @Override // io.sentry.w1
    public final void Z(SentryAndroidOptions sentryAndroidOptions) {
        ILogger logger = sentryAndroidOptions.getLogger();
        r5 r5Var = r5.DEBUG;
        logger.t(r5Var, "NetworkBreadcrumbsIntegration enabled: %s", Boolean.valueOf(sentryAndroidOptions.isEnableNetworkEventBreadcrumbs()));
        if (sentryAndroidOptions.isEnableNetworkEventBreadcrumbs()) {
            this.y.getClass();
            io.sentry.util.a aVar = this.z;
            aVar.e();
            try {
                this.A = new p1(this.y, sentryAndroidOptions.getDateProvider());
                if (io.sentry.android.core.internal.util.b.p(this.x, sentryAndroidOptions.getLogger(), this.y, this.A)) {
                    sentryAndroidOptions.getLogger().t(r5Var, "NetworkBreadcrumbsIntegration installed.", new Object[0]);
                    io.sentry.util.c.a("NetworkBreadcrumbs");
                } else {
                    sentryAndroidOptions.getLogger().t(r5Var, "NetworkBreadcrumbsIntegration not installed.", new Object[0]);
                }
                aVar.close();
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
        io.sentry.util.a aVar = this.z;
        aVar.e();
        try {
            p1 p1Var = this.A;
            this.A = null;
            aVar.close();
            if (p1Var != null) {
                io.sentry.util.a aVar2 = io.sentry.android.core.internal.util.b.K;
                aVar2.e();
                try {
                    io.sentry.android.core.internal.util.b.L.remove(p1Var);
                    aVar2.close();
                } catch (Throwable th) {
                    try {
                        aVar2.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            }
        } catch (Throwable th3) {
            try {
                aVar.close();
            } catch (Throwable th4) {
                th3.addSuppressed(th4);
            }
            throw th3;
        }
    }
}
