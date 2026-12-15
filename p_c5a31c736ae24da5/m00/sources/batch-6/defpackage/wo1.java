package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class wo1 implements zl2 {
    public static final wo1 a;
    private static final pj6 descriptor;

    static {
        wo1 wo1Var = new wo1();
        a = wo1Var;
        t75 t75Var = new t75("expo.modules.observe.EASMetric", wo1Var, 8);
        t75Var.i("sessionId", false);
        t75Var.i("timestamp", false);
        t75Var.i("category", false);
        t75Var.i("name", false);
        t75Var.i("value", false);
        t75Var.i("routeName", true);
        t75Var.i("updateId", true);
        t75Var.i("customParams", true);
        descriptor = t75Var;
    }

    public final void a(sr1 sr1Var, Object obj) {
        yo1 yo1Var = (yo1) obj;
        yo1Var.getClass();
        pj6 pj6Var = descriptor;
        io0 io0VarB = sr1Var.b(pj6Var);
        String str = yo1Var.a;
        ge3 ge3Var = yo1Var.h;
        String str2 = yo1Var.g;
        String str3 = yo1Var.f;
        io0VarB.v(pj6Var, 0, str);
        io0VarB.v(pj6Var, 1, yo1Var.b);
        io0VarB.v(pj6Var, 2, yo1Var.c);
        io0VarB.v(pj6Var, 3, yo1Var.d);
        io0VarB.p(pj6Var, 4, yo1Var.e);
        if (io0VarB.e(pj6Var) || str3 != null) {
            io0VarB.y(pj6Var, 5, g17.a, str3);
        }
        if (io0VarB.e(pj6Var) || str2 != null) {
            io0VarB.y(pj6Var, 6, g17.a, str2);
        }
        if (io0VarB.e(pj6Var) || ge3Var != null) {
            io0VarB.y(pj6Var, 7, je3.a, ge3Var);
        }
        io0VarB.a(pj6Var);
    }

    public final ek3[] b() {
        g17 g17Var = g17.a;
        return new ek3[]{g17Var, g17Var, g17Var, g17Var, dl1.a, vl8.r(g17Var), vl8.r(g17Var), vl8.r(je3.a)};
    }

    public final Object c(d61 d61Var) {
        pj6 pj6Var = descriptor;
        ho0 ho0VarB = d61Var.b(pj6Var);
        Object obj = null;
        ge3 ge3Var = null;
        String strM = null;
        String strM2 = null;
        String strM3 = null;
        String strM4 = null;
        String str = null;
        double dY = 0.0d;
        int i = 0;
        boolean z = true;
        String str2 = null;
        while (z) {
            int iH = ho0VarB.h(pj6Var);
            switch (iH) {
                case -1:
                    z = false;
                    continue;
                case 0:
                    strM = ho0VarB.m(pj6Var, 0);
                    i |= 1;
                    break;
                case 1:
                    strM2 = ho0VarB.m(pj6Var, 1);
                    i |= 2;
                    break;
                case 2:
                    strM3 = ho0VarB.m(pj6Var, 2);
                    i |= 4;
                    break;
                case 3:
                    strM4 = ho0VarB.m(pj6Var, 3);
                    i |= 8;
                    break;
                case 4:
                    dY = ho0VarB.y(pj6Var, 4);
                    i |= 16;
                    break;
                case 5:
                    str = (String) ho0VarB.v(pj6Var, 5, g17.a, str);
                    i |= 32;
                    break;
                case 6:
                    str2 = (String) ho0VarB.v(pj6Var, 6, g17.a, str2);
                    i |= 64;
                    break;
                case 7:
                    ge3Var = (ge3) ho0VarB.v(pj6Var, 7, je3.a, ge3Var);
                    i |= 128;
                    break;
                default:
                    x61.c(iH);
                    return obj;
            }
            obj = null;
        }
        ho0VarB.a(pj6Var);
        return new yo1(i, strM, strM2, strM3, strM4, dY, str, str2, ge3Var);
    }

    public final pj6 d() {
        return descriptor;
    }
}
