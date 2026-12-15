package io.sentry.transport;

import io.sentry.ILogger;
import io.sentry.o0;
import io.sentry.r5;
import io.sentry.y4;
import io.sentry.z4;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class n extends ThreadPoolExecutor implements AutoCloseable {
    public final z4 A;
    public final io.sentry.d B;
    public final int x;
    public y4 y;
    public final ILogger z;

    public n(int i, o0 o0Var, a aVar, ILogger iLogger, z4 z4Var) {
        super(1, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), o0Var, aVar);
        this.y = null;
        this.B = new io.sentry.d(11);
        this.x = i;
        this.z = iLogger;
        this.A = z4Var;
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public final void afterExecute(Runnable runnable, Throwable th) {
        io.sentry.d dVar = this.B;
        try {
            super.afterExecute(runnable, th);
        } finally {
            q qVar = (q) dVar.x;
            int i = q.x;
            qVar.releaseShared(1);
        }
    }

    @Override // java.lang.AutoCloseable
    public final /* synthetic */ void close() {
        boolean zIsTerminated;
        if (this == ForkJoinPool.commonPool() || (zIsTerminated = isTerminated())) {
            return;
        }
        shutdown();
        boolean z = false;
        while (!zIsTerminated) {
            try {
                zIsTerminated = awaitTermination(1L, TimeUnit.DAYS);
            } catch (InterruptedException unused) {
                if (!z) {
                    shutdownNow();
                    z = true;
                }
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public final Future submit(Runnable runnable) {
        io.sentry.d dVar = this.B;
        q qVar = (q) dVar.x;
        q qVar2 = (q) dVar.x;
        int iA = q.a(qVar);
        int i = this.x;
        ILogger iLogger = this.z;
        z4 z4Var = this.A;
        if (iA >= i) {
            this.y = z4Var.now();
            iLogger.t(r5.WARNING, "Submit cancelled", new Object[0]);
            return new m();
        }
        q.b(qVar2);
        try {
            return super.submit(runnable);
        } catch (RejectedExecutionException e) {
            qVar2.releaseShared(1);
            this.y = z4Var.now();
            iLogger.m(r5.WARNING, "Submit rejected by thread pool executor", e);
            return new m();
        }
    }
}
