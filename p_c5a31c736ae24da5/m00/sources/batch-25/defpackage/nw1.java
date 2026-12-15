package defpackage;

import java.lang.reflect.Method;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class nw1 extends mw1 implements wc1 {
    public final Executor x;

    public nw1(Executor executor) {
        Method method;
        this.x = executor;
        Method method2 = dp0.a;
        try {
            ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = executor instanceof ScheduledThreadPoolExecutor ? (ScheduledThreadPoolExecutor) executor : null;
            if (scheduledThreadPoolExecutor != null && (method = dp0.a) != null) {
                method.invoke(scheduledThreadPoolExecutor, Boolean.TRUE);
            }
        } catch (Throwable unused) {
        }
    }

    public final ck1 J(long j, pb7 pb7Var, fv0 fv0Var) {
        Executor executor = this.x;
        ScheduledFuture<?> scheduledFutureSchedule = null;
        ScheduledExecutorService scheduledExecutorService = executor instanceof ScheduledExecutorService ? (ScheduledExecutorService) executor : null;
        if (scheduledExecutorService != null) {
            try {
                scheduledFutureSchedule = scheduledExecutorService.schedule(pb7Var, j, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e) {
                CancellationException cancellationException = new CancellationException("The task was rejected");
                cancellationException.initCause(e);
                qx4.d(fv0Var, cancellationException);
            }
        }
        return scheduledFutureSchedule != null ? new bk1(scheduledFutureSchedule) : o81.G.J(j, pb7Var, fv0Var);
    }

    public final void K(long j, xc0 xc0Var) {
        Executor executor = this.x;
        ScheduledFuture<?> scheduledFutureSchedule = null;
        ScheduledExecutorService scheduledExecutorService = executor instanceof ScheduledExecutorService ? (ScheduledExecutorService) executor : null;
        if (scheduledExecutorService != null) {
            jl2 jl2Var = new jl2(this, 16, xc0Var);
            fv0 fv0Var = xc0Var.B;
            try {
                scheduledFutureSchedule = scheduledExecutorService.schedule(jl2Var, j, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e) {
                CancellationException cancellationException = new CancellationException("The task was rejected");
                cancellationException.initCause(e);
                qx4.d(fv0Var, cancellationException);
            }
        }
        if (scheduledFutureSchedule != null) {
            xc0Var.x(new pc0(0, scheduledFutureSchedule));
        } else {
            o81.G.K(j, xc0Var);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        Executor executor = this.x;
        ExecutorService executorService = executor instanceof ExecutorService ? (ExecutorService) executor : null;
        if (executorService != null) {
            executorService.shutdown();
        }
    }

    public final void dispatch(fv0 fv0Var, Runnable runnable) {
        try {
            this.x.execute(runnable);
        } catch (RejectedExecutionException e) {
            CancellationException cancellationException = new CancellationException("The task was rejected");
            cancellationException.initCause(e);
            qx4.d(fv0Var, cancellationException);
            ra1 ra1Var = xj1.a;
            m91.x.dispatch(fv0Var, runnable);
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof nw1) && ((nw1) obj).x == this.x;
    }

    public final int hashCode() {
        return System.identityHashCode(this.x);
    }

    @Override // defpackage.mw1
    public final Executor o0() {
        return this.x;
    }

    public final String toString() {
        return this.x.toString();
    }
}
