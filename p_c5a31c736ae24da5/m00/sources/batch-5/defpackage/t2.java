package defpackage;

import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class t2 implements et3 {
    public static final boolean A = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
    public static final Logger B = Logger.getLogger(t2.class.getName());
    public static final f66 C;
    public static final Object D;
    public volatile Object x;
    public volatile c2 y;
    public volatile r2 z;

    static {
        Throwable th;
        f66 i2Var;
        try {
            i2Var = new e2(AtomicReferenceFieldUpdater.newUpdater(r2.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(r2.class, r2.class, "b"), AtomicReferenceFieldUpdater.newUpdater(t2.class, r2.class, "z"), AtomicReferenceFieldUpdater.newUpdater(t2.class, c2.class, "y"), AtomicReferenceFieldUpdater.newUpdater(t2.class, Object.class, "x"));
            th = null;
        } catch (Throwable th2) {
            th = th2;
            i2Var = new i2();
        }
        C = i2Var;
        if (th != null) {
            B.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
        D = new Object();
    }

    public static void b(t2 t2Var) {
        c2 c2Var;
        c2 c2Var2;
        c2 c2Var3 = null;
        while (true) {
            r2 r2Var = t2Var.z;
            if (C.h(t2Var, r2Var, r2.c)) {
                while (r2Var != null) {
                    Thread thread = r2Var.a;
                    if (thread != null) {
                        r2Var.a = null;
                        LockSupport.unpark(thread);
                    }
                    r2Var = r2Var.b;
                }
                do {
                    c2Var = t2Var.y;
                } while (!C.f(t2Var, c2Var, c2.d));
                while (true) {
                    c2Var2 = c2Var3;
                    c2Var3 = c2Var;
                    if (c2Var3 == null) {
                        break;
                    }
                    c2Var = c2Var3.c;
                    c2Var3.c = c2Var2;
                }
                while (c2Var2 != null) {
                    c2Var3 = c2Var2.c;
                    Runnable runnable = c2Var2.a;
                    if (runnable instanceof g2) {
                        g2 g2Var = (g2) runnable;
                        t2Var = g2Var.x;
                        if (t2Var.x == g2Var) {
                            if (C.g(t2Var, g2Var, e(g2Var.y))) {
                            }
                        } else {
                            continue;
                        }
                    } else {
                        c(runnable, c2Var2.b);
                    }
                    c2Var2 = c2Var3;
                }
                return;
            }
        }
    }

    public static void c(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e) {
            B.log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e);
        }
    }

    public static Object d(Object obj) throws ExecutionException {
        if (obj instanceof w1) {
            Throwable th = ((w1) obj).b;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(th);
            throw cancellationException;
        }
        if (obj instanceof a2) {
            throw new ExecutionException(((a2) obj).a);
        }
        if (obj == D) {
            return null;
        }
        return obj;
    }

    public static Object e(et3 et3Var) {
        Object obj;
        if (et3Var instanceof t2) {
            Object obj2 = ((t2) et3Var).x;
            if (!(obj2 instanceof w1)) {
                return obj2;
            }
            w1 w1Var = (w1) obj2;
            if (w1Var.a) {
                return w1Var.b != null ? new w1(w1Var.b, false) : w1.d;
            }
            return obj2;
        }
        boolean zIsCancelled = et3Var.isCancelled();
        boolean z = true;
        if ((!A) && zIsCancelled) {
            return w1.d;
        }
        boolean z2 = false;
        while (true) {
            try {
                try {
                    obj = et3Var.get();
                    break;
                } catch (InterruptedException unused) {
                    z2 = z;
                } catch (Throwable th) {
                    if (z2) {
                        Thread.currentThread().interrupt();
                    }
                    throw th;
                }
            } catch (CancellationException e) {
                if (zIsCancelled) {
                    return new w1(e, false);
                }
                return new a2(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: " + et3Var, e));
            } catch (ExecutionException e2) {
                return new a2(e2.getCause());
            } catch (Throwable th2) {
                return new a2(th2);
            }
        }
        if (z2) {
            Thread.currentThread().interrupt();
        }
        return obj == null ? D : obj;
    }

    public final void a(StringBuilder sb) {
        Object obj;
        boolean z = false;
        while (true) {
            try {
                try {
                    obj = get();
                    break;
                } catch (InterruptedException unused) {
                    z = true;
                } catch (Throwable th) {
                    if (z) {
                        Thread.currentThread().interrupt();
                    }
                    throw th;
                }
            } catch (CancellationException unused2) {
                sb.append("CANCELLED");
                return;
            } catch (RuntimeException e) {
                sb.append("UNKNOWN, cause=[");
                sb.append(e.getClass());
                sb.append(" thrown from get()]");
                return;
            } catch (ExecutionException e2) {
                sb.append("FAILURE, cause=[");
                sb.append(e2.getCause());
                sb.append("]");
                return;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        sb.append("SUCCESS, result=[");
        sb.append(obj == this ? "this future" : String.valueOf(obj));
        sb.append("]");
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        w1 w1Var;
        Object obj = this.x;
        if (!(obj == null) && !(obj instanceof g2)) {
            return false;
        }
        if (A) {
            w1Var = new w1(new CancellationException("Future.cancel() was called."), z);
        } else {
            w1Var = z ? w1.c : w1.d;
        }
        boolean z2 = false;
        while (true) {
            if (C.g(this, obj, w1Var)) {
                b(this);
                if (!(obj instanceof g2)) {
                    break;
                }
                et3 et3Var = ((g2) obj).y;
                if (!(et3Var instanceof t2)) {
                    et3Var.cancel(z);
                    break;
                }
                this = (t2) et3Var;
                obj = this.x;
                if (!(obj == null) && !(obj instanceof g2)) {
                    break;
                }
                z2 = true;
            } else {
                obj = this.x;
                if (!(obj instanceof g2)) {
                    return z2;
                }
            }
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String f() {
        Object obj = this.x;
        if (obj instanceof g2) {
            StringBuilder sb = new StringBuilder("setFuture=[");
            et3 et3Var = ((g2) obj).y;
            return bv0.j(sb, et3Var == this ? "this future" : String.valueOf(et3Var), "]");
        }
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    public final void g(r2 r2Var) {
        r2Var.a = null;
        while (true) {
            r2 r2Var2 = this.z;
            if (r2Var2 == r2.c) {
                return;
            }
            r2 r2Var3 = null;
            while (r2Var2 != null) {
                r2 r2Var4 = r2Var2.b;
                if (r2Var2.a != null) {
                    r2Var3 = r2Var2;
                } else if (r2Var3 != null) {
                    r2Var3.b = r2Var4;
                    if (r2Var3.a == null) {
                    }
                } else if (!C.h(this, r2Var2, r2Var4)) {
                }
                r2Var2 = r2Var4;
            }
            return;
        }
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        boolean z;
        r2 r2Var = r2.c;
        long nanos = timeUnit.toNanos(j);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.x;
        if ((obj != null) && (!(obj instanceof g2))) {
            return d(obj);
        }
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            r2 r2Var2 = this.z;
            if (r2Var2 != r2Var) {
                r2 r2Var3 = new r2();
                z = true;
                while (true) {
                    f66 f66Var = C;
                    f66Var.y(r2Var3, r2Var2);
                    if (f66Var.h(this, r2Var2, r2Var3)) {
                        do {
                            LockSupport.parkNanos(this, nanos);
                            if (Thread.interrupted()) {
                                g(r2Var3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.x;
                            if ((obj2 != null) && (!(obj2 instanceof g2))) {
                                return d(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        g(r2Var3);
                        break;
                    }
                    r2Var2 = this.z;
                    if (r2Var2 == r2Var) {
                    }
                }
            }
            return d(this.x);
        }
        z = true;
        while (nanos > 0) {
            Object obj3 = this.x;
            if ((obj3 != null ? z : false) && (!(obj3 instanceof g2))) {
                return d(obj3);
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            nanos = jNanoTime - System.nanoTime();
        }
        String string = toString();
        String string2 = timeUnit.toString();
        Locale locale = Locale.ROOT;
        String lowerCase = string2.toLowerCase(locale);
        StringBuilder sbL = bv0.l(j, "Waited ", " ");
        sbL.append(timeUnit.toString().toLowerCase(locale));
        String string3 = sbL.toString();
        if (nanos + 1000 < 0) {
            String strConcat = string3.concat(" (plus ");
            long j2 = -nanos;
            long jConvert = timeUnit.convert(j2, TimeUnit.NANOSECONDS);
            long nanos2 = j2 - timeUnit.toNanos(jConvert);
            boolean z2 = (jConvert == 0 || nanos2 > 1000) ? z : false;
            if (jConvert > 0) {
                String strConcat2 = strConcat + jConvert + " " + lowerCase;
                if (z2) {
                    strConcat2 = strConcat2.concat(",");
                }
                strConcat = strConcat2.concat(" ");
            }
            if (z2) {
                strConcat = strConcat + nanos2 + " nanoseconds ";
            }
            string3 = strConcat.concat("delay)");
        }
        if (isDone()) {
            throw new TimeoutException(string3.concat(" but future completed as timeout expired"));
        }
        throw new TimeoutException(bv0.i(string3, " for ", string));
    }

    public final void h(Runnable runnable, Executor executor) {
        executor.getClass();
        c2 c2Var = this.y;
        c2 c2Var2 = c2.d;
        if (c2Var != c2Var2) {
            c2 c2Var3 = new c2(runnable, executor);
            do {
                c2Var3.c = c2Var;
                if (C.f(this, c2Var, c2Var3)) {
                    return;
                } else {
                    c2Var = this.y;
                }
            } while (c2Var != c2Var2);
        }
        c(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.x instanceof w1;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        Object obj = this.x;
        return (!(obj instanceof g2)) & (obj != null);
    }

    public final String toString() {
        String strF;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("[status=");
        if (this.x instanceof w1) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            a(sb);
        } else {
            try {
                strF = f();
            } catch (RuntimeException e) {
                strF = "Exception thrown from implementation: " + e.getClass();
            }
            if (strF != null && !strF.isEmpty()) {
                sb.append("PENDING, info=[");
                sb.append(strF);
                sb.append("]");
            } else if (isDone()) {
                a(sb);
            } else {
                sb.append("PENDING");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    @Override // java.util.concurrent.Future
    public final Object get() throws InterruptedException {
        Object obj;
        r2 r2Var = r2.c;
        if (!Thread.interrupted()) {
            Object obj2 = this.x;
            if ((obj2 != null) & (!(obj2 instanceof g2))) {
                return d(obj2);
            }
            r2 r2Var2 = this.z;
            if (r2Var2 != r2Var) {
                r2 r2Var3 = new r2();
                do {
                    f66 f66Var = C;
                    f66Var.y(r2Var3, r2Var2);
                    if (f66Var.h(this, r2Var2, r2Var3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.x;
                            } else {
                                g(r2Var3);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & (!(obj instanceof g2))));
                        return d(obj);
                    }
                    r2Var2 = this.z;
                } while (r2Var2 != r2Var);
            }
            return d(this.x);
        }
        throw new InterruptedException();
    }
}
