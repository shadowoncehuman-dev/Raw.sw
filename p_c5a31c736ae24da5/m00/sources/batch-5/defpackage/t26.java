package defpackage;

import android.os.Looper;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class t26 implements x26, Future, h77 {
    public h26 A;
    public boolean B;
    public boolean C;
    public boolean D;
    public yn2 E;
    public final int x;
    public final int y;
    public Object z;

    public t26(int i, int i2) {
        this.x = i;
        this.y = i2;
    }

    public final synchronized h26 c() {
        return this.A;
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        synchronized (this) {
            try {
                if (isDone()) {
                    return false;
                }
                this.B = true;
                notifyAll();
                h26 h26Var = null;
                if (z) {
                    h26 h26Var2 = this.A;
                    this.A = null;
                    h26Var = h26Var2;
                }
                if (h26Var != null) {
                    h26Var.clear();
                }
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final synchronized boolean d(Object obj, Object obj2, h77 h77Var, u21 u21Var) {
        this.C = true;
        this.z = obj;
        notifyAll();
        return false;
    }

    public final void f(nq6 nq6Var) throws Throwable {
        nq6Var.g(this.x, this.y);
    }

    public final synchronized void g(h26 h26Var) {
        this.A = h26Var;
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) {
        return n(Long.valueOf(timeUnit.toMillis(j)));
    }

    public final synchronized void i(Object obj) {
    }

    @Override // java.util.concurrent.Future
    public final synchronized boolean isCancelled() {
        return this.B;
    }

    @Override // java.util.concurrent.Future
    public final synchronized boolean isDone() {
        return this.B || this.C || this.D;
    }

    public final synchronized void j() {
    }

    public final synchronized boolean k(yn2 yn2Var, Object obj, h77 h77Var) {
        this.D = true;
        this.E = yn2Var;
        notifyAll();
        return false;
    }

    public final synchronized Object n(Long l) {
        if (!isDone() && Looper.myLooper() == Looper.getMainLooper()) {
            throw new IllegalArgumentException("You must call this method on a background thread");
        }
        if (this.B) {
            throw new CancellationException();
        }
        if (this.D) {
            throw new ExecutionException(this.E);
        }
        if (this.C) {
            return this.z;
        }
        if (l == null) {
            wait(0L);
        } else if (l.longValue() > 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jLongValue = l.longValue() + jCurrentTimeMillis;
            while (!isDone() && jCurrentTimeMillis < jLongValue) {
                wait(jLongValue - jCurrentTimeMillis);
                jCurrentTimeMillis = System.currentTimeMillis();
            }
        }
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        if (this.D) {
            throw new ExecutionException(this.E);
        }
        if (this.B) {
            throw new CancellationException();
        }
        if (!this.C) {
            throw new TimeoutException();
        }
        return this.z;
    }

    public final String toString() {
        h26 h26Var;
        String str;
        String strJ = bv0.j(new StringBuilder(), super.toString(), "[status=");
        synchronized (this) {
            try {
                h26Var = null;
                if (this.B) {
                    str = "CANCELLED";
                } else if (this.D) {
                    str = "FAILURE";
                } else if (this.C) {
                    str = "SUCCESS";
                } else {
                    str = "PENDING";
                    h26Var = this.A;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (h26Var == null) {
            return bv0.i(strJ, str, "]");
        }
        return strJ + str + ", request=[" + h26Var + "]]";
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        try {
            return n(null);
        } catch (TimeoutException e) {
            p70.g(e);
            return null;
        }
    }

    public final void a() {
    }

    public final void b() {
    }

    public final void l() {
    }

    public final void m() {
    }

    public final void e(nq6 nq6Var) {
    }
}
