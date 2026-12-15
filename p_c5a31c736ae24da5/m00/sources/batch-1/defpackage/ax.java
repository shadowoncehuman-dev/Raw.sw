package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class ax {
    public boolean a;

    public final synchronized void a() {
        if (this.a) {
            return;
        }
        this.a = true;
        try {
            b();
        } catch (Exception e) {
            i(e);
        }
    }

    public abstract void b();

    public final synchronized void c(Throwable th) {
        try {
            if (this.a) {
                return;
            }
            this.a = true;
            try {
                if (th == null) {
                    th = new Throwable("null throwable");
                }
                d(th);
            } catch (Exception e) {
                i(e);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public abstract void d(Throwable th);

    public final synchronized void e(int i, Object obj) {
        if (this.a) {
            return;
        }
        this.a = (i & 1) == 1;
        try {
            f(i, obj);
        } catch (Exception e) {
            i(e);
        }
    }

    public abstract void f(int i, Object obj);

    public final synchronized void g(float f) {
        if (this.a) {
            return;
        }
        try {
            h(f);
        } catch (Exception e) {
            i(e);
        }
    }

    public abstract void h(float f);

    public final void i(Exception exc) {
        Class<?> cls = getClass();
        g12.a.getClass();
        if (vo4.l(6)) {
            vo4.n(6, cls.getSimpleName(), "unhandled exception", exc);
        }
    }
}
