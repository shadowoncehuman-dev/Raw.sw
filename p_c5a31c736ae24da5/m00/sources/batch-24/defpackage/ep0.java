package defpackage;

import io.sentry.util.b;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class ep0 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater a = AtomicReferenceFieldUpdater.newUpdater(ep0.class, Object.class, "_next$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater b;
    public static final /* synthetic */ long c;
    public static final /* synthetic */ long d;
    private volatile /* synthetic */ Object _next$volatile;
    private volatile /* synthetic */ Object _prev$volatile;

    static {
        Unsafe unsafe = b.a;
        c = unsafe.objectFieldOffset(ep0.class.getDeclaredField("_next$volatile"));
        b = AtomicReferenceFieldUpdater.newUpdater(ep0.class, Object.class, "_prev$volatile");
        d = unsafe.objectFieldOffset(ep0.class.getDeclaredField("_prev$volatile"));
    }

    public ep0(ii6 ii6Var) {
        this._prev$volatile = ii6Var;
    }

    public final void a() {
        b.getClass();
        b.a.putObjectVolatile(this, d, (Object) null);
    }

    public final ep0 b() {
        ep0 ep0VarE = e();
        while (ep0VarE != null && ep0VarE.f()) {
            b.getClass();
            ep0VarE = (ep0) b.a.getObjectVolatile(ep0VarE, d);
        }
        return ep0VarE;
    }

    public final ep0 c() {
        Object objD = d();
        if (objD == un2.a) {
            return null;
        }
        return (ep0) objD;
    }

    public final Object d() {
        a.getClass();
        return b.a.getObjectVolatile(this, c);
    }

    public final ep0 e() {
        b.getClass();
        return (ep0) b.a.getObjectVolatile(this, d);
    }

    public abstract boolean f();

    public final boolean g() {
        ic3 ic3Var = un2.a;
        while (true) {
            a.getClass();
            Unsafe unsafe = b.a;
            long j = c;
            ep0 ep0Var = this;
            if (unsafe.compareAndSwapObject(ep0Var, j, (Object) null, ic3Var)) {
                return true;
            }
            if (unsafe.getObjectVolatile(ep0Var, j) != null) {
                return false;
            }
            this = ep0Var;
        }
    }

    public final void h() {
        ep0 ep0Var;
        Unsafe unsafe;
        if (c() == null) {
            return;
        }
        while (true) {
            ep0 ep0VarB = b();
            ep0 ep0VarC = c();
            ep0VarC.getClass();
            do {
                ep0Var = ep0VarC;
                if (!ep0Var.f()) {
                    break;
                } else {
                    ep0VarC = ep0Var.c();
                }
            } while (ep0VarC != null);
            while (true) {
                b.getClass();
                Unsafe unsafe2 = b.a;
                long j = d;
                Object objectVolatile = unsafe2.getObjectVolatile(ep0Var, j);
                ep0 ep0Var2 = ((ep0) objectVolatile) == null ? null : ep0VarB;
                while (true) {
                    unsafe = b.a;
                    if (unsafe.compareAndSwapObject(ep0Var, d, objectVolatile, ep0Var2)) {
                        break;
                    } else if (unsafe.getObjectVolatile(ep0Var, j) != objectVolatile) {
                    }
                }
            }
            if (ep0VarB != null) {
                a.getClass();
                unsafe.putObjectVolatile(ep0VarB, c, ep0Var);
            }
            if (!ep0Var.f() || ep0Var.c() == null) {
                if (ep0VarB == null || !ep0VarB.f()) {
                    return;
                }
            }
        }
    }

    public final boolean i(ii6 ii6Var) {
        while (true) {
            a.getClass();
            Unsafe unsafe = b.a;
            long j = c;
            ep0 ep0Var = this;
            ii6 ii6Var2 = ii6Var;
            if (unsafe.compareAndSwapObject(ep0Var, j, (Object) null, ii6Var2)) {
                return true;
            }
            if (unsafe.getObjectVolatile(ep0Var, j) != null) {
                return false;
            }
            this = ep0Var;
            ii6Var = ii6Var2;
        }
    }
}
