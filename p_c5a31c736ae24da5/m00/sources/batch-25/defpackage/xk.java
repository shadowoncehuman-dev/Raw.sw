package defpackage;

import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class xk extends pq0 {
    public final Function1 b;

    public xk(List list, Function1 function1) {
        super(list);
        this.b = function1;
    }

    public final vn3 a(nf4 nf4Var) {
        li0 li0VarA;
        nf4Var.getClass();
        vn3 vn3Var = (vn3) this.b.invoke(nf4Var);
        if (!gn3.z(vn3Var) && (((li0VarA = vn3Var.L().a()) == null || gn3.s(li0VarA) == null) && !gn3.C(vn3Var, uy6.W.a) && !gn3.C(vn3Var, uy6.X.a) && !gn3.C(vn3Var, uy6.Y.a))) {
            gn3.C(vn3Var, uy6.Z.a);
        }
        return vn3Var;
    }
}
