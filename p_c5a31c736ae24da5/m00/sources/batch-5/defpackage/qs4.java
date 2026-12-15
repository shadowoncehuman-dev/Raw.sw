package defpackage;

import java.util.List;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class qs4 implements zl2 {
    public static final qs4 a;
    private static final pj6 descriptor;

    static {
        qs4 qs4Var = new qs4();
        a = qs4Var;
        t75 t75Var = new t75("expo.modules.observe.OTMetadata", qs4Var, 1);
        t75Var.i("attributes", false);
        descriptor = t75Var;
    }

    public final void a(sr1 sr1Var, Object obj) {
        ss4 ss4Var = (ss4) obj;
        ss4Var.getClass();
        pj6 pj6Var = descriptor;
        io0 io0VarB = sr1Var.b(pj6Var);
        io0VarB.n(pj6Var, 0, (ek3) ss4.b[0].getValue(), ss4Var.a);
        io0VarB.a(pj6Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final ek3[] b() {
        return new ek3[]{ss4.b[0].getValue()};
    }

    public final Object c(d61 d61Var) {
        pj6 pj6Var = descriptor;
        ho0 ho0VarB = d61Var.b(pj6Var);
        Lazy[] lazyArr = ss4.b;
        boolean z = true;
        int i = 0;
        List list = null;
        while (z) {
            int iH = ho0VarB.h(pj6Var);
            if (iH == -1) {
                z = false;
            } else {
                if (iH != 0) {
                    x61.c(iH);
                    return null;
                }
                list = (List) ho0VarB.q(pj6Var, 0, (ek3) lazyArr[0].getValue(), list);
                i = 1;
            }
        }
        ho0VarB.a(pj6Var);
        return new ss4(i, list);
    }

    public final pj6 d() {
        return descriptor;
    }
}
