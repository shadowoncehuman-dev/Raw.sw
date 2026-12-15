package defpackage;

import java.util.List;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class yr4 implements zl2 {
    public static final yr4 a;
    private static final pj6 descriptor;

    static {
        yr4 yr4Var = new yr4();
        a = yr4Var;
        t75 t75Var = new t75("expo.modules.observe.OTDataPoint", yr4Var, 3);
        t75Var.i("timeUnixNano", false);
        t75Var.i("asDouble", false);
        t75Var.i("attributes", false);
        descriptor = t75Var;
    }

    public final void a(sr1 sr1Var, Object obj) {
        as4 as4Var = (as4) obj;
        as4Var.getClass();
        pj6 pj6Var = descriptor;
        io0 io0VarB = sr1Var.b(pj6Var);
        Lazy[] lazyArr = as4.d;
        io0VarB.i(pj6Var, 0, as4Var.a);
        io0VarB.p(pj6Var, 1, as4Var.b);
        io0VarB.n(pj6Var, 2, (ek3) lazyArr[2].getValue(), as4Var.c);
        io0VarB.a(pj6Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final ek3[] b() {
        return new ek3[]{jy3.a, dl1.a, as4.d[2].getValue()};
    }

    public final Object c(d61 d61Var) {
        pj6 pj6Var = descriptor;
        ho0 ho0VarB = d61Var.b(pj6Var);
        Lazy[] lazyArr = as4.d;
        int i = 0;
        long jB = 0;
        double dY = 0.0d;
        List list = null;
        boolean z = true;
        while (z) {
            int iH = ho0VarB.h(pj6Var);
            if (iH == -1) {
                z = false;
            } else if (iH == 0) {
                jB = ho0VarB.B(pj6Var, 0);
                i |= 1;
            } else if (iH == 1) {
                dY = ho0VarB.y(pj6Var, 1);
                i |= 2;
            } else {
                if (iH != 2) {
                    x61.c(iH);
                    return null;
                }
                list = (List) ho0VarB.q(pj6Var, 2, (ek3) lazyArr[2].getValue(), list);
                i |= 4;
            }
        }
        ho0VarB.a(pj6Var);
        return new as4(i, jB, dY, list);
    }

    public final pj6 d() {
        return descriptor;
    }
}
