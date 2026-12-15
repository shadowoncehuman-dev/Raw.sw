package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ii8 extends lj8 {
    public static final AtomicLong I = new AtomicLong(Long.MIN_VALUE);
    public gi8 A;
    public gi8 B;
    public final PriorityBlockingQueue C;
    public final LinkedBlockingQueue D;
    public final di8 E;
    public final di8 F;
    public final Object G;
    public final Semaphore H;

    public ii8(ni8 ni8Var) {
        super(ni8Var);
        this.G = new Object();
        this.H = new Semaphore(2);
        this.C = new PriorityBlockingQueue();
        this.D = new LinkedBlockingQueue();
        this.E = new di8(this, "Thread death: Uncaught exception on worker thread");
        this.F = new di8(this, "Thread death: Uncaught exception on network thread");
    }

    public final void f1() {
        if (Thread.currentThread() == this.A) {
            return;
        }
        a66.m("Call expected from worker thread");
    }

    @Override // defpackage.lj8
    public final boolean h1() {
        return false;
    }

    public final void k1() {
        if (Thread.currentThread() == this.B) {
            return;
        }
        a66.m("Call expected from network thread");
    }

    public final void l1() {
        if (Thread.currentThread() != this.A) {
            return;
        }
        a66.m("Call not expected from worker thread");
    }

    public final boolean m1() {
        return Thread.currentThread() == this.A;
    }

    public final fi8 n1(Callable callable) {
        i1();
        fi8 fi8Var = new fi8(this, callable, false);
        if (Thread.currentThread() != this.A) {
            t1(fi8Var);
            return fi8Var;
        }
        if (!this.C.isEmpty()) {
            yg8 yg8Var = ((ni8) ((ko8) this).y).C;
            ni8.g(yg8Var);
            yg8Var.G.b("Callable skipped the worker queue.");
        }
        fi8Var.run();
        return fi8Var;
    }

    public final fi8 o1(Callable callable) {
        i1();
        fi8 fi8Var = new fi8(this, callable, true);
        if (Thread.currentThread() == this.A) {
            fi8Var.run();
            return fi8Var;
        }
        t1(fi8Var);
        return fi8Var;
    }

    public final void p1(Runnable runnable) {
        i1();
        lq7.l(runnable);
        t1(new fi8(this, runnable, false, "Task exception on worker thread"));
    }

    public final Object q1(AtomicReference atomicReference, long j, String str, Runnable runnable) {
        synchronized (atomicReference) {
            ii8 ii8Var = ((ni8) ((ko8) this).y).D;
            ni8.g(ii8Var);
            ii8Var.p1(runnable);
            try {
                atomicReference.wait(j);
            } catch (InterruptedException unused) {
                yg8 yg8Var = ((ni8) ((ko8) this).y).C;
                ni8.g(yg8Var);
                a20 a20Var = yg8Var.G;
                StringBuilder sb = new StringBuilder(str.length() + 24);
                sb.append("Interrupted waiting for ");
                sb.append(str);
                a20Var.b(sb.toString());
                return null;
            }
        }
        Object obj = atomicReference.get();
        if (obj == null) {
            yg8 yg8Var2 = ((ni8) ((ko8) this).y).C;
            ni8.g(yg8Var2);
            yg8Var2.G.b("Timed out waiting for ".concat(str));
        }
        return obj;
    }

    public final void r1(Runnable runnable) {
        i1();
        t1(new fi8(this, runnable, true, "Task exception on worker thread"));
    }

    public final void s1(Runnable runnable) {
        i1();
        fi8 fi8Var = new fi8(this, runnable, false, "Task exception on network thread");
        synchronized (this.G) {
            try {
                LinkedBlockingQueue linkedBlockingQueue = this.D;
                linkedBlockingQueue.add(fi8Var);
                gi8 gi8Var = this.B;
                if (gi8Var == null) {
                    gi8 gi8Var2 = new gi8(this, "Measurement Network", linkedBlockingQueue);
                    this.B = gi8Var2;
                    gi8Var2.setUncaughtExceptionHandler(this.F);
                    this.B.start();
                } else {
                    Object obj = gi8Var.x;
                    synchronized (obj) {
                        obj.notifyAll();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void t1(fi8 fi8Var) {
        synchronized (this.G) {
            try {
                PriorityBlockingQueue priorityBlockingQueue = this.C;
                priorityBlockingQueue.add(fi8Var);
                gi8 gi8Var = this.A;
                if (gi8Var == null) {
                    gi8 gi8Var2 = new gi8(this, "Measurement Worker", priorityBlockingQueue);
                    this.A = gi8Var2;
                    gi8Var2.setUncaughtExceptionHandler(this.E);
                    this.A.start();
                } else {
                    Object obj = gi8Var.x;
                    synchronized (obj) {
                        obj.notifyAll();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
