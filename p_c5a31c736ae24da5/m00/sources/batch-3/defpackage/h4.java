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
public abstract class h4 implements et3 {
    public static final boolean A = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
    public static final Logger B = Logger.getLogger(h4.class.getName());
    public static final hj7 C;
    public static final Object D;
    public volatile Object x;
    public volatile d4 y;
    public volatile g4 z;

    static {
        Throwable th;
        hj7 f4Var;
        try {
            f4Var = new e4(AtomicReferenceFieldUpdater.newUpdater(g4.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(g4.class, g4.class, "b"), AtomicReferenceFieldUpdater.newUpdater(h4.class, g4.class, "z"), AtomicReferenceFieldUpdater.newUpdater(h4.class, d4.class, "y"), AtomicReferenceFieldUpdater.newUpdater(h4.class, Object.class, "x"));
            th = null;
        } catch (Throwable th2) {
            th = th2;
            f4Var = new f4();
        }
        C = f4Var;
        if (th != null) {
            B.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
        D = new Object();
    }

    public static void c(h4 h4Var) {
        g4 g4Var;
        d4 d4Var;
        d4 d4Var2;
        d4 d4Var3;
        do {
            g4Var = h4Var.z;
        } while (!C.g(h4Var, g4Var, g4.c));
        while (true) {
            d4Var = null;
            if (g4Var == null) {
                break;
            }
            Thread thread = g4Var.a;
            if (thread != null) {
                g4Var.a = null;
                LockSupport.unpark(thread);
            }
            g4Var = g4Var.b;
        }
        h4Var.b();
        do {
            d4Var2 = h4Var.y;
        } while (!C.e(h4Var, d4Var2, d4.d));
        while (true) {
            d4Var3 = d4Var;
            d4Var = d4Var2;
            if (d4Var == null) {
                break;
            }
            d4Var2 = d4Var.c;
            d4Var.c = d4Var3;
        }
        while (d4Var3 != null) {
            d4 d4Var4 = d4Var3.c;
            d(d4Var3.a, d4Var3.b);
            d4Var3 = d4Var4;
        }
    }

    public static void d(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e) {
            B.log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e);
        }
    }

    public static Object e(Object obj) throws ExecutionException {
        if (obj instanceof a4) {
            Throwable th = ((a4) obj).b;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(th);
            throw cancellationException;
        }
        if (obj instanceof c4) {
            throw new ExecutionException(((c4) obj).a);
        }
        if (obj == D) {
            return null;
        }
        return obj;
    }

