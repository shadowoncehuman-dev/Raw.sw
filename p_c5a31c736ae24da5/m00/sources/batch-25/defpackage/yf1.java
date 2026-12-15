package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class yf1 extends xf1 {
    public final oz4 g;
    public final String h;
    public final nf2 i;

    public yf1(oz4 oz4Var, ef5 ef5Var, wi4 wi4Var, g00 g00Var, hg3 hg3Var, df1 df1Var, String str, pj2 pj2Var) {
        ef5Var.getClass();
        wi4Var.getClass();
        g00Var.getClass();
        df1Var.getClass();
        yf5 yf5Var = ef5Var.D;
        yf5Var.getClass();
        ki7 ki7Var = new ki7(yf5Var);
        et7 et7Var = et7.b;
        fg5 fg5Var = ef5Var.E;
        fg5Var.getClass();
        yh yhVar = new yh(df1Var, wi4Var, oz4Var, ki7Var, l70.f(fg5Var), g00Var, hg3Var, null, dr1.x);
        List list = ef5Var.A;
        list.getClass();
        List list2 = ef5Var.B;
        list2.getClass();
        List list3 = ef5Var.C;
        list3.getClass();
        super(yhVar, list, list2, list3, pj2Var);
        this.g = oz4Var;
        this.h = str;
        this.i = ((pz4) oz4Var).C;
    }

    public final Collection c(pe1 pe1Var, Function1 function1) {
        pe1Var.getClass();
        List listI = i(pe1Var, function1);
        Iterable iterable = (Iterable) ((df1) this.b.a).k;
        ArrayList arrayList = new ArrayList();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            ml0.n0(arrayList, ((ph0) it.next()).b(this.i));
        }
        return gl0.N0(listI, arrayList);
    }

    @Override // defpackage.xf1
    public final li0 e(vi4 vi4Var, qo4 qo4Var) {
        vi4Var.getClass();
        qo4Var.getClass();
        hl0.Y((lp1) ((df1) this.b.a).i, qo4Var, this.g, vi4Var);
        return super.e(vi4Var, qo4Var);
    }

    @Override // defpackage.xf1
    public final uh0 l(vi4 vi4Var) {
        vi4Var.getClass();
        return new uh0(this.i, vi4Var);
    }

    @Override // defpackage.xf1
    public final Set n() {
        return ir1.x;
    }

    @Override // defpackage.xf1
    public final Set o() {
        return ir1.x;
    }

    @Override // defpackage.xf1
    public final Set p() {
        return ir1.x;
    }

    @Override // defpackage.xf1
    public final boolean q(vi4 vi4Var) {
        vi4Var.getClass();
        if (m().contains(vi4Var)) {
            return true;
        }
        Iterable iterable = (Iterable) ((df1) this.b.a).k;
        if ((iterable instanceof Collection) && ((Collection) iterable).isEmpty()) {
            return false;
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            if (((ph0) it.next()).c(this.i, vi4Var)) {
                return true;
            }
        }
        return false;
    }

    public final String toString() {
        return this.h;
    }

    @Override // defpackage.xf1
    public final void h(ArrayList arrayList, Function1 function1) {
    }
}
