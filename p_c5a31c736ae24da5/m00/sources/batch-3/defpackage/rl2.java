package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class rl2 implements Cloneable {
    public final yl2 x;
    public yl2 y;

    public rl2(yl2 yl2Var) {
        this.x = yl2Var;
        if (yl2Var.g()) {
            p70.s("Default instance must be immutable.");
            throw null;
        }
        this.y = yl2Var.i();
    }

    public final yl2 a() {
        yl2 yl2VarB = b();
        yl2VarB.getClass();
        if (yl2.f(yl2VarB, true)) {
            return yl2VarB;
        }
        throw new ql7();
    }

    public final yl2 b() {
        boolean zG = this.y.g();
        yl2 yl2Var = this.y;
        if (!zG) {
            return yl2Var;
        }
        yl2Var.getClass();
        rg5 rg5Var = rg5.c;
        rg5Var.getClass();
        rg5Var.a(yl2Var.getClass()).c(yl2Var);
        yl2Var.h();
        return this.y;
    }

    public final void c() {
        if (this.y.g()) {
            return;
        }
        yl2 yl2VarI = this.x.i();
        yl2 yl2Var = this.y;
        rg5 rg5Var = rg5.c;
        rg5Var.getClass();
        rg5Var.a(yl2VarI.getClass()).b(yl2VarI, yl2Var);
        this.y = yl2VarI;
    }

    public final Object clone() {
        rl2 rl2Var = (rl2) this.x.c(5);
        rl2Var.y = b();
        return rl2Var;
    }
}
