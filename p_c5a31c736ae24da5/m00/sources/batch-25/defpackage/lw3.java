package defpackage;

import io.sentry.util.b;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class lw3 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater a = AtomicReferenceFieldUpdater.newUpdater(lw3.class, Object.class, "_cur$volatile");
    public static final /* synthetic */ long b = b.a.objectFieldOffset(lw3.class.getDeclaredField("_cur$volatile"));
    private volatile /* synthetic */ Object _cur$volatile = new nw3(8, false);

    public final boolean a(Runnable runnable) {
        lw3 lw3Var;
        while (true) {
            a.getClass();
            Unsafe unsafe = b.a;
            long j = b;
            nw3 nw3Var = (nw3) unsafe.getObjectVolatile(this, j);
            int iA = nw3Var.a(runnable);
            if (iA == 0) {
                return true;
            }
            if (iA == 1) {
                nw3 nw3VarD = nw3Var.d();
                while (true) {
                    Unsafe unsafe2 = b.a;
                    lw3Var = this;
                    if (unsafe2.compareAndSwapObject(lw3Var, b, nw3Var, nw3VarD) || unsafe2.getObjectVolatile(lw3Var, j) != nw3Var) {
                        break;
                    }
                    this = lw3Var;
                }
            } else {
                if (iA == 2) {
                    return false;
                }
                lw3Var = this;
            }
            this = lw3Var;
        }
    }

    public final void b() {
        lw3 lw3Var;
        while (true) {
            a.getClass();
            Unsafe unsafe = b.a;
            long j = b;
            nw3 nw3Var = (nw3) unsafe.getObjectVolatile(this, j);
            if (nw3Var.c()) {
                return;
            }
            nw3 nw3VarD = nw3Var.d();
            while (true) {
                Unsafe unsafe2 = b.a;
                lw3Var = this;
                if (unsafe2.compareAndSwapObject(lw3Var, b, nw3Var, nw3VarD) || unsafe2.getObjectVolatile(lw3Var, j) != nw3Var) {
                    break;
                } else {
                    this = lw3Var;
                }
            }
            this = lw3Var;
        }
    }

    public final int c() {
        a.getClass();
        nw3 nw3Var = (nw3) b.a.getObjectVolatile(this, b);
        nw3Var.getClass();
        long j = nw3.f.get(nw3Var);
        return 1073741823 & (((int) ((j & 1152921503533105152L) >> 30)) - ((int) (1073741823 & j)));
    }

    public final Object d() {
        lw3 lw3Var;
        while (true) {
            a.getClass();
            Unsafe unsafe = b.a;
            long j = b;
            nw3 nw3Var = (nw3) unsafe.getObjectVolatile(this, j);
            Object objE = nw3Var.e();
            if (objE != nw3.g) {
                return objE;
            }
            nw3 nw3VarD = nw3Var.d();
            while (true) {
                Unsafe unsafe2 = b.a;
                lw3Var = this;
                if (unsafe2.compareAndSwapObject(lw3Var, b, nw3Var, nw3VarD) || unsafe2.getObjectVolatile(lw3Var, j) != nw3Var) {
                    break;
                }
                this = lw3Var;
            }
            this = lw3Var;
        }
    }
}
