package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class y60 implements ph0 {
    public final iw3 a;
    public final nf4 b;

    public y60(iw3 iw3Var, of4 of4Var) {
        of4Var.getClass();
        this.a = iw3Var;
        this.b = of4Var;
    }

    public final if4 a(uh0 uh0Var) {
        nf2 nf2Var;
        el2 el2VarA;
        uh0Var.getClass();
        if (!uh0Var.c && !uh0Var.g()) {
            String str = uh0Var.b.a.a;
            if (m17.j0(str, "Function", false) && (el2VarA = fl2.c.a((nf2Var = uh0Var.a), str)) != null) {
                dl2 dl2Var = el2VarA.a;
                int i = el2VarA.b;
                List list = (List) qj8.n(this.b.e0(nf2Var).C, yp3.F[0]);
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (obj instanceof f70) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    it.next();
                }
                if (gl0.D0(arrayList2) == null) {
                    return new pk2(this.a, (f70) gl0.B0(arrayList), dl2Var, i);
                }
                q80.b();
            }
        }
        return null;
    }

    public final Collection b(nf2 nf2Var) {
        nf2Var.getClass();
        return ir1.x;
    }

    public final boolean c(nf2 nf2Var, vi4 vi4Var) {
        nf2Var.getClass();
        vi4Var.getClass();
        String strB = vi4Var.b();
        strB.getClass();
        return (u17.h0(strB, "Function", false) || u17.h0(strB, "KFunction", false) || u17.h0(strB, "SuspendFunction", false) || u17.h0(strB, "KSuspendFunction", false)) && fl2.c.a(nf2Var, strB) != null;
    }
}
