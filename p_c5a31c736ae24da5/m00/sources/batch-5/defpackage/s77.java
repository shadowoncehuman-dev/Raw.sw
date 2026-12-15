package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class s77 {
    public static final ExecutorService g;
    public static final h30 h;
    public static final s77 i;
    public static final s77 j;
    public boolean b;
    public boolean c;
    public Object d;
    public Exception e;
    public final Object a = new Object();
    public ArrayList f = new ArrayList();

    static {
        i30 i30Var = i30.c;
        g = i30Var.a;
        h = i30Var.b;
        af8 af8Var = ja.b.a;
        new s77((Boolean) null);
        i = new s77(Boolean.TRUE);
        j = new s77(Boolean.FALSE);
        new s77(0);
    }

    public s77(Boolean bool) {
        g(bool);
    }

    public static s77 a(Callable callable, Executor executor) {
        u77 u77Var = new u77();
        try {
            executor.execute(new jl2(u77Var, 22, callable));
        } catch (Exception e) {
            u77Var.b(new pw1(e));
        }
        return (s77) u77Var.x;
    }

    public static s77 b(Exception exc) {
        s77 s77Var = new s77();
        synchronized (s77Var.a) {
            try {
                if (s77Var.b) {
                    a66.m("Cannot set the error on a completed task.");
                    return null;
                }
                s77Var.b = true;
                s77Var.e = exc;
                s77Var.a.notifyAll();
                s77Var.e();
                return s77Var;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final Exception c() {
        Exception exc;
        synchronized (this.a) {
            exc = this.e;
        }
        return exc;
    }

    public final boolean d() {
        boolean z;
        synchronized (this.a) {
            z = c() != null;
        }
        return z;
    }

    public final void e() {
        synchronized (this.a) {
            Iterator it = this.f.iterator();
            while (it.hasNext()) {
                try {
                    ((st0) it.next()).a(this);
                } catch (RuntimeException e) {
                    throw e;
                } catch (Exception e2) {
                    throw new RuntimeException(e2);
                }
            }
            this.f = null;
        }
    }

    public final boolean f() {
        synchronized (this.a) {
            try {
                if (this.b) {
                    return false;
                }
                this.b = true;
                this.c = true;
                this.a.notifyAll();
                e();
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean g(Object obj) {
        synchronized (this.a) {
            try {
                if (this.b) {
                    return false;
                }
                this.b = true;
                this.d = obj;
                this.a.notifyAll();
                e();
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public s77() {
    }

    public s77(int i2) {
        f();
    }
}
