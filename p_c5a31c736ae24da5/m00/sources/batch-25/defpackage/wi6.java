package defpackage;

import io.sentry.util.b;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class wi6 {
    public static final /* synthetic */ AtomicLongFieldUpdater A;
    public static final /* synthetic */ AtomicReferenceFieldUpdater B;
    public static final /* synthetic */ AtomicLongFieldUpdater C;
    public static final /* synthetic */ AtomicIntegerFieldUpdater D;
    public static final /* synthetic */ long E;
    public static final /* synthetic */ long F;
    public static final /* synthetic */ AtomicReferenceFieldUpdater z = AtomicReferenceFieldUpdater.newUpdater(wi6.class, Object.class, "head$volatile");
    private volatile /* synthetic */ int _availablePermits$volatile;
    private volatile /* synthetic */ long deqIdx$volatile;
    private volatile /* synthetic */ long enqIdx$volatile;
    private volatile /* synthetic */ Object head$volatile;
    private volatile /* synthetic */ Object tail$volatile;
    public final int x;
    public final wc0 y;

    static {
        Unsafe unsafe = b.a;
        E = unsafe.objectFieldOffset(wi6.class.getDeclaredField("head$volatile"));
        A = AtomicLongFieldUpdater.newUpdater(wi6.class, "deqIdx$volatile");
        B = AtomicReferenceFieldUpdater.newUpdater(wi6.class, Object.class, "tail$volatile");
        F = unsafe.objectFieldOffset(wi6.class.getDeclaredField("tail$volatile"));
        C = AtomicLongFieldUpdater.newUpdater(wi6.class, "enqIdx$volatile");
        D = AtomicIntegerFieldUpdater.newUpdater(wi6.class, "_availablePermits$volatile");
    }

    public wi6(int i) {
        this.x = i;
        if (i <= 0) {
            p70.q(pa3.g(i, "Semaphore should have at least 1 permit, but had "));
            throw null;
        }
        if (i < 0) {
            p70.q(pa3.g(i, "The number of acquired permits should be in 0.."));
            throw null;
        }
        zi6 zi6Var = new zi6(0L, null, 2);
        this.head$volatile = zi6Var;
        this.tail$volatile = zi6Var;
        this._availablePermits$volatile = i;
        this.y = new wc0(2, this);
    }

    public final Object a(tt0 tt0Var) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int andDecrement;
        int i;
        do {
            atomicIntegerFieldUpdater = D;
            andDecrement = atomicIntegerFieldUpdater.getAndDecrement(this);
            i = this.x;
        } while (andDecrement > i);
        if (andDecrement > 0) {
            return Unit.INSTANCE;
        }
        xc0 xc0VarZ = un2.z(ej2.u(tt0Var));
        try {
            if (!b(xc0VarZ)) {
                while (true) {
                    int andDecrement2 = atomicIntegerFieldUpdater.getAndDecrement(this);
                    if (andDecrement2 <= i) {
                        if (andDecrement2 > 0) {
                            xc0VarZ.h(Unit.INSTANCE, this.y);
                            break;
                        }
                        if (b(xc0VarZ)) {
                            break;
                        }
                    }
                }
            }
            Object objS = xc0VarZ.s();
            ov0 ov0Var = ov0.x;
            if (objS != ov0Var) {
                objS = Unit.INSTANCE;
            }
            return objS == ov0Var ? objS : Unit.INSTANCE;
        } catch (Throwable th) {
            xc0VarZ.B();
            throw th;
        }
    }

    public final boolean b(g08 g08Var) {
        Object objP;
        Unsafe unsafe;
        wi6 wi6Var = this;
        B.getClass();
        Unsafe unsafe2 = b.a;
        long j = F;
        zi6 zi6Var = (zi6) unsafe2.getObjectVolatile(wi6Var, j);
        long andIncrement = C.getAndIncrement(wi6Var);
        ui6 ui6Var = ui6.x;
        long j2 = andIncrement / ((long) yi6.f);
        loop0: while (true) {
            objP = un2.p(zi6Var, j2, ui6Var);
            if (to.x(objP)) {
                break;
            }
            ii6 ii6VarT = to.t(objP);
            while (true) {
                ii6 ii6Var = (ii6) b.a.getObjectVolatile(wi6Var, j);
                if (ii6Var.e >= ii6VarT.e) {
                    wi6Var = this;
                    break loop0;
                }
                if (!ii6VarT.n()) {
                    break;
                }
                do {
                    unsafe = b.a;
                    wi6Var = this;
                    if (unsafe.compareAndSwapObject(wi6Var, F, ii6Var, ii6VarT)) {
                        if (!ii6Var.j()) {
                            break loop0;
                        }
                        ii6Var.h();
                        break loop0;
                    }
                } while (unsafe.getObjectVolatile(wi6Var, j) == ii6Var);
                if (ii6VarT.j()) {
                    ii6VarT.h();
                }
            }
            wi6Var = this;
        }
        zi6 zi6Var2 = (zi6) to.t(objP);
        AtomicReferenceArray atomicReferenceArray = zi6Var2.g;
        int i = (int) (andIncrement % ((long) yi6.f));
        while (!atomicReferenceArray.compareAndSet(i, null, g08Var)) {
            if (atomicReferenceArray.get(i) != null) {
                ic3 ic3Var = yi6.b;
                ic3 ic3Var2 = yi6.c;
                while (!atomicReferenceArray.compareAndSet(i, ic3Var, ic3Var2)) {
                    if (atomicReferenceArray.get(i) != ic3Var) {
                        return false;
                    }
                }
                ((vc0) g08Var).h(Unit.INSTANCE, wi6Var.y);
                return true;
            }
        }
        g08Var.a(zi6Var2, i);
        return true;
    }

    public final void c() {
        int i;
        do {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = D;
            int andIncrement = atomicIntegerFieldUpdater.getAndIncrement(this);
            int i2 = this.x;
            if (andIncrement >= i2) {
                do {
                    i = atomicIntegerFieldUpdater.get(this);
                    if (i <= i2) {
                        break;
                    }
                } while (!atomicIntegerFieldUpdater.compareAndSet(this, i, i2));
                throw new IllegalStateException(("The number of released permits cannot be greater than " + i2).toString());
            }
            if (andIncrement >= 0) {
                return;
            }
        } while (!d());
    }

    public final boolean d() {
        Object objP;
        Unsafe unsafe;
        z.getClass();
        Unsafe unsafe2 = b.a;
        long j = E;
        zi6 zi6Var = (zi6) unsafe2.getObjectVolatile(this, j);
        long andIncrement = A.getAndIncrement(this);
        long j2 = andIncrement / ((long) yi6.f);
        vi6 vi6Var = vi6.x;
        loop0: while (true) {
            objP = un2.p(zi6Var, j2, vi6Var);
            if (to.x(objP)) {
                break;
            }
            ii6 ii6VarT = to.t(objP);
            while (true) {
                ii6 ii6Var = (ii6) b.a.getObjectVolatile(this, j);
                if (ii6Var.e >= ii6VarT.e) {
                    break loop0;
                }
                if (!ii6VarT.n()) {
                    break;
                }
                do {
                    unsafe = b.a;
                    if (unsafe.compareAndSwapObject(this, E, ii6Var, ii6VarT)) {
                        if (!ii6Var.j()) {
                            break loop0;
                        }
                        ii6Var.h();
                        break loop0;
                    }
                } while (unsafe.getObjectVolatile(this, j) == ii6Var);
                if (ii6VarT.j()) {
                    ii6VarT.h();
                }
            }
        }
        zi6 zi6Var2 = (zi6) to.t(objP);
        AtomicReferenceArray atomicReferenceArray = zi6Var2.g;
        zi6Var2.a();
        boolean z2 = false;
        if (((ii6) zi6Var2).e <= j2) {
            int i = (int) (andIncrement % ((long) yi6.f));
            Object andSet = atomicReferenceArray.getAndSet(i, yi6.b);
            if (andSet == null) {
                int i2 = yi6.a;
                for (int i3 = 0; i3 < i2; i3++) {
                    if (atomicReferenceArray.get(i) == yi6.c) {
                        return true;
                    }
                }
                ic3 ic3Var = yi6.b;
                ic3 ic3Var2 = yi6.d;
                while (!atomicReferenceArray.compareAndSet(i, ic3Var, ic3Var2)) {
                    if (atomicReferenceArray.get(i) != ic3Var) {
                        return !z2;
                    }
                }
                z2 = true;
                return !z2;
            }
            if (andSet != yi6.e) {
                if (!(andSet instanceof vc0)) {
                    c82.q(andSet, "unexpected: ");
                    return false;
                }
                vc0 vc0Var = (vc0) andSet;
                ic3 ic3VarF = vc0Var.f(Unit.INSTANCE, this.y);
                if (ic3VarF != null) {
                    vc0Var.l(ic3VarF);
                    return true;
                }
            }
        }
        return false;
    }
}
