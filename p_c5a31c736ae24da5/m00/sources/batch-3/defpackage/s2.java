package defpackage;

import java.util.Locale;
import java.util.Objects;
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
public abstract class s2 implements et3 {
    public static final boolean A;
    public static final wp3 B;
    public static final qs5 C;
    public static final Object D;
    public volatile Object x;
    public volatile b2 y;
    public volatile q2 z;

    static {
        boolean z;
        Throwable th;
        qs5 h2Var;
        try {
            z = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        } catch (SecurityException unused) {
            z = false;
        }
        A = z;
        B = new wp3(s2.class);
        Throwable th2 = null;
        try {
            h2Var = new p2();
            th = null;
        } catch (Error | Exception e) {
            th = e;
            try {
                h2Var = new d2(AtomicReferenceFieldUpdater.newUpdater(q2.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(q2.class, q2.class, "b"), AtomicReferenceFieldUpdater.newUpdater(s2.class, q2.class, "z"), AtomicReferenceFieldUpdater.newUpdater(s2.class, b2.class, "y"), AtomicReferenceFieldUpdater.newUpdater(s2.class, Object.class, "x"));
            } catch (Error | Exception e2) {
                th2 = e2;
                h2Var = new h2();
            }
        }
        C = h2Var;
        if (th2 != null) {
            wp3 wp3Var = B;
            Logger loggerA = wp3Var.a();
            Level level = Level.SEVERE;
            loggerA.log(level, "UnsafeAtomicHelper is broken!", th);
            wp3Var.a().log(level, "SafeAtomicHelper is broken!", th2);
        }
        D = new Object();
    }

    public static void d(s2 s2Var, boolean z) {
        b2 b2Var = null;
        while (true) {
            for (q2 q2VarM = C.m(s2Var); q2VarM != null; q2VarM = q2VarM.b) {
                Thread thread = q2VarM.a;
                if (thread != null) {
                    q2VarM.a = null;
                    LockSupport.unpark(thread);
                }
            }
            if (z) {
                z = false;
            }
            s2Var.b();
            b2 b2Var2 = b2Var;
            b2 b2VarL = C.l(s2Var);
            b2 b2Var3 = b2Var2;
            while (b2VarL != null) {
                b2 b2Var4 = b2VarL.c;
                b2VarL.c = b2Var3;
                b2Var3 = b2VarL;
                b2VarL = b2Var4;
            }
            while (b2Var3 != null) {
                b2Var = b2Var3.c;
                Runnable runnable = b2Var3.a;
                Objects.requireNonNull(runnable);
                if (runnable instanceof f2) {
                    f2 f2Var = (f2) runnable;
                    s2Var = f2Var.x;
                    if (s2Var.x == f2Var) {
                        if (C.g(s2Var, f2Var, g(f2Var.y))) {
                        }
                    } else {
                        continue;
                    }
                } else {
                    Executor executor = b2Var3.b;
                    Objects.requireNonNull(executor);
                    e(runnable, executor);
                }
                b2Var3 = b2Var;
            }
            return;
        }
    }

    public static void e(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e) {
            B.a().log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e);
        }
    }

    public static Object f(Object obj) throws ExecutionException {
        if (obj instanceof v1) {
            Throwable th = ((v1) obj).b;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(th);
            throw cancellationException;
        }
        if (obj instanceof z1) {
            throw new ExecutionException(((z1) obj).a);
        }
        if (obj == D) {
            return null;
        }
        return obj;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x003e */
    public static Object g(et3 et3Var) {
        Throwable e;
        Object obj;
        Throwable th;
        if (et3Var instanceof j2) {
            Object v1Var = ((s2) et3Var).x;
            if (v1Var instanceof v1) {
                v1 v1Var2 = (v1) v1Var;
                if (v1Var2.a) {
                    v1Var = v1Var2.b != null ? new v1(v1Var2.b, false) : v1.d;
                }
            }
            Objects.requireNonNull(v1Var);
            return v1Var;
        }
        if (et3Var instanceof s2) {
            s2 s2Var = (s2) et3Var;
            if (s2Var instanceof j2) {
                Object obj2 = s2Var.x;
                if (obj2 instanceof z1) {
                    th = ((z1) obj2).a;
                } else {
                    th = null;
                }
            } else {
                th = null;
            }
            if (th != null) {
                return new z1(th);
            }
        }
        boolean zIsCancelled = et3Var.isCancelled();
        boolean z = true;
        if ((!A) && zIsCancelled) {
            v1 v1Var3 = v1.d;
            Objects.requireNonNull(v1Var3);
            return v1Var3;
        }
        boolean z2 = false;
        while (true) {
            try {
                try {
                    try {
                        obj = et3Var.get();
                        break;
                    } catch (Error e2) {
                        e = e2;
                        return new z1(e);
                    }
                } catch (InterruptedException unused) {
                    z2 = z;
                } catch (Throwable th2) {
                    if (z2) {
                        Thread.currentThread().interrupt();
                    }
                    throw th2;
                }
            } catch (Error | Exception e3) {
                e = e3;
                return new z1(e);
            } catch (CancellationException e4) {
                if (zIsCancelled) {
                    return new v1(e4, false);
                }
                return new z1(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: " + et3Var, e4));
            } catch (ExecutionException e5) {
                if (!zIsCancelled) {
                    return new z1(e5.getCause());
                }
                return new v1(new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: " + et3Var, e5), false);
            }
        }
        if (z2) {
            Thread.currentThread().interrupt();
        }
        if (!zIsCancelled) {
            return obj == null ? D : obj;
        }
        return new v1(new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: " + et3Var), false);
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
            } catch (ExecutionException e) {
                sb.append("FAILURE, cause=[");
                sb.append(e.getCause());
                sb.append("]");
                return;
            } catch (Exception e2) {
                sb.append("UNKNOWN, cause=[");
                sb.append(e2.getClass());
                sb.append(" thrown from get()]");
                return;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        sb.append("SUCCESS, result=[");
        c(sb, obj);
        sb.append("]");
    }

    public final void c(StringBuilder sb, Object obj) {
        if (obj == null) {
            sb.append("null");
        } else {
            if (obj == this) {
                sb.append("this future");
                return;
            }
            sb.append(obj.getClass().getName());
            sb.append("@");
            sb.append(Integer.toHexString(System.identityHashCode(obj)));
        }
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z) {
        v1 v1Var;
        Object obj = this.x;
        if (!(obj == null) && !(obj instanceof f2)) {
            return false;
        }
        if (A) {
            v1Var = new v1(new CancellationException("Future.cancel() was called."), z);
        } else {
            v1Var = z ? v1.c : v1.d;
            Objects.requireNonNull(v1Var);
        }
        boolean z2 = false;
        while (true) {
            if (C.g(this, obj, v1Var)) {
                d(this, z);
                if (obj instanceof f2) {
                    et3 et3Var = ((f2) obj).y;
                    if (et3Var instanceof j2) {
                        this = (s2) et3Var;
                        obj = this.x;
                        if ((obj == null) | (obj instanceof f2)) {
                            z2 = true;
                        }
                    } else {
                        et3Var.cancel(z);
                    }
                }
                return true;
            }
            obj = this.x;
            if (!(obj instanceof f2)) {
                return z2;
            }
        }
    }

    @Override // java.util.concurrent.Future
    public Object get(long j, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        boolean z;
        long j2;
        q2 q2Var = q2.c;
        long nanos = timeUnit.toNanos(j);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.x;
        if ((obj != null) && (!(obj instanceof f2))) {
            return f(obj);
        }
        long j3 = 0;
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            q2 q2Var2 = this.z;
            if (q2Var2 != q2Var) {
                q2 q2Var3 = new q2();
                z = true;
                while (true) {
                    qs5 qs5Var = C;
                    qs5Var.D(q2Var3, q2Var2);
                    if (qs5Var.h(this, q2Var2, q2Var3)) {
                        j2 = j3;
                        do {
                            LockSupport.parkNanos(this, Math.min(nanos, 2147483647999999999L));
                            if (Thread.interrupted()) {
                                j(q2Var3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.x;
                            if ((obj2 != null) && (!(obj2 instanceof f2))) {
                                return f(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        j(q2Var3);
                        break;
                    }
                    long j4 = j3;
                    q2Var2 = this.z;
                    if (q2Var2 != q2Var) {
                        j3 = j4;
                    }
                }
            }
            Object obj3 = this.x;
            Objects.requireNonNull(obj3);
            return f(obj3);
        }
        z = true;
        j2 = 0;
        while (nanos > j2) {
            Object obj4 = this.x;
            if ((obj4 != null ? z : false) && (!(obj4 instanceof f2))) {
                return f(obj4);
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
        if (nanos + 1000 < j2) {
            String strConcat = string3.concat(" (plus ");
            long j5 = -nanos;
            long jConvert = timeUnit.convert(j5, TimeUnit.NANOSECONDS);
            long nanos2 = j5 - timeUnit.toNanos(jConvert);
            boolean z2 = (jConvert == j2 || nanos2 > 1000) ? z : false;
            if (jConvert > j2) {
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

    public void h(Runnable runnable, Executor executor) {
        b2 b2Var;
        b2 b2Var2 = b2.d;
        t78.o(executor, "Executor was null.");
        if (!isDone() && (b2Var = this.y) != b2Var2) {
            b2 b2Var3 = new b2(runnable, executor);
            do {
                b2Var3.c = b2Var;
                if (C.f(this, b2Var, b2Var3)) {
                    return;
                } else {
                    b2Var = this.y;
                }
            } while (b2Var != b2Var2);
        }
        e(runnable, executor);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String i() {
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return this.x instanceof v1;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        Object obj = this.x;
        return (!(obj instanceof f2)) & (obj != null);
    }

    public final void j(q2 q2Var) {
        q2Var.a = null;
        while (true) {
            q2 q2Var2 = this.z;
            if (q2Var2 == q2.c) {
                return;
            }
            q2 q2Var3 = null;
            while (q2Var2 != null) {
                q2 q2Var4 = q2Var2.b;
                if (q2Var2.a != null) {
                    q2Var3 = q2Var2;
                } else if (q2Var3 != null) {
                    q2Var3.b = q2Var4;
                    if (q2Var3.a == null) {
                    }
                } else if (!C.h(this, q2Var2, q2Var4)) {
                }
                q2Var2 = q2Var4;
            }
            return;
        }
    }

    public boolean k(Object obj) {
        if (obj == null) {
            obj = D;
        }
        if (!C.g(this, null, obj)) {
            return false;
        }
        d(this, false);
        return true;
    }

    public boolean l(Throwable th) {
        th.getClass();
        if (!C.g(this, null, new z1(th))) {
            return false;
        }
        d(this, false);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0048 */
    public boolean m(et3 et3Var) {
        z1 z1Var;
        et3Var.getClass();
        Object obj = this.x;
        if (obj != null) {
            if (obj instanceof v1) {
                et3Var.cancel(((v1) obj).a);
            }
        } else if (et3Var.isDone()) {
            if (C.g(this, null, g(et3Var))) {
                d(this, false);
                return true;
            }
        } else {
            f2 f2Var = new f2(this, et3Var);
            if (C.g(this, null, f2Var)) {
                try {
                    et3Var.h(f2Var, zh1.x);
                    return true;
                } catch (Throwable th) {
                    try {
                        z1Var = new z1(th);
                    } catch (Error | Exception unused) {
                        z1Var = z1.b;
                    }
                    C.g(this, f2Var, z1Var);
                    return true;
                }
            }
            obj = this.x;
            if (obj instanceof v1) {
                et3Var.cancel(((v1) obj).a);
            }
        }
        return false;
    }

    public final String toString() {
        String strI;
        Object e;
        StringBuilder sb = new StringBuilder();
        if (getClass().getName().startsWith("com.google.common.util.concurrent.")) {
            sb.append(getClass().getSimpleName());
        } else {
            sb.append(getClass().getName());
        }
        sb.append('@');
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("[status=");
        if (isCancelled()) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            a(sb);
        } else {
            int length = sb.length();
            sb.append("PENDING");
            Object obj = this.x;
            if (obj instanceof f2) {
                sb.append(", setFuture=[");
                et3 et3Var = ((f2) obj).y;
                try {
                    if (et3Var == this) {
                        sb.append("this future");
                    } else {
                        sb.append(et3Var);
                    }
                } catch (Exception e2) {
                    e = e2;
                    sb.append("Exception thrown from implementation: ");
                    sb.append(e.getClass());
                } catch (StackOverflowError e3) {
                    e = e3;
                    sb.append("Exception thrown from implementation: ");
                    sb.append(e.getClass());
                }
                sb.append("]");
            } else {
                try {
                    strI = i();
                    if (strI == null || strI.isEmpty()) {
                        strI = null;
                    }
                } catch (Exception | StackOverflowError e4) {
                    strI = "Exception thrown from implementation: " + e4.getClass();
                }
                if (strI != null) {
                    sb.append(", info=[");
                    sb.append(strI);
                    sb.append("]");
                }
            }
            if (isDone()) {
                sb.delete(length, sb.length());
                a(sb);
            }
        }
        sb.append("]");
        return sb.toString();
    }

    public void b() {
    }

    @Override // java.util.concurrent.Future
    public Object get() throws InterruptedException {
        Object obj;
        q2 q2Var = q2.c;
        if (!Thread.interrupted()) {
            Object obj2 = this.x;
            if ((obj2 != null) & (!(obj2 instanceof f2))) {
                return f(obj2);
            }
            q2 q2Var2 = this.z;
            if (q2Var2 != q2Var) {
                q2 q2Var3 = new q2();
                do {
                    qs5 qs5Var = C;
                    qs5Var.D(q2Var3, q2Var2);
                    if (qs5Var.h(this, q2Var2, q2Var3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.x;
                            } else {
                                j(q2Var3);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & (!(obj instanceof f2))));
                        return f(obj);
                    }
                    q2Var2 = this.z;
                } while (q2Var2 != q2Var);
            }
            Object obj3 = this.x;
            Objects.requireNonNull(obj3);
            return f(obj3);
        }
        throw new InterruptedException();
    }
}
