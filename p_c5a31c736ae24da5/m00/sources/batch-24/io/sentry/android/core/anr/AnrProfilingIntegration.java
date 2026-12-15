package io.sentry.android.core.anr;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import io.sentry.ILogger;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.android.core.e0;
import io.sentry.android.core.h0;
import io.sentry.p4;
import io.sentry.r5;
import io.sentry.util.o;
import io.sentry.w1;
import io.sentry.w2;
import java.io.Closeable;
import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class AnrProfilingIntegration implements w1, Closeable, e0, Runnable {
    public volatile d E;
    public volatile SentryAndroidOptions G;
    public volatile Handler K;
    public volatile Thread L;
    public final AtomicBoolean x = new AtomicBoolean(true);
    public final p4 y = new p4(12, this);
    public final io.sentry.util.a z = new io.sentry.util.a();
    public final io.sentry.util.a A = new io.sentry.util.a();
    public volatile long B = SystemClock.uptimeMillis();
    public final AtomicInteger C = new AtomicInteger();
    public volatile a D = a.IDLE;
    public volatile ILogger F = w2.x;
    public volatile Thread H = null;
    public volatile boolean I = false;
    public volatile boolean J = false;

    /* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
    public enum a {
        IDLE,
        SUSPICIOUS,
        ANR_DETECTED
    }

    @Override // io.sentry.w1
    public final void Z(SentryAndroidOptions sentryAndroidOptions) {
        this.G = sentryAndroidOptions;
        this.F = sentryAndroidOptions.getLogger();
        if (this.G.isAnrProfilingEnabled()) {
            if (this.G.getCacheDirPath() == null) {
                this.F.t(r5.WARNING, "ANR Profiling is enabled but cacheDirPath is not set", new Object[0]);
                return;
            }
            Looper mainLooper = Looper.getMainLooper();
            this.L = mainLooper.getThread();
            this.K = new Handler(mainLooper);
            io.sentry.util.c.a("AnrProfiling");
            h0.B.e(this);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.x.set(false);
        h0.B.q(this);
        Handler handler = this.K;
        if (handler != null) {
            handler.removeCallbacks(this.y);
        }
        Thread thread = this.H;
        if (thread != null) {
            synchronized (this) {
                notifyAll();
            }
            thread.interrupt();
        }
        SentryAndroidOptions sentryAndroidOptions = this.G;
        io.sentry.util.a aVar = this.A;
        aVar.e();
        try {
            d dVar = this.E;
            this.E = null;
            aVar.close();
            if (sentryAndroidOptions != null) {
                try {
                    sentryAndroidOptions.getExecutorService().submit(new f(this, 0, dVar));
                } catch (Throwable unused) {
                    this.F.t(r5.WARNING, "Failed to submit AnrProfileManager close", new Object[0]);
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

    @Override // io.sentry.android.core.e0
    public final void e() {
        if (this.x.get()) {
            io.sentry.util.a aVar = this.z;
            aVar.e();
            try {
                if (this.J) {
                    aVar.close();
                    return;
                }
                this.J = true;
                this.y.run();
                Thread thread = this.H;
                if (thread != null && thread.isAlive()) {
                    synchronized (this) {
                        notifyAll();
                    }
                }
                if (thread == null || !thread.isAlive()) {
                    Thread thread2 = new Thread(this, "AnrProfilingIntegration");
                    thread2.setDaemon(true);
                    thread2.start();
                    this.H = thread2;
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

    @Override // io.sentry.android.core.e0
    public final void i() {
        if (this.x.get()) {
            io.sentry.util.a aVar = this.z;
            aVar.e();
            try {
                this.J = false;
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

    public final void p(Thread thread) {
        long jUptimeMillis = SystemClock.uptimeMillis() - this.B;
        if (jUptimeMillis < 1000) {
            this.D = a.IDLE;
            this.I = false;
        }
        if (this.D == a.IDLE && jUptimeMillis > 1000) {
            ILogger iLogger = this.F;
            r5 r5Var = r5.DEBUG;
            if (iLogger.x(r5Var)) {
                this.F.t(r5Var, "ANR: main thread is suspicious", new Object[0]);
            }
            this.D = a.SUSPICIOUS;
            SentryAndroidOptions sentryAndroidOptions = this.G;
            Double anrProfilingSampleRate = sentryAndroidOptions != null ? sentryAndroidOptions.getAnrProfilingSampleRate() : null;
            if (anrProfilingSampleRate != null && o.a().c() < anrProfilingSampleRate.doubleValue()) {
                this.I = true;
            }
            if (this.I) {
                this.C.set(0);
                q().x.clear();
            }
        }
        if (this.I && (this.D == a.SUSPICIOUS || this.D == a.ANR_DETECTED)) {
            if (this.C.get() < 151) {
                long jUptimeMillis2 = SystemClock.uptimeMillis();
                g gVar = new g(System.currentTimeMillis(), thread.getStackTrace());
                long jUptimeMillis3 = SystemClock.uptimeMillis() - jUptimeMillis2;
                ILogger iLogger2 = this.F;
                r5 r5Var2 = r5.DEBUG;
                if (iLogger2.x(r5Var2)) {
                    this.F.t(r5Var2, "AnrWatchdog: capturing main thread stacktrace took " + jUptimeMillis3 + "ms", new Object[0]);
                }
                if (this.x.get()) {
                    this.C.incrementAndGet();
                    q().x.i(gVar);
                }
            } else {
                ILogger iLogger3 = this.F;
                r5 r5Var3 = r5.DEBUG;
                if (iLogger3.x(r5Var3)) {
                    this.F.t(r5Var3, "ANR: reached maximum number of collected stack traces, skipping further collection", new Object[0]);
                }
            }
        }
        if (this.D != a.SUSPICIOUS || jUptimeMillis <= 4000) {
            return;
        }
        ILogger iLogger4 = this.F;
        r5 r5Var4 = r5.DEBUG;
        if (iLogger4.x(r5Var4)) {
            this.F.t(r5Var4, "ANR: main thread ANR threshold reached", new Object[0]);
        }
        this.D = a.ANR_DETECTED;
    }

    public final d q() {
        io.sentry.util.a aVar = this.A;
        aVar.e();
        try {
            if (this.E == null) {
                SentryAndroidOptions sentryAndroidOptions = this.G;
                io.sentry.util.c.s(sentryAndroidOptions, "Options can't be null");
                String cacheDirPath = sentryAndroidOptions.getCacheDirPath();
                if (cacheDirPath == null) {
                    throw new IllegalStateException("cacheDirPath is required for ANR profiling");
                }
                File file = new File(cacheDirPath);
                e.b(file);
                this.E = new d(sentryAndroidOptions, new File(file, "anr_profile"));
            }
            d dVar = this.E;
            aVar.close();
            return dVar;
        } catch (Throwable th) {
            try {
                aVar.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        Handler handler = this.K;
        Thread thread = this.L;
        if (handler == null || thread == null) {
            return;
        }
        while (this.x.get() && !Thread.currentThread().isInterrupted()) {
            try {
                try {
                    if (this.J) {
                        p(thread);
                        handler.removeCallbacks(this.y);
                        handler.post(this.y);
                        Thread.sleep(66L);
                    } else {
                        synchronized (this) {
                            while (!this.J && this.x.get()) {
                                try {
                                    wait();
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                        }
                        this.y.run();
                    }
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                    return;
                }
            } catch (Throwable th2) {
                this.F.m(r5.WARNING, "Failed to execute AnrStacktraceIntegration", th2);
                return;
            }
        }
    }
}
