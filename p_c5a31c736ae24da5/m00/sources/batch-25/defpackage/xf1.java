package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class xf1 extends ka4 {
    public static final /* synthetic */ wj3[] f;
    public final yh b;
    public final wf1 c;
    public final gw3 d;
    public final fw3 e;

    static {
        vd5 vd5Var = new vd5(xf1.class, "classNames", "getClassNames$deserialization()Ljava/util/Set;", 0);
        jz5 jz5Var = iz5.a;
        f = new wj3[]{jz5Var.f(vd5Var), dr0.d(xf1.class, "classifierNamesLazy", "getClassifierNamesLazy()Ljava/util/Set;", 0, jz5Var)};
    }

    public xf1(yh yhVar, List list, List list2, List list3, pj2 pj2Var) {
        yhVar.getClass();
        list.getClass();
        list2.getClass();
        list3.getClass();
        this.b = yhVar;
        df1 df1Var = (df1) yhVar.a;
        ((pr2) df1Var.c).getClass();
        this.c = new wf1(this, list, list2, list3);
        iw3 iw3Var = (iw3) df1Var.a;
        tf1 tf1Var = new tf1(0, pj2Var);
        iw3Var.getClass();
        this.d = new gw3(iw3Var, tf1Var);
        o4 o4Var = new o4(9, this);
        iw3Var.getClass();
        this.e = new fw3(iw3Var, o4Var);
    }

    public Collection a(vi4 vi4Var, qo4 qo4Var) {
        vi4Var.getClass();
        wf1 wf1Var = this.c;
        wf1Var.getClass();
        return !((Set) qj8.n(wf1Var.g, wf1.j[0])).contains(vi4Var) ? dr1.x : (Collection) wf1Var.d.invoke(vi4Var);
    }

    public final Set b() {
        return (Set) qj8.n(this.c.g, wf1.j[0]);
    }

    public final Set d() {
        wj3 wj3Var = f[1];
        fw3 fw3Var = this.e;
        fw3Var.getClass();
        wj3Var.getClass();
        return (Set) fw3Var.invoke();
    }

    public li0 e(vi4 vi4Var, qo4 qo4Var) {
        vi4Var.getClass();
        qo4Var.getClass();
        if (q(vi4Var)) {
            df1 df1Var = (df1) this.b.a;
            uh0 uh0VarL = l(vi4Var);
            sh0 sh0Var = (sh0) df1Var.t;
            Set set = sh0.c;
            return sh0Var.a(uh0VarL, null);
        }
        wf1 wf1Var = this.c;
        if (!wf1Var.c.keySet().contains(vi4Var)) {
            return null;
        }
        wf1Var.getClass();
        return (bg1) wf1Var.f.invoke(vi4Var);
    }

    public Collection f(vi4 vi4Var, qo4 qo4Var) {
        vi4Var.getClass();
        wf1 wf1Var = this.c;
        wf1Var.getClass();
        return !((Set) qj8.n(wf1Var.h, wf1.j[1])).contains(vi4Var) ? dr1.x : (Collection) wf1Var.e.invoke(vi4Var);
    }

    public final Set g() {
        return (Set) qj8.n(this.c.h, wf1.j[1]);
    }

    public abstract void h(ArrayList arrayList, Function1 function1);

    public final List i(pe1 pe1Var, Function1 function1) {
        pe1Var.getClass();
        ArrayList arrayList = new ArrayList(0);
        if (pe1Var.a(pe1.f)) {
            h(arrayList, function1);
        }
        wf1 wf1Var = this.c;
        wf1Var.getClass();
        gw3 gw3Var = wf1Var.g;
        gw3 gw3Var2 = wf1Var.h;
        y94 y94Var = y94.y;
        boolean zA = pe1Var.a(pe1.j);
        dr1 dr1Var = dr1.x;
        if (zA) {
            Set<vi4> set = (Set) qj8.n(gw3Var2, wf1.j[1]);
            ArrayList arrayList2 = new ArrayList();
            for (vi4 vi4Var : set) {
                if (((Boolean) function1.invoke(vi4Var)).booleanValue()) {
                    vi4Var.getClass();
                    arrayList2.addAll(!((Set) qj8.n(gw3Var2, wf1.j[1])).contains(vi4Var) ? dr1Var : (Collection) wf1Var.e.invoke(vi4Var));
                }
            }
            ll0.l0(y94Var, arrayList2);
            arrayList.addAll(arrayList2);
        }
        if (pe1Var.a(pe1.i)) {
            Set<vi4> set2 = (Set) qj8.n(gw3Var, wf1.j[0]);
            ArrayList arrayList3 = new ArrayList();
            for (vi4 vi4Var2 : set2) {
                if (((Boolean) function1.invoke(vi4Var2)).booleanValue()) {
                    vi4Var2.getClass();
                    arrayList3.addAll(!((Set) qj8.n(gw3Var, wf1.j[0])).contains(vi4Var2) ? dr1Var : (Collection) wf1Var.d.invoke(vi4Var2));
                }
            }
            ll0.l0(y94Var, arrayList3);
            arrayList.addAll(arrayList3);
        }
        if (pe1Var.a(pe1.l)) {
            for (vi4 vi4Var3 : m()) {
                if (((Boolean) function1.invoke(vi4Var3)).booleanValue()) {
                    df1 df1Var = (df1) this.b.a;
                    uh0 uh0VarL = l(vi4Var3);
                    sh0 sh0Var = (sh0) df1Var.t;
                    Set set3 = sh0.c;
                    if4 if4VarA = sh0Var.a(uh0VarL, null);
                    if (if4VarA != null) {
                        arrayList.add(if4VarA);
                    }
                }
            }
        }
        if (pe1Var.a(pe1.g)) {
            for (vi4 vi4Var4 : wf1Var.c.keySet()) {
                if (((Boolean) function1.invoke(vi4Var4)).booleanValue()) {
                    wf1Var.getClass();
                    vi4Var4.getClass();
                    bg1 bg1Var = (bg1) wf1Var.f.invoke(vi4Var4);
                    if (bg1Var != null) {
                        arrayList.add(bg1Var);
                    }
                }
            }
        }
        return vl8.c(arrayList);
    }

    public void j(vi4 vi4Var, ArrayList arrayList) {
        vi4Var.getClass();
    }

    public void k(vi4 vi4Var, ArrayList arrayList) {
        vi4Var.getClass();
    }

    public abstract uh0 l(vi4 vi4Var);

    public final Set m() {
        return (Set) qj8.n(this.d, f[0]);
    }

    public abstract Set n();

    public abstract Set o();

    public abstract Set p();

    public boolean q(vi4 vi4Var) {
        vi4Var.getClass();
        return m().contains(vi4Var);
    }

    public boolean r(ag1 ag1Var) {
        return true;
    }
}
