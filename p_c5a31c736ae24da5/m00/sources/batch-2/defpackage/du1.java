package defpackage;

import java.util.List;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class du1 implements zl2 {
    public static final du1 a;
    private static final pj6 descriptor;

    static {
        du1 du1Var = new du1();
        a = du1Var;
        t75 t75Var = new t75("expo.modules.observe.Event", du1Var, 3);
        t75Var.i("metadata", false);
        t75Var.i("metrics", false);
        t75Var.i("logs", true);
        descriptor = t75Var;
    }

    public final void a(sr1 sr1Var, Object obj) {
        ju1 ju1Var = (ju1) obj;
        ju1Var.getClass();
        pj6 pj6Var = descriptor;
        io0 io0VarB = sr1Var.b(pj6Var);
        Lazy[] lazyArr = ju1.d;
        ad4 ad4Var = ad4.a;
        id4 id4Var = ju1Var.a;
        List list = ju1Var.c;
        io0VarB.n(pj6Var, 0, ad4Var, id4Var);
        io0VarB.n(pj6Var, 1, (ek3) lazyArr[1].getValue(), ju1Var.b);
        if (io0VarB.e(pj6Var) || !t73.d(list, dr1.x)) {
            io0VarB.n(pj6Var, 2, (ek3) lazyArr[2].getValue(), list);
        }
        io0VarB.a(pj6Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final ek3[] b() {
        Lazy[] lazyArr = ju1.d;
        return new ek3[]{ad4.a, lazyArr[1].getValue(), lazyArr[2].getValue()};
    }

    public final Object c(d61 d61Var) {
        pj6 pj6Var = descriptor;
        ho0 ho0VarB = d61Var.b(pj6Var);
        Lazy[] lazyArr = ju1.d;
        boolean z = true;
        int i = 0;
        id4 id4Var = null;
        List list = null;
        List list2 = null;
        while (z) {
            int iH = ho0VarB.h(pj6Var);
            if (iH == -1) {
                z = false;
            } else if (iH == 0) {
                id4Var = (id4) ho0VarB.q(pj6Var, 0, ad4.a, id4Var);
                i |= 1;
            } else if (iH == 1) {
                list = (List) ho0VarB.q(pj6Var, 1, (ek3) lazyArr[1].getValue(), list);
                i |= 2;
            } else {
                if (iH != 2) {
                    x61.c(iH);
                    return null;
                }
                list2 = (List) ho0VarB.q(pj6Var, 2, (ek3) lazyArr[2].getValue(), list2);
                i |= 4;
            }
        }
        ho0VarB.a(pj6Var);
        return new ju1(i, id4Var, list, list2);
    }

    public final pj6 d() {
        return descriptor;
    }
}
