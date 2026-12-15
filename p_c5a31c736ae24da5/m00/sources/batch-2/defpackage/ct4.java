package defpackage;

import java.util.List;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class ct4 implements zl2 {
    public static final ct4 a;
    private static final pj6 descriptor;

    static {
        ct4 ct4Var = new ct4();
        a = ct4Var;
        t75 t75Var = new t75("expo.modules.observe.OTResourceLogs", ct4Var, 3);
        t75Var.i("resource", false);
        t75Var.i("scopeLogs", false);
        t75Var.i("schemaUrl", false);
        descriptor = t75Var;
    }

    public final void a(sr1 sr1Var, Object obj) {
        et4 et4Var = (et4) obj;
        et4Var.getClass();
        pj6 pj6Var = descriptor;
        io0 io0VarB = sr1Var.b(pj6Var);
        Lazy[] lazyArr = et4.d;
        io0VarB.n(pj6Var, 0, qs4.a, et4Var.a);
        io0VarB.n(pj6Var, 1, (ek3) lazyArr[1].getValue(), et4Var.b);
        io0VarB.v(pj6Var, 2, et4Var.c);
        io0VarB.a(pj6Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final ek3[] b() {
        return new ek3[]{qs4.a, et4.d[1].getValue(), g17.a};
    }

    public final Object c(d61 d61Var) {
        pj6 pj6Var = descriptor;
        ho0 ho0VarB = d61Var.b(pj6Var);
        Lazy[] lazyArr = et4.d;
        boolean z = true;
        int i = 0;
        ss4 ss4Var = null;
        List list = null;
        String strM = null;
        while (z) {
            int iH = ho0VarB.h(pj6Var);
            if (iH == -1) {
                z = false;
            } else if (iH == 0) {
                ss4Var = (ss4) ho0VarB.q(pj6Var, 0, qs4.a, ss4Var);
                i |= 1;
            } else if (iH == 1) {
                list = (List) ho0VarB.q(pj6Var, 1, (ek3) lazyArr[1].getValue(), list);
                i |= 2;
            } else {
                if (iH != 2) {
                    x61.c(iH);
                    return null;
                }
                strM = ho0VarB.m(pj6Var, 2);
                i |= 4;
            }
        }
        ho0VarB.a(pj6Var);
        return new et4(i, ss4Var, list, strM);
    }

    public final pj6 d() {
        return descriptor;
    }
}
