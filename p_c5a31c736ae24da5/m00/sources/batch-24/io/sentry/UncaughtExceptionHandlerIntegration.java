package io.sentry;

import io.sentry.android.core.SentryAndroidOptions;
import java.io.Closeable;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class UncaughtExceptionHandlerIntegration implements w1, Thread.UncaughtExceptionHandler, Closeable {
    public static final io.sentry.util.a B = new io.sentry.util.a();
    public boolean A;
    public Thread.UncaughtExceptionHandler x;
    public l4 y;
    public SentryAndroidOptions z;

    @Override // io.sentry.w1
    public final void Z(SentryAndroidOptions sentryAndroidOptions) {
        UncaughtExceptionHandlerIntegration uncaughtExceptionHandlerIntegration;
        l4 l4Var;
        l4 l4Var2 = l4.a;
        if (this.A) {
            sentryAndroidOptions.getLogger().t(r5.ERROR, "Attempt to register a UncaughtExceptionHandlerIntegration twice.", new Object[0]);
            return;
        }
        this.A = true;
        this.y = l4Var2;
        this.z = sentryAndroidOptions;
        ILogger logger = sentryAndroidOptions.getLogger();
        r5 r5Var = r5.DEBUG;
        logger.t(r5Var, "UncaughtExceptionHandlerIntegration enabled: %s", Boolean.valueOf(this.z.isEnableUncaughtExceptionHandler()));
        if (this.z.isEnableUncaughtExceptionHandler()) {
            io.sentry.util.a aVar = B;
            aVar.e();
            try {
                Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
                if (defaultUncaughtExceptionHandler != null) {
                    this.z.getLogger().t(r5Var, "default UncaughtExceptionHandler class='" + defaultUncaughtExceptionHandler.getClass().getName() + "'", new Object[0]);
                    if (!(defaultUncaughtExceptionHandler instanceof UncaughtExceptionHandlerIntegration) || (l4Var = (uncaughtExceptionHandlerIntegration = (UncaughtExceptionHandlerIntegration) defaultUncaughtExceptionHandler).y) == null) {
                        this.x = defaultUncaughtExceptionHandler;
                    } else {
                        h1 h1Var = r4.a;
                        l4Var.getClass();
                        this.x = uncaughtExceptionHandlerIntegration.x;
                    }
                }
                Thread.setDefaultUncaughtExceptionHandler(this);
                aVar.close();
                this.z.getLogger().t(r5Var, "UncaughtExceptionHandlerIntegration installed.", new Object[0]);
                io.sentry.util.c.a("UncaughtExceptionHandler");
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
        io.sentry.util.a aVar = B;
        aVar.e();
        try {
            if (this == Thread.getDefaultUncaughtExceptionHandler()) {
                Thread.setDefaultUncaughtExceptionHandler(this.x);
                SentryAndroidOptions sentryAndroidOptions = this.z;
                if (sentryAndroidOptions != null) {
                    sentryAndroidOptions.getLogger().t(r5.DEBUG, "UncaughtExceptionHandlerIntegration removed.", new Object[0]);
                }
            } else {
                e(Thread.getDefaultUncaughtExceptionHandler(), new HashSet());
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

    public final void e(Thread.UncaughtExceptionHandler uncaughtExceptionHandler, HashSet hashSet) {
        if (uncaughtExceptionHandler == null) {
            SentryAndroidOptions sentryAndroidOptions = this.z;
            if (sentryAndroidOptions != null) {
                sentryAndroidOptions.getLogger().t(r5.DEBUG, "Found no UncaughtExceptionHandler to remove.", new Object[0]);
                return;
            }
            return;
        }
        if (!hashSet.add(uncaughtExceptionHandler)) {
            SentryAndroidOptions sentryAndroidOptions2 = this.z;
            if (sentryAndroidOptions2 != null) {
                sentryAndroidOptions2.getLogger().t(r5.WARNING, "Cycle detected in UncaughtExceptionHandler chain while removing handler.", new Object[0]);
                return;
            }
            return;
        }
        if (uncaughtExceptionHandler instanceof UncaughtExceptionHandlerIntegration) {
            UncaughtExceptionHandlerIntegration uncaughtExceptionHandlerIntegration = (UncaughtExceptionHandlerIntegration) uncaughtExceptionHandler;
            Thread.UncaughtExceptionHandler uncaughtExceptionHandler2 = uncaughtExceptionHandlerIntegration.x;
            if (this != uncaughtExceptionHandler2) {
                e(uncaughtExceptionHandler2, hashSet);
                return;
            }
            uncaughtExceptionHandlerIntegration.x = this.x;
            SentryAndroidOptions sentryAndroidOptions3 = this.z;
            if (sentryAndroidOptions3 != null) {
                sentryAndroidOptions3.getLogger().t(r5.DEBUG, "UncaughtExceptionHandlerIntegration removed.", new Object[0]);
            }
        }
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th) {
        io.sentry.protocol.w wVar;
        SentryAndroidOptions sentryAndroidOptions = this.z;
        if (sentryAndroidOptions == null || this.y == null) {
            return;
        }
        sentryAndroidOptions.getLogger().t(r5.INFO, "Uncaught exception received.", new Object[0]);
        try {
            p7 p7Var = new p7(this.z.getFlushTimeoutMillis(), this.z.getLogger());
            io.sentry.protocol.o oVar = new io.sentry.protocol.o();
            oVar.A = Boolean.FALSE;
            oVar.x = "UncaughtExceptionHandler";
            h5 h5Var = new h5(new io.sentry.exception.a(oVar, th, thread, false));
            h5Var.R = r5.FATAL;
            if (this.y.n() == null && (wVar = ((v4) h5Var).x) != null) {
                p7Var.g(wVar);
            }
            l0 l0VarF = io.sentry.util.c.f(p7Var);
            boolean zEquals = this.y.y(h5Var, l0VarF).equals(io.sentry.protocol.w.y);
            io.sentry.hints.e eVar = (io.sentry.hints.e) l0VarF.c("sentry:eventDropReason", io.sentry.hints.e.class);
            if ((!zEquals || io.sentry.hints.e.MULTITHREADED_DEDUPLICATION.equals(eVar)) && !p7Var.d()) {
                this.z.getLogger().t(r5.WARNING, "Timed out waiting to flush event to disk before crashing. Event: %s", ((v4) h5Var).x);
            }
        } catch (Throwable th2) {
            this.z.getLogger().m(r5.ERROR, "Error sending uncaught exception to Sentry.", th2);
        }
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.x;
        SentryAndroidOptions sentryAndroidOptions2 = this.z;
        if (uncaughtExceptionHandler != null) {
            sentryAndroidOptions2.getLogger().t(r5.INFO, "Invoking inner uncaught exception handler.", new Object[0]);
            this.x.uncaughtException(thread, th);
        } else if (sentryAndroidOptions2.isPrintUncaughtStackTrace()) {
            th.printStackTrace();
        }
    }
}
