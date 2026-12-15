package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class vw3 implements zl2 {
    public static final vw3 a;
    private static final pj6 descriptor;

    static {
        vw3 vw3Var = new vw3();
        a = vw3Var;
        t75 t75Var = new t75("expo.modules.observe.LogEvent", vw3Var, 7);
        t75Var.i("sessionId", false);
        t75Var.i("timestamp", false);
        t75Var.i("name", false);
        t75Var.i("body", true);
        t75Var.i("severity", false);
        t75Var.i("attributes", true);
        t75Var.i("droppedAttributesCount", true);
        descriptor = t75Var;
    }

    public final void a(sr1 sr1Var, Object obj) {
        xw3 xw3Var = (xw3) obj;
        xw3Var.getClass();
        pj6 pj6Var = descriptor;
        io0 io0VarB = sr1Var.b(pj6Var);
        String str = xw3Var.a;
        int i = xw3Var.g;
        ge3 ge3Var = xw3Var.f;
        String str2 = xw3Var.d;
        io0VarB.v(pj6Var, 0, str);
        io0VarB.v(pj6Var, 1, xw3Var.b);
        io0VarB.v(pj6Var, 2, xw3Var.c);
        if (io0VarB.e(pj6Var) || str2 != null) {
            io0VarB.y(pj6Var, 3, g17.a, str2);
        }
        io0VarB.v(pj6Var, 4, xw3Var.e);
        if (io0VarB.e(pj6Var) || ge3Var != null) {
            io0VarB.y(pj6Var, 5, je3.a, ge3Var);
        }
        if (io0VarB.e(pj6Var) || i != 0) {
            io0VarB.u(6, i, pj6Var);
        }
        io0VarB.a(pj6Var);
    }

    public final ek3[] b() {
        g17 g17Var = g17.a;
        return new ek3[]{g17Var, g17Var, g17Var, vl8.r(g17Var), g17Var, vl8.r(je3.a), m63.a};
    }

    public final Object c(d61 d61Var) {
        pj6 pj6Var = descriptor;
        ho0 ho0VarB = d61Var.b(pj6Var);
        boolean z = true;
        int i = 0;
        int iR = 0;
        String strM = null;
        String strM2 = null;
        String strM3 = null;
        String str = null;
        String strM4 = null;
        ge3 ge3Var = null;
        while (z) {
            int iH = ho0VarB.h(pj6Var);
            switch (iH) {
                case -1:
                    z = false;
                    break;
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
                    str = (String) ho0VarB.v(pj6Var, 3, g17.a, str);
                    i |= 8;
                    break;
                case 4:
                    strM4 = ho0VarB.m(pj6Var, 4);
                    i |= 16;
                    break;
                case 5:
                    ge3Var = (ge3) ho0VarB.v(pj6Var, 5, je3.a, ge3Var);
                    i |= 32;
                    break;
                case 6:
                    iR = ho0VarB.r(pj6Var, 6);
                    i |= 64;
                    break;
                default:
                    x61.c(iH);
                    return null;
            }
        }
        ho0VarB.a(pj6Var);
        return new xw3(i, strM, strM2, strM3, str, strM4, ge3Var, iR);
    }

    public final pj6 d() {
        return descriptor;
    }
}