    public static Object f(h4 h4Var) {
        Object obj;
        boolean z = false;
        while (true) {
            try {
                obj = h4Var.get();
                break;
            } catch (InterruptedException unused) {
                z = true;
            } catch (Throwable th) {
                if (z) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    public final void a(StringBuilder sb) {
        try {
            Object objF = f(this);
            sb.append("SUCCESS, result=[");
            sb.append(objF == this ? "this future" : String.valueOf(objF));
            sb.append("]");
        } catch (CancellationException unused) {
            sb.append("CANCELLED");
        } catch (RuntimeException e) {
            sb.append("UNKNOWN, cause=[");
            sb.append(e.getClass());
            sb.append(" thrown from get()]");
        } catch (ExecutionException e2) {
            sb.append("FAILURE, cause=[");
            sb.append(e2.getCause());
            sb.append("]");
        }
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        a4 a4Var;
        Object obj = this.x;
        if (obj == null) {
            if (A) {
                a4Var = new a4(new CancellationException("Future.cancel() was called."), z);
            } else {
                a4Var = z ? a4.c : a4.d;
            }
            if (C.f(this, obj, a4Var)) {
                c(this);
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String g() {
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        g4 g4Var = g4.c;
        long nanos = timeUnit.toNanos(j);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.x;
        if (obj != null) {
            return e(obj);
        }
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            g4 g4Var2 = this.z;
            if (g4Var2 != g4Var) {
                g4 g4Var3 = new g4();
                while (true) {
                    hj7 hj7Var = C;
                    hj7Var.E(g4Var3, g4Var2);
                    if (hj7Var.g(this, g4Var2, g4Var3)) {
                        do {
                            LockSupport.parkNanos(this, nanos);
                            if (Thread.interrupted()) {
                                i(g4Var3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.x;
                            if (obj2 != null) {
                                return e(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        i(g4Var3);
                        break;
                    }
                    g4Var2 = this.z;
                    if (g4Var2 == g4Var) {
                    }
                }
            }
            return e(this.x);
        }
        while (nanos > 0) {
            Object obj3 = this.x;
            if (obj3 != null) {
                return e(obj3);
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
            boolean z = jConvert == 0 || nanos2 > 1000;
            if (jConvert > 0) {
                String strConcat2 = strConcat + jConvert + " " + lowerCase;
                if (z) {
                    strConcat2 = strConcat2.concat(",");
                }
                strConcat = strConcat2.concat(" ");
            }
            if (z) {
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
        d4 d4Var = this.y;
        d4 d4Var2 = d4.d;
        if (d4Var != d4Var2) {
            d4 d4Var3 = new d4(runnable, executor);
            do {
                d4Var3.c = d4Var;
                if (C.e(this, d4Var, d4Var3)) {
                    return;
                } else {
                    d4Var = this.y;
                }
            } while (d4Var != d4Var2);
        }
        d(runnable, executor);
    }

    public final void i(g4 g4Var) {
        g4Var.a = null;
        while (true) {
            g4 g4Var2 = this.z;
            if (g4Var2 == g4.c) {
                return;
            }
            g4 g4Var3 = null;
            while (g4Var2 != null) {
                g4 g4Var4 = g4Var2.b;
                if (g4Var2.a != null) {
                    g4Var3 = g4Var2;
                } else if (g4Var3 != null) {
                    g4Var3.b = g4Var4;
                    if (g4Var3.a == null) {
                    }
                } else if (!C.g(this, g4Var2, g4Var4)) {
                }
                g4Var2 = g4Var4;
            }
            return;
        }
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.x instanceof a4;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.x != null;
    }

    public boolean j(Object obj) {
        if (obj == null) {
            obj = D;
        }
        if (!C.f(this, null, obj)) {
            return false;
        }
        c(this);
        return true;
    }

    public boolean k(Throwable th) {
        th.getClass();
        if (!C.f(this, null, new c4(th))) {
            return false;
        }
        c(this);
        return true;
    }

    public final String toString() {
        String strG;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("[status=");
        if (this.x instanceof a4) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            a(sb);
        } else {
            try {
                strG = g();
            } catch (RuntimeException e) {
                strG = "Exception thrown from implementation: " + e.getClass();
            }
            if (strG != null && !strG.isEmpty()) {
                sb.append("PENDING, info=[");
                sb.append(strG);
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

    public void b() {
    }

    @Override // java.util.concurrent.Future
    public final Object get() throws InterruptedException {
        Object obj;
        g4 g4Var = g4.c;
        if (!Thread.interrupted()) {
            Object obj2 = this.x;
            if (obj2 != null) {
                return e(obj2);
            }
            g4 g4Var2 = this.z;
            if (g4Var2 != g4Var) {
                g4 g4Var3 = new g4();
                do {
                    hj7 hj7Var = C;
                    hj7Var.E(g4Var3, g4Var2);
                    if (hj7Var.g(this, g4Var2, g4Var3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.x;
                            } else {
                                i(g4Var3);
                                throw new InterruptedException();
                            }
                        } while (obj == null);
                        return e(obj);
                    }
                    g4Var2 = this.z;
                } while (g4Var2 != g4Var);
            }
            return e(this.x);
        }
        throw new InterruptedException();
    }
}
