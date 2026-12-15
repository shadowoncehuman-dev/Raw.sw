package defpackage;

import io.sentry.util.b;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ni4 extends wi6 implements li4 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater G = AtomicReferenceFieldUpdater.newUpdater(ni4.class, Object.class, "owner$volatile");
    public static final /* synthetic */ long H = b.a.objectFieldOffset(ni4.class.getDeclaredField("owner$volatile"));
    private volatile /* synthetic */ Object owner$volatile;

    public ni4() {
        super(1);
        this.owner$volatile = bj2.d;
    }

    public final Object e(tt0 tt0Var) {
        if (f()) {
            return Unit.INSTANCE;
        }
        xc0 xc0VarZ = un2.z(ej2.u(tt0Var));
        try {
            mi4 mi4Var = new mi4(this, xc0VarZ);
            while (true) {
                int andDecrement = wi6.D.getAndDecrement(this);
                if (andDecrement <= this.x) {
                    if (andDecrement > 0) {
                        mi4Var.h(Unit.INSTANCE, this.y);
                        break;
                    }
                    if (b(mi4Var)) {
                        break;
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

    public final boolean f() {
        int iG = g();
        if (iG == 0) {
            return true;
        }
        if (iG == 1) {
            return false;
        }
        if (iG != 2) {
            a66.m("unexpected");
            return false;
        }
        of7.g("This mutex is already locked by the specified owner: null");
        return false;
    }

    public final int g() {
        int i;
        while (true) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = wi6.D;
            int i2 = atomicIntegerFieldUpdater.get(this);
            int i3 = this.x;
            if (i2 > i3) {
                do {
                    i = atomicIntegerFieldUpdater.get(this);
                    if (i <= i3) {
                        break;
                    }
                } while (!atomicIntegerFieldUpdater.compareAndSet(this, i, i3));
            } else {
                if (i2 <= 0) {
                    return 1;
                }
                if (atomicIntegerFieldUpdater.compareAndSet(this, i2, i2 - 1)) {
                    G.getClass();
                    b.a.putObjectVolatile(this, H, (Object) null);
                    return 0;
                }
            }
        }
    }

    public final void i(Object obj) {
        while (Math.max(wi6.D.get(this), 0) == 0) {
            G.getClass();
            Unsafe unsafe = b.a;
            long j = H;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            ic3 ic3Var = bj2.d;
            if (objectVolatile != ic3Var) {
                if (objectVolatile != obj && obj != null) {
                    jf4.l("This mutex is locked by ", objectVolatile, ", but ", obj, " is expected");
                    return;
                }
                while (true) {
                    Unsafe unsafe2 = b.a;
                    ni4 ni4Var = this;
                    if (unsafe2.compareAndSwapObject(ni4Var, H, objectVolatile, ic3Var)) {
                        ni4Var.c();
                        return;
                    } else {
                        if (unsafe2.getObjectVolatile(ni4Var, j) != objectVolatile) {
                            this = ni4Var;
                            break;
                        }
                        this = ni4Var;
                    }
                }
            }
        }
        a66.m("This mutex is not locked");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Mutex@");
        sb.append(a51.i(this));
        sb.append("[isLocked=");
        sb.append(Math.max(wi6.D.get(this), 0) == 0);
        sb.append(",owner=");
        G.getClass();
        sb.append(b.a.getObjectVolatile(this, H));
        sb.append(']');
        return sb.toString();
    }
}
