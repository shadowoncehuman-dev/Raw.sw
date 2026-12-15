package defpackage;

import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class o81 extends dv1 implements Runnable {
    public static final o81 G;
    public static final long H;
    private static volatile Thread _thread;
    private static volatile int debugStatus;

    static {
        Long l;
        o81 o81Var = new o81();
        G = o81Var;
        o81Var.u0(false);
        try {
            l = Long.getLong("kotlinx.coroutines.DefaultExecutor.keepAlive", 1000L);
        } catch (SecurityException unused) {
            l = 1000L;
        }
        H = TimeUnit.MILLISECONDS.toNanos(l.longValue());
    }

    public final void G0(Runnable runnable) {
        if (debugStatus == 4) {
            throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
        }
        super.G0(runnable);
    }

    public final ck1 J(long j, pb7 pb7Var, fv0 fv0Var) {
        long j2 = 0;
        if (j > 0) {
            j2 = j >= 9223372036854L ? Long.MAX_VALUE : 1000000 * j;
        }
        if (j2 >= 4611686018427387903L) {
            return gp4.x;
        }
        long jNanoTime = System.nanoTime();
        av1 av1Var = new av1(j2 + jNanoTime, pb7Var);
        P0(jNanoTime, av1Var);
        return av1Var;
    }

    public final Thread K0() {
        Thread thread;
        Thread thread2 = _thread;
        if (thread2 != null) {
            return thread2;
        }
        synchronized (this) {
            thread = _thread;
            if (thread == null) {
                thread = new Thread(this, "kotlinx.coroutines.DefaultExecutor");
                _thread = thread;
                thread.setContextClassLoader(G.getClass().getClassLoader());
                thread.setDaemon(true);
                thread.start();
            }
        }
        return thread;
    }

    public final void M0(long j, bv1 bv1Var) {
        throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
    }

    public final synchronized void S0() {
        int i = debugStatus;
        if (i == 2 || i == 3) {
            debugStatus = 3;
            O0();
            notifyAll();
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        ea7.a.set(this);
        try {
            synchronized (this) {
                int i = debugStatus;
                if (i == 2 || i == 3) {
                    _thread = null;
                    S0();
                    if (L0()) {
                        return;
                    }
                    K0();
                    return;
                }
                debugStatus = 1;
                notifyAll();
                long j = Long.MAX_VALUE;
                while (true) {
                    Thread.interrupted();
                    long jX0 = x0();
                    if (jX0 == Long.MAX_VALUE) {
                        long jNanoTime = System.nanoTime();
                        if (j == Long.MAX_VALUE) {
                            j = H + jNanoTime;
                        }
                        long j2 = j - jNanoTime;
                        if (j2 <= 0) {
                            _thread = null;
                            S0();
                            if (L0()) {
                                return;
                            }
                            K0();
                            return;
                        }
                        if (jX0 > j2) {
                            jX0 = j2;
                        }
                    } else {
                        j = Long.MAX_VALUE;
                    }
                    if (jX0 > 0) {
                        int i2 = debugStatus;
                        if (i2 == 2 || i2 == 3) {
                            _thread = null;
                            S0();
                            if (L0()) {
                                return;
                            }
                            K0();
                            return;
                        }
                        LockSupport.parkNanos(this, jX0);
                    }
                }
            }
        } catch (Throwable th) {
            _thread = null;
            S0();
            if (!L0()) {
                K0();
            }
            throw th;
        }
    }

    public final void shutdown() {
        debugStatus = 4;
        super.shutdown();
    }

    public final String toString() {
        return "DefaultExecutor";
    }
}
