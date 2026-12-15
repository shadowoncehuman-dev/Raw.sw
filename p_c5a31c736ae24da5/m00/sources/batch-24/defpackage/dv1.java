package defpackage;

import io.sentry.util.b;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class dv1 extends yu1 implements wc1 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater B = AtomicReferenceFieldUpdater.newUpdater(dv1.class, Object.class, "_queue$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater C;
    public static final /* synthetic */ AtomicIntegerFieldUpdater D;
    public static final /* synthetic */ long E;
    public static final /* synthetic */ long F;
    private volatile /* synthetic */ Object _delayed$volatile;
    private volatile /* synthetic */ int _isCompleted$volatile;
    private volatile /* synthetic */ Object _queue$volatile;

    static {
        Unsafe unsafe = b.a;
        F = unsafe.objectFieldOffset(dv1.class.getDeclaredField("_queue$volatile"));
        C = AtomicReferenceFieldUpdater.newUpdater(dv1.class, Object.class, "_delayed$volatile");
        E = unsafe.objectFieldOffset(dv1.class.getDeclaredField("_delayed$volatile"));
        D = AtomicIntegerFieldUpdater.newUpdater(dv1.class, "_isCompleted$volatile");
    }

    public final void E0() {
        dv1 dv1Var;
        Unsafe unsafe;
        ic3 ic3Var = hj7.b;
        while (true) {
            B.getClass();
            Unsafe unsafe2 = b.a;
            long j = F;
            Object objectVolatile = unsafe2.getObjectVolatile(this, j);
            if (objectVolatile == null) {
                while (true) {
                    Unsafe unsafe3 = b.a;
                    dv1Var = this;
                    if (unsafe3.compareAndSwapObject(dv1Var, F, (Object) null, ic3Var)) {
                        return;
                    }
                    if (unsafe3.getObjectVolatile(dv1Var, j) != null) {
                        break;
                    } else {
                        this = dv1Var;
                    }
                }
            } else {
                dv1Var = this;
                if (objectVolatile instanceof nw3) {
                    ((nw3) objectVolatile).c();
                    return;
                }
                if (objectVolatile == ic3Var) {
                    return;
                }
                nw3 nw3Var = new nw3(8, true);
                nw3Var.a((Runnable) objectVolatile);
                do {
                    unsafe = b.a;
                    if (unsafe.compareAndSwapObject(dv1Var, F, objectVolatile, nw3Var)) {
                        return;
                    }
                } while (unsafe.getObjectVolatile(dv1Var, j) == objectVolatile);
            }
            this = dv1Var;
        }
    }

    public final Runnable F0() {
        dv1 dv1Var;
        Unsafe unsafe;
        while (true) {
            B.getClass();
            Unsafe unsafe2 = b.a;
            long j = F;
            Object objectVolatile = unsafe2.getObjectVolatile(this, j);
            if (objectVolatile == null) {
                return null;
            }
            if (objectVolatile instanceof nw3) {
                nw3 nw3Var = (nw3) objectVolatile;
                Object objE = nw3Var.e();
                if (objE == nw3.g) {
                    nw3 nw3VarD = nw3Var.d();
                    while (true) {
                        Unsafe unsafe3 = b.a;
                        dv1Var = this;
                        if (unsafe3.compareAndSwapObject(dv1Var, F, objectVolatile, nw3VarD) || unsafe3.getObjectVolatile(dv1Var, j) != objectVolatile) {
                            break;
                        }
                        this = dv1Var;
                    }
                } else {
                    return (Runnable) objE;
                }
            } else {
                dv1Var = this;
                if (objectVolatile == hj7.b) {
                    return null;
                }
                do {
                    unsafe = b.a;
                    if (unsafe.compareAndSwapObject(dv1Var, F, objectVolatile, (Object) null)) {
                        return (Runnable) objectVolatile;
                    }
                } while (unsafe.getObjectVolatile(dv1Var, j) == objectVolatile);
            }
            this = dv1Var;
        }
    }

    public void G0(Runnable runnable) {
        H0();
        if (!I0(runnable)) {
            o81.G.G0(runnable);
            return;
        }
        Thread threadK0 = K0();
        if (Thread.currentThread() != threadK0) {
            LockSupport.unpark(threadK0);
        }
    }

    public final void H0() {
        bv1 bv1VarB;
        C.getClass();
        cv1 cv1Var = (cv1) b.a.getObjectVolatile(this, E);
        if (cv1Var == null || ga7.b.get(cv1Var) == 0) {
            return;
        }
        long jNanoTime = System.nanoTime();
        do {
            synchronized (cv1Var) {
                try {
                    bv1[] bv1VarArr = cv1Var.a;
                    bv1VarB = null;
                    bv1 bv1Var = bv1VarArr != null ? bv1VarArr[0] : null;
                    if (bv1Var != null) {
                        bv1VarB = ((jNanoTime - bv1Var.x) > 0L ? 1 : ((jNanoTime - bv1Var.x) == 0L ? 0 : -1)) >= 0 ? I0(bv1Var) : false ? cv1Var.b(0) : null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } while (bv1VarB != null);
    }

    public final boolean I0(Runnable runnable) {
        Unsafe unsafe;
        Unsafe unsafe2;
        Unsafe unsafe3;
        while (true) {
            B.getClass();
            Unsafe unsafe4 = b.a;
            long j = F;
            Object objectVolatile = unsafe4.getObjectVolatile(this, j);
            if (D.get(this) == 1) {
                return false;
            }
            if (objectVolatile == null) {
                do {
                    unsafe = b.a;
                    if (unsafe.compareAndSwapObject(this, F, (Object) null, runnable)) {
                        return true;
                    }
                } while (unsafe.getObjectVolatile(this, j) == null);
            } else if (objectVolatile instanceof nw3) {
                nw3 nw3Var = (nw3) objectVolatile;
                int iA = nw3Var.a(runnable);
                if (iA == 0) {
                    return true;
                }
                if (iA == 1) {
                    nw3 nw3VarD = nw3Var.d();
                    do {
                        unsafe2 = b.a;
                        if (unsafe2.compareAndSwapObject(this, F, objectVolatile, nw3VarD)) {
                            break;
                        }
                    } while (unsafe2.getObjectVolatile(this, j) == objectVolatile);
                } else if (iA == 2) {
                    return false;
                }
            } else {
                if (objectVolatile == hj7.b) {
                    return false;
                }
                nw3 nw3Var2 = new nw3(8, true);
                nw3Var2.a((Runnable) objectVolatile);
                nw3Var2.a(runnable);
                do {
                    unsafe3 = b.a;
                    if (unsafe3.compareAndSwapObject(this, F, objectVolatile, nw3Var2)) {
                        return true;
                    }
                } while (unsafe3.getObjectVolatile(this, j) == objectVolatile);
            }
        }
    }

    @Override // defpackage.wc1
    public ck1 J(long j, pb7 pb7Var, fv0 fv0Var) {
        return p81.a.J(j, pb7Var, fv0Var);
    }

    public final long J0() {
        bv1 bv1Var;
        dk dkVar = this.z;
        if (((dkVar == null || dkVar.isEmpty()) ? Long.MAX_VALUE : 0L) != 0) {
            B.getClass();
            Unsafe unsafe = b.a;
            Object objectVolatile = unsafe.getObjectVolatile(this, F);
            if (objectVolatile != null) {
                if (objectVolatile instanceof nw3) {
                    long j = nw3.f.get((nw3) objectVolatile);
                    if (((int) (1073741823 & j)) != ((int) ((j & 1152921503533105152L) >> 30))) {
                        return 0L;
                    }
                } else if (objectVolatile == hj7.b) {
                    return Long.MAX_VALUE;
                }
            }
            C.getClass();
            cv1 cv1Var = (cv1) unsafe.getObjectVolatile(this, E);
            if (cv1Var != null) {
                synchronized (cv1Var) {
                    bv1[] bv1VarArr = cv1Var.a;
                    bv1Var = bv1VarArr != null ? bv1VarArr[0] : null;
                }
                if (bv1Var != null) {
                    long jNanoTime = bv1Var.x - System.nanoTime();
                    if (jNanoTime >= 0) {
                        return jNanoTime;
                    }
                }
            }
            return Long.MAX_VALUE;
        }
        return 0L;
    }

    @Override // defpackage.wc1
    public final void K(long j, xc0 xc0Var) {
        long j2 = 0;
        if (j > 0) {
            j2 = j >= 9223372036854L ? Long.MAX_VALUE : 1000000 * j;
        }
        if (j2 < 4611686018427387903L) {
            long jNanoTime = System.nanoTime();
            zu1 zu1Var = new zu1(this, j2 + jNanoTime, xc0Var);
            P0(jNanoTime, zu1Var);
            xc0Var.x(new pc0(2, zu1Var));
        }
    }

    public abstract Thread K0();

    public final boolean L0() {
        dk dkVar = this.z;
        if (dkVar != null ? dkVar.isEmpty() : true) {
            C.getClass();
            Unsafe unsafe = b.a;
            cv1 cv1Var = (cv1) unsafe.getObjectVolatile(this, E);
            if (cv1Var != null && ga7.b.get(cv1Var) != 0) {
                return false;
            }
            B.getClass();
            Object objectVolatile = unsafe.getObjectVolatile(this, F);
            if (objectVolatile != null) {
                if (objectVolatile instanceof nw3) {
                    long j = nw3.f.get((nw3) objectVolatile);
                    return ((int) (1073741823 & j)) == ((int) ((j & 1152921503533105152L) >> 30));
                }
                if (objectVolatile == hj7.b) {
                }
            }
            return true;
        }
        return false;
    }

    public void M0(long j, bv1 bv1Var) {
        o81.G.P0(j, bv1Var);
    }

    public final void N0() {
        bv1 bv1VarB;
        long jNanoTime = System.nanoTime();
        while (true) {
            C.getClass();
            cv1 cv1Var = (cv1) b.a.getObjectVolatile(this, E);
            if (cv1Var == null) {
                return;
            }
            synchronized (cv1Var) {
                bv1VarB = ga7.b.get(cv1Var) > 0 ? cv1Var.b(0) : null;
            }
            if (bv1VarB == null) {
                return;
            } else {
                M0(jNanoTime, bv1VarB);
            }
        }
    }

    public final void O0() {
        B.getClass();
        Unsafe unsafe = b.a;
        unsafe.putObjectVolatile(this, F, (Object) null);
        C.getClass();
        unsafe.putObjectVolatile(this, E, (Object) null);
    }

    public final void P0(long j, bv1 bv1Var) {
        Thread threadK0;
        int iQ0 = Q0(j, bv1Var);
        if (iQ0 == 0) {
            if (!R0(bv1Var) || Thread.currentThread() == (threadK0 = K0())) {
                return;
            }
            LockSupport.unpark(threadK0);
            return;
        }
        if (iQ0 == 1) {
            M0(j, bv1Var);
        } else {
            if (iQ0 == 2) {
                return;
            }
            a66.m("unexpected result");
        }
    }

    public final int Q0(long j, bv1 bv1Var) {
        dv1 dv1Var;
        Unsafe unsafe;
        if (D.get(this) == 1) {
            return 1;
        }
        C.getClass();
        Unsafe unsafe2 = b.a;
        long j2 = E;
        cv1 cv1Var = (cv1) unsafe2.getObjectVolatile(this, j2);
        if (cv1Var == null) {
            cv1 cv1Var2 = new cv1();
            cv1Var2.c = j;
            while (true) {
                unsafe = b.a;
                dv1Var = this;
                if (unsafe.compareAndSwapObject(dv1Var, E, (Object) null, cv1Var2) || unsafe.getObjectVolatile(dv1Var, j2) != null) {
                    break;
                }
                this = dv1Var;
            }
            Object objectVolatile = unsafe.getObjectVolatile(dv1Var, j2);
            objectVolatile.getClass();
            cv1Var = (cv1) objectVolatile;
        } else {
            dv1Var = this;
        }
        return bv1Var.b(j, cv1Var, dv1Var);
    }

    public final boolean R0(bv1 bv1Var) {
        C.getClass();
        cv1 cv1Var = (cv1) b.a.getObjectVolatile(this, E);
        bv1 bv1Var2 = null;
        if (cv1Var != null) {
            synchronized (cv1Var) {
                bv1[] bv1VarArr = cv1Var.a;
                bv1Var2 = bv1VarArr != null ? bv1VarArr[0] : null;
            }
        }
        return bv1Var2 == bv1Var;
    }

    @Override // defpackage.hv0
    public final void dispatch(fv0 fv0Var, Runnable runnable) {
        G0(runnable);
    }

    @Override // defpackage.yu1
    public void shutdown() {
        ea7.a.set(null);
        D.set(this, 1);
        E0();
        while (x0() <= 0) {
        }
        N0();
    }

    @Override // defpackage.yu1
    public final long x0() {
        if (D0()) {
            return 0L;
        }
        H0();
        Runnable runnableF0 = F0();
        if (runnableF0 == null) {
            return J0();
        }
        runnableF0.run();
        return 0L;
    }
}
