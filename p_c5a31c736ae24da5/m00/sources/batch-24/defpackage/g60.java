package defpackage;

import io.sentry.util.b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class g60 implements re0 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater D;
    public static final /* synthetic */ AtomicReferenceFieldUpdater E;
    public static final /* synthetic */ AtomicReferenceFieldUpdater F;
    public static final /* synthetic */ AtomicReferenceFieldUpdater G;
    public static final /* synthetic */ long H;
    public static final /* synthetic */ long I;
    public static final /* synthetic */ long J;
    public static final /* synthetic */ long K;
    public static final /* synthetic */ long L;
    private volatile /* synthetic */ Object _closeCause$volatile;
    private volatile /* synthetic */ long bufferEnd$volatile;
    private volatile /* synthetic */ Object bufferEndSegment$volatile;
    private volatile /* synthetic */ Object closeHandler$volatile;
    private volatile /* synthetic */ long completedExpandBuffersAndPauseFlag$volatile;
    private volatile /* synthetic */ Object receiveSegment$volatile;
    private volatile /* synthetic */ long receivers$volatile;
    private volatile /* synthetic */ Object sendSegment$volatile;
    private volatile /* synthetic */ long sendersAndCloseStatus$volatile;
    public final int x;
    public static final /* synthetic */ AtomicLongFieldUpdater y = AtomicLongFieldUpdater.newUpdater(g60.class, "sendersAndCloseStatus$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater z = AtomicLongFieldUpdater.newUpdater(g60.class, "receivers$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater A = AtomicLongFieldUpdater.newUpdater(g60.class, "bufferEnd$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater B = AtomicLongFieldUpdater.newUpdater(g60.class, "completedExpandBuffersAndPauseFlag$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater C = AtomicReferenceFieldUpdater.newUpdater(g60.class, Object.class, "sendSegment$volatile");

    static {
        Unsafe unsafe = b.a;
        L = unsafe.objectFieldOffset(g60.class.getDeclaredField("sendSegment$volatile"));
        D = AtomicReferenceFieldUpdater.newUpdater(g60.class, Object.class, "receiveSegment$volatile");
        K = unsafe.objectFieldOffset(g60.class.getDeclaredField("receiveSegment$volatile"));
        E = AtomicReferenceFieldUpdater.newUpdater(g60.class, Object.class, "bufferEndSegment$volatile");
        I = unsafe.objectFieldOffset(g60.class.getDeclaredField("bufferEndSegment$volatile"));
        F = AtomicReferenceFieldUpdater.newUpdater(g60.class, Object.class, "_closeCause$volatile");
        H = unsafe.objectFieldOffset(g60.class.getDeclaredField("_closeCause$volatile"));
        G = AtomicReferenceFieldUpdater.newUpdater(g60.class, Object.class, "closeHandler$volatile");
        J = unsafe.objectFieldOffset(g60.class.getDeclaredField("closeHandler$volatile"));
    }

    public g60(int i) {
        this.x = i;
        if (i < 0) {
            p70.q(bv0.g("Invalid channel capacity: ", i, ", should be >=0"));
            throw null;
        }
        ye0 ye0Var = i60.a;
        this.bufferEnd$volatile = i != 0 ? i != Integer.MAX_VALUE ? i : Long.MAX_VALUE : 0L;
        this.completedExpandBuffersAndPauseFlag$volatile = A.get(this);
        ye0 ye0Var2 = new ye0(0L, null, this, 3);
        this.sendSegment$volatile = ye0Var2;
        this.receiveSegment$volatile = ye0Var2;
        if (C()) {
            ye0Var2 = i60.a;
            ye0Var2.getClass();
        }
        this.bufferEndSegment$volatile = ye0Var2;
        this._closeCause$volatile = i60.s;
    }

    public static Object F(g60 g60Var, mp6 mp6Var) throws Throwable {
        ye0 ye0Var;
        Throwable th;
        Throwable th2;
        ye0 ye0Var2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = D;
        atomicReferenceFieldUpdater.getClass();
        if (g60Var == null) {
            q80.b();
            return null;
        }
        ye0 ye0Var3 = (ye0) b.a.getObjectVolatile(g60Var, K);
        while (!g60Var.z()) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = z;
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(g60Var);
            long j = i60.b;
            long j2 = andIncrement / j;
            int i = (int) (andIncrement % j);
            if (ye0Var3.e != j2) {
                ye0 ye0VarO = g60Var.o(j2, ye0Var3);
                if (ye0VarO == null) {
                    continue;
                } else {
                    ye0Var = ye0VarO;
                }
            } else {
                ye0Var = ye0Var3;
            }
            g60 g60Var2 = g60Var;
            Object objN = g60Var2.N(ye0Var, i, andIncrement, null);
            ic3 ic3Var = i60.m;
            if (objN == ic3Var) {
                a66.m("unexpected");
                return null;
            }
            ic3 ic3Var2 = i60.o;
            if (objN == ic3Var2) {
                if (andIncrement < g60Var2.t()) {
                    ye0Var.a();
                }
                g60Var = g60Var2;
                ye0Var3 = ye0Var;
            } else {
                if (objN != i60.n) {
                    ye0Var.a();
                    return objN;
                }
                xc0 xc0VarZ = un2.z(ej2.u(mp6Var));
                try {
                    Object objN2 = g60Var2.N(ye0Var, i, andIncrement, xc0VarZ);
                    if (objN2 != ic3Var) {
                        if (objN2 == ic3Var2) {
                            if (andIncrement < g60Var2.t()) {
                                ye0Var.a();
                            }
                            ye0 ye0Var4 = (ye0) atomicReferenceFieldUpdater.get(g60Var2);
                            while (true) {
                                if (g60Var2.z()) {
                                    xc0VarZ.resumeWith(new z46(g60Var2.r()));
                                    break;
                                }
                                xc0 xc0Var = xc0VarZ;
                                try {
                                    long andIncrement2 = atomicLongFieldUpdater.getAndIncrement(g60Var2);
                                    long j3 = i60.b;
                                    long j4 = andIncrement2 / j3;
                                    int i2 = (int) (andIncrement2 % j3);
                                    if (ye0Var4.e != j4) {
                                        try {
                                            ye0 ye0VarO2 = g60Var2.o(j4, ye0Var4);
                                            if (ye0VarO2 == null) {
                                                xc0VarZ = xc0Var;
                                            } else {
                                                ye0Var2 = ye0VarO2;
                                            }
                                        } catch (Throwable th3) {
                                            th2 = th3;
                                            xc0VarZ = xc0Var;
                                            xc0VarZ.B();
                                            throw th2;
                                        }
                                    } else {
                                        ye0Var2 = ye0Var4;
                                    }
                                    g60 g60Var3 = g60Var2;
                                    objN2 = g60Var3.N(ye0Var2, i2, andIncrement2, xc0Var);
                                    g60Var2 = g60Var3;
                                    ye0 ye0Var5 = ye0Var2;
                                    xc0VarZ = xc0Var;
                                    if (objN2 == i60.m) {
                                        xc0VarZ.a(ye0Var5, i2);
                                        break;
                                    }
                                    if (objN2 == i60.o) {
                                        if (andIncrement2 < g60Var2.t()) {
                                            ye0Var5.a();
                                        }
                                        ye0Var4 = ye0Var5;
                                    } else {
                                        if (objN2 == i60.n) {
                                            throw new IllegalStateException("unexpected");
                                        }
                                        ye0Var5.a();
                                    }
                                } catch (Throwable th4) {
                                    th = th4;
                                    xc0VarZ = xc0Var;
                                    th2 = th;
                                    xc0VarZ.B();
                                    throw th2;
                                }
                            }
                        } else {
                            ye0Var.a();
                        }
                        xc0VarZ.h(objN2, null);
                        break;
                    }
                    xc0VarZ.a(ye0Var, i);
                    return xc0VarZ.s();
                } catch (Throwable th5) {
                    th = th5;
                }
            }
        }
        Throwable thR = g60Var.r();
        int i3 = gy6.a;
        throw thR;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014 */
    public static Object G(g60 g60Var, tt0 tt0Var) {
        e60 e60Var;
        ye0 ye0Var;
        if (tt0Var instanceof e60) {
            e60Var = (e60) tt0Var;
            int i = e60Var.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                e60Var.z = i - Integer.MIN_VALUE;
            } else {
                e60Var = new e60(g60Var, tt0Var);
            }
        } else {
            e60Var = new e60(g60Var, tt0Var);
        }
        e60 e60Var2 = e60Var;
        Object obj = e60Var2.x;
        int i2 = e60Var2.z;
        if (i2 != 0) {
            if (i2 == 1) {
                tn2.C(obj);
                return ((xe0) obj).a;
            }
            a66.m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        tn2.C(obj);
        D.getClass();
        ye0 ye0Var2 = (ye0) b.a.getObjectVolatile(g60Var, K);
        while (!g60Var.z()) {
            long andIncrement = z.getAndIncrement(g60Var);
            long j = i60.b;
            long j2 = andIncrement / j;
            int i3 = (int) (andIncrement % j);
            if (ye0Var2.e != j2) {
                ye0 ye0VarO = g60Var.o(j2, ye0Var2);
                if (ye0VarO == null) {
                    continue;
                } else {
                    ye0Var = ye0VarO;
                }
            } else {
                ye0Var = ye0Var2;
            }
            g60 g60Var2 = g60Var;
            Object objN = g60Var2.N(ye0Var, i3, andIncrement, null);
            if (objN == i60.m) {
                a66.m("unexpected");
                return null;
            }
            if (objN != i60.o) {
                if (objN != i60.n) {
                    ye0Var.a();
                    return objN;
                }
                e60Var2.z = 1;
                Object objH = g60Var2.H(ye0Var, i3, andIncrement, e60Var2);
                ov0 ov0Var = ov0.x;
                return objH == ov0Var ? ov0Var : objH;
            }
            if (andIncrement < g60Var2.t()) {
                ye0Var.a();
            }
            g60Var = g60Var2;
            ye0Var2 = ye0Var;
        }
        return new ve0(g60Var.q());
    }

    /* JADX WARN: Code duplicated, block: B:111:0x011b */
    /* JADX WARN: Code duplicated, block: B:112:0x0115 */
    /* JADX WARN: Code duplicated, block: B:113:0x0109 */
    /* JADX WARN: Code duplicated, block: B:114:0x0101 */
    /* JADX WARN: Code duplicated, block: B:115:0x00f5 */
    /* JADX WARN: Code duplicated, block: B:52:0x00e3 */
    /* JADX WARN: Code duplicated, block: B:54:0x00e6 */
    /* JADX WARN: Code duplicated, block: B:56:0x00e9 */
    /* JADX WARN: Code duplicated, block: B:58:0x00ec */
    /* JADX WARN: Code duplicated, block: B:59:0x00ee */
    /* JADX WARN: Code duplicated, block: B:60:0x00f0 */
    /* JADX WARN: Code duplicated, block: B:61:0x00f1 */
    /* JADX WARN: Code duplicated, block: B:64:0x00fd */
    /* JADX WARN: Code duplicated, block: B:68:0x010b */
    /* JADX WARN: Code duplicated, block: B:69:0x010f */
    /* JADX WARN: Code duplicated, block: B:83:0x0143 */
    /* JADX WARN: Code duplicated, block: B:85:0x0147 */
    public static Object J(g60 g60Var, Object obj, rt0 rt0Var) {
        Object objS;
        int iD;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C;
        atomicReferenceFieldUpdater.getClass();
        ye0 ye0Var = (ye0) b.a.getObjectVolatile(g60Var, L);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = y;
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(g60Var);
            long j = andIncrement & 1152921504606846975L;
            boolean zY = g60Var.y(andIncrement, false);
            int i = i60.b;
            long j2 = i;
            long j3 = j / j2;
            int i2 = (int) (j % j2);
            long j4 = ye0Var.e;
            ov0 ov0Var = ov0.x;
            if (j4 != j3) {
                ye0 ye0VarP = g60Var.p(j3, ye0Var);
                if (ye0VarP != null) {
                    ye0Var = ye0VarP;
                } else if (zY) {
                    Object objE = g60Var.E(rt0Var, obj);
                    if (objE != ov0Var) {
                        break;
                    }
                    return objE;
                }
            }
            int iD2 = d(g60Var, ye0Var, i2, obj, j, null, zY);
            if (iD2 == 0) {
                ye0Var.a();
                break;
            }
            if (iD2 != 1) {
                if (iD2 == 2) {
                    if (!zY) {
                        break;
                    }
                    ye0Var.m();
                    Object objE2 = g60Var.E(rt0Var, obj);
                    if (objE2 != ov0Var) {
                        break;
                    }
                    return objE2;
                }
                AtomicLongFieldUpdater atomicLongFieldUpdater2 = z;
                if (iD2 == 3) {
                    xc0 xc0VarZ = un2.z(ej2.u(rt0Var));
                    try {
                        int iD3 = d(g60Var, ye0Var, i2, obj, j, xc0VarZ, false);
                        if (iD3 != 0) {
                            if (iD3 != 1) {
                                if (iD3 != 2) {
                                    if (iD3 != 4) {
                                        String str = "unexpected";
                                        if (iD3 != 5) {
                                            throw new IllegalStateException("unexpected");
                                        }
                                        ye0Var.a();
                                        ye0 ye0Var2 = (ye0) atomicReferenceFieldUpdater.get(g60Var);
                                        while (true) {
                                            long andIncrement2 = atomicLongFieldUpdater.getAndIncrement(g60Var);
                                            long j5 = andIncrement2 & 1152921504606846975L;
                                            boolean zY2 = g60Var.y(andIncrement2, false);
                                            int i3 = i60.b;
                                            long j6 = i3;
                                            AtomicLongFieldUpdater atomicLongFieldUpdater3 = atomicLongFieldUpdater;
                                            long j7 = j5 / j6;
                                            int i4 = (int) (j5 % j6);
                                            String str2 = str;
                                            if (ye0Var2.e == j7) {
                                                iD = d(g60Var, ye0Var2, i4, obj, j5, xc0VarZ, zY2);
                                                if (iD != 0) {
                                                    ye0Var2.a();
                                                } else if (iD != 1) {
                                                    if (iD != 2) {
                                                        if (zY2) {
                                                            xc0VarZ.a(ye0Var2, i4 + i3);
                                                            break;
                                                        }
                                                        ye0Var2.m();
                                                    } else {
                                                        if (iD != 3) {
                                                            throw new IllegalStateException(str2);
                                                        }
                                                        if (iD != 4) {
                                                            if (iD != 5) {
                                                                ye0Var2.a();
                                                            }
                                                            str = str2;
                                                            atomicLongFieldUpdater = atomicLongFieldUpdater3;
                                                        } else if (j5 < atomicLongFieldUpdater2.get(g60Var)) {
                                                            ye0Var2.a();
                                                        }
                                                    }
                                                }
                                            } else {
                                                ye0 ye0VarP2 = g60Var.p(j7, ye0Var2);
                                                if (ye0VarP2 != null) {
                                                    ye0Var2 = ye0VarP2;
                                                    iD = d(g60Var, ye0Var2, i4, obj, j5, xc0VarZ, zY2);
                                                    if (iD != 0) {
                                                        ye0Var2.a();
                                                    } else if (iD != 1) {
                                                        if (iD != 2) {
                                                            if (zY2) {
                                                                xc0VarZ.a(ye0Var2, i4 + i3);
                                                                break;
                                                            }
                                                            ye0Var2.m();
                                                        } else {
                                                            if (iD != 3) {
                                                                throw new IllegalStateException(str2);
                                                            }
                                                            if (iD != 4) {
                                                                if (iD != 5) {
                                                                    ye0Var2.a();
                                                                }
                                                                str = str2;
                                                                atomicLongFieldUpdater = atomicLongFieldUpdater3;
                                                            } else if (j5 < atomicLongFieldUpdater2.get(g60Var)) {
                                                                ye0Var2.a();
                                                            }
                                                        }
                                                    }
                                                } else if (!zY2) {
                                                    str = str2;
                                                    atomicLongFieldUpdater = atomicLongFieldUpdater3;
                                                }
                                            }
                                        }
                                    } else if (j < atomicLongFieldUpdater2.get(g60Var)) {
                                        ye0Var.a();
                                    }
                                    a(g60Var, obj, xc0VarZ);
                                    break;
                                } else {
                                    xc0VarZ.a(ye0Var, i2 + i);
                                }
                            }
                            objS = xc0VarZ.s();
                            if (objS != ov0Var) {
                                objS = Unit.INSTANCE;
                            }
                            if (objS == ov0Var) {
                                break;
                            }
                            return objS;
                        }
                        ye0Var.a();
                        xc0VarZ.resumeWith(Unit.INSTANCE);
                        objS = xc0VarZ.s();
                        if (objS != ov0Var) {
                            objS = Unit.INSTANCE;
                        }
                        if (objS == ov0Var) {
                            break;
                        }
                        return objS;
                    } catch (Throwable th) {
                        xc0VarZ.B();
                        throw th;
                    }
                }
                if (iD2 == 4) {
                    if (j < atomicLongFieldUpdater2.get(g60Var)) {
                        ye0Var.a();
                    }
                    Object objE3 = g60Var.E(rt0Var, obj);
                    if (objE3 != ov0Var) {
                        break;
                    }
                    return objE3;
                }
                if (iD2 == 5) {
                    ye0Var.a();
                }
            } else {
                break;
            }
        }
        return Unit.INSTANCE;
    }

    public static boolean L(Object obj) {
        if (obj instanceof vc0) {
            return i60.a((vc0) obj, Unit.INSTANCE, null);
        }
        c82.q(obj, "Unexpected waiter: ");
        return false;
    }

    public static final void a(g60 g60Var, Object obj, xc0 xc0Var) {
        xc0Var.resumeWith(new z46(g60Var.s()));
    }

    public static final int d(g60 g60Var, ye0 ye0Var, int i, Object obj, long j, Object obj2, boolean z2) {
        ye0Var.r(i, obj);
        if (z2) {
            return g60Var.O(ye0Var, i, obj, j, obj2, z2);
        }
        Object objP = ye0Var.p(i);
        if (objP == null) {
            if (g60Var.e(j)) {
                if (ye0Var.o(null, i, i60.d)) {
                    return 1;
                }
            } else {
                if (obj2 == null) {
                    return 3;
                }
                if (ye0Var.o(null, i, obj2)) {
                    return 2;
                }
            }
        } else if (objP instanceof g08) {
            ye0Var.r(i, null);
            if (g60Var.K(objP, obj)) {
                ye0Var.s(i, i60.i);
                return 0;
            }
            ic3 ic3Var = i60.k;
            if (ye0Var.h.getAndSet((i * 2) + 1, ic3Var) == ic3Var) {
                return 5;
            }
            ye0Var.q(i, true);
            return 5;
        }
        return g60Var.O(ye0Var, i, obj, j, obj2, z2);
    }

    public static void v(g60 g60Var) {
        AtomicLongFieldUpdater atomicLongFieldUpdater = B;
        if ((atomicLongFieldUpdater.addAndGet(g60Var, 1L) & 4611686018427387904L) != 0) {
            while ((atomicLongFieldUpdater.get(g60Var) & 4611686018427387904L) != 0) {
            }
        }
    }

    public final boolean A() {
        return y(y.get(this), false);
    }

    public boolean B() {
        return false;
    }

    public final boolean C() {
        long j = A.get(this);
        return j == 0 || j == Long.MAX_VALUE;
    }

    public final void D(long j, ye0 ye0Var) {
        g60 g60Var;
        ye0 ye0Var2;
        ye0 ye0Var3;
        while (ye0Var.e < j && (ye0Var3 = (ye0) ye0Var.c()) != null) {
            ye0Var = ye0Var3;
        }
        while (true) {
            ye0 ye0Var4 = ye0Var;
            while (ye0Var4.f() && (ye0Var2 = (ye0) ye0Var4.c()) != null) {
                ye0Var4 = ye0Var2;
            }
            while (true) {
                E.getClass();
                Unsafe unsafe = b.a;
                long j2 = I;
                ii6 ii6Var = (ii6) unsafe.getObjectVolatile(this, j2);
                if (ii6Var.e >= ye0Var4.e) {
                    return;
                }
                if (!ye0Var4.n()) {
                    break;
                }
                while (true) {
                    Unsafe unsafe2 = b.a;
                    g60Var = this;
                    if (unsafe2.compareAndSwapObject(g60Var, I, ii6Var, ye0Var4)) {
                        if (ii6Var.j()) {
                            ii6Var.h();
                            return;
                        }
                        return;
                    } else if (unsafe2.getObjectVolatile(g60Var, j2) != ii6Var) {
                        break;
                    } else {
                        this = g60Var;
                    }
                }
                if (ye0Var4.j()) {
                    ye0Var4.h();
                }
                this = g60Var;
            }
            ye0Var = ye0Var4;
        }
    }

    public final Object E(rt0 rt0Var, Object obj) {
        xc0 xc0Var = new xc0(1, ej2.u(rt0Var));
        xc0Var.u();
        xc0Var.resumeWith(new z46(s()));
        Object objS = xc0Var.s();
        return objS == ov0.x ? objS : Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    public final Object H(ye0 ye0Var, int i, long j, tt0 tt0Var) {
        f60 f60Var;
        xe0 xe0Var;
        ye0 ye0Var2;
        if (tt0Var instanceof f60) {
            f60Var = (f60) tt0Var;
            int i2 = f60Var.z;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                f60Var.z = i2 - Integer.MIN_VALUE;
            } else {
                f60Var = new f60(this, tt0Var);
            }
        } else {
            f60Var = new f60(this, tt0Var);
        }
        Object objS = f60Var.x;
        int i3 = f60Var.z;
        if (i3 == 0) {
            tn2.C(objS);
            f60Var.z = 1;
            xc0 xc0VarZ = un2.z(ej2.u(f60Var));
            try {
                cw5 cw5Var = new cw5(xc0VarZ);
                Object objN = N(ye0Var, i, j, cw5Var);
                if (objN != i60.m) {
                    if (objN == i60.o) {
                        if (j < t()) {
                            ye0Var.a();
                        }
                        ye0 ye0Var3 = (ye0) D.get(this);
                        while (true) {
                            if (z()) {
                                xc0VarZ.resumeWith(new xe0(new ve0(q())));
                                break;
                            }
                            long andIncrement = z.getAndIncrement(this);
                            long j2 = i60.b;
                            long j3 = andIncrement / j2;
                            int i4 = (int) (andIncrement % j2);
                            if (ye0Var3.e != j3) {
                                ye0 ye0VarO = o(j3, ye0Var3);
                                if (ye0VarO != null) {
                                    ye0Var2 = ye0VarO;
                                }
                            } else {
                                ye0Var2 = ye0Var3;
                            }
                            Object objN2 = N(ye0Var2, i4, andIncrement, cw5Var);
                            ye0 ye0Var4 = ye0Var2;
                            if (objN2 == i60.m) {
                                cw5Var.a(ye0Var4, i4);
                                break;
                            }
                            if (objN2 == i60.o) {
                                if (andIncrement < t()) {
                                    ye0Var4.a();
                                }
                                ye0Var3 = ye0Var4;
                            } else {
                                if (objN2 == i60.n) {
                                    throw new IllegalStateException("unexpected");
                                }
                                ye0Var4.a();
                                xe0Var = new xe0(objN2);
                            }
                        }
                    } else {
                        ye0Var.a();
                        xe0Var = new xe0(objN);
                    }
                    xc0VarZ.h(xe0Var, null);
                    break;
                }
                cw5Var.a(ye0Var, i);
                objS = xc0VarZ.s();
                ov0 ov0Var = ov0.x;
                if (objS == ov0Var) {
                    return ov0Var;
                }
            } catch (Throwable th) {
                xc0VarZ.B();
                throw th;
            }
        } else {
            if (i3 != 1) {
                a66.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            tn2.C(objS);
        }
        return ((xe0) objS).a;
    }

    public final void I(g08 g08Var, boolean z2) {
        if (g08Var instanceof vc0) {
            ((rt0) g08Var).resumeWith(new z46(z2 ? r() : s()));
            return;
        }
        if (g08Var instanceof cw5) {
            ((cw5) g08Var).x.resumeWith(new xe0(new ve0(q())));
            return;
        }
        if (!(g08Var instanceof d60)) {
            c82.q(g08Var, "Unexpected waiter: ");
            return;
        }
        d60 d60Var = (d60) g08Var;
        xc0 xc0Var = d60Var.y;
        xc0Var.getClass();
        d60Var.y = null;
        d60Var.x = i60.l;
        Throwable thQ = d60Var.z.q();
        if (thQ == null) {
            xc0Var.resumeWith(Boolean.FALSE);
        } else {
            xc0Var.resumeWith(new z46(thQ));
        }
    }

    public final boolean K(Object obj, Object obj2) {
        if (obj instanceof cw5) {
            return i60.a(((cw5) obj).x, new xe0(obj2), null);
        }
        if (!(obj instanceof d60)) {
            if (obj instanceof vc0) {
                return i60.a((vc0) obj, obj2, null);
            }
            c82.q(obj, "Unexpected receiver type: ");
            return false;
        }
        d60 d60Var = (d60) obj;
        xc0 xc0Var = d60Var.y;
        xc0Var.getClass();
        d60Var.y = null;
        d60Var.x = obj2;
        Boolean bool = Boolean.TRUE;
        d60Var.z.getClass();
        return i60.a(xc0Var, bool, null);
    }

    public final Object M(Object obj) {
        ye0 ye0VarP;
        Object obj2 = i60.d;
        C.getClass();
        ye0 ye0Var = (ye0) b.a.getObjectVolatile(this, L);
        while (true) {
            long andIncrement = y.getAndIncrement(this);
            long j = andIncrement & 1152921504606846975L;
            boolean zY = this.y(andIncrement, false);
            int i = i60.b;
            long j2 = i;
            long j3 = j / j2;
            int i2 = (int) (j % j2);
            if (ye0Var.e != j3) {
                ye0VarP = this.p(j3, ye0Var);
                if (ye0VarP == null) {
                    if (zY) {
                        return new ve0(this.s());
                    }
                }
            } else {
                ye0VarP = ye0Var;
            }
            Object obj3 = obj;
            int iD = d(this, ye0VarP, i2, obj3, j, obj2, zY);
            g60 g60Var = this;
            ye0Var = ye0VarP;
            if (iD == 0) {
                ye0Var.a();
                return Unit.INSTANCE;
            }
            if (iD == 1) {
                return Unit.INSTANCE;
            }
            if (iD == 2) {
                if (zY) {
                    ye0Var.m();
                    return new ve0(g60Var.s());
                }
                g08 g08Var = obj2 instanceof g08 ? (g08) obj2 : null;
                if (g08Var != null) {
                    g08Var.a(ye0Var, i2 + i);
                }
                g60Var.l((ye0Var.e * j2) + ((long) i2));
                return Unit.INSTANCE;
            }
            if (iD == 3) {
                a66.m("unexpected");
                return null;
            }
            if (iD == 4) {
                if (j < z.get(g60Var)) {
                    ye0Var.a();
                }
                return new ve0(g60Var.s());
            }
            if (iD == 5) {
                ye0Var.a();
            }
            this = g60Var;
            obj = obj3;
        }
    }

    public final Object N(ye0 ye0Var, int i, long j, Object obj) {
        Object objP = ye0Var.p(i);
        AtomicReferenceArray atomicReferenceArray = ye0Var.h;
        AtomicLongFieldUpdater atomicLongFieldUpdater = y;
        if (objP == null) {
            if (j >= (atomicLongFieldUpdater.get(this) & 1152921504606846975L)) {
                if (obj == null) {
                    return i60.n;
                }
                if (ye0Var.o(objP, i, obj)) {
                    m();
                    return i60.m;
                }
            }
        } else if (objP == i60.d && ye0Var.o(objP, i, i60.i)) {
            m();
            Object obj2 = atomicReferenceArray.get(i * 2);
            ye0Var.r(i, null);
            return obj2;
        }
        while (true) {
            Object objP2 = ye0Var.p(i);
            if (objP2 == null || objP2 == i60.e) {
                if (j < (atomicLongFieldUpdater.get(this) & 1152921504606846975L)) {
                    if (ye0Var.o(objP2, i, i60.h)) {
                        m();
                        return i60.o;
                    }
                } else {
                    if (obj == null) {
                        return i60.n;
                    }
                    if (ye0Var.o(objP2, i, obj)) {
                        m();
                        return i60.m;
                    }
                }
            } else if (objP2 != i60.d) {
                ic3 ic3Var = i60.j;
                if (objP2 == ic3Var) {
                    return i60.o;
                }
                if (objP2 == i60.h) {
                    return i60.o;
                }
                if (objP2 == i60.l) {
                    m();
                    return i60.o;
                }
                if (objP2 != i60.g && ye0Var.o(objP2, i, i60.f)) {
                    boolean z2 = objP2 instanceof h08;
                    if (z2) {
                        objP2 = ((h08) objP2).a;
                    }
                    if (L(objP2)) {
                        ye0Var.s(i, i60.i);
                        m();
                        Object obj3 = atomicReferenceArray.get(i * 2);
                        ye0Var.r(i, null);
                        return obj3;
                    }
                    ye0Var.s(i, ic3Var);
                    ye0Var.m();
                    if (z2) {
                        m();
                    }
                    return i60.o;
                }
            } else if (ye0Var.o(objP2, i, i60.i)) {
                m();
                Object obj4 = atomicReferenceArray.get(i * 2);
                ye0Var.r(i, null);
                return obj4;
            }
        }
    }

    public final int O(ye0 ye0Var, int i, Object obj, long j, Object obj2, boolean z2) {
        while (true) {
            Object objP = ye0Var.p(i);
            if (objP == null) {
                if (!e(j) || z2) {
                    if (z2) {
                        if (ye0Var.o(null, i, i60.j)) {
                            ye0Var.m();
                            return 4;
                        }
                    } else {
                        if (obj2 == null) {
                            return 3;
                        }
                        if (ye0Var.o(null, i, obj2)) {
                            return 2;
                        }
                    }
                } else if (ye0Var.o(null, i, i60.d)) {
                    break;
                }
            } else {
                if (objP != i60.e) {
                    ic3 ic3Var = i60.k;
                    if (objP == ic3Var) {
                        ye0Var.r(i, null);
                        return 5;
                    }
                    if (objP == i60.h) {
                        ye0Var.r(i, null);
                        return 5;
                    }
                    if (objP == i60.l) {
                        ye0Var.r(i, null);
                        A();
                        return 4;
                    }
                    ye0Var.r(i, null);
                    if (objP instanceof h08) {
                        objP = ((h08) objP).a;
                    }
                    if (K(objP, obj)) {
                        ye0Var.s(i, i60.i);
                        return 0;
                    }
                    if (ye0Var.h.getAndSet((i * 2) + 1, ic3Var) != ic3Var) {
                        ye0Var.q(i, true);
                    }
                    return 5;
                }
                if (ye0Var.o(objP, i, i60.d)) {
                    break;
                }
            }
        }
        return 1;
    }

    public final void P(long j) {
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        g60 g60Var = this;
        if (g60Var.C()) {
            return;
        }
        while (true) {
            atomicLongFieldUpdater = A;
            if (atomicLongFieldUpdater.get(g60Var) > j) {
                break;
            } else {
                g60Var = this;
            }
        }
        int i = i60.c;
        int i2 = 0;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater2 = B;
            if (i2 < i) {
                long j2 = atomicLongFieldUpdater.get(g60Var);
                if (j2 == (4611686018427387903L & atomicLongFieldUpdater2.get(g60Var)) && j2 == atomicLongFieldUpdater.get(g60Var)) {
                    return;
                } else {
                    i2++;
                }
            } else {
                while (true) {
                    long j3 = atomicLongFieldUpdater2.get(g60Var);
                    if (atomicLongFieldUpdater2.compareAndSet(g60Var, j3, (j3 & 4611686018427387903L) + 4611686018427387904L)) {
                        break;
                    } else {
                        g60Var = this;
                    }
                }
                while (true) {
                    long j4 = atomicLongFieldUpdater.get(g60Var);
                    long j5 = atomicLongFieldUpdater2.get(g60Var);
                    long j6 = j5 & 4611686018427387903L;
                    boolean z2 = (j5 & 4611686018427387904L) != 0;
                    if (j4 == j6 && j4 == atomicLongFieldUpdater.get(g60Var)) {
                        break;
                    }
                    if (z2) {
                        g60Var = this;
                    } else {
                        g60Var = this;
                        atomicLongFieldUpdater2.compareAndSet(g60Var, j5, 4611686018427387904L + j6);
                    }
                }
                while (true) {
                    long j7 = atomicLongFieldUpdater2.get(g60Var);
                    if (atomicLongFieldUpdater2.compareAndSet(g60Var, j7, j7 & 4611686018427387903L)) {
                        return;
                    } else {
                        g60Var = this;
                    }
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x006d */
    /* JADX WARN: Code duplicated, block: B:24:0x0070 */
    /* JADX WARN: Code duplicated, block: B:26:0x0074 */
    /* JADX WARN: Code duplicated, block: B:28:0x0077 */
    /* JADX WARN: Code duplicated, block: B:30:0x007a */
    /* JADX WARN: Code duplicated, block: B:33:0x007e */
    /* JADX WARN: Code duplicated, block: B:37:0x008e */
    /* JADX WARN: Code duplicated, block: B:43:0x00a3 */
    /* JADX WARN: Code duplicated, block: B:45:0x00b0 */
    /* JADX WARN: Code duplicated, block: B:47:0x00b4 */
    /* JADX WARN: Code duplicated, block: B:49:0x00b9 */
    /* JADX WARN: Code duplicated, block: B:57:0x00c4 */
    /* JADX WARN: Code duplicated, block: B:58:0x00c1 */
    /* JADX WARN: Code duplicated, block: B:59:0x00a1 */
    /* JADX WARN: Code duplicated, block: B:60:0x009b */
    /* JADX WARN: Code duplicated, block: B:61:0x0084 */
    /* JADX WARN: Instruction removed from duplicated block: B:24:0x0070, please report this as an issue */
    @Override // defpackage.aj6
    public Object b(Object obj) {
        int iD;
        g08 g08Var;
        AtomicLongFieldUpdater atomicLongFieldUpdater = y;
        long j = atomicLongFieldUpdater.get(this);
        boolean z2 = false;
        long j2 = 1152921504606846975L;
        boolean z3 = y(j, false) ? false : !e(j & 1152921504606846975L);
        we0 we0Var = xe0.b;
        if (z3) {
            return we0Var;
        }
        Object obj2 = i60.j;
        C.getClass();
        ye0 ye0Var = (ye0) b.a.getObjectVolatile(this, L);
        while (true) {
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
            long j3 = andIncrement & j2;
            boolean zY = y(andIncrement, z2);
            int i = i60.b;
            long j4 = i;
            long j5 = j3 / j4;
            int i2 = (int) (j3 % j4);
            if (ye0Var.e == j5) {
                iD = d(this, ye0Var, i2, obj, j3, obj2, zY);
                if (iD != 0) {
                    ye0Var.a();
                    return Unit.INSTANCE;
                }
                if (iD != 1) {
                    return Unit.INSTANCE;
                }
                if (iD != 2) {
                    if (zY) {
                        ye0Var.m();
                        return new ve0(s());
                    }
                    g08Var = obj2 instanceof g08 ? (g08) obj2 : null;
                    if (g08Var != null) {
                        g08Var.a(ye0Var, i2 + i);
                    }
                    ye0Var.m();
                    return we0Var;
                }
                if (iD != 3) {
                    a66.m("unexpected");
                    return null;
                }
                if (iD != 4) {
                    if (j3 < z.get(this)) {
                        ye0Var.a();
                    }
                    return new ve0(s());
                }
                if (iD == 5) {
                    ye0Var.a();
                }
                z2 = false;
            } else {
                ye0 ye0VarP = p(j5, ye0Var);
                if (ye0VarP != null) {
                    ye0Var = ye0VarP;
                    iD = d(this, ye0Var, i2, obj, j3, obj2, zY);
                    if (iD != 0) {
                        ye0Var.a();
                        return Unit.INSTANCE;
                    }
                    if (iD != 1) {
                        return Unit.INSTANCE;
                    }
                    if (iD != 2) {
                        if (zY) {
                            ye0Var.m();
                            return new ve0(s());
                        }
                        if (obj2 instanceof g08) {
                        }
                        if (g08Var != null) {
                            g08Var.a(ye0Var, i2 + i);
                        }
                        ye0Var.m();
                        return we0Var;
                    }
                    if (iD != 3) {
                        a66.m("unexpected");
                        return null;
                    }
                    if (iD != 4) {
                        if (j3 < z.get(this)) {
                            ye0Var.a();
                        }
                        return new ve0(s());
                    }
                    if (iD == 5) {
                        ye0Var.a();
                    }
                    z2 = false;
                } else {
                    if (zY) {
                        return new ve0(s());
                    }
                    z2 = false;
                }
            }
            j2 = 1152921504606846975L;
        }
    }

    @Override // defpackage.aj6
    public Object c(rt0 rt0Var, Object obj) {
        return J(this, obj, rt0Var);
    }

    public final boolean e(long j) {
        return j < A.get(this) || j < z.get(this) + ((long) this.x);
    }

    public final ye0 f() {
        E.getClass();
        Unsafe unsafe = b.a;
        Object objectVolatile = unsafe.getObjectVolatile(this, I);
        C.getClass();
        ye0 ye0Var = (ye0) unsafe.getObjectVolatile(this, L);
        if (ye0Var.e > ((ye0) objectVolatile).e) {
            objectVolatile = ye0Var;
        }
        D.getClass();
        ye0 ye0Var2 = (ye0) unsafe.getObjectVolatile(this, K);
        if (ye0Var2.e > ((ye0) objectVolatile).e) {
            objectVolatile = ye0Var2;
        }
        ep0 ep0Var = (ep0) objectVolatile;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = ep0.a;
            Object objD = ep0Var.d();
            if (objD == un2.a) {
                break;
            }
            ep0 ep0Var2 = (ep0) objD;
            if (ep0Var2 != null) {
                ep0Var = ep0Var2;
            } else if (ep0Var.g()) {
                break;
            }
        }
        return (ye0) ep0Var;
    }

    public final boolean g(Throwable th, boolean z2) {
        g60 g60Var;
        boolean z3;
        long j;
        long j2;
        long j3;
        AtomicLongFieldUpdater atomicLongFieldUpdater = y;
        if (!z2) {
            g60Var = this;
            break;
        }
        while (true) {
            long j4 = atomicLongFieldUpdater.get(this);
            if (((int) (j4 >> 60)) != 0) {
                g60Var = this;
                break;
            }
            ye0 ye0Var = i60.a;
            g60Var = this;
            if (atomicLongFieldUpdater.compareAndSet(g60Var, j4, (j4 & 1152921504606846975L) + 1152921504606846976L)) {
                break;
            }
            this = g60Var;
        }
        ic3 ic3Var = i60.s;
        while (true) {
            F.getClass();
            g60 g60Var2 = g60Var;
            Unsafe unsafe = b.a;
            long j5 = H;
            Throwable th2 = th;
            boolean zCompareAndSwapObject = unsafe.compareAndSwapObject(g60Var2, j5, ic3Var, th2);
            g60Var = g60Var2;
            if (zCompareAndSwapObject) {
                z3 = true;
                break;
            }
            if (unsafe.getObjectVolatile(g60Var, j5) != ic3Var) {
                z3 = false;
                break;
            }
            th = th2;
        }
        if (z2) {
            do {
                j3 = atomicLongFieldUpdater.get(g60Var);
            } while (!atomicLongFieldUpdater.compareAndSet(g60Var, j3, 3458764513820540928L + (j3 & 1152921504606846975L)));
        } else {
            do {
                j = atomicLongFieldUpdater.get(g60Var);
                int i = (int) (j >> 60);
                if (i == 0) {
                    j2 = (j & 1152921504606846975L) + 2305843009213693952L;
                } else {
                    if (i != 1) {
                        break;
                    }
                    j2 = (j & 1152921504606846975L) + 3458764513820540928L;
                }
            } while (!atomicLongFieldUpdater.compareAndSet(g60Var, j, j2));
        }
        g60Var.A();
        if (z3) {
            g60Var.w();
        }
        return z3;
    }

    public final ye0 h(long j) {
        long j2;
        ye0 ye0VarF = f();
        if (B()) {
            ye0 ye0Var = ye0VarF;
            loop0: while (true) {
                int i = i60.b - 1;
                while (true) {
                    if (-1 < i) {
                        j2 = (ye0Var.e * ((long) i60.b)) + ((long) i);
                        if (j2 >= z.get(this)) {
                            while (true) {
                                Object objP = ye0Var.p(i);
                                if (objP != null && objP != i60.e) {
                                    if (objP != i60.d) {
                                        break;
                                    }
                                    break loop0;
                                }
                                if (ye0Var.o(objP, i, i60.l)) {
                                    ye0Var.m();
                                    break;
                                }
                            }
                            i--;
                        }
                    } else {
                        ye0Var = (ye0) ye0Var.e();
                        if (ye0Var == null) {
                        }
                    }
                    j2 = -1;
                    break loop0;
                }
            }
            if (j2 != -1) {
                l(j2);
            }
        }
        Object objB = null;
        loop3: for (ye0 ye0Var2 = ye0VarF; ye0Var2 != null; ye0Var2 = (ye0) ye0Var2.e()) {
            for (int i2 = i60.b - 1; -1 < i2; i2--) {
                if ((ye0Var2.e * ((long) i60.b)) + ((long) i2) < j) {
                    break loop3;
                }
                while (true) {
                    Object objP2 = ye0Var2.p(i2);
                    if (objP2 != null && objP2 != i60.e) {
                        if (!(objP2 instanceof h08)) {
                            if (!(objP2 instanceof g08)) {
                                break;
                            }
                            if (ye0Var2.o(objP2, i2, i60.l)) {
                                objB = q40.B(objB, objP2);
                                ye0Var2.q(i2, true);
                                break;
                            }
                        } else {
                            if (ye0Var2.o(objP2, i2, i60.l)) {
                                objB = q40.B(objB, ((h08) objP2).a);
                                ye0Var2.q(i2, true);
                                break;
                            }
                        }
                    } else {
                        if (ye0Var2.o(objP2, i2, i60.l)) {
                            ye0Var2.m();
                            break;
                        }
                    }
                }
            }
        }
        if (objB != null) {
            if (!(objB instanceof ArrayList)) {
                I((g08) objB, true);
                return ye0VarF;
            }
            ArrayList arrayList = (ArrayList) objB;
            for (int size = arrayList.size() - 1; -1 < size; size--) {
                I((g08) arrayList.get(size), true);
            }
        }
        return ye0VarF;
    }

    @Override // defpackage.re0
    public final void i(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new CancellationException("Channel was cancelled");
        }
        g(cancellationException, true);
    }

    @Override // defpackage.re0
    public final Object j() {
        ye0 ye0Var;
        AtomicLongFieldUpdater atomicLongFieldUpdater = z;
        long j = atomicLongFieldUpdater.get(this);
        long j2 = y.get(this);
        if (y(j2, true)) {
            return new ve0(q());
        }
        long j3 = j2 & 1152921504606846975L;
        we0 we0Var = xe0.b;
        if (j >= j3) {
            return we0Var;
        }
        Object obj = i60.k;
        D.getClass();
        ye0 ye0Var2 = (ye0) b.a.getObjectVolatile(this, K);
        while (!this.z()) {
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
            long j4 = i60.b;
            long j5 = andIncrement / j4;
            int i = (int) (andIncrement % j4);
            if (ye0Var2.e != j5) {
                ye0 ye0VarO = this.o(j5, ye0Var2);
                if (ye0VarO == null) {
                    continue;
                } else {
                    ye0Var = ye0VarO;
                }
            } else {
                ye0Var = ye0Var2;
            }
            g60 g60Var = this;
            Object objN = g60Var.N(ye0Var, i, andIncrement, obj);
            ye0Var2 = ye0Var;
            if (objN == i60.m) {
                g08 g08Var = obj instanceof g08 ? (g08) obj : null;
                if (g08Var != null) {
                    g08Var.a(ye0Var2, i);
                }
                g60Var.P(andIncrement);
                ye0Var2.m();
                return we0Var;
            }
            if (objN != i60.o) {
                if (objN != i60.n) {
                    ye0Var2.a();
                    return objN;
                }
                a66.m("unexpected");
                return null;
            }
            if (andIncrement < g60Var.t()) {
                ye0Var2.a();
            }
            this = g60Var;
        }
        return new ve0(this.q());
    }

    @Override // defpackage.re0
    public final Object k(hm0 hm0Var) {
        return G(this, hm0Var);
    }

    public final void l(long j) {
        D.getClass();
        ye0 ye0Var = (ye0) b.a.getObjectVolatile(this, K);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = z;
            long j2 = atomicLongFieldUpdater.get(this);
            if (j < Math.max(((long) this.x) + j2, A.get(this))) {
                return;
            }
            g60 g60Var = this;
            if (atomicLongFieldUpdater.compareAndSet(g60Var, j2, 1 + j2)) {
                long j3 = i60.b;
                long j4 = j2 / j3;
                int i = (int) (j2 % j3);
                if (ye0Var.e != j4) {
                    ye0 ye0VarO = g60Var.o(j4, ye0Var);
                    if (ye0VarO != null) {
                        ye0Var = ye0VarO;
                    }
                }
                ye0 ye0Var2 = ye0Var;
                if (g60Var.N(ye0Var2, i, j2, null) != i60.o || j2 < g60Var.t()) {
                    ye0Var2.a();
                }
                ye0Var = ye0Var2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00b3 */
    /* JADX WARN: Code duplicated, block: B:47:0x00c4 */
    /* JADX WARN: Code duplicated, block: B:54:0x00d4 */
    /* JADX WARN: Code duplicated, block: B:71:0x00eb */
    /* JADX WARN: Code duplicated, block: B:74:0x00f1 */
    /* JADX WARN: Code duplicated, block: B:75:0x00ad */
    /* JADX WARN: Code duplicated, block: B:76:0x00f1 */
    /* JADX WARN: Code duplicated, block: B:77:0x00f1 */
    /* JADX WARN: Code duplicated, block: B:84:0x00bc */
    /* JADX WARN: Code duplicated, block: B:85:0x009f */
    /* JADX WARN: Code duplicated, block: B:86:0x0090 */
    /* JADX WARN: Code duplicated, block: B:87:0x00a7 */
    /* JADX WARN: Code duplicated, block: B:88:0x0088 */
    /* JADX WARN: Code duplicated, block: B:89:0x00c0 */
    /* JADX WARN: Code duplicated, block: B:90:0x00cf */
    /* JADX WARN: Code duplicated, block: B:91:0x00c6 */
    /* JADX WARN: Code duplicated, block: B:93:0x0080 */
    /* JADX WARN: Code duplicated, block: B:94:0x0080 */
    /* JADX WARN: Code duplicated, block: B:95:0x0080 */
    /* JADX WARN: Code duplicated, block: B:96:0x0080 */
    /* JADX WARN: Code duplicated, block: B:97:? */
    public final void m() {
        int i;
        boolean z2;
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        Object objP;
        if (C()) {
            return;
        }
        E.getClass();
        ye0 ye0Var = (ye0) b.a.getObjectVolatile(this, I);
        while (true) {
            long andIncrement = A.getAndIncrement(this);
            long j = i60.b;
            long j2 = andIncrement / j;
            if (this.t() <= andIncrement) {
                if (ye0Var.e < j2 && ye0Var.c() != null) {
                    this.D(j2, ye0Var);
                }
                v(this);
                return;
            }
            g60 g60Var = this;
            if (ye0Var.e == j2) {
                i = (int) (andIncrement % j);
                Object objP2 = ye0Var.p(i);
                z2 = objP2 instanceof g08;
                atomicLongFieldUpdater = z;
                if (z2 || andIncrement < atomicLongFieldUpdater.get(g60Var) || !ye0Var.o(objP2, i, i60.g)) {
                    while (true) {
                        objP = ye0Var.p(i);
                        if (objP instanceof g08) {
                            if (andIncrement < atomicLongFieldUpdater.get(g60Var)) {
                                if (ye0Var.o(objP, i, new h08((g08) objP))) {
                                    v(g60Var);
                                    return;
                                }
                            } else if (ye0Var.o(objP, i, i60.g)) {
                                if (!L(objP)) {
                                    ye0Var.s(i, i60.j);
                                    ye0Var.m();
                                    break;
                                } else {
                                    ye0Var.s(i, i60.d);
                                    v(g60Var);
                                    return;
                                }
                            }
                        } else {
                            if (objP == i60.j) {
                                break;
                            }
                            if (objP == null) {
                                if (ye0Var.o(objP, i, i60.e)) {
                                    v(g60Var);
                                    return;
                                }
                            } else if (objP != i60.d || objP == i60.h || objP == i60.i || objP == i60.k || objP == i60.l) {
                                v(g60Var);
                                return;
                            } else if (objP != i60.f) {
                                c82.q(objP, "Unexpected cell state: ");
                                return;
                            }
                        }
                    }
                    v(g60Var);
                } else if (L(objP2)) {
                    ye0Var.s(i, i60.d);
                    v(g60Var);
                    return;
                } else {
                    ye0Var.s(i, i60.j);
                    ye0Var.m();
                    v(g60Var);
                }
            } else {
                ye0 ye0VarN = g60Var.n(j2, ye0Var, andIncrement);
                if (ye0VarN == null) {
                    continue;
                } else {
                    ye0Var = ye0VarN;
                    i = (int) (andIncrement % j);
                    Object objP3 = ye0Var.p(i);
                    z2 = objP3 instanceof g08;
                    atomicLongFieldUpdater = z;
                    if (z2) {
                        while (true) {
                            objP = ye0Var.p(i);
                            if (objP instanceof g08) {
                                if (andIncrement < atomicLongFieldUpdater.get(g60Var)) {
                                    if (ye0Var.o(objP, i, new h08((g08) objP))) {
                                        v(g60Var);
                                        return;
                                    }
                                } else if (ye0Var.o(objP, i, i60.g)) {
                                    if (!L(objP)) {
                                        ye0Var.s(i, i60.j);
                                        ye0Var.m();
                                        break;
                                    } else {
                                        ye0Var.s(i, i60.d);
                                        v(g60Var);
                                        return;
                                    }
                                }
                            } else {
                                if (objP == i60.j) {
                                    break;
                                    break;
                                }
                                if (objP == null) {
                                    if (objP != i60.d) {
                                        if (objP != i60.f) {
                                            c82.q(objP, "Unexpected cell state: ");
                                            return;
                                        }
                                    }
                                    v(g60Var);
                                    return;
                                }
                                if (ye0Var.o(objP, i, i60.e)) {
                                    v(g60Var);
                                    return;
                                }
                            }
                        }
                        v(g60Var);
                    } else {
                        while (true) {
                            objP = ye0Var.p(i);
                            if (objP instanceof g08) {
                                if (andIncrement < atomicLongFieldUpdater.get(g60Var)) {
                                    if (ye0Var.o(objP, i, new h08((g08) objP))) {
                                        v(g60Var);
                                        return;
                                    }
                                } else if (ye0Var.o(objP, i, i60.g)) {
                                    if (!L(objP)) {
                                        ye0Var.s(i, i60.j);
                                        ye0Var.m();
                                        break;
                                    } else {
                                        ye0Var.s(i, i60.d);
                                        v(g60Var);
                                        return;
                                    }
                                }
                            } else {
                                if (objP == i60.j) {
                                    break;
                                    break;
                                }
                                if (objP == null) {
                                    if (objP != i60.d) {
                                        if (objP != i60.f) {
                                            c82.q(objP, "Unexpected cell state: ");
                                            return;
                                        }
                                    }
                                    v(g60Var);
                                    return;
                                }
                                if (ye0Var.o(objP, i, i60.e)) {
                                    v(g60Var);
                                    return;
                                }
                            }
                        }
                        v(g60Var);
                    }
                }
            }
            this = g60Var;
        }
    }

    public final ye0 n(long j, ye0 ye0Var, long j2) {
        Object objP;
        Unsafe unsafe;
        ye0 ye0Var2 = i60.a;
        h60 h60Var = h60.x;
        loop0: while (true) {
            objP = un2.p(ye0Var, j, h60Var);
            if (!to.x(objP)) {
                ii6 ii6VarT = to.t(objP);
                while (true) {
                    E.getClass();
                    Unsafe unsafe2 = b.a;
                    long j3 = I;
                    ii6 ii6Var = (ii6) unsafe2.getObjectVolatile(this, j3);
                    if (ii6Var.e >= ii6VarT.e) {
                        break loop0;
                    }
                    if (!ii6VarT.n()) {
                        break;
                    }
                    do {
                        unsafe = b.a;
                        if (unsafe.compareAndSwapObject(this, I, ii6Var, ii6VarT)) {
                            if (!ii6Var.j()) {
                                break loop0;
                            }
                            ii6Var.h();
                            break loop0;
                        }
                    } while (unsafe.getObjectVolatile(this, j3) == ii6Var);
                    if (ii6VarT.j()) {
                        ii6VarT.h();
                    }
                }
            } else {
                break;
            }
        }
        if (to.x(objP)) {
            A();
            D(j, ye0Var);
            v(this);
            return null;
        }
        ye0 ye0Var3 = (ye0) to.t(objP);
        long j4 = ye0Var3.e;
        if (j4 <= j) {
            return ye0Var3;
        }
        long j5 = j4 * ((long) i60.b);
        if (!A.compareAndSet(this, j2 + 1, j5)) {
            v(this);
            return null;
        }
        AtomicLongFieldUpdater atomicLongFieldUpdater = B;
        if ((atomicLongFieldUpdater.addAndGet(this, j5 - j2) & 4611686018427387904L) != 0) {
            while ((atomicLongFieldUpdater.get(this) & 4611686018427387904L) != 0) {
            }
        }
        return null;
    }

    public final ye0 o(long j, ye0 ye0Var) {
        Object objP;
        ye0 ye0Var2;
        long j2;
        Unsafe unsafe;
        ye0 ye0Var3 = i60.a;
        h60 h60Var = h60.x;
        loop0: while (true) {
            objP = un2.p(ye0Var, j, h60Var);
            if (!to.x(objP)) {
                ii6 ii6VarT = to.t(objP);
                while (true) {
                    D.getClass();
                    Unsafe unsafe2 = b.a;
                    long j3 = K;
                    ii6 ii6Var = (ii6) unsafe2.getObjectVolatile(this, j3);
                    if (ii6Var.e >= ii6VarT.e) {
                        break loop0;
                    }
                    if (!ii6VarT.n()) {
                        break;
                    }
                    do {
                        unsafe = b.a;
                        if (unsafe.compareAndSwapObject(this, K, ii6Var, ii6VarT)) {
                            if (!ii6Var.j()) {
                                break loop0;
                            }
                            ii6Var.h();
                            break loop0;
                        }
                    } while (unsafe.getObjectVolatile(this, j3) == ii6Var);
                    if (ii6VarT.j()) {
                        ii6VarT.h();
                    }
                }
            } else {
                break;
            }
        }
        if (to.x(objP)) {
            A();
            if (ye0Var.e * ((long) i60.b) < t()) {
                ye0Var.a();
                return null;
            }
        } else {
            ye0 ye0Var4 = (ye0) to.t(objP);
            long j4 = ye0Var4.e;
            if (C() || j > A.get(this) / ((long) i60.b)) {
                ye0Var2 = ye0Var4;
                break;
            }
            loop3: while (true) {
                E.getClass();
                Unsafe unsafe3 = b.a;
                long j5 = I;
                ii6 ii6Var2 = (ii6) unsafe3.getObjectVolatile(this, j5);
                if (ii6Var2.e >= j4 || !ye0Var4.n()) {
                    ye0Var2 = ye0Var4;
                    break;
                }
                while (true) {
                    Unsafe unsafe4 = b.a;
                    ye0Var2 = ye0Var4;
                    if (unsafe4.compareAndSwapObject(this, I, ii6Var2, ye0Var4)) {
                        if (!ii6Var2.j()) {
                            break loop3;
                        }
                        ii6Var2.h();
                        break loop3;
                    }
                    if (unsafe4.getObjectVolatile(this, j5) != ii6Var2) {
                        break;
                    }
                    ye0Var4 = ye0Var2;
                }
                if (ye0Var2.j()) {
                    ye0Var2.h();
                }
                ye0Var4 = ye0Var2;
            }
            if (j4 <= j) {
                return ye0Var2;
            }
            long j6 = j4 * ((long) i60.b);
            do {
                j2 = z.get(this);
                if (j2 >= j6) {
                    break;
                }
            } while (!z.compareAndSet(this, j2, j6));
            if (j4 * ((long) i60.b) < t()) {
                ye0Var2.a();
            }
        }
        return null;
    }

    public final ye0 p(long j, ye0 ye0Var) {
        Object objP;
        long j2;
        long j3;
        Unsafe unsafe;
        ye0 ye0Var2 = i60.a;
        h60 h60Var = h60.x;
        loop0: while (true) {
            objP = un2.p(ye0Var, j, h60Var);
            if (!to.x(objP)) {
                ii6 ii6VarT = to.t(objP);
                while (true) {
                    C.getClass();
                    Unsafe unsafe2 = b.a;
                    long j4 = L;
                    ii6 ii6Var = (ii6) unsafe2.getObjectVolatile(this, j4);
                    if (ii6Var.e >= ii6VarT.e) {
                        break loop0;
                    }
                    if (!ii6VarT.n()) {
                        break;
                    }
                    do {
                        unsafe = b.a;
                        if (unsafe.compareAndSwapObject(this, L, ii6Var, ii6VarT)) {
                            if (!ii6Var.j()) {
                                break loop0;
                            }
                            ii6Var.h();
                            break loop0;
                        }
                    } while (unsafe.getObjectVolatile(this, j4) == ii6Var);
                    if (ii6VarT.j()) {
                        ii6VarT.h();
                    }
                }
            } else {
                break;
            }
        }
        boolean zX = to.x(objP);
        AtomicLongFieldUpdater atomicLongFieldUpdater = z;
        if (zX) {
            A();
            if (ye0Var.e * ((long) i60.b) < atomicLongFieldUpdater.get(this)) {
                ye0Var.a();
                return null;
            }
        } else {
            ye0 ye0Var3 = (ye0) to.t(objP);
            long j5 = ye0Var3.e;
            if (j5 <= j) {
                return ye0Var3;
            }
            long j6 = j5 * ((long) i60.b);
            do {
                j2 = y.get(this);
                j3 = 1152921504606846975L & j2;
                if (j3 >= j6) {
                    break;
                }
            } while (!y.compareAndSet(this, j2, j3 + (((long) ((int) (j2 >> 60))) << 60)));
            if (j5 * ((long) i60.b) < atomicLongFieldUpdater.get(this)) {
                ye0Var3.a();
            }
        }
        return null;
    }

    public final Throwable q() {
        F.getClass();
        return (Throwable) b.a.getObjectVolatile(this, H);
    }

    public final Throwable r() {
        Throwable thQ = q();
        return thQ == null ? new fk0("Channel was closed") : thQ;
    }

    public final Throwable s() {
        Throwable thQ = q();
        return thQ == null ? new gk0("Channel was closed") : thQ;
    }

    public final long t() {
        return y.get(this) & 1152921504606846975L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String toString() {
        int i;
        String string;
        StringBuilder sb = new StringBuilder();
        int i2 = (int) (y.get(this) >> 60);
        if (i2 == 2) {
            sb.append("closed,");
        } else if (i2 == 3) {
            sb.append("cancelled,");
        }
        sb.append("capacity=" + this.x + ',');
        sb.append("data=[");
        D.getClass();
        Unsafe unsafe = b.a;
        int i3 = 0;
        C.getClass();
        Object objectVolatile = unsafe.getObjectVolatile(this, L);
        int i4 = 1;
        E.getClass();
        List listT = hl0.T(new ye0[]{unsafe.getObjectVolatile(this, K), objectVolatile, unsafe.getObjectVolatile(this, I)});
        ArrayList arrayList = new ArrayList();
        for (Object obj : listT) {
            if (((ye0) obj) != i60.a) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            of7.c();
            return null;
        }
        Object next = it.next();
        if (it.hasNext()) {
            long j = ((ye0) next).e;
            do {
                Object next2 = it.next();
                long j2 = ((ye0) next2).e;
                if (j > j2) {
                    next = next2;
                    j = j2;
                }
            } while (it.hasNext());
        }
        ye0 ye0Var = (ye0) next;
        long j3 = z.get(this);
        long jT = t();
        loop2: while (true) {
            int i5 = i60.b;
            int i6 = i3;
            while (i6 < i5) {
                i = i4;
                long j4 = (ye0Var.e * ((long) i60.b)) + ((long) i6);
                if (j4 >= jT && j4 >= j3) {
                    break loop2;
                }
                Object objP = ye0Var.p(i6);
                Object obj2 = ye0Var.h.get(i6 * 2);
                if (objP instanceof vc0) {
                    string = (j4 >= j3 || j4 < jT) ? (j4 >= jT || j4 < j3) ? "cont" : "send" : "receive";
                } else if (objP instanceof cw5) {
                    string = "receiveCatching";
                } else if (objP instanceof h08) {
                    string = "EB(" + objP + ')';
                } else if (t73.d(objP, i60.f) || t73.d(objP, i60.g)) {
                    string = "resuming_sender";
                } else {
                    if (objP != null && !objP.equals(i60.e) && !objP.equals(i60.i) && !objP.equals(i60.h) && !objP.equals(i60.k) && !objP.equals(i60.j) && !objP.equals(i60.l)) {
                        string = objP.toString();
                    }
                    i6++;
                    i4 = i;
                }
                if (obj2 != null) {
                    sb.append("(" + string + ',' + obj2 + "),");
                } else {
                    sb.append(string + ',');
                }
                i6++;
                i4 = i;
            }
            i = i4;
            ye0Var = (ye0) ye0Var.c();
            if (ye0Var == null) {
                break;
            }
            i4 = i;
            i3 = 0;
        }
        if (m17.t0(sb) == ',') {
            sb.deleteCharAt(sb.length() - i).getClass();
        }
        sb.append("]");
        return sb.toString();
    }

    public final boolean u() {
        while (true) {
            D.getClass();
            Unsafe unsafe = b.a;
            long j = K;
            ye0 ye0VarO = (ye0) unsafe.getObjectVolatile(this, j);
            AtomicLongFieldUpdater atomicLongFieldUpdater = z;
            long j2 = atomicLongFieldUpdater.get(this);
            if (t() <= j2) {
                return false;
            }
            long j3 = i60.b;
            long j4 = j2 / j3;
            if (ye0VarO.e == j4 || (ye0VarO = o(j4, ye0VarO)) != null) {
                ye0VarO.a();
                int i = (int) (j2 % j3);
                while (true) {
                    Object objP = ye0VarO.p(i);
                    if (objP != null && objP != i60.e) {
                        if (objP != i60.d) {
                            if (objP != i60.j && objP != i60.l && objP != i60.i && objP != i60.h) {
                                if (objP != i60.g) {
                                    if (objP == i60.f || j2 != atomicLongFieldUpdater.get(this)) {
                                        break;
                                        break;
                                    }
                                    return true;
                                }
                                return true;
                            }
                            break;
                            break;
                            break;
                            break;
                        }
                        return true;
                    }
                    if (ye0VarO.o(objP, i, i60.h)) {
                        m();
                        break;
                    }
                }
                z.compareAndSet(this, j2, j2 + 1);
            } else if (((ye0) unsafe.getObjectVolatile(this, j)).e < j4) {
                return false;
            }
        }
    }

    public final void w() {
        Object objectVolatile;
        g60 g60Var;
        loop0: while (true) {
            G.getClass();
            Unsafe unsafe = b.a;
            long j = J;
            objectVolatile = unsafe.getObjectVolatile(this, j);
            ic3 ic3Var = objectVolatile == null ? i60.q : i60.r;
            while (true) {
                Unsafe unsafe2 = b.a;
                g60Var = this;
                if (unsafe2.compareAndSwapObject(g60Var, J, objectVolatile, ic3Var)) {
                    break loop0;
                } else if (unsafe2.getObjectVolatile(g60Var, j) != objectVolatile) {
                    break;
                } else {
                    this = g60Var;
                }
            }
            this = g60Var;
        }
        if (objectVolatile == null) {
            return;
        }
        yh7.h(1, objectVolatile);
        ((Function1) objectVolatile).invoke(g60Var.q());
    }

    public final void x(kr1 kr1Var) {
        Unsafe unsafe;
        while (true) {
            G.getClass();
            Unsafe unsafe2 = b.a;
            g60 g60Var = this;
            if (unsafe2.compareAndSwapObject(g60Var, J, (Object) null, kr1Var)) {
                return;
            }
            long j = J;
            if (unsafe2.getObjectVolatile(g60Var, j) != null) {
                while (true) {
                    Object objectVolatile = b.a.getObjectVolatile(g60Var, j);
                    ic3 ic3Var = i60.q;
                    if (objectVolatile != ic3Var) {
                        if (objectVolatile == i60.r) {
                            a66.m("Another handler was already registered and successfully invoked");
                            return;
                        } else {
                            c82.q(objectVolatile, "Another handler is already registered: ");
                            return;
                        }
                    }
                    ic3 ic3Var2 = i60.r;
                    do {
                        g60 g60Var2 = g60Var;
                        unsafe = b.a;
                        boolean zCompareAndSwapObject = unsafe.compareAndSwapObject(g60Var2, J, ic3Var, ic3Var2);
                        g60Var = g60Var2;
                        if (zCompareAndSwapObject) {
                            kr1Var.invoke(g60Var.q());
                            return;
                        }
                    } while (unsafe.getObjectVolatile(g60Var, j) == ic3Var);
                }
            } else {
                this = g60Var;
            }
        }
    }

    public final boolean y(long j, boolean z2) {
        int i = (int) (j >> 60);
        if (i != 0 && i != 1) {
            if (i == 2) {
                h(j & 1152921504606846975L);
                if (!z2 || !u()) {
                }
            } else {
                if (i != 3) {
                    of7.g(pa3.g(i, "unexpected close status: "));
                    return false;
                }
                ye0 ye0VarH = h(j & 1152921504606846975L);
                Object objB = null;
                loop0: do {
                    for (int i2 = i60.b - 1; -1 < i2; i2--) {
                        long j2 = (ye0VarH.e * ((long) i60.b)) + ((long) i2);
                        while (true) {
                            Object objP = ye0VarH.p(i2);
                            if (objP == i60.i) {
                                break loop0;
                            }
                            ic3 ic3Var = i60.d;
                            AtomicLongFieldUpdater atomicLongFieldUpdater = z;
                            if (objP != ic3Var) {
                                if (objP != i60.e && objP != null) {
                                    if (!(objP instanceof g08) && !(objP instanceof h08)) {
                                        ic3 ic3Var2 = i60.g;
                                        if (objP == ic3Var2 || objP == i60.f) {
                                            break loop0;
                                        }
                                        if (objP != ic3Var2) {
                                            break;
                                        }
                                    } else {
                                        if (j2 < atomicLongFieldUpdater.get(this)) {
                                            break loop0;
                                        }
                                        g08 g08Var = objP instanceof h08 ? ((h08) objP).a : (g08) objP;
                                        if (ye0VarH.o(objP, i2, i60.l)) {
                                            objB = q40.B(objB, g08Var);
                                            ye0VarH.r(i2, null);
                                            ye0VarH.m();
                                            break;
                                        }
                                    }
                                } else {
                                    if (ye0VarH.o(objP, i2, i60.l)) {
                                        ye0VarH.m();
                                        break;
                                    }
                                }
                            } else {
                                if (j2 < atomicLongFieldUpdater.get(this)) {
                                    break loop0;
                                }
                                if (ye0VarH.o(objP, i2, i60.l)) {
                                    ye0VarH.r(i2, null);
                                    ye0VarH.m();
                                    break;
                                }
                            }
                        }
                    }
                    ye0VarH = (ye0) ye0VarH.e();
                } while (ye0VarH != null);
                if (objB != null) {
                    if (objB instanceof ArrayList) {
                        ArrayList arrayList = (ArrayList) objB;
                        for (int size = arrayList.size() - 1; -1 < size; size--) {
                            I((g08) arrayList.get(size), false);
                        }
                    } else {
                        I((g08) objB, false);
                    }
                }
            }
            return true;
        }
        return false;
    }

    public final boolean z() {
        return y(y.get(this), true);
    }
}
