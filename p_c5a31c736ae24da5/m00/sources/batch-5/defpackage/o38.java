package defpackage;

import android.view.WindowInsets;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class o38 extends v38 {
    public final WindowInsets.Builder e;

    public o38(h48 h48Var) {
        super(h48Var);
        WindowInsets windowInsetsF = h48Var.f();
        this.e = windowInsetsF != null ? vy7.b(windowInsetsF) : l16.n();
    }

    public h48 b() {
        a();
        h48 h48VarG = h48.g(null, vy7.c(this.e));
        n53[] n53VarArr = ((v38) this).b;
        e48 e48Var = h48VarG.a;
        e48Var.v(n53VarArr);
        e48Var.u(null);
        e48Var.z(((v38) this).c);
        e48Var.A(((v38) this).d);
        return h48VarG;
    }

    public void e(n53 n53Var) {
        vy7.n(this.e, n53Var.e());
    }

    public void f(n53 n53Var) {
        vy7.k(this.e, n53Var.e());
    }

    public void g(n53 n53Var) {
        vy7.m(this.e, n53Var.e());
    }

    public void h(n53 n53Var) {
        vy7.h(this.e, n53Var.e());
    }

    public void i(n53 n53Var) {
        vy7.o(this.e, n53Var.e());
    }

    public o38() {
        this.e = l16.n();
    }
}
