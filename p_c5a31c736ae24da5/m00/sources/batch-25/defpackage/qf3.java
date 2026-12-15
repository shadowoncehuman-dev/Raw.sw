package defpackage;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class qf3 implements rz4 {
    public final iw3 a;
    public final of4 b;
    public df1 c;
    public final t52 d;

    public qf3(iw3 iw3Var, pm4 pm4Var, of4 of4Var) {
        this.a = iw3Var;
        this.b = of4Var;
        this.d = iw3Var.c(new c1(2, this));
    }

    @Override // defpackage.rz4
    public final boolean a(nf2 nf2Var) {
        nf2Var.getClass();
        t52 t52Var = this.d;
        Object obj = ((ConcurrentHashMap) t52Var.z).get(nf2Var);
        return ((obj == null || obj == hw3.y) ? c(nf2Var) : (oz4) t52Var.invoke(nf2Var)) == null;
    }

    @Override // defpackage.rz4
    public final void b(nf2 nf2Var, ArrayList arrayList) {
        nf2Var.getClass();
        Object objInvoke = this.d.invoke(nf2Var);
        if (objInvoke != null) {
            arrayList.add(objInvoke);
        }
    }

    public final f70 c(nf2 nf2Var) {
        InputStream inputStreamA;
        nf2Var.getClass();
        if (nf2Var.c(vy6.k)) {
            z60.m.getClass();
            inputStreamA = h70.a(z60.a(nf2Var));
        } else {
            inputStreamA = null;
        }
        if (inputStreamA != null) {
            return ek8.k(nf2Var, this.a, this.b, inputStreamA);
        }
        return null;
    }

    @Override // defpackage.rz4
    public final Collection f(nf2 nf2Var, Function1 function1) {
        nf2Var.getClass();
        return ir1.x;
    }
}
