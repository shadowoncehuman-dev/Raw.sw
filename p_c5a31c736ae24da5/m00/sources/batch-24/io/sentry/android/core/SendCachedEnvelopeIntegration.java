package io.sentry.android.core;

import io.sentry.ILogger;
import io.sentry.l4;
import io.sentry.n4;
import io.sentry.r5;
import java.io.Closeable;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
final class SendCachedEnvelopeIntegration implements io.sentry.w1, io.sentry.t0, Closeable {
    public io.sentry.u0 A;
    public l4 B;
    public SentryAndroidOptions C;
    public pb1 D;
    public final n4 x;
    public final io.sentry.util.g y;
    public final AtomicBoolean z = new AtomicBoolean(false);
    public final AtomicBoolean E = new AtomicBoolean(false);
    public final AtomicBoolean F = new AtomicBoolean(false);
    public final io.sentry.util.a G = new io.sentry.util.a();

    public SendCachedEnvelopeIntegration(n4 n4Var, io.sentry.util.g gVar) {
        this.x = n4Var;
        this.y = gVar;
    }

    @Override // io.sentry.w1
    public final void Z(SentryAndroidOptions sentryAndroidOptions) {
        l4 l4Var = l4.a;
        this.B = l4Var;
        this.C = sentryAndroidOptions;
        String cacheDirPath = sentryAndroidOptions.getCacheDirPath();
        ILogger logger = sentryAndroidOptions.getLogger();
        this.x.getClass();
        if (!n4.b(cacheDirPath, logger)) {
            sentryAndroidOptions.getLogger().t(r5.ERROR, "No cache dir path is defined in options.", new Object[0]);
        } else {
            io.sentry.util.c.a("SendCachedEnvelope");
            e(l4Var, this.C);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.F.set(true);
        io.sentry.u0 u0Var = this.A;
        if (u0Var != null) {
            u0Var.l0(this);
        }
    }

    public final void e(l4 l4Var, SentryAndroidOptions sentryAndroidOptions) {
        try {
            io.sentry.util.a aVar = this.G;
            aVar.e();
            try {
                Future futureSubmit = sentryAndroidOptions.getExecutorService().submit(new a2(this, sentryAndroidOptions, l4Var, 0));
                if (((Boolean) this.y.a()).booleanValue() && this.z.compareAndSet(false, true)) {
                    sentryAndroidOptions.getLogger().t(r5.DEBUG, "Startup Crash marker exists, blocking flush.", new Object[0]);
                    try {
                        futureSubmit.get(sentryAndroidOptions.getStartupCrashFlushTimeoutMillis(), TimeUnit.MILLISECONDS);
                    } catch (TimeoutException unused) {
                        sentryAndroidOptions.getLogger().t(r5.DEBUG, "Synchronous send timed out, continuing in the background.", new Object[0]);
                    }
                }
                sentryAndroidOptions.getLogger().t(r5.DEBUG, "SendCachedEnvelopeIntegration installed.", new Object[0]);
                aVar.close();
            } catch (Throwable th) {
                try {
                    aVar.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (RejectedExecutionException e) {
            sentryAndroidOptions.getLogger().m(r5.ERROR, "Failed to call the executor. Cached events will not be sent. Did you call Sentry.close()?", e);
        } catch (Throwable th3) {
            sentryAndroidOptions.getLogger().m(r5.ERROR, "Failed to call the executor. Cached events will not be sent", th3);
        }
    }

    @Override // io.sentry.t0
    public final void w(io.sentry.s0 s0Var) {
        SentryAndroidOptions sentryAndroidOptions;
        l4 l4Var = this.B;
        if (l4Var == null || (sentryAndroidOptions = this.C) == null || s0Var == io.sentry.s0.DISCONNECTED) {
            return;
        }
        e(l4Var, sentryAndroidOptions);
    }
}
