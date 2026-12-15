package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class y93 implements f95 {
    public static final /* synthetic */ wj3[] e = {iz5.a.f(new vd5(y93.class, "type", "getType()Lorg/jetbrains/kotlin/types/SimpleType;", 0))};
    public final nf2 a;
    public final dt6 b;
    public final gw3 c;
    public final dy5 d;

    public y93(fk6 fk6Var, cy5 cy5Var, nf2 nf2Var) {
        dt6 dt6VarR;
        fk6Var.getClass();
        ua3 ua3Var = (ua3) fk6Var.x;
        nf2Var.getClass();
        this.a = nf2Var;
        if (cy5Var != null) {
            ua3Var.j.getClass();
            dt6VarR = v60.r(cy5Var);
        } else {
            dt6VarR = dt6.l;
        }
        this.b = dt6VarR;
        iw3 iw3Var = ua3Var.a;
        t4 t4Var = new t4(fk6Var, this, 10, false);
        iw3Var.getClass();
        this.c = new gw3(iw3Var, t4Var);
        this.d = cy5Var != null ? (dy5) gl0.C0(cy5Var.b()) : null;
    }

    @Override // defpackage.rc
    public final dt6 e() {
        return this.b;
    }

    @Override // defpackage.rc
    public final nf2 f() {
        return this.a;
    }

    @Override // defpackage.rc
    public Map g() {
        return er1.x;
    }

    @Override // defpackage.rc
    public final vn3 getType() {
        return (bq6) qj8.n(this.c, e[0]);
    }
}
