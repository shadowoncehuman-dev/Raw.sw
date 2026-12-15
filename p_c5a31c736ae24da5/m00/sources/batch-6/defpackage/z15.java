package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class z15 implements zl2 {
    public static final z15 a;
    private static final pj6 descriptor;

    static {
        z15 z15Var = new z15();
        a = z15Var;
        t75 t75Var = new t75("expo.modules.appmetrics.jserrors.PendingErrorStore.PendingError", z15Var, 6);
        t75Var.i("source", false);
        t75Var.i("type", true);
        t75Var.i("message", false);
        t75Var.i("stacktrace", true);
        t75Var.i("sessionId", false);
        t75Var.i("timestamp", false);
        descriptor = t75Var;
    }

    public final void a(sr1 sr1Var, Object obj) {
        b25 b25Var = (b25) obj;
        b25Var.getClass();
        pj6 pj6Var = descriptor;
        io0 io0VarB = sr1Var.b(pj6Var);
        String str = b25Var.a;
        String str2 = b25Var.d;
        String str3 = b25Var.b;
        io0VarB.v(pj6Var, 0, str);
        if (io0VarB.e(pj6Var) || str3 != null) {
            io0VarB.y(pj6Var, 1, g17.a, str3);
        }
        io0VarB.v(pj6Var, 2, b25Var.c);
        if (io0VarB.e(pj6Var) || str2 != null) {
            io0VarB.y(pj6Var, 3, g17.a, str2);
        }
        io0VarB.v(pj6Var, 4, b25Var.e);
        io0VarB.v(pj6Var, 5, b25Var.f);
        io0VarB.a(pj6Var);
    }

    public final ek3[] b() {
        g17 g17Var = g17.a;
        return new ek3[]{g17Var, vl8.r(g17Var), g17Var, vl8.r(g17Var), g17Var, g17Var};
    }

    public final Object c(d61 d61Var) {
        pj6 pj6Var = descriptor;
        ho0 ho0VarB = d61Var.b(pj6Var);
        boolean z = true;
        int i = 0;
        String strM = null;
        String str = null;
        String strM2 = null;
        String str2 = null;
        String strM3 = null;
        String strM4 = null;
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
                    str = (String) ho0VarB.v(pj6Var, 1, g17.a, str);
                    i |= 2;
                    break;
                case 2:
                    strM2 = ho0VarB.m(pj6Var, 2);
                    i |= 4;
                    break;
                case 3:
                    str2 = (String) ho0VarB.v(pj6Var, 3, g17.a, str2);
                    i |= 8;
                    break;
                case 4:
                    strM3 = ho0VarB.m(pj6Var, 4);
                    i |= 16;
                    break;
                case 5:
                    strM4 = ho0VarB.m(pj6Var, 5);
                    i |= 32;
                    break;
                default:
                    x61.c(iH);
                    return null;
            }
        }
        ho0VarB.a(pj6Var);
        return new b25(i, strM, str, strM2, str2, strM3, strM4);
    }

    public final pj6 d() {
        return descriptor;
    }
}
