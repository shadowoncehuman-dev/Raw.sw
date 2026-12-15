package defpackage;

import io.sentry.util.b;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class kw3 {
    public static final /* synthetic */ long A;
    public static final /* synthetic */ long B;
    public static final /* synthetic */ long C;
    public static final /* synthetic */ AtomicReferenceFieldUpdater x = AtomicReferenceFieldUpdater.newUpdater(kw3.class, Object.class, "_next$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater y;
    public static final /* synthetic */ AtomicReferenceFieldUpdater z;
    private volatile /* synthetic */ Object _next$volatile = this;
    private volatile /* synthetic */ Object _prev$volatile = this;
    private volatile /* synthetic */ Object _removedRef$volatile;

    static {
        Unsafe unsafe = b.a;
        A = unsafe.objectFieldOffset(kw3.class.getDeclaredField("_next$volatile"));
        y = AtomicReferenceFieldUpdater.newUpdater(kw3.class, Object.class, "_prev$volatile");
        B = unsafe.objectFieldOffset(kw3.class.getDeclaredField("_prev$volatile"));
        z = AtomicReferenceFieldUpdater.newUpdater(kw3.class, Object.class, "_removedRef$volatile");
        C = unsafe.objectFieldOffset(kw3.class.getDeclaredField("_removedRef$volatile"));
    }

    public static kw3 i(kw3 kw3Var) {
        while (kw3Var.n()) {
            y.getClass();
            kw3Var = (kw3) b.a.getObjectVolatile(kw3Var, B);
        }
        return kw3Var;
    }

    public final boolean d(kw3 kw3Var, int i) {
        kw3 kw3VarM;
        do {
            kw3VarM = m();
            if (kw3VarM instanceof os3) {
                return (((os3) kw3VarM).D & i) == 0 && kw3VarM.d(kw3Var, i);
            }
        } while (!kw3VarM.f(kw3Var, this));
        return true;
    }

    public final boolean f(kw3 kw3Var, kw3 kw3Var2) {
        y.getClass();
        Unsafe unsafe = b.a;
        unsafe.putObjectVolatile(kw3Var, B, this);
        x.getClass();
        long j = A;
        unsafe.putObjectVolatile(kw3Var, j, kw3Var2);
        while (true) {
            Unsafe unsafe2 = b.a;
            kw3 kw3Var3 = this;
            kw3 kw3Var4 = kw3Var;
            kw3 kw3Var5 = kw3Var2;
            if (unsafe2.compareAndSwapObject(kw3Var3, A, kw3Var5, kw3Var4)) {
                kw3Var4.j(kw3Var5);
                return true;
            }
            if (unsafe2.getObjectVolatile(kw3Var3, j) != kw3Var5) {
                return false;
            }
            this = kw3Var3;
            kw3Var2 = kw3Var5;
            kw3Var = kw3Var4;
        }
    }

    public final void g(ep4 ep4Var) {
        kw3 kw3Var;
        ep4 ep4Var2;
        y.getClass();
        Unsafe unsafe = b.a;
        unsafe.putObjectVolatile(ep4Var, B, this);
        x.getClass();
        long j = A;
        unsafe.putObjectVolatile(ep4Var, j, this);
        while (this.k() == this) {
            while (true) {
                Unsafe unsafe2 = b.a;
                kw3Var = this;
                ep4Var2 = ep4Var;
                if (unsafe2.compareAndSwapObject(kw3Var, A, this, ep4Var2)) {
                    ep4Var2.j(kw3Var);
                    return;
                } else {
                    if (unsafe2.getObjectVolatile(kw3Var, j) != kw3Var) {
                        break;
                    }
                    this = kw3Var;
                    ep4Var = ep4Var2;
                }
            }
            this = kw3Var;
            ep4Var = ep4Var2;
        }
    }

    public final kw3 h() {
        kw3 kw3Var;
        while (true) {
            y.getClass();
            Unsafe unsafe = b.a;
            long j = B;
            kw3 kw3Var2 = (kw3) unsafe.getObjectVolatile(this, j);
            kw3 kw3Var3 = null;
            kw3 kw3Var4 = kw3Var2;
            while (true) {
                x.getClass();
                if (kw3Var4 == null) {
                    q80.b();
                    return null;
                }
                Unsafe unsafe2 = b.a;
                long j2 = A;
                Object objectVolatile = unsafe2.getObjectVolatile(kw3Var4, j2);
                if (objectVolatile == this) {
                    if (kw3Var2 != kw3Var4) {
                        while (true) {
                            Unsafe unsafe3 = b.a;
                            kw3 kw3Var5 = this;
                            boolean zCompareAndSwapObject = unsafe3.compareAndSwapObject(kw3Var5, B, kw3Var2, kw3Var4);
                            kw3 kw3Var6 = kw3Var2;
                            kw3Var = kw3Var5;
                            if (!zCompareAndSwapObject) {
                                if (unsafe3.getObjectVolatile(kw3Var, j) != kw3Var6) {
                                    break;
                                }
                                this = kw3Var;
                                kw3Var2 = kw3Var6;
                            }
                        }
                    }
                    return kw3Var4;
                }
                kw3Var = this;
                if (kw3Var.n()) {
                    return null;
                }
                if (!(objectVolatile instanceof j16)) {
                    objectVolatile.getClass();
                    kw3Var3 = kw3Var4;
                    kw3Var4 = (kw3) objectVolatile;
                } else if (kw3Var3 != null) {
                    kw3 kw3Var7 = ((j16) objectVolatile).a;
                    while (true) {
                        kw3 kw3Var8 = kw3Var4;
                        Unsafe unsafe4 = b.a;
                        boolean zCompareAndSwapObject2 = unsafe4.compareAndSwapObject(kw3Var3, A, kw3Var8, kw3Var7);
                        kw3Var4 = kw3Var8;
                        if (zCompareAndSwapObject2) {
                            kw3Var4 = kw3Var3;
                            kw3Var3 = null;
                            break;
                        }
                        if (unsafe4.getObjectVolatile(kw3Var3, j2) != kw3Var4) {
                            break;
                        }
                    }
                } else {
                    if (kw3Var4 == null) {
                        q80.b();
                        return null;
                    }
                    kw3Var4 = (kw3) unsafe2.getObjectVolatile(kw3Var4, j);
                }
            }
            this = kw3Var;
        }
    }

    public final void j(kw3 kw3Var) {
        kw3 kw3Var2;
        while (true) {
            y.getClass();
            if (kw3Var == null) {
                q80.b();
                return;
            }
            Unsafe unsafe = b.a;
            long j = B;
            kw3 kw3Var3 = (kw3) unsafe.getObjectVolatile(kw3Var, j);
            if (this.k() != kw3Var) {
                return;
            }
            while (true) {
                if (kw3Var == null) {
                    q80.b();
                    return;
                }
                Unsafe unsafe2 = b.a;
                kw3Var2 = this;
                kw3 kw3Var4 = kw3Var;
                if (unsafe2.compareAndSwapObject(kw3Var4, B, kw3Var3, kw3Var2)) {
                    if (kw3Var2.n()) {
                        kw3Var4.h();
                        return;
                    }
                    return;
                } else {
                    if (kw3Var4 == null) {
                        q80.b();
                        return;
                    }
                    kw3Var = kw3Var4;
                    if (unsafe2.getObjectVolatile(kw3Var4, j) != kw3Var3) {
                        break;
                    } else {
                        this = kw3Var2;
                    }
                }
            }
            this = kw3Var2;
        }
    }

    public final Object k() {
        x.getClass();
        return b.a.getObjectVolatile(this, A);
    }

    public final kw3 l() {
        Object objK = k();
        j16 j16Var = objK instanceof j16 ? (j16) objK : null;
        if (j16Var != null) {
            return j16Var.a;
        }
        objK.getClass();
        return (kw3) objK;
    }

    public final kw3 m() {
        kw3 kw3VarH = h();
        if (kw3VarH != null) {
            return kw3VarH;
        }
        y.getClass();
        return i((kw3) b.a.getObjectVolatile(this, B));
    }

    public boolean n() {
        return k() instanceof j16;
    }

    public final kw3 o() {
        kw3 kw3Var;
        while (true) {
            Object objK = this.k();
            if (objK instanceof j16) {
                return ((j16) objK).a;
            }
            if (objK == this) {
                return (kw3) objK;
            }
            objK.getClass();
            kw3 kw3Var2 = (kw3) objK;
            j16 j16VarP = kw3Var2.p();
            while (true) {
                x.getClass();
                Unsafe unsafe = b.a;
                long j = A;
                kw3Var = this;
                if (unsafe.compareAndSwapObject(kw3Var, j, objK, j16VarP)) {
                    kw3Var2.h();
                    return null;
                }
                if (unsafe.getObjectVolatile(kw3Var, j) != objK) {
                    break;
                }
                this = kw3Var;
            }
            this = kw3Var;
        }
    }

    public final j16 p() {
        z.getClass();
        Unsafe unsafe = b.a;
        long j = C;
        j16 j16Var = (j16) unsafe.getObjectVolatile(this, j);
        if (j16Var != null) {
            return j16Var;
        }
        j16 j16Var2 = new j16(this);
        unsafe.putObjectVolatile(this, j, j16Var2);
        return j16Var2;
    }

    public String toString() {
        return new jw3(this, a51.class, "classSimpleName", "getClassSimpleName(Ljava/lang/Object;)Ljava/lang/String;", 1) + '@' + a51.i(this);
    }
}
