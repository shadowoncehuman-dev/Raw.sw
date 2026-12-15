package defpackage;

import io.sentry.util.b;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class tj1 extends vj1 implements pv0, rt0 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater E = AtomicReferenceFieldUpdater.newUpdater(tj1.class, Object.class, "_reusableCancellableContinuation$volatile");
    public static final /* synthetic */ long F = b.a.objectFieldOffset(tj1.class.getDeclaredField("_reusableCancellableContinuation$volatile"));
    public final hv0 A;
    public final rt0 B;
    public Object C;
    public final Object D;
    private volatile /* synthetic */ Object _reusableCancellableContinuation$volatile;

    public tj1(hv0 hv0Var, rt0 rt0Var) {
        super(-1);
        this.A = hv0Var;
        this.B = rt0Var;
        this.C = qs5.b;
        this.D = qj8.C(rt0Var.getContext());
    }

    public final pv0 getCallerFrame() {
        rt0 rt0Var = this.B;
        if (rt0Var instanceof pv0) {
            return (pv0) rt0Var;
        }
        return null;
    }

    public final fv0 getContext() {
        return this.B.getContext();
    }

    public final Object i() {
        Object obj = this.C;
        this.C = qs5.b;
        return obj;
    }

    public final void j() {
        do {
            E.getClass();
        } while (b.a.getObjectVolatile(this, F) == qs5.c);
    }

    public final xc0 k() {
        tj1 tj1Var;
        ic3 ic3Var = qs5.c;
        while (true) {
            E.getClass();
            Unsafe unsafe = b.a;
            long j = F;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (objectVolatile == null) {
                unsafe.putObjectVolatile(this, j, ic3Var);
                return null;
            }
            if (objectVolatile instanceof xc0) {
                while (true) {
                    Unsafe unsafe2 = b.a;
                    tj1 tj1Var2 = this;
                    boolean zCompareAndSwapObject = unsafe2.compareAndSwapObject(tj1Var2, F, objectVolatile, ic3Var);
                    tj1Var = tj1Var2;
                    if (zCompareAndSwapObject) {
                        return (xc0) objectVolatile;
                    }
                    if (unsafe2.getObjectVolatile(tj1Var, j) != objectVolatile) {
                        break;
                    }
                    this = tj1Var;
                }
            } else {
                tj1Var = this;
                if (objectVolatile != ic3Var && !(objectVolatile instanceof Throwable)) {
                    c82.q(objectVolatile, "Inconsistent state ");
                    return null;
                }
            }
            this = tj1Var;
        }
    }

    public final xc0 m() {
        E.getClass();
        Object objectVolatile = b.a.getObjectVolatile(this, F);
        if (objectVolatile instanceof xc0) {
            return (xc0) objectVolatile;
        }
        return null;
    }

    public final boolean n() {
        E.getClass();
        return b.a.getObjectVolatile(this, F) != null;
    }

    public final boolean o(Throwable th) {
        tj1 tj1Var;
        Throwable th2;
        Unsafe unsafe;
        while (true) {
            E.getClass();
            Unsafe unsafe2 = b.a;
            long j = F;
            Object objectVolatile = unsafe2.getObjectVolatile(this, j);
            ic3 ic3Var = qs5.c;
            if (t73.d(objectVolatile, ic3Var)) {
                while (true) {
                    Unsafe unsafe3 = b.a;
                    tj1 tj1Var2 = this;
                    th2 = th;
                    tj1Var = tj1Var2;
                    if (unsafe3.compareAndSwapObject(tj1Var2, F, ic3Var, th2)) {
                        return true;
                    }
                    if (unsafe3.getObjectVolatile(tj1Var, j) != ic3Var) {
                        break;
                    }
                    this = tj1Var;
                    th = th2;
                }
            } else {
                tj1Var = this;
                th2 = th;
                if (objectVolatile instanceof Throwable) {
                    return true;
                }
                do {
                    unsafe = b.a;
                    if (unsafe.compareAndSwapObject(tj1Var, F, objectVolatile, (Object) null)) {
                        return false;
                    }
                } while (unsafe.getObjectVolatile(tj1Var, j) == objectVolatile);
            }
            this = tj1Var;
            th = th2;
        }
    }

    public final Throwable p(xc0 xc0Var) {
        Unsafe unsafe;
        tj1 tj1Var;
        xc0 xc0Var2;
        while (true) {
            E.getClass();
            Unsafe unsafe2 = b.a;
            long j = F;
            Object objectVolatile = unsafe2.getObjectVolatile(this, j);
            ic3 ic3Var = qs5.c;
            if (objectVolatile != ic3Var) {
                tj1 tj1Var2 = this;
                if (!(objectVolatile instanceof Throwable)) {
                    c82.q(objectVolatile, "Inconsistent state ");
                    return null;
                }
                do {
                    unsafe = b.a;
                    if (unsafe.compareAndSwapObject(tj1Var2, F, objectVolatile, (Object) null)) {
                        return (Throwable) objectVolatile;
                    }
                } while (unsafe.getObjectVolatile(tj1Var2, j) == objectVolatile);
                p70.s("Failed requirement.");
                return null;
            }
            while (true) {
                Unsafe unsafe3 = b.a;
                tj1Var = this;
                xc0Var2 = xc0Var;
                if (unsafe3.compareAndSwapObject(tj1Var, F, ic3Var, xc0Var2)) {
                    return null;
                }
                if (unsafe3.getObjectVolatile(tj1Var, j) != ic3Var) {
                    break;
                }
                this = tj1Var;
                xc0Var = xc0Var2;
            }
            this = tj1Var;
            xc0Var = xc0Var2;
        }
    }

    public final void resumeWith(Object obj) {
        Throwable thA = a56.a(obj);
        Object fn0Var = thA == null ? obj : new fn0(thA, false);
        rt0 rt0Var = this.B;
        fv0 context = rt0Var.getContext();
        hv0 hv0Var = this.A;
        if (qs5.L(hv0Var, context)) {
            this.C = fn0Var;
            ((vj1) this).z = 0;
            qs5.K(hv0Var, rt0Var.getContext(), this);
            return;
        }
        yu1 yu1VarA = ea7.a();
        if (yu1VarA.x >= 4294967296L) {
            this.C = fn0Var;
            ((vj1) this).z = 0;
            yu1VarA.q0(this);
            return;
        }
        yu1VarA.u0(true);
        try {
            fv0 context2 = rt0Var.getContext();
            Object objE = qj8.E(context2, this.D);
            try {
                rt0Var.resumeWith(obj);
                qj8.x(context2, objE);
                while (yu1VarA.D0()) {
                }
            } catch (Throwable th) {
                qj8.x(context2, objE);
                throw th;
            }
        } catch (Throwable th2) {
            try {
                g(th2);
            } finally {
                yu1VarA.o0(true);
            }
        }
    }

    public final String toString() {
        return "DispatchedContinuation[" + this.A + ", " + a51.v(this.B) + ']';
    }

    public final rt0 c() {
        return this;
    }
}
