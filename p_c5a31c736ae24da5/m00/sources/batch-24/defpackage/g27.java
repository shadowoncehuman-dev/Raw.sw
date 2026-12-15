package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class g27 extends ka4 {
    public final nf4 b;
    public final nf2 c;

    public g27(nf4 nf4Var, nf2 nf2Var) {
        nf4Var.getClass();
        nf2Var.getClass();
        this.b = nf4Var;
        this.c = nf2Var;
    }

    @Override // defpackage.ka4, defpackage.ja4
    public final Collection c(pe1 pe1Var, Function1 function1) {
        pe1Var.getClass();
        if (pe1Var.a(pe1.h)) {
            nf2 nf2Var = this.c;
            if (!nf2Var.a.c() || !pe1Var.a.contains(me1.a)) {
                nf4 nf4Var = this.b;
                Collection collectionF = nf4Var.f(nf2Var, function1);
                ArrayList arrayList = new ArrayList(collectionF.size());
                Iterator it = collectionF.iterator();
                while (it.hasNext()) {
                    vi4 vi4VarF = ((nf2) it.next()).a.f();
                    if (((Boolean) function1.invoke(vi4VarF)).booleanValue()) {
                        yp3 yp3Var = null;
                        if (!vi4VarF.y) {
                            yp3 yp3VarE0 = nf4Var.e0(nf2Var.a(vi4VarF));
                            if (!((Boolean) qj8.n(yp3VarE0.D, yp3.F[1])).booleanValue()) {
                                yp3Var = yp3VarE0;
                            }
                        }
                        if (yp3Var != null) {
                            arrayList.add(yp3Var);
                        }
                    }
                }
                return arrayList;
            }
        }
        return dr1.x;
    }

    @Override // defpackage.ka4, defpackage.ja4
    public final Set d() {
        return ir1.x;
    }

    public final String toString() {
        return "subpackages of " + this.c + " from " + this.b;
    }
}
