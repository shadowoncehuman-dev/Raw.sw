package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class f4 extends hj7 {
    public final void E(g4 g4Var, g4 g4Var2) {
        g4Var.b = g4Var2;
    }

    public final void F(g4 g4Var, Thread thread) {
        g4Var.a = thread;
    }

    public final boolean e(h4 h4Var, d4 d4Var, d4 d4Var2) {
        synchronized (h4Var) {
            try {
                if (h4Var.y != d4Var) {
                    return false;
                }
                h4Var.y = d4Var2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean f(h4 h4Var, Object obj, Object obj2) {
        synchronized (h4Var) {
            try {
                if (h4Var.x != obj) {
                    return false;
                }
                h4Var.x = obj2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean g(h4 h4Var, g4 g4Var, g4 g4Var2) {
        synchronized (h4Var) {
            try {
                if (h4Var.z != g4Var) {
                    return false;
                }
                h4Var.z = g4Var2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
