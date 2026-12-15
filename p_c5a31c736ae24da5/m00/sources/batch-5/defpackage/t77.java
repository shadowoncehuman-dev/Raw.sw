package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class t77 {
    public final or8 a = new or8();

    public final void a(Exception exc) {
        this.a.m(exc);
    }

    public final void b(Object obj) {
        this.a.l(obj);
    }

    public final boolean c(Exception exc) {
        or8 or8Var = this.a;
        or8Var.getClass();
        lq7.m(exc, "Exception must not be null");
        synchronized (or8Var.a) {
            try {
                if (or8Var.c) {
                    return false;
                }
                or8Var.c = true;
                or8Var.f = exc;
                or8Var.b.g(or8Var);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d(Object obj) {
        or8 or8Var = this.a;
        synchronized (or8Var.a) {
            try {
                if (or8Var.c) {
                    return;
                }
                or8Var.c = true;
                or8Var.e = obj;
                or8Var.b.g(or8Var);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
