package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class d73 implements w26, xb5 {
    public final v26 a;
    public final ff2 b;
    public final v26 c;
    public final w26 d;

    public d73(gf2 gf2Var, ff2 ff2Var) {
        this.a = gf2Var;
        this.b = ff2Var;
        this.c = gf2Var;
        this.d = ff2Var;
    }

    @Override // defpackage.w26
    public final void a(pl6 pl6Var) {
        v26 v26Var = this.c;
        if (v26Var != null) {
            v26Var.b(((ky) pl6Var).a, ((ky) pl6Var).d, ((ky) pl6Var).b, pl6Var.g());
        }
        w26 w26Var = this.d;
        if (w26Var != null) {
            w26Var.a(pl6Var);
        }
    }

    @Override // defpackage.w26
    public final void b(ky kyVar) {
        kyVar.getClass();
        v26 v26Var = this.c;
        if (v26Var != null) {
            v26Var.a(kyVar.a, kyVar.b, kyVar.g());
        }
        w26 w26Var = this.d;
        if (w26Var != null) {
            w26Var.b(kyVar);
        }
    }

    @Override // defpackage.xb5
    public final void c(ky kyVar, String str) {
        kyVar.getClass();
        v26 v26Var = this.a;
        if (v26Var != null) {
            v26Var.e(kyVar.b, str);
        }
        ff2 ff2Var = this.b;
        if (ff2Var != null) {
            ff2Var.c(kyVar, str);
        }
    }

    @Override // defpackage.xb5
    public final void d(ky kyVar, String str) {
        kyVar.getClass();
        v26 v26Var = this.a;
        if (v26Var != null) {
            v26Var.f(kyVar.b, str);
        }
        ff2 ff2Var = this.b;
        if (ff2Var != null) {
            ff2Var.d(kyVar, str);
        }
    }

    @Override // defpackage.xb5
    public final void e(ky kyVar, String str, Throwable th, Map map) {
        kyVar.getClass();
        v26 v26Var = this.a;
        if (v26Var != null) {
            v26Var.j(kyVar.b, str, th, map);
        }
        ff2 ff2Var = this.b;
        if (ff2Var != null) {
            ff2Var.e(kyVar, str, th, map);
        }
    }

    @Override // defpackage.xb5
    public final boolean f(ky kyVar, String str) {
        kyVar.getClass();
        v26 v26Var = this.a;
        Boolean boolValueOf = v26Var != null ? Boolean.valueOf(v26Var.i(kyVar.b)) : null;
        if (!t73.d(boolValueOf, Boolean.TRUE)) {
            ff2 ff2Var = this.b;
            boolValueOf = ff2Var != null ? Boolean.valueOf(ff2Var.f(kyVar, str)) : null;
        }
        if (boolValueOf != null) {
            return boolValueOf.booleanValue();
        }
        return false;
    }

    @Override // defpackage.xb5
    public final void g(ky kyVar, String str, Map map) {
        kyVar.getClass();
        v26 v26Var = this.a;
        if (v26Var != null) {
            v26Var.d(kyVar.b, map, str);
        }
        ff2 ff2Var = this.b;
        if (ff2Var != null) {
            ff2Var.g(kyVar, str, map);
        }
    }

    @Override // defpackage.xb5
    public final void h(ky kyVar, String str, boolean z) {
        kyVar.getClass();
        v26 v26Var = this.a;
        if (v26Var != null) {
            v26Var.g(kyVar.b, str, z);
        }
        ff2 ff2Var = this.b;
        if (ff2Var != null) {
            ff2Var.h(kyVar, str, z);
        }
    }

    @Override // defpackage.w26
    public final void i(ky kyVar, Throwable th) {
        kyVar.getClass();
        v26 v26Var = this.c;
        if (v26Var != null) {
            v26Var.c(kyVar.a, kyVar.b, th, kyVar.g());
        }
        w26 w26Var = this.d;
        if (w26Var != null) {
            w26Var.i(kyVar, th);
        }
    }

    @Override // defpackage.w26
    public final void j(ky kyVar) {
        kyVar.getClass();
        v26 v26Var = this.c;
        if (v26Var != null) {
            v26Var.k(kyVar.b);
        }
        w26 w26Var = this.d;
        if (w26Var != null) {
            w26Var.j(kyVar);
        }
    }

    @Override // defpackage.xb5
    public final void k(ky kyVar) {
        kyVar.getClass();
        v26 v26Var = this.a;
        if (v26Var != null) {
            v26Var.h(kyVar.b);
        }
        ff2 ff2Var = this.b;
        if (ff2Var != null) {
            ff2Var.k(kyVar);
        }
    }
}
