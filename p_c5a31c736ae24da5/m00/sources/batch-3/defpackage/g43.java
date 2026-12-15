package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class g43 implements e41 {
    public final int a;
    public final /* synthetic */ h43 b;

    public g43(h43 h43Var, int i) {
        this.b = h43Var;
        this.a = i;
    }

    public final void a(v21 v21Var) {
        if (this.a == 0) {
            this.b.j(((n1) v21Var).e());
        }
    }

    public final void b(v21 v21Var) {
        h43.n(this.b, this.a, v21Var);
    }

    public final void d(v21 v21Var) {
        Throwable th;
        int i;
        if (!v21Var.b()) {
            if (((n1) v21Var).g()) {
                h43.n(this.b, this.a, v21Var);
                return;
            }
            return;
        }
        h43 h43Var = this.b;
        int i2 = this.a;
        n1 n1Var = (n1) v21Var;
        boolean zG = n1Var.g();
        synchronized (h43Var) {
            try {
                int i3 = h43Var.i;
                if (n1Var == h43Var.p(i2) && i2 != h43Var.i) {
                    if (h43Var.q() == null || (zG && i2 < h43Var.i)) {
                        h43Var.i = i2;
                        i = i2;
                    } else {
                        i = i3;
                    }
                    while (i3 > i) {
                        v21 v21VarO = h43Var.o(i3);
                        if (v21VarO != null) {
                            v21VarO.close();
                        }
                        i3--;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (n1Var == h43Var.q()) {
            h43Var.k(null, i2 == 0 && n1Var.g(), n1Var.a);
        }
        if (h43Var.k.incrementAndGet() != h43Var.j || (th = h43Var.l) == null) {
            return;
        }
        h43Var.i(th, h43Var.m);
    }

    public final void c(v21 v21Var) {
    }
}
