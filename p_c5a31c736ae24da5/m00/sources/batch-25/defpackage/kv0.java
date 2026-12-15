package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class kv0 extends Thread {
    public static final /* synthetic */ AtomicIntegerFieldUpdater F = AtomicIntegerFieldUpdater.newUpdater(kv0.class, "workerCtl$volatile");
    public long A;
    public long B;
    public int C;
    public boolean D;
    public final /* synthetic */ mv0 E;
    private volatile int indexInArray;
    private volatile Object nextParkedWorker;
    private volatile /* synthetic */ int workerCtl$volatile;
    public final v58 x;
    public final yx5 y;
    public lv0 z;

    public kv0(mv0 mv0Var, int i) {
        this.E = mv0Var;
        setDaemon(true);
        setContextClassLoader(mv0.class.getClassLoader());
        this.x = new v58();
        this.y = new yx5();
        this.z = lv0.A;
        this.nextParkedWorker = mv0.H;
        int iNanoTime = (int) System.nanoTime();
        this.C = iNanoTime == 0 ? 42 : iNanoTime;
        f(i);
    }

    public final q77 a(boolean z) {
        q77 q77VarE;
        q77 q77VarE2;
        long j;
        lv0 lv0Var = this.z;
        mv0 mv0Var = this.E;
        v58 v58Var = this.x;
        lv0 lv0Var2 = lv0.x;
        if (lv0Var != lv0Var2) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = mv0.F;
            do {
                j = atomicLongFieldUpdater.get(mv0Var);
                if (((int) ((9223367638808264704L & j) >> 42)) == 0) {
                    q77 q77VarG = v58Var.g();
                    return (q77VarG == null && (q77VarG = (q77) mv0Var.C.d()) == null) ? i(1) : q77VarG;
                }
            } while (!mv0.F.compareAndSet(mv0Var, j, j - 4398046511104L));
            this.z = lv0Var2;
        }
        if (z) {
            boolean z2 = d(mv0Var.x * 2) == 0;
            if (z2 && (q77VarE2 = e()) != null) {
                return q77VarE2;
            }
            q77 q77VarE3 = v58Var.e();
            if (q77VarE3 != null) {
                return q77VarE3;
            }
            if (!z2 && (q77VarE = e()) != null) {
                return q77VarE;
            }
        } else {
            q77 q77VarE4 = e();
            if (q77VarE4 != null) {
                return q77VarE4;
            }
        }
        return i(3);
    }

    public final int b() {
        return this.indexInArray;
    }

    public final Object c() {
        return this.nextParkedWorker;
    }

    public final int d(int i) {
        int i2 = this.C;
        int i3 = i2 ^ (i2 << 13);
        int i4 = i3 ^ (i3 >> 17);
        int i5 = i4 ^ (i4 << 5);
        this.C = i5;
        int i6 = i - 1;
        return (i6 & i) == 0 ? i6 & i5 : (Integer.MAX_VALUE & i5) % i;
    }

    public final q77 e() {
        int iD = d(2);
        mv0 mv0Var = this.E;
        po2 po2Var = mv0Var.C;
        po2 po2Var2 = mv0Var.B;
        if (iD == 0) {
            q77 q77Var = (q77) po2Var2.d();
            return q77Var != null ? q77Var : (q77) po2Var.d();
        }
        q77 q77Var2 = (q77) po2Var.d();
        return q77Var2 != null ? q77Var2 : (q77) po2Var2.d();
    }

    public final void f(int i) {
        StringBuilder sb = new StringBuilder();
        sb.append(this.E.A);
        sb.append("-worker-");
        sb.append(i == 0 ? "TERMINATED" : String.valueOf(i));
        setName(sb.toString());
        this.indexInArray = i;
    }

    public final void g(Object obj) {
        this.nextParkedWorker = obj;
    }

    public final boolean h(lv0 lv0Var) {
        lv0 lv0Var2 = this.z;
        boolean z = lv0Var2 == lv0.x;
        if (z) {
            mv0.F.addAndGet(this.E, 4398046511104L);
        }
        if (lv0Var2 != lv0Var) {
            this.z = lv0Var;
        }
        return z;
    }

    public final q77 i(int i) {
        q77 q77VarH;
        long jI;
        AtomicLongFieldUpdater atomicLongFieldUpdater = mv0.F;
        mv0 mv0Var = this.E;
        int i2 = (int) (atomicLongFieldUpdater.get(mv0Var) & 2097151);
        if (i2 < 2) {
            return null;
        }
        int iD = d(i2);
        long jMin = Long.MAX_VALUE;
        for (int i3 = 0; i3 < i2; i3++) {
            iD++;
            if (iD > i2) {
                iD = 1;
            }
            kv0 kv0Var = (kv0) mv0Var.D.b(iD);
            if (kv0Var != null && kv0Var != this) {
                v58 v58Var = kv0Var.x;
                if (i != 3) {
                    v58Var.getClass();
                    int i4 = v58.d.get(v58Var);
                    int i5 = v58.c.get(v58Var);
                    boolean z = i == 1;
                    while (true) {
                        if (i4 == i5 || (z && v58.e.get(v58Var) == 0)) {
                            q77VarH = null;
                            break;
                        }
                        int i6 = i4 + 1;
                        q77VarH = v58Var.h(i4, z);
                        if (q77VarH != null) {
                            break;
                        }
                        i4 = i6;
                    }
                } else {
                    q77VarH = v58Var.f();
                }
                yx5 yx5Var = this.y;
                if (q77VarH != null) {
                    yx5Var.x = q77VarH;
                    jI = -1;
                } else {
                    jI = v58Var.i(i, yx5Var);
                }
                if (jI == -1) {
                    q77 q77Var = (q77) yx5Var.x;
                    yx5Var.x = null;
                    return q77Var;
                }
                if (jI > 0) {
                    jMin = Math.min(jMin, jI);
                }
            }
        }
        if (jMin == Long.MAX_VALUE) {
            jMin = 0;
        }
        this.B = jMin;
        return null;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        long j;
        loop0: while (true) {
            boolean z = false;
            while (true) {
                if (mv0.G.get(this.E) != 1) {
                    lv0 lv0Var = this.z;
                    lv0 lv0Var2 = lv0.B;
                    if (lv0Var == lv0Var2) {
                        break loop0;
                    }
                    q77 q77VarA = a(this.D);
                    if (q77VarA != null) {
                        this.B = 0L;
                        mv0 mv0Var = this.E;
                        this.A = 0L;
                        if (this.z == lv0.z) {
                            this.z = lv0.y;
                        }
                        if (!q77VarA.y) {
                            try {
                                q77VarA.run();
                                break;
                            } catch (Throwable th) {
                                Thread threadCurrentThread = Thread.currentThread();
                                threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th);
                                break;
                            }
                        }
                        if (h(lv0.y) && !mv0Var.B() && !mv0Var.w(mv0.F.get(mv0Var))) {
                            mv0Var.B();
                        }
                        try {
                            q77VarA.run();
                        } catch (Throwable th2) {
                            Thread threadCurrentThread2 = Thread.currentThread();
                            threadCurrentThread2.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread2, th2);
                        }
                        mv0.F.addAndGet(mv0Var, -2097152L);
                        if (this.z == lv0Var2) {
                            break;
                        }
                        this.z = lv0.A;
                        break;
                    }
                    this.D = false;
                    if (this.B == 0) {
                        Object obj = this.nextParkedWorker;
                        ic3 ic3Var = mv0.H;
                        if (obj != ic3Var) {
                            F.set(this, -1);
                            while (this.nextParkedWorker != mv0.H) {
                                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = F;
                                if (atomicIntegerFieldUpdater.get(this) != -1) {
                                    break;
                                }
                                mv0 mv0Var2 = this.E;
                                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater2 = mv0.G;
                                if (atomicIntegerFieldUpdater2.get(mv0Var2) == 1) {
                                    break;
                                }
                                lv0 lv0Var3 = this.z;
                                lv0 lv0Var4 = lv0.B;
                                if (lv0Var3 == lv0Var4) {
                                    break;
                                }
                                h(lv0.z);
                                Thread.interrupted();
                                if (this.A == 0) {
                                    j = 2097151;
                                    this.A = System.nanoTime() + this.E.z;
                                } else {
                                    j = 2097151;
                                }
                                LockSupport.parkNanos(this.E.z);
                                if (System.nanoTime() - this.A >= 0) {
                                    this.A = 0L;
                                    mv0 mv0Var3 = this.E;
                                    synchronized (mv0Var3.D) {
                                        try {
                                            if (!(atomicIntegerFieldUpdater2.get(mv0Var3) == 1)) {
                                                AtomicLongFieldUpdater atomicLongFieldUpdater = mv0.F;
                                                if (((int) (atomicLongFieldUpdater.get(mv0Var3) & j)) > mv0Var3.x) {
                                                    if (atomicIntegerFieldUpdater.compareAndSet(this, -1, 1)) {
                                                        int i = this.indexInArray;
                                                        f(0);
                                                        mv0Var3.q(this, i, 0);
                                                        int andDecrement = (int) (atomicLongFieldUpdater.getAndDecrement(mv0Var3) & j);
                                                        if (andDecrement != i) {
                                                            Object objB = mv0Var3.D.b(andDecrement);
                                                            objB.getClass();
                                                            kv0 kv0Var = (kv0) objB;
                                                            mv0Var3.D.c(i, kv0Var);
                                                            kv0Var.f(i);
                                                            mv0Var3.q(kv0Var, andDecrement, i);
                                                        }
                                                        mv0Var3.D.c(andDecrement, null);
                                                        this.z = lv0Var4;
                                                    }
                                                }
                                            }
                                        } catch (Throwable th3) {
                                            throw th3;
                                        }
                                    }
                                }
                            }
                        } else {
                            mv0 mv0Var4 = this.E;
                            if (this.nextParkedWorker == ic3Var) {
                                AtomicLongFieldUpdater atomicLongFieldUpdater2 = mv0.E;
                                while (true) {
                                    long j2 = atomicLongFieldUpdater2.get(mv0Var4);
                                    int i2 = this.indexInArray;
                                    this.nextParkedWorker = mv0Var4.D.b((int) (j2 & 2097151));
                                    mv0 mv0Var5 = mv0Var4;
                                    if (mv0.E.compareAndSet(mv0Var5, j2, ((j2 + 2097152) & (-2097152)) | ((long) i2))) {
                                        break;
                                    } else {
                                        mv0Var4 = mv0Var5;
                                    }
                                }
                            }
                        }
                    } else {
                        if (z) {
                            h(lv0.z);
                            Thread.interrupted();
                            LockSupport.parkNanos(this.B);
                            this.B = 0L;
                            break;
                        }
                        z = true;
                    }
                } else {
                    break loop0;
                }
            }
        }
        h(lv0.B);
    }
}
