package io.sentry.android.core;

import android.content.Context;
import io.sentry.ILogger;
import io.sentry.r5;
import java.io.Closeable;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class AnrIntegration implements io.sentry.w1, Closeable {
    public static a B;
    public static final io.sentry.util.a C = new io.sentry.util.a();
    public SentryAndroidOptions A;
    public final Context x;
    public boolean y = false;
    public final io.sentry.util.a z = new io.sentry.util.a();

    public AnrIntegration(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.x = applicationContext != null ? applicationContext : context;
    }

    @Override // io.sentry.w1
    public final void Z(SentryAndroidOptions sentryAndroidOptions) {
        this.A = sentryAndroidOptions;
        sentryAndroidOptions.getLogger().t(r5.DEBUG, "AnrIntegration enabled: %s", Boolean.valueOf(sentryAndroidOptions.isAnrEnabled()));
        if (sentryAndroidOptions.isAnrEnabled()) {
            io.sentry.util.c.a("Anr");
            try {
                sentryAndroidOptions.getExecutorService().submit(new wp5(this, 25, sentryAndroidOptions));
            } catch (Throwable th) {
                sentryAndroidOptions.getLogger().m(r5.DEBUG, "Failed to start AnrIntegration on executor thread.", th);
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        io.sentry.util.a aVar = this.z;
        aVar.e();
        try {
            this.y = true;
            aVar.close();
            io.sentry.util.a aVar2 = C;
            aVar2.e();
            try {
                a aVar3 = B;
                if (aVar3 != null) {
                    aVar3.interrupt();
                    B = null;
                    SentryAndroidOptions sentryAndroidOptions = this.A;
                    if (sentryAndroidOptions != null) {
                        sentryAndroidOptions.getLogger().t(r5.DEBUG, "AnrIntegration removed.", new Object[0]);
                    }
                }
                aVar2.close();
            } catch (Throwable th) {
                try {
                    aVar2.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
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

    public final void e(SentryAndroidOptions sentryAndroidOptions) {
        io.sentry.util.a aVar = C;
        aVar.e();
        try {
            if (B == null) {
                ILogger logger = sentryAndroidOptions.getLogger();
                r5 r5Var = r5.DEBUG;
                logger.t(r5Var, "ANR timeout in milliseconds: %d", Long.valueOf(sentryAndroidOptions.getAnrTimeoutIntervalMillis()));
                a aVar2 = new a(sentryAndroidOptions.getAnrTimeoutIntervalMillis(), sentryAndroidOptions.isAnrReportInDebug(), new m60(this, 28, sentryAndroidOptions), sentryAndroidOptions.getLogger(), this.x);
                B = aVar2;
                aVar2.start();
                sentryAndroidOptions.getLogger().t(r5Var, "AnrIntegration installed.", new Object[0]);
            }
            aVar.close();
        } catch (Throwable th) {
            try {
                aVar.close();
                throw th;
            } catch (Throwable th2) {
                th.addSuppressed(th2);
                throw th;
            }
        }
    }
}
