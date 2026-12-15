package defpackage;

import io.sentry.util.b;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class hc3 implements wb3 {
    public static final /* synthetic */ long A;
    public static final /* synthetic */ AtomicReferenceFieldUpdater x = AtomicReferenceFieldUpdater.newUpdater(hc3.class, Object.class, "_state$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater y;
    public static final /* synthetic */ long z;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    static {
        Unsafe unsafe = b.a;
        A = unsafe.objectFieldOffset(hc3.class.getDeclaredField("_state$volatile"));
        y = AtomicReferenceFieldUpdater.newUpdater(hc3.class, Object.class, "_parentHandle$volatile");
        z = unsafe.objectFieldOffset(hc3.class.getDeclaredField("_parentHandle$volatile"));
    }

    public hc3(boolean z2) {
        this._state$volatile = z2 ? to.i : to.h;
    }

    public static dg0 Q(kw3 kw3Var) {
        while (kw3Var.n()) {
            kw3Var = kw3Var.m();
        }
        while (true) {
            kw3Var = kw3Var.l();
            if (!kw3Var.n()) {
                if (kw3Var instanceof dg0) {
                    return (dg0) kw3Var;
                }
                if (kw3Var instanceof ep4) {
                    return null;
                }
            }
        }
    }

    public static String a0(Object obj) {
        if (!(obj instanceof gc3)) {
            if (obj instanceof c43) {
                return ((c43) obj).e() ? "Active" : "New";
            }
            return obj instanceof fn0 ? "Cancelled" : "Completed";
        }
        gc3 gc3Var = (gc3) obj;
        if (gc3Var.f()) {
            return "Cancelling";
        }
        return gc3.y.get(gc3Var) == 1 ? "Completing" : "Active";
    }

    public boolean A() {
        return true;
    }

    @Override // defpackage.wb3
    public final CancellationException B() {
        CancellationException cancellationException;
        Object objF = F();
        if (objF instanceof gc3) {
            Throwable thD = ((gc3) objF).d();
            if (thD == null) {
                c82.q(this, "Job is still new or active: ");
                return null;
            }
            String strConcat = getClass().getSimpleName().concat(" is cancelling");
            cancellationException = thD instanceof CancellationException ? (CancellationException) thD : null;
            return cancellationException == null ? new xb3(strConcat, thD, this) : cancellationException;
        }
        if (objF instanceof c43) {
            c82.q(this, "Job is still new or active: ");
            return null;
        }
        if (!(objF instanceof fn0)) {
            return new xb3(getClass().getSimpleName().concat(" has completed normally"), null, this);
        }
        Throwable th = ((fn0) objF).a;
        cancellationException = th instanceof CancellationException ? (CancellationException) th : null;
        return cancellationException == null ? new xb3(s(), th, this) : cancellationException;
    }

    public boolean C() {
        return this instanceof zm0;
    }

    public final ep4 D(c43 c43Var) {
        ep4 ep4VarB = c43Var.b();
        if (ep4VarB != null) {
            return ep4VarB;
        }
        if (c43Var instanceof vq1) {
            return new ep4();
        }
        if (c43Var instanceof ac3) {
            V((ac3) c43Var);
            return null;
        }
        c82.q(c43Var, "State should have list: ");
        return null;
    }

    public final cg0 E() {
        y.getClass();
        return (cg0) b.a.getObjectVolatile(this, z);
    }

    public final Object F() {
        x.getClass();
        return b.a.getObjectVolatile(this, A);
    }

    @Override // defpackage.wb3
    public final ck1 G(boolean z2, boolean z3, d70 d70Var) {
        return K(z3, z2 ? new v83(d70Var) : new w83(d70Var));
    }

    public boolean H(Throwable th) {
        return false;
    }

    public final void J(wb3 wb3Var) {
        gp4 gp4Var = gp4.x;
        if (wb3Var == null) {
            X(gp4Var);
            return;
        }
        wb3Var.start();
        cg0 cg0VarW = wb3Var.w(this);
        X(cg0VarW);
        if (L()) {
            cg0VarW.c();
            X(gp4Var);
        }
    }

    public final ck1 K(boolean z2, ac3 ac3Var) {
        hc3 hc3Var;
        ac3 ac3Var2;
        boolean zD;
        ac3Var.D = this;
        loop0: while (true) {
            Object objF = this.F();
            if (!(objF instanceof vq1)) {
                hc3Var = this;
                ac3Var2 = ac3Var;
                boolean z3 = objF instanceof c43;
                gp4 gp4Var = gp4.x;
                if (z3) {
                    c43 c43Var = (c43) objF;
                    ep4 ep4VarB = c43Var.b();
                    if (ep4VarB == null) {
                        hc3Var.V((ac3) objF);
                    } else {
                        if (ac3Var2.r()) {
                            gc3 gc3Var = c43Var instanceof gc3 ? (gc3) c43Var : null;
                            Throwable thD = gc3Var != null ? gc3Var.d() : null;
                            if (thD == null) {
                                zD = ep4VarB.d(ac3Var2, 5);
                            } else if (z2) {
                                ac3Var2.s(thD);
                                return gp4Var;
                            }
                        } else {
                            zD = ep4VarB.d(ac3Var2, 1);
                        }
                        if (zD) {
                            break;
                        }
                    }
                    this = hc3Var;
                    ac3Var = ac3Var2;
                } else if (z2) {
                    Object objF2 = hc3Var.F();
                    fn0 fn0Var = objF2 instanceof fn0 ? (fn0) objF2 : null;
                    ac3Var2.s(fn0Var != null ? fn0Var.a : null);
                }
                return gp4Var;
            }
            vq1 vq1Var = (vq1) objF;
            if (vq1Var.x) {
                while (true) {
                    x.getClass();
                    Unsafe unsafe = b.a;
                    long j = A;
                    hc3Var = this;
                    ac3Var2 = ac3Var;
                    if (unsafe.compareAndSwapObject(hc3Var, j, objF, ac3Var2)) {
                        break loop0;
                    }
                    if (unsafe.getObjectVolatile(hc3Var, j) != objF) {
                        break;
                    }
                    this = hc3Var;
                    ac3Var = ac3Var2;
                }
            } else {
                hc3Var = this;
                ac3Var2 = ac3Var;
                hc3Var.U(vq1Var);
            }
            this = hc3Var;
            ac3Var = ac3Var2;
        }
        return ac3Var2;
    }

    public final boolean L() {
        return !(F() instanceof c43);
    }

    public boolean M() {
        return this instanceof m20;
    }

    public final boolean N(Object obj) {
        Object objD0;
        do {
            objD0 = d0(F(), obj);
            if (objD0 == to.c) {
                return false;
            }
            if (objD0 == to.d) {
                return true;
            }
        } while (objD0 == to.e);
        d(objD0);
        return true;
    }

    public final Object O(Object obj) {
        Object objD0;
        do {
            objD0 = d0(F(), obj);
            if (objD0 == to.c) {
                String str = "Job " + this + " is already complete or completing, but is being completed with " + obj;
                fn0 fn0Var = obj instanceof fn0 ? (fn0) obj : null;
                throw new IllegalStateException(str, fn0Var != null ? fn0Var.a : null);
            }
        } while (objD0 == to.e);
        return objD0;
    }

    public String P() {
        return getClass().getSimpleName();
    }

    public final void R(ep4 ep4Var, Throwable th) {
        ep4Var.d(new os3(4), 4);
        Object objK = ep4Var.k();
        objK.getClass();
        gn0 gn0Var = null;
        for (kw3 kw3VarL = (kw3) objK; !kw3VarL.equals(ep4Var); kw3VarL = kw3VarL.l()) {
            if ((kw3VarL instanceof ac3) && ((ac3) kw3VarL).r()) {
                try {
                    ((ac3) kw3VarL).s(th);
                } catch (Throwable th2) {
                    if (gn0Var != null) {
                        hl0.d(gn0Var, th2);
                    } else {
                        gn0Var = new gn0("Exception in completion handler " + kw3VarL + " for " + this, th2);
                    }
                }
            }
        }
        if (gn0Var != null) {
            I(gn0Var);
        }
        r(th);
    }

    public final void U(vq1 vq1Var) {
        ep4 ep4Var = new ep4();
        Object x33Var = vq1Var.x ? ep4Var : new x33(ep4Var);
        while (true) {
            x.getClass();
            Unsafe unsafe = b.a;
            long j = A;
            hc3 hc3Var = this;
            vq1 vq1Var2 = vq1Var;
            if (unsafe.compareAndSwapObject(hc3Var, j, vq1Var2, x33Var) || unsafe.getObjectVolatile(hc3Var, j) != vq1Var2) {
                return;
            }
            this = hc3Var;
            vq1Var = vq1Var2;
        }
    }

    public final void V(ac3 ac3Var) {
        ac3Var.g(new ep4());
        kw3 kw3VarL = ac3Var.l();
        while (true) {
            x.getClass();
            Unsafe unsafe = b.a;
            long j = A;
            hc3 hc3Var = this;
            ac3 ac3Var2 = ac3Var;
            if (unsafe.compareAndSwapObject(hc3Var, j, ac3Var2, kw3VarL) || unsafe.getObjectVolatile(hc3Var, j) != ac3Var2) {
                return;
            }
            this = hc3Var;
            ac3Var = ac3Var2;
        }
    }

    public final void W(ac3 ac3Var) {
        hc3 hc3Var;
        while (true) {
            Object objF = this.F();
            if (!(objF instanceof ac3)) {
                if (!(objF instanceof c43) || ((c43) objF).b() == null) {
                    return;
                }
                ac3Var.o();
                return;
            }
            if (objF != ac3Var) {
                return;
            }
            vq1 vq1Var = to.i;
            while (true) {
                x.getClass();
                Unsafe unsafe = b.a;
                long j = A;
                hc3Var = this;
                if (unsafe.compareAndSwapObject(hc3Var, j, objF, vq1Var)) {
                    return;
                }
                if (unsafe.getObjectVolatile(hc3Var, j) != objF) {
                    break;
                } else {
                    this = hc3Var;
                }
            }
            this = hc3Var;
        }
    }

    public final void X(cg0 cg0Var) {
        y.getClass();
        b.a.putObjectVolatile(this, z, cg0Var);
    }

    public final int Y(Object obj) {
        Unsafe unsafe;
        Unsafe unsafe2;
        boolean z2 = obj instanceof vq1;
        long j = A;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = x;
        if (z2) {
            if (((vq1) obj).x) {
                return 0;
            }
            vq1 vq1Var = to.i;
            do {
                atomicReferenceFieldUpdater.getClass();
                unsafe2 = b.a;
                if (unsafe2.compareAndSwapObject(this, A, obj, vq1Var)) {
                    T();
                    return 1;
                }
            } while (unsafe2.getObjectVolatile(this, j) == obj);
            return -1;
        }
        if (!(obj instanceof x33)) {
            return 0;
        }
        ep4 ep4Var = ((x33) obj).x;
        do {
            atomicReferenceFieldUpdater.getClass();
            unsafe = b.a;
            if (unsafe.compareAndSwapObject(this, A, obj, ep4Var)) {
                T();
                return 1;
            }
        } while (unsafe.getObjectVolatile(this, j) == obj);
        return -1;
    }

    @Override // defpackage.wb3
    public final ck1 Z(Function1 function1) {
        return K(true, new w83(function1));
    }

    public final boolean b0(c43 c43Var, Object obj) {
        Object d43Var = obj instanceof c43 ? new d43((c43) obj) : obj;
        while (true) {
            x.getClass();
            Unsafe unsafe = b.a;
            long j = A;
            hc3 hc3Var = this;
            c43 c43Var2 = c43Var;
            if (unsafe.compareAndSwapObject(hc3Var, j, c43Var2, d43Var)) {
                hc3Var.S(obj);
                hc3Var.u(c43Var2, obj);
                return true;
            }
            if (unsafe.getObjectVolatile(hc3Var, j) != c43Var2) {
                return false;
            }
            this = hc3Var;
            c43Var = c43Var2;
        }
    }

    public final boolean c0(c43 c43Var, Throwable th) {
        ep4 ep4VarD = D(c43Var);
        if (ep4VarD == null) {
            return false;
        }
        gc3 gc3Var = new gc3(ep4VarD, th);
        while (true) {
            x.getClass();
            Unsafe unsafe = b.a;
            long j = A;
            hc3 hc3Var = this;
            c43 c43Var2 = c43Var;
            if (unsafe.compareAndSwapObject(hc3Var, j, c43Var2, gc3Var)) {
                hc3Var.R(ep4VarD, th);
                return true;
            }
            if (unsafe.getObjectVolatile(hc3Var, j) != c43Var2) {
                return false;
            }
            this = hc3Var;
            c43Var = c43Var2;
        }
    }

    public final Object d0(Object obj, Object obj2) {
        if (!(obj instanceof c43)) {
            return to.c;
        }
        if (((obj instanceof vq1) || (obj instanceof ac3)) && !(obj instanceof dg0) && !(obj2 instanceof fn0)) {
            return b0((c43) obj, obj2) ? obj2 : to.e;
        }
        c43 c43Var = (c43) obj;
        ep4 ep4VarD = D(c43Var);
        if (ep4VarD == null) {
            return to.e;
        }
        gc3 gc3Var = c43Var instanceof gc3 ? (gc3) c43Var : null;
        if (gc3Var == null) {
            gc3Var = new gc3(ep4VarD, null);
        }
        synchronized (gc3Var) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = gc3.y;
            if (atomicIntegerFieldUpdater.get(gc3Var) == 1) {
                return to.c;
            }
            atomicIntegerFieldUpdater.set(gc3Var, 1);
            if (gc3Var != c43Var) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = x;
                while (!atomicReferenceFieldUpdater.compareAndSet(this, c43Var, gc3Var)) {
                    if (atomicReferenceFieldUpdater.get(this) != c43Var) {
                        return to.e;
                    }
                }
            }
            boolean zF = gc3Var.f();
            fn0 fn0Var = obj2 instanceof fn0 ? (fn0) obj2 : null;
            if (fn0Var != null) {
                gc3Var.a(fn0Var.a);
            }
            Throwable thD = zF ? null : gc3Var.d();
            if (thD != null) {
                R(ep4VarD, thD);
            }
            dg0 dg0VarQ = Q(ep4VarD);
            if (dg0VarQ != null && e0(gc3Var, dg0VarQ, obj2)) {
                return to.d;
            }
            ep4VarD.d(new os3(2), 2);
            dg0 dg0VarQ2 = Q(ep4VarD);
            return (dg0VarQ2 == null || !e0(gc3Var, dg0VarQ2, obj2)) ? x(gc3Var, obj2) : to.d;
        }
    }

    @Override // defpackage.wb3
    public boolean e() {
        Object objF = F();
        return (objF instanceof c43) && ((c43) objF).e();
    }

    public final boolean e0(gc3 gc3Var, dg0 dg0Var, Object obj) {
        while (qx4.G(dg0Var.E, false, new fc3(this, gc3Var, dg0Var, obj)) == gp4.x) {
            dg0Var = Q(dg0Var);
            if (dg0Var == null) {
                return false;
            }
        }
        return true;
    }

    @Override // defpackage.fv0
    public final Object fold(Object obj, Function2 function2) {
        return function2.invoke(obj, this);
    }

    public void g(Object obj) {
        d(obj);
    }

    @Override // defpackage.fv0
    public final dv0 get(ev0 ev0Var) {
        return u53.p(this, ev0Var);
    }

    @Override // defpackage.dv0
    public final ev0 getKey() {
        return so4.G;
    }

    @Override // defpackage.wb3
    public void i(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new xb3(s(), null, this);
        }
        o(cancellationException);
    }

    public final Object m(rt0 rt0Var) throws Throwable {
        Object objF;
        do {
            objF = F();
            if (!(objF instanceof c43)) {
                if (objF instanceof fn0) {
                    throw ((fn0) objF).a;
                }
                return to.G(objF);
            }
        } while (Y(objF) < 0);
        ec3 ec3Var = new ec3(ej2.u(rt0Var), this);
        ec3Var.u();
        ec3Var.x(new pc0(2, qx4.G(this, true, new e56(ec3Var))));
        return ec3Var.s();
    }

    @Override // defpackage.wb3
    public final Object m0(tt0 tt0Var) {
        Object objF;
        do {
            objF = F();
            if (!(objF instanceof c43)) {
                qx4.l(tt0Var.getContext());
                return Unit.INSTANCE;
            }
        } while (Y(objF) < 0);
        xc0 xc0Var = new xc0(1, ej2.u(tt0Var));
        xc0Var.u();
        xc0Var.x(new pc0(2, qx4.G(this, true, new f56(xc0Var))));
        Object objS = xc0Var.s();
        ov0 ov0Var = ov0.x;
        if (objS != ov0Var) {
            objS = Unit.INSTANCE;
        }
        return objS == ov0Var ? objS : Unit.INSTANCE;
    }

    @Override // defpackage.fv0
    public final fv0 minusKey(ev0 ev0Var) {
        return u53.z(this, ev0Var);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003c */
    /* JADX WARN: Code duplicated, block: B:20:0x0040 */
    /* JADX WARN: Code duplicated, block: B:26:0x0056 */
    /* JADX WARN: Code duplicated, block: B:31:0x005e */
    /* JADX WARN: Code duplicated, block: B:33:0x0067 */
    /* JADX WARN: Code duplicated, block: B:36:0x007a */
    /* JADX WARN: Code duplicated, block: B:39:0x007e */
    /* JADX WARN: Code duplicated, block: B:43:0x008a */
    /* JADX WARN: Code duplicated, block: B:45:0x008e */
    /* JADX WARN: Code duplicated, block: B:46:0x0090 */
    /* JADX WARN: Code duplicated, block: B:54:0x00b3 */
    /* JADX WARN: Code duplicated, block: B:68:0x00d0 */
    /* JADX WARN: Code duplicated, block: B:69:0x00d1 */
    /* JADX WARN: Code duplicated, block: B:71:0x004b */
    /* JADX WARN: Code duplicated, block: B:76:0x00a6 */
    /* JADX WARN: Code duplicated, block: B:77:0x00a3 */
    /* JADX WARN: Code duplicated, block: B:78:0x004a */
    /* JADX WARN: Code duplicated, block: B:79:0x00bf */
    /* JADX WARN: Code duplicated, block: B:80:0x009d */
    /* JADX WARN: Code duplicated, block: B:81:0x00b9 */
    /* JADX WARN: Code duplicated, block: B:82:0x00b7 */
    /* JADX WARN: Code duplicated, block: B:84:0x0042 */
    /* JADX WARN: Code duplicated, block: B:85:0x0042 */
    /* JADX WARN: Instruction removed from duplicated block: B:20:0x0040, please report this as an issue */
    public final boolean n(Object obj) {
        Throwable thV;
        Object objF;
        Throwable thD;
        ic3 ic3Var;
        c43 c43Var;
        Object objD0;
        Object objD1 = to.c;
        if (C()) {
            do {
                Object objF2 = F();
                if (objF2 instanceof c43) {
                    if (objF2 instanceof gc3) {
                        if (gc3.y.get((gc3) objF2) == 1) {
                        }
                    }
                    objD1 = d0(objF2, new fn0(v(obj), false));
                }
                objD1 = to.c;
                break;
            } while (objD1 == to.e);
            if (objD1 != to.d) {
                if (objD1 == to.c) {
                    thV = null;
                    while (true) {
                        objF = F();
                        if (objF instanceof gc3) {
                            synchronized (objF) {
                                if (((gc3) objF).c() == to.g) {
                                    ic3Var = to.f;
                                } else {
                                    boolean zF = ((gc3) objF).f();
                                    if (thV == null) {
                                        thV = v(obj);
                                    }
                                    ((gc3) objF).a(thV);
                                    thD = zF ? null : ((gc3) objF).d();
                                    if (thD != null) {
                                        R(((gc3) objF).x, thD);
                                    }
                                    ic3Var = to.c;
                                }
                            }
                        } else if (objF instanceof c43) {
                            if (thV == null) {
                                thV = v(obj);
                            }
                            c43Var = (c43) objF;
                            if (c43Var.e()) {
                                objD0 = d0(objF, new fn0(thV, false));
                                if (objD0 != to.c) {
                                    c82.q(objF, "Cannot happen in ");
                                    return false;
                                }
                                if (objD0 != to.e) {
                                    objD1 = objD0;
                                    break;
                                }
                            } else if (c0(c43Var, thV)) {
                                ic3Var = to.c;
                            }
                        } else {
                            ic3Var = to.f;
                        }
                        objD1 = ic3Var;
                        break;
                    }
                }
                if (objD1 != to.c && objD1 != to.d) {
                    if (objD1 == to.f) {
                        return false;
                    }
                    d(objD1);
                    return true;
                }
            }
        } else {
            if (objD1 == to.c) {
                thV = null;
                while (true) {
                    objF = F();
                    if (objF instanceof gc3) {
                        synchronized (objF) {
                            if (((gc3) objF).c() == to.g) {
                                ic3Var = to.f;
                            } else {
                                boolean zF2 = ((gc3) objF).f();
                                if (thV == null) {
                                    thV = v(obj);
                                }
                                ((gc3) objF).a(thV);
                                if (zF2) {
                                }
                                if (thD != null) {
                                    R(((gc3) objF).x, thD);
                                }
                                ic3Var = to.c;
                            }
                        }
                    } else if (objF instanceof c43) {
                        if (thV == null) {
                            thV = v(obj);
                        }
                        c43Var = (c43) objF;
                        if (c43Var.e()) {
                            objD0 = d0(objF, new fn0(thV, false));
                            if (objD0 != to.c) {
                                c82.q(objF, "Cannot happen in ");
                                return false;
                            }
                            if (objD0 != to.e) {
                                objD1 = objD0;
                                break;
                            }
                        } else if (c0(c43Var, thV)) {
                            ic3Var = to.c;
                        }
                    } else {
                        ic3Var = to.f;
                    }
                    objD1 = ic3Var;
                    break;
                }
            }
            if (objD1 != to.c) {
                if (objD1 == to.f) {
                    return false;
                }
                d(objD1);
                return true;
            }
        }
        return true;
    }

    public void o(CancellationException cancellationException) {
        n(cancellationException);
    }

    public Object p(tt0 tt0Var) {
        return m(tt0Var);
    }

    @Override // defpackage.fv0
    public final fv0 plus(fv0 fv0Var) {
        return u53.D(this, fv0Var);
    }

    public Object q() {
        return y();
    }

    public final boolean r(Throwable th) {
        if (M()) {
            return true;
        }
        boolean z2 = th instanceof CancellationException;
        cg0 cg0VarE = E();
        if (cg0VarE == null || cg0VarE == gp4.x) {
            return z2;
        }
        return cg0VarE.a(th) || z2;
    }

    public String s() {
        return "Job was cancelled";
    }

    @Override // defpackage.wb3
    public final boolean start() {
        int iY;
        do {
            iY = Y(F());
            if (iY == 0) {
                return false;
            }
        } while (iY != 1);
        return true;
    }

    public boolean t(Throwable th) {
        if (th instanceof CancellationException) {
            return true;
        }
        return n(th) && A();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(P() + '{' + a0(F()) + '}');
        sb.append('@');
        sb.append(a51.i(this));
        return sb.toString();
    }

    public final void u(c43 c43Var, Object obj) {
        cg0 cg0VarE = E();
        if (cg0VarE != null) {
            cg0VarE.c();
            X(gp4.x);
        }
        gn0 gn0Var = null;
        fn0 fn0Var = obj instanceof fn0 ? (fn0) obj : null;
        Throwable th = fn0Var != null ? fn0Var.a : null;
        if (c43Var instanceof ac3) {
            try {
                ((ac3) c43Var).s(th);
                return;
            } catch (Throwable th2) {
                I(new gn0("Exception in completion handler " + c43Var + " for " + this, th2));
                return;
            }
        }
        ep4 ep4VarB = c43Var.b();
        if (ep4VarB != null) {
            ep4VarB.d(new os3(1), 1);
            Object objK = ep4VarB.k();
            objK.getClass();
            for (kw3 kw3VarL = (kw3) objK; !kw3VarL.equals(ep4VarB); kw3VarL = kw3VarL.l()) {
                if (kw3VarL instanceof ac3) {
                    try {
                        ((ac3) kw3VarL).s(th);
                    } catch (Throwable th3) {
                        if (gn0Var != null) {
                            hl0.d(gn0Var, th3);
                        } else {
                            gn0Var = new gn0("Exception in completion handler " + kw3VarL + " for " + this, th3);
                        }
                    }
                }
            }
            if (gn0Var != null) {
                I(gn0Var);
            }
        }
    }

    public final Throwable v(Object obj) {
        Throwable thD;
        if (obj instanceof Throwable) {
            return (Throwable) obj;
        }
        hc3 hc3Var = (hc3) obj;
        Object objF = hc3Var.F();
        if (objF instanceof gc3) {
            thD = ((gc3) objF).d();
        } else if (objF instanceof fn0) {
            thD = ((fn0) objF).a;
        } else {
            if (objF instanceof c43) {
                c82.q(objF, "Cannot be cancelling child in this state: ");
                return null;
            }
            thD = null;
        }
        CancellationException cancellationException = thD instanceof CancellationException ? (CancellationException) thD : null;
        return cancellationException == null ? new xb3("Parent job is ".concat(a0(objF)), thD, hc3Var) : cancellationException;
    }

    @Override // defpackage.wb3
    public final cg0 w(hc3 hc3Var) {
        hc3 hc3Var2;
        dg0 dg0Var = new dg0(hc3Var);
        dg0Var.D = this;
        loop0: while (true) {
            Object objF = this.F();
            if (objF instanceof vq1) {
                vq1 vq1Var = (vq1) objF;
                if (vq1Var.x) {
                    while (true) {
                        x.getClass();
                        Unsafe unsafe = b.a;
                        long j = A;
                        hc3Var2 = this;
                        if (unsafe.compareAndSwapObject(hc3Var2, j, objF, dg0Var)) {
                            break loop0;
                        }
                        if (unsafe.getObjectVolatile(hc3Var2, j) != objF) {
                            break;
                        }
                        this = hc3Var2;
                    }
                } else {
                    hc3Var2 = this;
                    hc3Var2.U(vq1Var);
                }
                this = hc3Var2;
            } else {
                hc3Var2 = this;
                boolean z2 = objF instanceof c43;
                gp4 gp4Var = gp4.x;
                Throwable thD = null;
                if (!z2) {
                    Object objF2 = hc3Var2.F();
                    fn0 fn0Var = objF2 instanceof fn0 ? (fn0) objF2 : null;
                    dg0Var.s(fn0Var != null ? fn0Var.a : null);
                    return gp4Var;
                }
                ep4 ep4VarB = ((c43) objF).b();
                if (ep4VarB != null) {
                    if (ep4VarB.d(dg0Var, 7)) {
                        break;
                    }
                    boolean zD = ep4VarB.d(dg0Var, 3);
                    Object objF3 = hc3Var2.F();
                    if (objF3 instanceof gc3) {
                        thD = ((gc3) objF3).d();
                    } else {
                        fn0 fn0Var2 = objF3 instanceof fn0 ? (fn0) objF3 : null;
                        if (fn0Var2 != null) {
                            thD = fn0Var2.a;
                        }
                    }
                    dg0Var.s(thD);
                    if (zD) {
                        break;
                    }
                    return gp4Var;
                }
                hc3Var2.V((ac3) objF);
                this = hc3Var2;
            }
        }
        return dg0Var;
    }

    public final Object x(gc3 gc3Var, Object obj) throws Throwable {
        Throwable th;
        hc3 hc3Var;
        gc3 gc3Var2;
        fn0 fn0Var = obj instanceof fn0 ? (fn0) obj : null;
        Throwable th2 = fn0Var != null ? fn0Var.a : null;
        synchronized (gc3Var) {
            try {
                gc3Var.f();
                ArrayList<Throwable> arrayListG = gc3Var.g(th2);
                Throwable thZ = z(gc3Var, arrayListG);
                if (thZ != null) {
                    try {
                        if (arrayListG.size() > 1) {
                            Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap(arrayListG.size()));
                            for (Throwable th3 : arrayListG) {
                                if (th3 != thZ && th3 != thZ && !(th3 instanceof CancellationException) && setNewSetFromMap.add(th3)) {
                                    hl0.d(thZ, th3);
                                }
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        throw th;
                    }
                }
                if (thZ != null && thZ != th2) {
                    obj = new fn0(thZ, false);
                }
                if (thZ != null && (r(thZ) || H(thZ))) {
                    obj.getClass();
                    fn0.b.compareAndSet((fn0) obj, 0, 1);
                }
                S(obj);
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = x;
                Object d43Var = obj instanceof c43 ? new d43((c43) obj) : obj;
                while (true) {
                    atomicReferenceFieldUpdater.getClass();
                    Unsafe unsafe = b.a;
                    long j = A;
                    hc3Var = this;
                    gc3Var2 = gc3Var;
                    if (unsafe.compareAndSwapObject(hc3Var, j, gc3Var2, d43Var) || unsafe.getObjectVolatile(hc3Var, j) != gc3Var2) {
                        break;
                    }
                    this = hc3Var;
                    gc3Var = gc3Var2;
                }
                hc3Var.u(gc3Var2, obj);
                return obj;
            } catch (Throwable th5) {
                th = th5;
            }
        }
    }

    public final Object y() throws Throwable {
        Object objF = F();
        if (objF instanceof c43) {
            a66.m("This job has not completed yet");
            return null;
        }
        if (objF instanceof fn0) {
            throw ((fn0) objF).a;
        }
        return to.G(objF);
    }

    public final Throwable z(gc3 gc3Var, ArrayList arrayList) {
        Object next;
        Object obj = null;
        if (arrayList.isEmpty()) {
            if (gc3Var.f()) {
                return new xb3(s(), null, this);
            }
            return null;
        }
        Iterator it = arrayList.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((Throwable) next) instanceof CancellationException);
        Throwable th = (Throwable) next;
        if (th != null) {
            return th;
        }
        Throwable th2 = (Throwable) arrayList.get(0);
        if (th2 instanceof ob7) {
            for (Object obj2 : arrayList) {
                Throwable th3 = (Throwable) obj2;
                if (th3 != th2 && (th3 instanceof ob7)) {
                    obj = obj2;
                    break;
                }
            }
            Throwable th4 = (Throwable) obj;
            if (th4 != null) {
                return th4;
            }
        }
        return th2;
    }

    public void T() {
    }

    public void I(gn0 gn0Var) {
        throw gn0Var;
    }

    public void S(Object obj) {
    }

    public void d(Object obj) {
    }
}
