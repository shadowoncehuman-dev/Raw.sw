package io.sentry.android.core;

import io.sentry.ILogger;
import io.sentry.l4;
import io.sentry.o3;
import io.sentry.r5;
import java.io.Closeable;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class EnvelopeFileObserverIntegration implements io.sentry.w1, Closeable {
    public b1 x;
    public ILogger y;
    public boolean z = false;
    public final io.sentry.util.a A = new io.sentry.util.a();

    /* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
    public static final class OutboxEnvelopeFileObserverIntegration extends EnvelopeFileObserverIntegration {
    }

    @Override // io.sentry.w1
    public final void Z(SentryAndroidOptions sentryAndroidOptions) {
        this.y = sentryAndroidOptions.getLogger();
        String outboxPath = sentryAndroidOptions.getOutboxPath();
        ILogger iLogger = this.y;
        if (outboxPath == null) {
            iLogger.t(r5.WARNING, "Null given as a path to EnvelopeFileObserverIntegration. Nothing will be registered.", new Object[0]);
            return;
        }
        iLogger.t(r5.DEBUG, "Registering EnvelopeFileObserverIntegration for path: %s", outboxPath);
        try {
            sentryAndroidOptions.getExecutorService().submit(new a2(this, sentryAndroidOptions, outboxPath, 3));
        } catch (Throwable th) {
            this.y.m(r5.DEBUG, "Failed to start EnvelopeFileObserverIntegration on executor thread.", th);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        io.sentry.util.a aVar = this.A;
        aVar.e();
        try {
            this.z = true;
            aVar.close();
            b1 b1Var = this.x;
            if (b1Var != null) {
                b1Var.stopWatching();
                ILogger iLogger = this.y;
                if (iLogger != null) {
                    iLogger.t(r5.DEBUG, "EnvelopeFileObserverIntegration removed.", new Object[0]);
                }
            }
        } catch (Throwable th) {
            try {
                aVar.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public final void e(SentryAndroidOptions sentryAndroidOptions, String str) {
        if (!io.sentry.util.c.e(new File(str))) {
            sentryAndroidOptions.getLogger().t(r5.ERROR, "Failed to create outbox dir %s", str);
        }
        b1 b1Var = new b1(str, new o3(l4.a, sentryAndroidOptions.getEnvelopeReader(), sentryAndroidOptions.getSerializer(), sentryAndroidOptions.getLogger(), sentryAndroidOptions.getFlushTimeoutMillis(), sentryAndroidOptions.getMaxQueueSize()), sentryAndroidOptions.getLogger(), sentryAndroidOptions.getFlushTimeoutMillis());
        this.x = b1Var;
        try {
            b1Var.startWatching();
            sentryAndroidOptions.getLogger().t(r5.DEBUG, "EnvelopeFileObserverIntegration installed.", new Object[0]);
            io.sentry.util.c.a("EnvelopeFileObserver");
        } catch (Throwable th) {
            sentryAndroidOptions.getLogger().m(r5.ERROR, "Failed to initialize EnvelopeFileObserverIntegration.", th);
        }
    }
}
