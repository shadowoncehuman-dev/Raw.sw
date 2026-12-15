package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class i2 extends f66 {
    public final boolean f(t2 t2Var, c2 c2Var, c2 c2Var2) {
        synchronized (t2Var) {
            try {
                if (t2Var.y != c2Var) {
                    return false;
                }
                t2Var.y = c2Var2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean g(t2 t2Var, Object obj, Object obj2) {
        synchronized (t2Var) {
            try {
                if (t2Var.x != obj) {
                    return false;
                }
                t2Var.x = obj2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean h(t2 t2Var, r2 r2Var, r2 r2Var2) {
        synchronized (t2Var) {
            try {
                if (t2Var.z != r2Var) {
                    return false;
                }
                t2Var.z = r2Var2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void y(r2 r2Var, r2 r2Var2) {
        r2Var.b = r2Var2;
    }

    public final void z(r2 r2Var, Thread thread) {
        r2Var.a = thread;
    }
}
