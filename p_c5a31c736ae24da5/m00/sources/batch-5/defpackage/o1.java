package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class o1 extends ex {
    public final /* synthetic */ String a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ q1 c;

    public o1(q1 q1Var, String str, boolean z) {
        this.c = q1Var;
        this.a = str;
        this.b = z;
    }

    public final void a(v21 v21Var) {
        dm2 dm2Var;
        n1 n1Var = (n1) v21Var;
        boolean zG = n1Var.g();
        float fE = n1Var.e();
        String str = this.a;
        q1 q1Var = this.c;
        if (!q1Var.g(str, n1Var)) {
            q1Var.h("ignore_old_datasource @ onProgress", null);
            n1Var.close();
        } else {
            if (zG || (dm2Var = q1Var.f) == null) {
                return;
            }
            t12 t12Var = dm2Var.e;
            if (t12Var.c(3) == null) {
                return;
            }
            t12Var.O++;
            dm2Var.i(fE);
            t12Var.a();
        }
    }

    public final void e(v21 v21Var) {
        n1 n1Var = (n1) v21Var;
        this.c.k(this.a, n1Var, n1Var.d(), true);
    }

    public final void f(n1 n1Var) {
        boolean zG = n1Var.g();
        float fE = n1Var.e();
        Object objA = n1Var.a();
        q1 q1Var = this.c;
        if (objA != null) {
            q1Var.l(this.a, n1Var, objA, fE, zG, this.b, false);
        } else if (zG) {
            q1Var.k(this.a, n1Var, new NullPointerException(), true);
        }
    }
}
