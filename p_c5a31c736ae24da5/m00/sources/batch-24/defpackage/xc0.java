package defpackage;

import io.sentry.util.b;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class xc0 extends vj1 implements vc0, pv0, g08 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater C = AtomicIntegerFieldUpdater.newUpdater(xc0.class, "_decisionAndIndex$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater D = AtomicReferenceFieldUpdater.newUpdater(xc0.class, Object.class, "_state$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater E;
    public static final /* synthetic */ long F;
    public static final /* synthetic */ long G;
    public final rt0 A;
    public final fv0 B;
    private volatile /* synthetic */ int _decisionAndIndex$volatile;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    static {
        Unsafe unsafe = b.a;
        G = unsafe.objectFieldOffset(xc0.class.getDeclaredField("_state$volatile"));
        E = AtomicReferenceFieldUpdater.newUpdater(xc0.class, Object.class, "_parentHandle$volatile");
        F = unsafe.objectFieldOffset(xc0.class.getDeclaredField("_parentHandle$volatile"));
    }

    public xc0(int i, rt0 rt0Var) {
        super(i);
        this.A = rt0Var;
        this.B = rt0Var.getContext();
        this._decisionAndIndex$volatile = 536870911;
        this._state$volatile = z6.a;
    }

    public static Object F(mp4 mp4Var, Object obj, int i, dk2 dk2Var) {
        if (obj instanceof fn0) {
            return obj;
        }
        if (i != 1 && i != 2) {
            return obj;
        }
        if (dk2Var != null || (mp4Var instanceof qc0)) {
            return new dn0(obj, mp4Var instanceof qc0 ? (qc0) mp4Var : null, dk2Var, (Throwable) null, 16);
        }
        return obj;
    }

    public static void z(Object obj, Object obj2) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + obj + ", already has " + obj2).toString());
    }

    public String A() {
        return "CancellableContinuation";
    }

    public final void B() {
        Throwable thP;
        rt0 rt0Var = this.A;
        tj1 tj1Var = rt0Var instanceof tj1 ? (tj1) rt0Var : null;
        if (tj1Var == null || (thP = tj1Var.p(this)) == null) {
            return;
        }
        o();
        n(thP);
    }

    public final boolean C() {
        D.getClass();
        Unsafe unsafe = b.a;
        long j = G;
        Object objectVolatile = unsafe.getObjectVolatile(this, j);
        if ((objectVolatile instanceof dn0) && ((dn0) objectVolatile).d != null) {
            o();
            return false;
        }
        C.set(this, 536870911);
        unsafe.putObjectVolatile(this, j, z6.a);
        return true;
    }

    public final void D(Object obj, int i, dk2 dk2Var) {
        xc0 xc0Var;
        while (true) {
            D.getClass();
            Unsafe unsafe = b.a;
            long j = G;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (!(objectVolatile instanceof mp4)) {
                xc0 xc0Var2 = this;
                if (objectVolatile instanceof ad0) {
                    ad0 ad0Var = (ad0) objectVolatile;
                    if (ad0.c.compareAndSet(ad0Var, 0, 1)) {
                        if (dk2Var != null) {
                            xc0Var2.k(dk2Var, ad0Var.a, obj);
                            return;
                        }
                        return;
                    }
                }
                c82.q(obj, "Already resumed, but proposed with update ");
                return;
            }
            Object objF = F((mp4) objectVolatile, obj, i, dk2Var);
            while (true) {
                Unsafe unsafe2 = b.a;
                xc0Var = this;
                if (unsafe2.compareAndSwapObject(xc0Var, G, objectVolatile, objF)) {
                    if (!xc0Var.y()) {
                        xc0Var.o();
                    }
                    xc0Var.p(i);
                    return;
                } else if (unsafe2.getObjectVolatile(xc0Var, j) != objectVolatile) {
                    break;
                } else {
                    this = xc0Var;
                }
            }
            this = xc0Var;
        }
    }

    public final void E(hv0 hv0Var, Unit unit) {
        rt0 rt0Var = this.A;
        tj1 tj1Var = rt0Var instanceof tj1 ? (tj1) rt0Var : null;
        D(unit, (tj1Var != null ? tj1Var.A : null) == hv0Var ? 4 : this.z, null);
    }

    public final ic3 G(Object obj, dk2 dk2Var) {
        xc0 xc0Var;
        ic3 ic3Var = sn2.a;
        while (true) {
            D.getClass();
            Unsafe unsafe = b.a;
            long j = G;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (!(objectVolatile instanceof mp4)) {
                return null;
            }
            Object objF = F((mp4) objectVolatile, obj, this.z, dk2Var);
            while (true) {
                Unsafe unsafe2 = b.a;
                xc0Var = this;
                if (unsafe2.compareAndSwapObject(xc0Var, G, objectVolatile, objF)) {
                    if (!xc0Var.y()) {
                        xc0Var.o();
                    }
                    return ic3Var;
                }
                if (unsafe2.getObjectVolatile(xc0Var, j) != objectVolatile) {
                    break;
                }
                this = xc0Var;
            }
            this = xc0Var;
        }
    }

    @Override // defpackage.g08
    public final void a(ii6 ii6Var, int i) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i2;
        do {
            atomicIntegerFieldUpdater = C;
            i2 = atomicIntegerFieldUpdater.get(this);
            if ((i2 & 536870911) != 536870911) {
                a66.m("invokeOnCancellation should be called at most once");
                return;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i2, ((i2 >> 29) << 29) + i));
        x(ii6Var);
    }

    @Override // defpackage.vj1
    public final void b(CancellationException cancellationException) {
        xc0 xc0Var;
        while (true) {
            D.getClass();
            Unsafe unsafe = b.a;
            long j = G;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (objectVolatile instanceof mp4) {
                a66.m("Not completed");
                return;
            }
            if (objectVolatile instanceof fn0) {
                return;
            }
            if (objectVolatile instanceof dn0) {
                dn0 dn0Var = (dn0) objectVolatile;
                if (dn0Var.e != null) {
                    a66.m("Must be called at most once");
                    return;
                }
                dn0 dn0VarA = dn0.a(dn0Var, null, cancellationException, 15);
                while (true) {
                    Unsafe unsafe2 = b.a;
                    xc0 xc0Var2 = this;
                    if (unsafe2.compareAndSwapObject(xc0Var2, G, objectVolatile, dn0VarA)) {
                        qc0 qc0Var = dn0Var.b;
                        if (qc0Var != null) {
                            xc0Var2.j(qc0Var, cancellationException);
                        }
                        dk2 dk2Var = dn0Var.c;
                        if (dk2Var != null) {
                            xc0Var2.k(dk2Var, cancellationException, dn0Var.a);
                            return;
                        }
                        return;
                    }
                    if (unsafe2.getObjectVolatile(xc0Var2, j) != objectVolatile) {
                        xc0Var = xc0Var2;
                        break;
                    }
                    this = xc0Var2;
                }
            } else {
                xc0 xc0Var3 = this;
                dn0 dn0Var2 = new dn0(objectVolatile, (qc0) null, (dk2) null, cancellationException, 14);
                while (true) {
                    dn0 dn0Var3 = dn0Var2;
                    Unsafe unsafe3 = b.a;
                    xc0Var = xc0Var3;
                    boolean zCompareAndSwapObject = unsafe3.compareAndSwapObject(xc0Var, G, objectVolatile, dn0Var3);
                    dn0Var2 = dn0Var3;
                    if (zCompareAndSwapObject) {
                        return;
                    }
                    if (unsafe3.getObjectVolatile(xc0Var, j) != objectVolatile) {
                        break;
                    } else {
                        xc0Var3 = xc0Var;
                    }
                }
            }
            cancellationException = cancellationException;
            this = xc0Var;
        }
    }

    @Override // defpackage.vj1
    public final rt0 c() {
        return this.A;
    }

    @Override // defpackage.vj1
    public final Throwable d(Object obj) {
        Throwable thD = super.d(obj);
        if (thD != null) {
            return thD;
        }
        return null;
    }

    @Override // defpackage.vj1
    public final Object e(Object obj) {
        return obj instanceof dn0 ? ((dn0) obj).a : obj;
    }

    @Override // defpackage.vc0
    public final ic3 f(Object obj, dk2 dk2Var) {
        return G(obj, dk2Var);
    }

    @Override // defpackage.pv0
    public final pv0 getCallerFrame() {
        rt0 rt0Var = this.A;
        if (rt0Var instanceof pv0) {
            return (pv0) rt0Var;
        }
        return null;
    }

    @Override // defpackage.rt0
    public final fv0 getContext() {
        return this.B;
    }

    @Override // defpackage.vc0
    public final void h(Object obj, dk2 dk2Var) {
        D(obj, this.z, dk2Var);
    }

    @Override // defpackage.vj1
    public final Object i() {
        return t();
    }

    public final void j(qc0 qc0Var, Throwable th) {
        try {
            qc0Var.invoke(th);
        } catch (Throwable th2) {
            e74.u(this.B, new gn0("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    public final void k(dk2 dk2Var, Throwable th, Object obj) {
        fv0 fv0Var = this.B;
        try {
            dk2Var.g(th, obj, fv0Var);
        } catch (Throwable th2) {
            e74.u(fv0Var, new gn0("Exception in resume onCancellation handler for " + this, th2));
        }
    }

    @Override // defpackage.vc0
    public final void l(Object obj) {
        p(this.z);
    }

    public final void m(ii6 ii6Var, Throwable th) {
        fv0 fv0Var = this.B;
        int i = C.get(this) & 536870911;
        if (i == 536870911) {
            a66.m("The index for Segment.onCancellation(..) is broken");
            return;
        }
        try {
            ii6Var.l(i, fv0Var);
        } catch (Throwable th2) {
            e74.u(fv0Var, new gn0("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    public final boolean n(Throwable th) {
        Throwable cancellationException;
        xc0 xc0Var;
        while (true) {
            D.getClass();
            Unsafe unsafe = b.a;
            long j = G;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (!(objectVolatile instanceof mp4)) {
                return false;
            }
            boolean z = (objectVolatile instanceof qc0) || (objectVolatile instanceof ii6);
            if (th == null) {
                cancellationException = new CancellationException("Continuation " + this + " was cancelled normally");
            } else {
                cancellationException = th;
            }
            ad0 ad0Var = new ad0(cancellationException, z);
            while (true) {
                Unsafe unsafe2 = b.a;
                xc0Var = this;
                if (unsafe2.compareAndSwapObject(xc0Var, G, objectVolatile, ad0Var)) {
                    mp4 mp4Var = (mp4) objectVolatile;
                    if (mp4Var instanceof qc0) {
                        xc0Var.j((qc0) objectVolatile, th);
                    } else if (mp4Var instanceof ii6) {
                        xc0Var.m((ii6) objectVolatile, th);
                    }
                    if (!xc0Var.y()) {
                        xc0Var.o();
                    }
                    xc0Var.p(xc0Var.z);
                    return true;
                }
                if (unsafe2.getObjectVolatile(xc0Var, j) != objectVolatile) {
                    break;
                }
                this = xc0Var;
            }
            this = xc0Var;
        }
    }

    public final void o() {
        ck1 ck1VarR = r();
        if (ck1VarR == null) {
            return;
        }
        ck1VarR.c();
        E.getClass();
        b.a.putObjectVolatile(this, F, gp4.x);
    }

    public final void p(int i) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i2;
        do {
            atomicIntegerFieldUpdater = C;
            i2 = atomicIntegerFieldUpdater.get(this);
            int i3 = i2 >> 29;
            if (i3 != 0) {
                if (i3 != 1) {
                    a66.m("Already resumed");
                    return;
                }
                boolean z = i == 4;
                rt0 rt0Var = this.A;
                if (!z && (rt0Var instanceof tj1)) {
                    boolean z2 = i == 1 || i == 2;
                    int i4 = this.z;
                    if (z2 == (i4 == 1 || i4 == 2)) {
                        tj1 tj1Var = (tj1) rt0Var;
                        hv0 hv0Var = tj1Var.A;
                        fv0 context = tj1Var.B.getContext();
                        if (qs5.L(hv0Var, context)) {
                            qs5.K(hv0Var, context, this);
                            return;
                        }
                        yu1 yu1VarA = ea7.a();
                        if (yu1VarA.x >= 4294967296L) {
                            yu1VarA.q0(this);
                            return;
                        }
                        yu1VarA.u0(true);
                        try {
                            ej2.L(this, rt0Var, true);
                            do {
                            } while (yu1VarA.D0());
                        } catch (Throwable th) {
                            try {
                                g(th);
                            } finally {
                                yu1VarA.o0(true);
                            }
                        }
                        return;
                    }
                }
                ej2.L(this, rt0Var, z);
                return;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i2, 1073741824 + (536870911 & i2)));
    }

    public Throwable q(hc3 hc3Var) {
        return hc3Var.B();
    }

    public final ck1 r() {
        E.getClass();
        return (ck1) b.a.getObjectVolatile(this, F);
    }

    @Override // defpackage.rt0
    public final void resumeWith(Object obj) {
        Throwable thA = a56.a(obj);
        if (thA != null) {
            obj = new fn0(thA, false);
        }
        D(obj, this.z, null);
    }

    public final Object s() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i;
        wb3 wb3Var;
        boolean zY = y();
        do {
            atomicIntegerFieldUpdater = C;
            i = atomicIntegerFieldUpdater.get(this);
            int i2 = i >> 29;
            if (i2 != 0) {
                if (i2 != 2) {
                    a66.m("Already suspended");
                    return null;
                }
                if (zY) {
                    B();
                }
                Object objT = t();
                if (objT instanceof fn0) {
                    throw ((fn0) objT).a;
                }
                int i3 = this.z;
                if ((i3 != 1 && i3 != 2) || (wb3Var = (wb3) this.B.get(so4.G)) == null || wb3Var.e()) {
                    return e(objT);
                }
                CancellationException cancellationExceptionB = wb3Var.B();
                b(cancellationExceptionB);
                throw cancellationExceptionB;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i, 536870912 + (536870911 & i)));
        if (r() == null) {
            v();
        }
        if (zY) {
            B();
        }
        return ov0.x;
    }

    public final Object t() {
        D.getClass();
        return b.a.getObjectVolatile(this, G);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(A());
        sb.append('(');
        sb.append(a51.v(this.A));
        sb.append("){");
        Object objT = t();
        if (objT instanceof mp4) {
            str = "Active";
        } else {
            str = objT instanceof ad0 ? "Cancelled" : "Completed";
        }
        sb.append(str);
        sb.append("}@");
        sb.append(a51.i(this));
        return sb.toString();
    }

    public final void u() {
        ck1 ck1VarV = v();
        if (ck1VarV == null || (t() instanceof mp4)) {
            return;
        }
        ck1VarV.c();
        E.getClass();
        b.a.putObjectVolatile(this, F, gp4.x);
    }

    public final ck1 v() {
        wb3 wb3Var = (wb3) this.B.get(so4.G);
        if (wb3Var == null) {
            return null;
        }
        ck1 ck1VarG = qx4.G(wb3Var, true, new bg0(this));
        while (true) {
            E.getClass();
            Unsafe unsafe = b.a;
            long j = F;
            xc0 xc0Var = this;
            if (unsafe.compareAndSwapObject(xc0Var, j, (Object) null, ck1VarG) || unsafe.getObjectVolatile(xc0Var, j) != null) {
                break;
            }
            this = xc0Var;
        }
        return ck1VarG;
    }

    public final void w(Function1 function1) {
        x(new pc0(1, function1));
    }

    public final void x(mp4 mp4Var) {
        xc0 xc0Var;
        Unsafe unsafe;
        xc0 xc0Var2;
        while (true) {
            D.getClass();
            Unsafe unsafe2 = b.a;
            long j = G;
            Object objectVolatile = unsafe2.getObjectVolatile(this, j);
            if (objectVolatile instanceof z6) {
                while (true) {
                    Unsafe unsafe3 = b.a;
                    xc0Var = this;
                    if (unsafe3.compareAndSwapObject(xc0Var, G, objectVolatile, mp4Var)) {
                        return;
                    }
                    if (unsafe3.getObjectVolatile(xc0Var, j) != objectVolatile) {
                        break;
                    } else {
                        this = xc0Var;
                    }
                }
            } else {
                xc0Var = this;
                if ((objectVolatile instanceof qc0) || (objectVolatile instanceof ii6)) {
                    z(mp4Var, objectVolatile);
                    throw null;
                }
                if (objectVolatile instanceof fn0) {
                    fn0 fn0Var = (fn0) objectVolatile;
                    if (!fn0.b.compareAndSet(fn0Var, 0, 1)) {
                        z(mp4Var, objectVolatile);
                        throw null;
                    }
                    if (objectVolatile instanceof ad0) {
                        Throwable th = fn0Var.a;
                        if (mp4Var instanceof qc0) {
                            xc0Var.j((qc0) mp4Var, th);
                            return;
                        } else {
                            mp4Var.getClass();
                            xc0Var.m((ii6) mp4Var, th);
                            return;
                        }
                    }
                    return;
                }
                if (objectVolatile instanceof dn0) {
                    dn0 dn0Var = (dn0) objectVolatile;
                    if (dn0Var.b != null) {
                        z(mp4Var, objectVolatile);
                        throw null;
                    }
                    if (mp4Var instanceof ii6) {
                        return;
                    }
                    mp4Var.getClass();
                    qc0 qc0Var = (qc0) mp4Var;
                    Throwable th2 = dn0Var.e;
                    if (th2 != null) {
                        xc0Var.j(qc0Var, th2);
                        return;
                    }
                    dn0 dn0VarA = dn0.a(dn0Var, qc0Var, null, 29);
                    do {
                        unsafe = b.a;
                        xc0Var2 = xc0Var;
                        if (unsafe.compareAndSwapObject(xc0Var, G, objectVolatile, dn0VarA)) {
                            return;
                        } else {
                            xc0Var = xc0Var2;
                        }
                    } while (unsafe.getObjectVolatile(xc0Var2, j) == objectVolatile);
                } else {
                    xc0 xc0Var3 = xc0Var;
                    if (mp4Var instanceof ii6) {
                        return;
                    }
                    mp4Var.getClass();
                    dn0 dn0Var2 = new dn0(objectVolatile, (qc0) mp4Var, (dk2) null, (Throwable) null, 28);
                    while (true) {
                        dn0 dn0Var3 = dn0Var2;
                        Unsafe unsafe4 = b.a;
                        xc0Var = xc0Var3;
                        boolean zCompareAndSwapObject = unsafe4.compareAndSwapObject(xc0Var, G, objectVolatile, dn0Var3);
                        dn0Var2 = dn0Var3;
                        if (zCompareAndSwapObject) {
                            return;
                        }
                        if (unsafe4.getObjectVolatile(xc0Var, j) != objectVolatile) {
                            break;
                        } else {
                            xc0Var3 = xc0Var;
                        }
                    }
                }
            }
            this = xc0Var;
        }
    }

    public final boolean y() {
        return this.z == 2 && ((tj1) this.A).n();
    }
}
