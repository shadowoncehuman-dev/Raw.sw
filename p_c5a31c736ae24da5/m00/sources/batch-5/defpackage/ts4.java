package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class ts4 implements zl2 {
    public static final ts4 a;
    private static final pj6 descriptor;

    static {
        ts4 ts4Var = new ts4();
        a = ts4Var;
        t75 t75Var = new t75("expo.modules.observe.OTMetric", ts4Var, 3);
        t75Var.i("unit", false);
        t75Var.i("name", false);
        t75Var.i("gauge", false);
        descriptor = t75Var;
    }

    public final void a(sr1 sr1Var, Object obj) {
        vs4 vs4Var = (vs4) obj;
        vs4Var.getClass();
        pj6 pj6Var = descriptor;
        io0 io0VarB = sr1Var.b(pj6Var);
        io0VarB.v(pj6Var, 0, vs4Var.a);
        io0VarB.v(pj6Var, 1, vs4Var.b);
        io0VarB.n(pj6Var, 2, es4.a, vs4Var.c);
        io0VarB.a(pj6Var);
    }

    public final ek3[] b() {
        g17 g17Var = g17.a;
        return new ek3[]{g17Var, g17Var, es4.a};
    }

    public final Object c(d61 d61Var) {
        pj6 pj6Var = descriptor;
        ho0 ho0VarB = d61Var.b(pj6Var);
        boolean z = true;
        int i = 0;
        String strM = null;
        String strM2 = null;
        gs4 gs4Var = null;
        while (z) {
            int iH = ho0VarB.h(pj6Var);
            if (iH == -1) {
                z = false;
            } else if (iH == 0) {
                strM = ho0VarB.m(pj6Var, 0);
                i |= 1;
            } else if (iH == 1) {
                strM2 = ho0VarB.m(pj6Var, 1);
                i |= 2;
            } else {
                if (iH != 2) {
                    x61.c(iH);
                    return null;
                }
                gs4Var = (gs4) ho0VarB.q(pj6Var, 2, es4.a, gs4Var);
                i |= 4;
            }
        }
        ho0VarB.a(pj6Var);
        return new vs4(i, strM, strM2, gs4Var);
    }

    public final pj6 d() {
        return descriptor;
    }
}
