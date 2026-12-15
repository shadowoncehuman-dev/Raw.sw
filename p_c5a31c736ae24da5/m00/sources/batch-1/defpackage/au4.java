package defpackage;

import java.util.List;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class au4 implements zl2 {
    public static final au4 a;
    private static final pj6 descriptor;

    static {
        au4 au4Var = new au4();
        a = au4Var;
        t75 t75Var = new t75("expo.modules.observe.OTSpanEvent", au4Var, 3);
        t75Var.i("timeUnixNano", false);
        t75Var.i("name", false);
        t75Var.i("attributes", false);
        descriptor = t75Var;
    }

    public final void a(sr1 sr1Var, Object obj) {
        cu4 cu4Var = (cu4) obj;
        cu4Var.getClass();
        pj6 pj6Var = descriptor;
        io0 io0VarB = sr1Var.b(pj6Var);
        Lazy[] lazyArr = cu4.d;
        io0VarB.i(pj6Var, 0, cu4Var.a);
        io0VarB.v(pj6Var, 1, cu4Var.b);
        io0VarB.n(pj6Var, 2, (ek3) lazyArr[2].getValue(), cu4Var.c);
        io0VarB.a(pj6Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final ek3[] b() {
        return new ek3[]{jy3.a, g17.a, cu4.d[2].getValue()};
    }

    public final Object c(d61 d61Var) {
        pj6 pj6Var = descriptor;
        ho0 ho0VarB = d61Var.b(pj6Var);
        Lazy[] lazyArr = cu4.d;
        int i = 0;
        long jB = 0;
        String strM = null;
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
                strM = ho0VarB.m(pj6Var, 1);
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
        return new cu4(i, jB, strM, list);
    }

    public final pj6 d() {
        return descriptor;
    }
}
