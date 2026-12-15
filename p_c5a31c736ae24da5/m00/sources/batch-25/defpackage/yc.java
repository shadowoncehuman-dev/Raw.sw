package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class yc implements Function1 {
    public final /* synthetic */ int x;
    public final gn3 y;

    public /* synthetic */ yc(gn3 gn3Var, int i) {
        this.x = i;
        this.y = gn3Var;
    }

    public final Object invoke(Object obj) {
        int i = this.x;
        gn3 gn3Var = this.y;
        switch (i) {
            case 0:
                nf4 nf4Var = (nf4) obj;
                nf4Var.getClass();
                return nf4Var.g().h(gn3Var.v());
            default:
                vi4 vi4Var = (vi4) obj;
                of4 of4VarL = gn3Var.l();
                nf2 nf2Var = vy6.l;
                zp3 zp3Var = of4VarL.e0(nf2Var).E;
                if (zp3Var == null) {
                    gn3.a(11);
                    throw null;
                }
                li0 li0VarE = zp3Var.e(vi4Var, qo4.x);
                if (li0VarE == null) {
                    c82.p(nf2Var.a(vi4Var), " is not found", "Built-in class ");
                    return null;
                }
                if (li0VarE instanceof if4) {
                    return (if4) li0VarE;
                }
                throw new AssertionError("Must be a class descriptor " + vi4Var + ", but was " + li0VarE);
        }
    }
}
