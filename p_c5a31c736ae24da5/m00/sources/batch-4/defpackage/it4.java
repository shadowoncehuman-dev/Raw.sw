package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class it4 implements zl2 {
    public static final it4 a;
    private static final pj6 descriptor;

    static {
        it4 it4Var = new it4();
        a = it4Var;
        t75 t75Var = new t75("expo.modules.observe.OTScope", it4Var, 2);
        t75Var.i("name", false);
        t75Var.i("version", false);
        descriptor = t75Var;
    }

    public final void a(sr1 sr1Var, Object obj) {
        kt4 kt4Var = (kt4) obj;
        kt4Var.getClass();
        pj6 pj6Var = descriptor;
        io0 io0VarB = sr1Var.b(pj6Var);
        io0VarB.v(pj6Var, 0, kt4Var.a);
        io0VarB.v(pj6Var, 1, kt4Var.b);
        io0VarB.a(pj6Var);
    }

    public final ek3[] b() {
        g17 g17Var = g17.a;
        return new ek3[]{g17Var, g17Var};
    }

    public final Object c(d61 d61Var) {
        pj6 pj6Var = descriptor;
        ho0 ho0VarB = d61Var.b(pj6Var);
        boolean z = true;
        int i = 0;
        String strM = null;
        String strM2 = null;
        while (z) {
            int iH = ho0VarB.h(pj6Var);
            if (iH == -1) {
                z = false;
            } else if (iH == 0) {
                strM = ho0VarB.m(pj6Var, 0);
                i |= 1;
            } else {
                if (iH != 1) {
                    x61.c(iH);
                    return null;
                }
                strM2 = ho0VarB.m(pj6Var, 1);
                i |= 2;
            }
        }
        ho0VarB.a(pj6Var);
        return new kt4(strM, i, strM2);
    }

    public final pj6 d() {
        return descriptor;
    }
}
