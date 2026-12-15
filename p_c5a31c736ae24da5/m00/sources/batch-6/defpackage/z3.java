package defpackage;

import java.io.Closeable;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class z3 extends ax {
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ z3(int i, Object obj) {
        this.b = i;
        this.c = obj;
    }

    public final void b() {
        switch (this.b) {
            case 0:
                ck0 ck0Var = (ck0) this.c;
                synchronized (ck0Var) {
                    q58.w(ck0Var.f());
                }
                return;
            default:
                try {
                    ej2.z();
                    bi4 bi4Var = (bi4) this.c;
                    synchronized (bi4Var) {
                        try {
                            if (bi4Var.g == this) {
                                bi4Var.g = null;
                                bi4Var.f = null;
                                bi4.b(bi4Var.c);
                                bi4Var.c = null;
                                bi4Var.i(3);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    ej2.z();
                    return;
                } catch (Throwable th2) {
                    ej2.z();
                    throw th2;
                }
        }
    }

    public final void d(Throwable th) {
        int i = this.b;
        Object obj = this.c;
        switch (i) {
            case 0:
                ck0 ck0Var = (ck0) obj;
                pl6 pl6Var = ck0Var.h;
                pl6Var.getClass();
                if (ck0Var.i(th, ((ky) pl6Var).f)) {
                    ck0Var.i.i(pl6Var, th);
                    return;
                }
                return;
            default:
                try {
                    ej2.z();
                    ((bi4) obj).f(this, th);
                    return;
                } finally {
                    ej2.z();
                }
        }
    }

    public final void f(int i, Object obj) {
        int i2 = this.b;
        Object obj2 = this.c;
        switch (i2) {
            case 0:
                ck0 ck0Var = (ck0) obj2;
                pl6 pl6Var = ck0Var.h;
                switch (ck0Var.j) {
                    case 0:
                        ck0Var.n(s71.q((s71) obj), i, pl6Var);
                        return;
                    default:
                        ck0Var.n(obj, i, pl6Var);
                        return;
                }
            default:
                Closeable closeable = (Closeable) obj;
                try {
                    ej2.z();
                    ((bi4) obj2).g(this, closeable, i);
                    return;
                } finally {
                    ej2.z();
                }
        }
    }

    public final void h(float f) {
        int i = this.b;
        Object obj = this.c;
        switch (i) {
            case 0:
                ((ck0) obj).j(f);
                return;
            default:
                try {
                    ej2.z();
                    ((bi4) obj).h(this, f);
                    return;
                } finally {
                    ej2.z();
                }
        }
    }
}
