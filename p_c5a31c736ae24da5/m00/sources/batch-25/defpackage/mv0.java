package defpackage;

import java.io.Closeable;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class mv0 implements Executor, Closeable {
    public static final /* synthetic */ AtomicLongFieldUpdater E = AtomicLongFieldUpdater.newUpdater(mv0.class, "parkedWorkersStack$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater F = AtomicLongFieldUpdater.newUpdater(mv0.class, "controlState$volatile");
    public static final /* synthetic */ AtomicIntegerFieldUpdater G = AtomicIntegerFieldUpdater.newUpdater(mv0.class, "_isTerminated$volatile");
    public static final ic3 H = new ic3("NOT_IN_STACK", 1);
    public final String A;
    public final po2 B;
    public final po2 C;
    public final f36 D;
    private volatile /* synthetic */ int _isTerminated$volatile;
    private volatile /* synthetic */ long controlState$volatile;
    private volatile /* synthetic */ long parkedWorkersStack$volatile;
    public final int x;
    public final int y;
    public final long z;

    public mv0(long j, String str, int i, int i2) {
        this.x = i;
        this.y = i2;
        this.z = j;
        this.A = str;
        if (i < 1) {
            p70.q(bv0.g("Core pool size ", i, " should be at least 1"));
            throw null;
        }
        if (i2 < i) {
            p70.q(bv0.f("Max pool size ", i2, i, " should be greater than or equals to core pool size "));
            throw null;
        }
        if (i2 > 2097150) {
            p70.q(bv0.g("Max pool size ", i2, " should not exceed maximal supported number of threads 2097150"));
            throw null;
        }
        if (j <= 0) {
            throw new IllegalArgumentException(("Idle worker keep alive time " + j + " must be positive").toString());
        }
        this.B = new po2();
        this.C = new po2();
        this.D = new f36((i + 1) * 2);
        this.controlState$volatile = ((long) i) << 42;
    }

    public static /* synthetic */ void p(mv0 mv0Var, Runnable runnable, int i) {
        mv0Var.i(runnable, false, (i & 4) == 0);
    }

    public final boolean B() {
        mv0 mv0Var;
        ic3 ic3Var;
        int iB;
        while (true) {
            long j = E.get(this);
            kv0 kv0Var = (kv0) this.D.b((int) (2097151 & j));
            if (kv0Var == null) {
                kv0Var = null;
                mv0Var = this;
            } else {
                long j2 = (2097152 + j) & (-2097152);
                Object objC = kv0Var.c();
                while (true) {
                    ic3Var = H;
                    if (objC == ic3Var) {
                        iB = -1;
                        break;
                    }
                    if (objC == null) {
                        iB = 0;
                        break;
                    }
                    kv0 kv0Var2 = (kv0) objC;
                    iB = kv0Var2.b();
                    if (iB != 0) {
                        break;
                    }
                    objC = kv0Var2.c();
                    j = j;
                }
                if (iB >= 0) {
                    mv0 mv0Var2 = this;
                    boolean zCompareAndSet = E.compareAndSet(mv0Var2, j, ((long) iB) | j2);
                    mv0Var = mv0Var2;
                    if (zCompareAndSet) {
                        kv0Var.g(ic3Var);
                    }
                    this = mv0Var;
                } else {
                    continue;
                }
            }
            if (kv0Var == null) {
                return false;
            }
            if (kv0.F.compareAndSet(kv0Var, -1, 0)) {
                LockSupport.unpark(kv0Var);
                return true;
            }
            this = mv0Var;
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x006e */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws InterruptedException {
        int i;
        q77 q77VarA;
        if (G.compareAndSet(this, 0, 1)) {
            Thread threadCurrentThread = Thread.currentThread();
            kv0 kv0Var = null;
            kv0 kv0Var2 = threadCurrentThread instanceof kv0 ? (kv0) threadCurrentThread : null;
            if (kv0Var2 != null && kv0Var2.E == this) {
                kv0Var = kv0Var2;
            }
            synchronized (this.D) {
                i = (int) (F.get(this) & 2097151);
            }
            if (1 <= i) {
                int i2 = 1;
                while (true) {
                    Object objB = this.D.b(i2);
                    objB.getClass();
                    kv0 kv0Var3 = (kv0) objB;
                    if (kv0Var3 != kv0Var) {
                        while (kv0Var3.getState() != Thread.State.TERMINATED) {
                            LockSupport.unpark(kv0Var3);
                            kv0Var3.join(10000L);
                        }
                        kv0Var3.x.d(this.C);
                    }
                    if (i2 == i) {
                        break;
                    } else {
                        i2++;
                    }
                }
            }
            this.C.b();
            this.B.b();
            while (true) {
                if (kv0Var != null) {
                    q77VarA = kv0Var.a(true);
                    if (q77VarA == null) {
                        q77VarA = (q77) this.B.d();
                        if (q77VarA == null) {
                            break;
                            break;
                        }
                    }
                } else {
                    q77VarA = (q77) this.B.d();
                    if (q77VarA == null && (q77VarA = (q77) this.C.d()) == null) {
                        break;
                    }
                }
                try {
                    q77VarA.run();
                } catch (Throwable th) {
                    Thread threadCurrentThread2 = Thread.currentThread();
                    threadCurrentThread2.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread2, th);
                }
            }
            if (kv0Var != null) {
                kv0Var.h(lv0.B);
            }
            E.set(this, 0L);
            F.set(this, 0L);
        }
    }

    public final int e() {
        synchronized (this.D) {
            try {
                if (G.get(this) == 1) {
                    return -1;
                }
                AtomicLongFieldUpdater atomicLongFieldUpdater = F;
                long j = atomicLongFieldUpdater.get(this);
                int i = (int) (j & 2097151);
                int i2 = i - ((int) ((j & 4398044413952L) >> 21));
                if (i2 < 0) {
                    i2 = 0;
                }
                if (i2 >= this.x) {
                    return 0;
                }
                if (i >= this.y) {
                    return 0;
                }
                int i3 = ((int) (atomicLongFieldUpdater.get(this) & 2097151)) + 1;
                if (i3 <= 0 || this.D.b(i3) != null) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                kv0 kv0Var = new kv0(this, i3);
                this.D.c(i3, kv0Var);
                if (i3 != ((int) (2097151 & atomicLongFieldUpdater.incrementAndGet(this)))) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                int i4 = i2 + 1;
                kv0Var.start();
                return i4;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        p(this, runnable, 6);
    }

    public final void i(Runnable runnable, boolean z, boolean z2) {
        q77 z77Var;
        lv0 lv0Var;
        g87.f.getClass();
        long jNanoTime = System.nanoTime();
        if (runnable instanceof q77) {
            z77Var = (q77) runnable;
            z77Var.x = jNanoTime;
            z77Var.y = z;
        } else {
            z77Var = new z77(runnable, jNanoTime, z);
        }
        boolean z3 = z77Var.y;
        AtomicLongFieldUpdater atomicLongFieldUpdater = F;
        long jAddAndGet = z3 ? atomicLongFieldUpdater.addAndGet(this, 2097152L) : 0L;
        Thread threadCurrentThread = Thread.currentThread();
        kv0 kv0Var = null;
        kv0 kv0Var2 = threadCurrentThread instanceof kv0 ? (kv0) threadCurrentThread : null;
        if (kv0Var2 != null && kv0Var2.E == this) {
            kv0Var = kv0Var2;
        }
        if (kv0Var != null && (lv0Var = kv0Var.z) != lv0.B && (z77Var.y || lv0Var != lv0.y)) {
            kv0Var.D = true;
            z77Var = kv0Var.x.a(z77Var, z2);
        }
        if (z77Var != null) {
            if (!(z77Var.y ? this.C.a(z77Var) : this.B.a(z77Var))) {
                throw new RejectedExecutionException(bv0.j(new StringBuilder(), this.A, " was terminated"));
            }
        }
        if (z3) {
            if (B() || w(jAddAndGet)) {
                return;
            }
            B();
            return;
        }
        if (B() || w(atomicLongFieldUpdater.get(this))) {
            return;
        }
        B();
    }

    public final void q(kv0 kv0Var, int i, int i2) {
        while (true) {
            long j = E.get(this);
            int i3 = (int) (2097151 & j);
            long j2 = (2097152 + j) & (-2097152);
            if (i3 == i) {
                if (i2 == 0) {
                    Object objC = kv0Var.c();
                    while (true) {
                        if (objC == H) {
                            i3 = -1;
                            break;
                        }
                        if (objC == null) {
                            i3 = 0;
                            break;
                        }
                        kv0 kv0Var2 = (kv0) objC;
                        int iB = kv0Var2.b();
                        if (iB != 0) {
                            i3 = iB;
                            break;
                        }
                        objC = kv0Var2.c();
                    }
                } else {
                    i3 = i2;
                }
            }
            if (i3 >= 0) {
                mv0 mv0Var = this;
                if (E.compareAndSet(mv0Var, j, ((long) i3) | j2)) {
                    return;
                } else {
                    this = mv0Var;
                }
            }
        }
    }

    public final String toString() {
        ArrayList arrayList = new ArrayList();
        f36 f36Var = this.D;
        int iA = f36Var.a();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 1; i6 < iA; i6++) {
            kv0 kv0Var = (kv0) f36Var.b(i6);
            if (kv0Var != null) {
                int iC = kv0Var.x.c();
                int iOrdinal = kv0Var.z.ordinal();
                if (iOrdinal == 0) {
                    i++;
                    StringBuilder sb = new StringBuilder();
                    sb.append(iC);
                    sb.append('c');
                    arrayList.add(sb.toString());
                } else if (iOrdinal == 1) {
                    i2++;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(iC);
                    sb2.append('b');
                    arrayList.add(sb2.toString());
                } else if (iOrdinal == 2) {
                    i3++;
                } else if (iOrdinal == 3) {
                    i4++;
                    if (iC > 0) {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(iC);
                        sb3.append('d');
                        arrayList.add(sb3.toString());
                    }
                } else {
                    if (iOrdinal != 4) {
                        c82.b();
                        return null;
                    }
                    i5++;
                }
            }
        }
        long j = F.get(this);
        StringBuilder sb4 = new StringBuilder();
        sb4.append(this.A);
        sb4.append('@');
        sb4.append(a51.i(this));
        sb4.append("[Pool Size {core = ");
        int i7 = this.x;
        sb4.append(i7);
        sb4.append(", max = ");
        dr0.r(sb4, this.y, "}, Worker States {CPU = ", i, ", blocking = ");
        dr0.r(sb4, i2, ", parked = ", i3, ", dormant = ");
        dr0.r(sb4, i4, ", terminated = ", i5, "}, running workers queues = ");
        sb4.append(arrayList);
        sb4.append(", global CPU queue size = ");
        sb4.append(this.B.c());
        sb4.append(", global blocking queue size = ");
        sb4.append(this.C.c());
        sb4.append(", Control State {created workers= ");
        sb4.append((int) (2097151 & j));
        sb4.append(", blocking tasks = ");
        sb4.append((int) ((4398044413952L & j) >> 21));
        sb4.append(", CPUs acquired = ");
        sb4.append(i7 - ((int) ((j & 9223367638808264704L) >> 42)));
        sb4.append("}]");
        return sb4.toString();
    }

    public final boolean w(long j) {
        int i = ((int) (2097151 & j)) - ((int) ((j & 4398044413952L) >> 21));
        if (i < 0) {
            i = 0;
        }
        int i2 = this.x;
        if (i < i2) {
            int iE = e();
            if (iE == 1 && i2 > 1) {
                e();
            }
            if (iE > 0) {
                return true;
            }
        }
        return false;
    }
}
