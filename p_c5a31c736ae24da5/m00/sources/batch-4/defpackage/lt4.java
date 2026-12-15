package defpackage;

import java.util.List;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class lt4 implements zl2 {
    public static final lt4 a;
    private static final pj6 descriptor;

    static {
        lt4 lt4Var = new lt4();
        a = lt4Var;
        t75 t75Var = new t75("expo.modules.observe.OTScopeLogs", lt4Var, 2);
        t75Var.i("scope", false);
        t75Var.i("logRecords", false);
        descriptor = t75Var;
    }

    public final void a(sr1 sr1Var, Object obj) {
        nt4 nt4Var = (nt4) obj;
        nt4Var.getClass();
        pj6 pj6Var = descriptor;
        io0 io0VarB = sr1Var.b(pj6Var);
        Lazy[] lazyArr = nt4.c;
        io0VarB.n(pj6Var, 0, it4.a, nt4Var.a);
        io0VarB.n(pj6Var, 1, (ek3) lazyArr[1].getValue(), nt4Var.b);
        io0VarB.a(pj6Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final ek3[] b() {
        return new ek3[]{it4.a, nt4.c[1].getValue()};
    }

    public final Object c(d61 d61Var) {
        pj6 pj6Var = descriptor;
        ho0 ho0VarB = d61Var.b(pj6Var);
        Lazy[] lazyArr = nt4.c;
        boolean z = true;
        int i = 0;
        kt4 kt4Var = null;
        List list = null;
        while (z) {
            int iH = ho0VarB.h(pj6Var);
            if (iH == -1) {
                z = false;
            } else if (iH == 0) {
                kt4Var = (kt4) ho0VarB.q(pj6Var, 0, it4.a, kt4Var);
                i |= 1;
            } else {
                if (iH != 1) {
                    x61.c(iH);
                    return null;
                }
                list = (List) ho0VarB.q(pj6Var, 1, (ek3) lazyArr[1].getValue(), list);
                i |= 2;
            }
        }
        ho0VarB.a(pj6Var);
        return new nt4(i, kt4Var, list);
    }

    public final pj6 d() {
        return descriptor;
    }
}
