package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class h2 extends qs5 {
    public final void D(q2 q2Var, q2 q2Var2) {
        q2Var.b = q2Var2;
    }

    public final void E(q2 q2Var, Thread thread) {
        q2Var.a = thread;
    }

    public final boolean f(s2 s2Var, b2 b2Var, b2 b2Var2) {
        synchronized (s2Var) {
            try {
                if (s2Var.y != b2Var) {
                    return false;
                }
                s2Var.y = b2Var2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean g(s2 s2Var, Object obj, Object obj2) {
        synchronized (s2Var) {
            try {
                if (s2Var.x != obj) {
                    return false;
                }
                s2Var.x = obj2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean h(s2 s2Var, q2 q2Var, q2 q2Var2) {
        synchronized (s2Var) {
            try {
                if (s2Var.z != q2Var) {
                    return false;
                }
                s2Var.z = q2Var2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final b2 l(s2 s2Var) {
        b2 b2Var;
        b2 b2Var2 = b2.d;
        synchronized (s2Var) {
            try {
                b2Var = s2Var.y;
                if (b2Var != b2Var2) {
                    s2Var.y = b2Var2;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return b2Var;
    }

    public final q2 m(s2 s2Var) {
        q2 q2Var;
        q2 q2Var2 = q2.c;
        synchronized (s2Var) {
            try {
                q2Var = s2Var.z;
                if (q2Var != q2Var2) {
                    s2Var.z = q2Var2;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return q2Var;
    }
}
