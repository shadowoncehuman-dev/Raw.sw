package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class lf1 extends xf1 {
    public final bo3 g;
    public final gw3 h;
    public final gw3 i;
    public final /* synthetic */ nf1 j;

    public lf1(nf1 nf1Var, bo3 bo3Var) {
        bo3Var.getClass();
        this.j = nf1Var;
        yh yhVar = nf1Var.I;
        ke5 ke5Var = nf1Var.B;
        List list = ke5Var.N;
        list.getClass();
        List list2 = ke5Var.O;
        list2.getClass();
        List list3 = ke5Var.P;
        list3.getClass();
        List list4 = ke5Var.H;
        list4.getClass();
        wi4 wi4Var = (wi4) nf1Var.I.b;
        ArrayList arrayList = new ArrayList(il0.j0(list4, 10));
        Iterator it = list4.iterator();
        while (it.hasNext()) {
            arrayList.add(yh7.u(wi4Var, ((Number) it.next()).intValue()));
        }
        super(yhVar, list, list2, list3, new if1(0, arrayList));
        df1 df1Var = (df1) yhVar.a;
        this.g = bo3Var;
        iw3 iw3Var = (iw3) df1Var.a;
        jf1 jf1Var = new jf1(this, 0);
        iw3Var.getClass();
        this.h = new gw3(iw3Var, jf1Var);
        iw3 iw3Var2 = (iw3) df1Var.a;
        jf1 jf1Var2 = new jf1(this, 1);
        iw3Var2.getClass();
        this.i = new gw3(iw3Var2, jf1Var2);
    }

    @Override // defpackage.xf1
    public final Collection a(vi4 vi4Var, qo4 qo4Var) {
        vi4Var.getClass();
        s(vi4Var, qo4Var);
        return super.a(vi4Var, qo4Var);
    }

    public final Collection c(pe1 pe1Var, Function1 function1) {
        pe1Var.getClass();
        return (Collection) this.h.invoke();
    }

    @Override // defpackage.xf1
    public final li0 e(vi4 vi4Var, qo4 qo4Var) {
        if4 if4Var;
        vi4Var.getClass();
        qo4Var.getClass();
        s(vi4Var, qo4Var);
        fk6 fk6Var = this.j.M;
        return (fk6Var == null || (if4Var = (if4) ((t52) fk6Var.y).invoke(vi4Var)) == null) ? super.e(vi4Var, qo4Var) : if4Var;
    }

    @Override // defpackage.xf1
    public final Collection f(vi4 vi4Var, qo4 qo4Var) {
        vi4Var.getClass();
        s(vi4Var, qo4Var);
        return super.f(vi4Var, qo4Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r0v3, types: [dr1] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.util.ArrayList] */
    @Override // defpackage.xf1
    public final void h(ArrayList arrayList, Function1 function1) {
        ?? arrayList2;
        fk6 fk6Var = this.j.M;
        if (fk6Var != null) {
            Set<vi4> setKeySet = ((LinkedHashMap) fk6Var.x).keySet();
            arrayList2 = new ArrayList();
            for (vi4 vi4Var : setKeySet) {
                vi4Var.getClass();
                if4 if4Var = (if4) ((t52) fk6Var.y).invoke(vi4Var);
                if (if4Var != null) {
                    arrayList2.add(if4Var);
                }
            }
        } else {
            arrayList2 = 0;
        }
        if (arrayList2 == 0) {
            arrayList2 = dr1.x;
        }
        arrayList.addAll(arrayList2);
    }

    @Override // defpackage.xf1
    public final void j(vi4 vi4Var, ArrayList arrayList) {
        vi4Var.getClass();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = ((Collection) this.i.invoke()).iterator();
        while (it.hasNext()) {
            arrayList2.addAll(((vn3) it.next()).I().a(vi4Var, qo4.z));
        }
        yh yhVar = this.b;
        arrayList.addAll(((s8) ((df1) yhVar.a).n).n(vi4Var, this.j));
        ArrayList arrayList3 = new ArrayList(arrayList);
        ((ko4) ((jo4) ((df1) yhVar.a).q)).d.h(vi4Var, arrayList2, arrayList3, this.j, new kf1(arrayList, 0));
    }

    @Override // defpackage.xf1
    public final void k(vi4 vi4Var, ArrayList arrayList) {
        vi4Var.getClass();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = ((Collection) this.i.invoke()).iterator();
        while (it.hasNext()) {
            arrayList2.addAll(((vn3) it.next()).I().f(vi4Var, qo4.z));
        }
        ArrayList arrayList3 = new ArrayList(arrayList);
        ((ko4) ((jo4) ((df1) this.b.a).q)).d.h(vi4Var, arrayList2, arrayList3, this.j, new kf1(arrayList, 0));
    }

    @Override // defpackage.xf1
    public final uh0 l(vi4 vi4Var) {
        vi4Var.getClass();
        return this.j.E.d(vi4Var);
    }

    @Override // defpackage.xf1
    public final Set n() {
        List listI = this.j.K.i();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = listI.iterator();
        while (it.hasNext()) {
            Set setD = ((vn3) it.next()).I().d();
            if (setD == null) {
                return null;
            }
            ml0.n0(linkedHashSet, setD);
        }
        return linkedHashSet;
    }

    @Override // defpackage.xf1
    public final Set o() {
        nf1 nf1Var = this.j;
        List listI = nf1Var.K.i();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = listI.iterator();
        while (it.hasNext()) {
            ml0.n0(linkedHashSet, ((vn3) it.next()).I().b());
        }
        linkedHashSet.addAll(((s8) ((df1) this.b.a).n).g(nf1Var));
        return linkedHashSet;
    }

    @Override // defpackage.xf1
    public final Set p() {
        List listI = this.j.K.i();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = listI.iterator();
        while (it.hasNext()) {
            ml0.n0(linkedHashSet, ((vn3) it.next()).I().g());
        }
        return linkedHashSet;
    }

    @Override // defpackage.xf1
    public final boolean r(ag1 ag1Var) {
        return ((m45) ((df1) this.b.a).o).D(this.j, ag1Var);
    }

    public final void s(vi4 vi4Var, qo4 qo4Var) {
        vi4Var.getClass();
        qo4Var.getClass();
        ((lp1) ((df1) this.b.a).i).getClass();
        this.j.getClass();
    }
}
