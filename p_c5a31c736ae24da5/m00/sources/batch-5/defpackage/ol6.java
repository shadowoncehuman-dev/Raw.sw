package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ol6 extends t2 {
    public final boolean i(Object obj) {
        if (obj == null) {
            obj = t2.D;
        }
        if (!t2.C.g(this, null, obj)) {
            return false;
        }
        t2.b(this);
        return true;
    }

    public final boolean j(Throwable th) {
        if (!t2.C.g(this, null, new a2(th))) {
            return false;
        }
        t2.b(this);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0048 */
    public final boolean k(et3 et3Var) {
        a2 a2Var;
        et3Var.getClass();
        Object obj = this.x;
        if (obj != null) {
            if (obj instanceof w1) {
                et3Var.cancel(((w1) obj).a);
            }
        } else if (et3Var.isDone()) {
            if (t2.C.g(this, null, t2.e(et3Var))) {
                t2.b(this);
                return true;
            }
        } else {
            g2 g2Var = new g2(this, et3Var);
            if (t2.C.g(this, null, g2Var)) {
                try {
                    et3Var.h(g2Var, ai1.x);
                    return true;
                } catch (Throwable th) {
                    try {
                        a2Var = new a2(th);
                    } catch (Throwable unused) {
                        a2Var = a2.b;
                    }
                    t2.C.g(this, g2Var, a2Var);
                    return true;
                }
            }
            obj = this.x;
            if (obj instanceof w1) {
                et3Var.cancel(((w1) obj).a);
            }
        }
        return false;
    }
}
