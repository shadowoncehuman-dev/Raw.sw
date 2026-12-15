package defpackage;

import java.util.List;
import java.util.concurrent.AbstractExecutorService;
import java.util.concurrent.Executor;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ta1 extends AbstractExecutorService implements uj6, AutoCloseable {
    public static final /* synthetic */ int E = 0;
    public final LinkedBlockingQueue A;
    public final c7 B;
    public final AtomicInteger C;
    public final AtomicInteger D;
    public final String x;
    public final Executor y;
    public volatile int z;

    public ta1(Executor executor) {
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        this.x = "SerialExecutor";
        this.y = executor;
        this.z = 1;
        this.A = linkedBlockingQueue;
        this.B = new c7(8, this);
        this.C = new AtomicInteger(0);
        this.D = new AtomicInteger(0);
    }

    @Override // java.util.concurrent.ExecutorService
    public final boolean awaitTermination(long j, TimeUnit timeUnit) {
        throw new UnsupportedOperationException();
    }

    @Override // java.lang.AutoCloseable
    public final /* synthetic */ void close() {
        if (this == ForkJoinPool.commonPool()) {
            return;
        }
        shutdown();
        throw null;
    }

    public final void e(Runnable runnable) {
        if (runnable == null) {
            of7.p("runnable parameter is null");
            return;
        }
        LinkedBlockingQueue linkedBlockingQueue = this.A;
        boolean zOffer = linkedBlockingQueue.offer(runnable);
        String str = this.x;
        if (!zOffer) {
            StringBuilder sbO = pa3.o(str, " queue is full, size=");
            sbO.append(linkedBlockingQueue.size());
            throw new RejectedExecutionException(sbO.toString());
        }
        int size = linkedBlockingQueue.size();
        AtomicInteger atomicInteger = this.D;
        int i = atomicInteger.get();
        if (size > i && atomicInteger.compareAndSet(i, size)) {
            g12.l(ta1.class, "%s: max pending work in queue = %d", str, Integer.valueOf(size));
        }
        i();
    }

    @Override // java.util.concurrent.Executor
    public final synchronized void execute(Runnable runnable) {
        e(runnable);
    }

    public final void i() {
        int i = this.C.get();
        while (i < this.z) {
            int i2 = i + 1;
            boolean zCompareAndSet = this.C.compareAndSet(i, i2);
            String str = this.x;
            if (zCompareAndSet) {
                g12.m(ta1.class, "%s: starting worker %d of %d", str, Integer.valueOf(i2), Integer.valueOf(this.z));
                this.y.execute(this.B);
                return;
            } else {
                g12.n("%s: race in startWorkerIfNeeded; retrying", str, ta1.class);
                i = this.C.get();
            }
        }
    }

    @Override // java.util.concurrent.ExecutorService
    public final boolean isShutdown() {
        return false;
    }

    @Override // java.util.concurrent.ExecutorService
    public final boolean isTerminated() {
        return false;
    }

    @Override // java.util.concurrent.ExecutorService
    public final void shutdown() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.concurrent.ExecutorService
    public final List shutdownNow() {
        throw new UnsupportedOperationException();
    }
}
