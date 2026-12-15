package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class gg7 extends ic2 implements RunnableFuture {
    public volatile fg7 E;

    public gg7(Callable callable) {
        this.E = new fg7(this, callable);
    }

    @Override // defpackage.s2
    public final void b() {
        fg7 fg7Var;
        Object obj = this.x;
        if ((obj instanceof v1) && ((v1) obj).a && (fg7Var = this.E) != null) {
            zh zhVar = fg7.A;
            zh zhVar2 = fg7.z;
            Runnable runnable = (Runnable) fg7Var.get();
            if (runnable instanceof Thread) {
                l73 l73Var = new l73(fg7Var);
                l73.a(l73Var, Thread.currentThread());
                if (fg7Var.compareAndSet(runnable, l73Var)) {
                    try {
                        ((Thread) runnable).interrupt();
                        if (((Runnable) fg7Var.getAndSet(zhVar2)) == zhVar) {
                            LockSupport.unpark((Thread) runnable);
                        }
                    } catch (Throwable th) {
                        if (((Runnable) fg7Var.getAndSet(zhVar2)) == zhVar) {
                            LockSupport.unpark((Thread) runnable);
                        }
                        throw th;
                    }
                }
            }
        }
        this.E = null;
    }

    @Override // defpackage.s2
    public final String i() {
        fg7 fg7Var = this.E;
        if (fg7Var == null) {
            return super.i();
        }
        return "task=[" + fg7Var + "]";
    }

    @Override // java.util.concurrent.RunnableFuture, java.lang.Runnable
    public final void run() {
        fg7 fg7Var = this.E;
        if (fg7Var != null) {
            fg7Var.run();
        }
        this.E = null;
    }
}
