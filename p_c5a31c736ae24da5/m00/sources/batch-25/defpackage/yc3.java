package defpackage;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class yc3 implements ek3 {
    public static final yc3 a = new yc3();
    public static final xc3 b = xc3.b;

    public final void a(sr1 sr1Var, Object obj) {
        vc3 vc3Var = (vc3) obj;
        vc3Var.getClass();
        f66.b(sr1Var);
        qd3 qd3Var = qd3.a;
        pj6 pj6VarD = qd3Var.d();
        pj6VarD.getClass();
        gk gkVar = new gk(pj6VarD);
        int size = vc3Var.size();
        io0 io0VarD = sr1Var.D(gkVar, size);
        Iterator<md3> it = vc3Var.iterator();
        for (int i = 0; i < size; i++) {
            io0VarD.n(gkVar, i, qd3Var, it.next());
        }
        io0VarD.a(gkVar);
    }

    public final Object c(d61 d61Var) {
        f66.c(d61Var);
        return new vc3((List) new hk(qd3.a).i(d61Var));
    }

    public final pj6 d() {
        return b;
    }
}
