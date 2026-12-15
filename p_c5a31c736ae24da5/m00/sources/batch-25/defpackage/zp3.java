package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Set;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class zp3 implements ja4 {
    public final /* synthetic */ int b = 0;
    public final Object c;

    public zp3(iw3 iw3Var, pj2 pj2Var) {
        iw3Var.getClass();
        this.c = new gw3(iw3Var, new tf1(1, pj2Var));
    }

    public Collection a(vi4 vi4Var, qo4 qo4Var) {
        switch (this.b) {
            case 1:
                vi4Var.getClass();
                return ml6.M(j(vi4Var, qo4Var), st6.A);
            default:
                return j(vi4Var, qo4Var);
        }
    }

    public final Set b() {
        return l().b();
    }

    public Collection c(pe1 pe1Var, Function1 function1) {
        switch (this.b) {
            case 1:
                pe1Var.getClass();
                Collection collectionI = i(pe1Var, function1);
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : collectionI) {
                    if (((f51) obj) instanceof db0) {
                        arrayList.add(obj);
                    } else {
                        arrayList2.add(obj);
                    }
                }
                return gl0.N0(ml6.M(arrayList, st6.C), arrayList2);
            default:
                return i(pe1Var, function1);
        }
    }

    public final Set d() {
        return l().d();
    }

    public final li0 e(vi4 vi4Var, qo4 qo4Var) {
        vi4Var.getClass();
        qo4Var.getClass();
        return l().e(vi4Var, qo4Var);
    }

    public Collection f(vi4 vi4Var, qo4 qo4Var) {
        switch (this.b) {
            case 1:
                vi4Var.getClass();
                return ml6.M(k(vi4Var, qo4Var), st6.B);
            default:
                return k(vi4Var, qo4Var);
        }
    }

    public final Set g() {
        return l().g();
    }

    public final ja4 h() {
        if (!(l() instanceof zp3)) {
            return l();
        }
        ja4 ja4VarL = l();
        ja4VarL.getClass();
        return ((zp3) ja4VarL).h();
    }

    public final Collection i(pe1 pe1Var, Function1 function1) {
        pe1Var.getClass();
        return l().c(pe1Var, function1);
    }

    public final Collection j(vi4 vi4Var, qo4 qo4Var) {
        vi4Var.getClass();
        return l().a(vi4Var, qo4Var);
    }

    public final Collection k(vi4 vi4Var, qo4 qo4Var) {
        vi4Var.getClass();
        return l().f(vi4Var, qo4Var);
    }

    public final ja4 l() {
        switch (this.b) {
            case 0:
                return (ja4) ((gw3) this.c).invoke();
            default:
                return (ja4) this.c;
        }
    }

    public zp3(ja4 ja4Var) {
        this.c = ja4Var;
    }
}
