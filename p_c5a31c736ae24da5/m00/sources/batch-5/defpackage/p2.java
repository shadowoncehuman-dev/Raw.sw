package defpackage;

import java.security.AccessController;
import java.security.PrivilegedActionException;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class p2 extends qs5 {
    public static final Unsafe f;
    public static final long g;
    public static final long h;
    public static final long i;
    public static final long j;
    public static final long k;

    static {
        Unsafe unsafe;
        try {
            unsafe = Unsafe.getUnsafe();
        } catch (SecurityException unused) {
            try {
                unsafe = (Unsafe) AccessController.doPrivileged(new o2());
            } catch (PrivilegedActionException e) {
                a66.h("Could not initialize intrinsics", e.getCause());
                return;
            }
        }
        try {
            h = unsafe.objectFieldOffset(s2.class.getDeclaredField("z"));
            g = unsafe.objectFieldOffset(s2.class.getDeclaredField("y"));
            i = unsafe.objectFieldOffset(s2.class.getDeclaredField("x"));
            j = unsafe.objectFieldOffset(q2.class.getDeclaredField("a"));
            k = unsafe.objectFieldOffset(q2.class.getDeclaredField("b"));
            f = unsafe;
        } catch (NoSuchFieldException e2) {
            c82.o(e2);
        }
    }

    public final void D(q2 q2Var, q2 q2Var2) {
        f.putObject(q2Var, k, q2Var2);
    }

    public final void E(q2 q2Var, Thread thread) {
        f.putObject(q2Var, j, thread);
    }

    public final boolean f(s2 s2Var, b2 b2Var, b2 b2Var2) {
        return m2.a(f, s2Var, g, b2Var, b2Var2);
    }

    public final boolean g(s2 s2Var, Object obj, Object obj2) {
        return n2.a(f, s2Var, i, obj, obj2);
    }

    public final boolean h(s2 s2Var, q2 q2Var, q2 q2Var2) {
        return l2.a(f, s2Var, h, q2Var, q2Var2);
    }

    public final b2 l(s2 s2Var) {
        b2 b2Var;
        b2 b2Var2 = b2.d;
        do {
            b2Var = s2Var.y;
            if (b2Var2 == b2Var) {
                break;
            }
        } while (!f(s2Var, b2Var, b2Var2));
        return b2Var;
    }

    public final q2 m(s2 s2Var) {
        q2 q2Var;
        q2 q2Var2 = q2.c;
        do {
            q2Var = s2Var.z;
            if (q2Var2 == q2Var) {
                break;
            }
        } while (!h(s2Var, q2Var, q2Var2));
        return q2Var;
    }
}
