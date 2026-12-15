package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class fg7 extends AtomicReference implements Runnable {
    public final Callable x;
    public final /* synthetic */ gg7 y;
    public static final zh z = new zh(2);
    public static final zh A = new zh(2);

    public fg7(gg7 gg7Var, Callable callable) {
        this.y = gg7Var;
        callable.getClass();
        this.x = callable;
    }

    public final void a(Thread thread) {
        Runnable runnable = (Runnable) get();
        l73 l73Var = null;
        boolean z2 = false;
        int i = 0;
        while (true) {
            boolean z3 = runnable instanceof l73;
            zh zhVar = A;
            if (!z3 && runnable != zhVar) {
                break;
            }
            if (z3) {
                l73Var = (l73) runnable;
            }
            i++;
            if (i <= 1000) {
                Thread.yield();
            } else if (runnable == zhVar || compareAndSet(runnable, zhVar)) {
                z2 = Thread.interrupted() || z2;
                LockSupport.park(l73Var);
            }
            runnable = (Runnable) get();
        }
        if (z2) {
            thread.interrupt();
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        Thread threadCurrentThread = Thread.currentThread();
        Object objCall = null;
        if (compareAndSet(null, threadCurrentThread)) {
            gg7 gg7Var = this.y;
            boolean zIsDone = gg7Var.isDone();
            zh zhVar = z;
            if (!zIsDone) {
                try {
                    objCall = this.x.call();
                } catch (Throwable th) {
                    try {
                        if (th instanceof InterruptedException) {
                            Thread.currentThread().interrupt();
                        }
                        if (!compareAndSet(threadCurrentThread, zhVar)) {
                            a(threadCurrentThread);
                        }
                        if (zIsDone) {
                            return;
                        }
                        gg7Var.l(th);
                        return;
                    } catch (Throwable th2) {
                        if (!compareAndSet(threadCurrentThread, zhVar)) {
                            a(threadCurrentThread);
                        }
                        if (!zIsDone) {
                            gg7Var.k(null);
                        }
                        throw th2;
                    }
                }
            }
            if (!compareAndSet(threadCurrentThread, zhVar)) {
                a(threadCurrentThread);
            }
            if (zIsDone) {
                return;
            }
            gg7Var.k(objCall);
        }
    }

    @Override // java.util.concurrent.atomic.AtomicReference
    public final String toString() {
        String str;
        Runnable runnable = (Runnable) get();
        if (runnable == z) {
            str = "running=[DONE]";
        } else if (runnable instanceof l73) {
            str = "running=[INTERRUPTED]";
        } else if (runnable instanceof Thread) {
            str = "running=[RUNNING ON " + ((Thread) runnable).getName() + "]";
        } else {
            str = "running=[NOT STARTED YET]";
        }
        StringBuilder sbO = pa3.o(str, ", ");
        sbO.append(this.x.toString());
        return sbO.toString();
    }
}
