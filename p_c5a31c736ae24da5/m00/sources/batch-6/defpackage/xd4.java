package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class xd4 implements zl2 {
    public static final xd4 a;
    private static final pj6 descriptor;

    static {
        xd4 xd4Var = new xd4();
        a = xd4Var;
        t75 t75Var = new t75("expo.modules.appmetrics.storage.Metric", xd4Var, 9);
        t75Var.i("id", true);
        t75Var.i("sessionId", false);
        t75Var.i("timestamp", false);
        t75Var.i("category", false);
        t75Var.i("name", false);
        t75Var.i("value", false);
        t75Var.i("routeName", true);
        t75Var.i("updateId", true);
        t75Var.i("params", true);
        descriptor = t75Var;
    }

    public final void a(sr1 sr1Var, Object obj) {
        zd4 zd4Var = (zd4) obj;
        zd4Var.getClass();
        long j = zd4Var.a;
        pj6 pj6Var = descriptor;
        io0 io0VarB = sr1Var.b(pj6Var);
        if (io0VarB.e(pj6Var) || j != 0) {
            io0VarB.i(pj6Var, 0, j);
        }
        String str = zd4Var.b;
        String str2 = zd4Var.i;
        String str3 = zd4Var.h;
        String str4 = zd4Var.g;
        io0VarB.v(pj6Var, 1, str);
        io0VarB.v(pj6Var, 2, zd4Var.c);
        io0VarB.v(pj6Var, 3, zd4Var.d);
        io0VarB.v(pj6Var, 4, zd4Var.e);
        io0VarB.p(pj6Var, 5, zd4Var.f);
        if (io0VarB.e(pj6Var) || str4 != null) {
            io0VarB.y(pj6Var, 6, g17.a, str4);
        }
        if (io0VarB.e(pj6Var) || str3 != null) {
            io0VarB.y(pj6Var, 7, g17.a, str3);
        }
        if (io0VarB.e(pj6Var) || str2 != null) {
            io0VarB.y(pj6Var, 8, g17.a, str2);
        }
        io0VarB.a(pj6Var);
    }

    public final ek3[] b() {
        g17 g17Var = g17.a;
        return new ek3[]{jy3.a, g17Var, g17Var, g17Var, g17Var, dl1.a, vl8.r(g17Var), vl8.r(g17Var), vl8.r(g17Var)};
    }

    public final Object c(d61 d61Var) {
        pj6 pj6Var = descriptor;
        ho0 ho0VarB = d61Var.b(pj6Var);
        Object obj = null;
        int i = 0;
        long jB = 0;
        String str = null;
        String strM = null;
        String strM2 = null;
        String strM3 = null;
        String strM4 = null;
        double dY = 0.0d;
        boolean z = true;
        String str2 = null;
        String str3 = null;
        while (z) {
            int iH = ho0VarB.h(pj6Var);
            switch (iH) {
                case -1:
                    z = false;
                    continue;
                case 0:
                    jB = ho0VarB.B(pj6Var, 0);
                    i |= 1;
                    break;
                case 1:
                    strM = ho0VarB.m(pj6Var, 1);
                    i |= 2;
                    break;
                case 2:
                    strM2 = ho0VarB.m(pj6Var, 2);
                    i |= 4;
                    break;
                case 3:
                    strM3 = ho0VarB.m(pj6Var, 3);
                    i |= 8;
                    break;
                case 4:
                    strM4 = ho0VarB.m(pj6Var, 4);
                    i |= 16;
                    break;
                case 5:
                    dY = ho0VarB.y(pj6Var, 5);
                    i |= 32;
                    break;
                case 6:
                    str2 = (String) ho0VarB.v(pj6Var, 6, g17.a, str2);
                    i |= 64;
                    break;
                case 7:
                    str3 = (String) ho0VarB.v(pj6Var, 7, g17.a, str3);
                    i |= 128;
                    break;
                case 8:
                    str = (String) ho0VarB.v(pj6Var, 8, g17.a, str);
                    i |= 256;
                    break;
                default:
                    x61.c(iH);
                    return obj;
            }
            obj = null;
        }
        ho0VarB.a(pj6Var);
        return new zd4(i, jB, strM, strM2, strM3, strM4, dY, str2, str3, str);
    }

    public final pj6 d() {
        return descriptor;
    }
}
