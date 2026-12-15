package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class o77 {
    public static final o77 g = new o77((Boolean) null);
    public static final o77 h = new o77(Boolean.TRUE);
    public static final o77 i = new o77(Boolean.FALSE);
    public static final o77 j = new o77(0);
    public boolean b;
    public boolean c;
    public Object d;
    public Exception e;
    public final Object a = new Object();
    public final ArrayList f = new ArrayList();

    public o77(Boolean bool) {
        j(bool);
    }

    public final o77 a(pt0 pt0Var, Executor executor) {
        boolean z;
        executor.getClass();
        ax5 ax5Var = new ax5();
        synchronized (this.a) {
            synchronized (this.a) {
                z = this.b;
            }
            if (!z) {
                this.f.add(new j77(ax5Var, pt0Var, executor, 1));
            }
        }
        if (z) {
            try {
                executor.execute(new n77(pt0Var, this, ax5Var, 1));
            } catch (Exception e) {
                ax5Var.s(new ow1(e));
            }
        }
        return (o77) ax5Var.x;
    }

    public final o77 b(pt0 pt0Var, Executor executor) {
        boolean z;
        executor.getClass();
        ax5 ax5Var = new ax5();
        synchronized (this.a) {
            synchronized (this.a) {
                z = this.b;
            }
            if (!z) {
                this.f.add(new j77(ax5Var, pt0Var, executor, 0));
            }
        }
        if (z) {
            ra4.o(ax5Var, pt0Var, this, executor);
        }
        return (o77) ax5Var.x;
    }

    public final Exception c() {
        Exception exc;
        synchronized (this.a) {
            exc = this.e;
        }
        return exc;
    }

    public final Object d() {
        Object obj;
        synchronized (this.a) {
            obj = this.d;
        }
        return obj;
    }

    public final boolean e() {
        boolean z;
        synchronized (this.a) {
            z = this.c;
        }
        return z;
    }

    public final boolean f() {
        boolean z;
        synchronized (this.a) {
            z = c() != null;
        }
        return z;
    }

    public final o77 g(pt0 pt0Var, Executor executor) {
        executor.getClass();
        return b(new k77(0, pt0Var), executor);
    }

    public final void h() {
        synchronized (this.a) {
            Iterator it = this.f.iterator();
            while (it.hasNext()) {
                try {
                } catch (RuntimeException e) {
                    throw e;
                } catch (Exception e2) {
                    throw new RuntimeException(e2);
                }
            }
            this.f.clear();
        }
    }

    public final boolean i() {
        synchronized (this.a) {
            if (this.b) {
                return false;
            }
            this.b = true;
            this.c = true;
            this.a.notifyAll();
            h();
            return true;
        }
    }

    public final boolean j(Object obj) {
        synchronized (this.a) {
            if (this.b) {
                return false;
            }
            this.b = true;
            this.d = obj;
            this.a.notifyAll();
            h();
            return true;
        }
    }

    public o77() {
    }

    public o77(int i2) {
        i();
    }
}
