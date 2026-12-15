package defpackage;

import com.facebook.imageutils.JfifUtil;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ck0 extends n1 {
    public final pl6 h;
    public final d73 i;
    public final /* synthetic */ int j;

    public ck0(ub5 ub5Var, pl6 pl6Var, d73 d73Var, int i) {
        this.j = i;
        ub5Var.getClass();
        this.h = pl6Var;
        this.i = d73Var;
        ej2.z();
        this.a = ((ky) pl6Var).f;
        ej2.z();
        d73Var.a(pl6Var);
        ej2.z();
        ub5Var.b(new z3(0, this), pl6Var);
    }

    @Override // defpackage.n1, defpackage.v21
    public Object a() {
        switch (this.j) {
            case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                return s71.q((s71) super.a());
            default:
                return super.a();
        }
    }

    @Override // defpackage.n1
    public void c(Object obj) {
        switch (this.j) {
            case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                s71.w((s71) obj);
                break;
        }
    }

    @Override // defpackage.n1, defpackage.v21
    public final boolean close() {
        if (!super.close()) {
            return false;
        }
        if (g()) {
            return true;
        }
        d73 d73Var = this.i;
        pl6 pl6Var = this.h;
        d73Var.j(pl6Var);
        pl6Var.e();
        return true;
    }

    public final void n(Object obj, int i, ky kyVar) {
        kyVar.getClass();
        boolean z = (i & 1) == 1;
        if (k(obj, z, kyVar.f) && z) {
            this.i.b(this.h);
        }
    }
}
