package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class us1 implements Function1 {
    public final /* synthetic */ int x;
    public final /* synthetic */ vs1 y;

    public /* synthetic */ us1(vs1 vs1Var, int i) {
        this.x = i;
        this.y = vs1Var;
    }

    public final Object invoke(Object obj) {
        int i = this.x;
        qo4 qo4Var = qo4.C;
        vs1 vs1Var = this.y;
        switch (i) {
            case 0:
                vi4 vi4Var = (vi4) obj;
                if (vi4Var != null) {
                    return vs1Var.j(vi4Var, vs1Var.i().a(vi4Var, qo4Var));
                }
                vs1.h(8);
                throw null;
            default:
                vi4 vi4Var2 = (vi4) obj;
                if (vi4Var2 != null) {
                    return vs1Var.j(vi4Var2, vs1Var.i().f(vi4Var2, qo4Var));
                }
                vs1.h(4);
                throw null;
        }
    }
}
