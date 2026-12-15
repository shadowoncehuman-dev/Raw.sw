package defpackage;

import com.razorpay.rn.RazorpayModuleImpl;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class cx3 implements zl2 {
    public static final cx3 a;
    private static final pj6 descriptor;

    static {
        cx3 cx3Var = new cx3();
        a = cx3Var;
        t75 t75Var = new t75("expo.modules.appmetrics.storage.LogRecord", cx3Var, 8);
        t75Var.i("id", true);
        t75Var.i("sessionId", false);
        t75Var.i("timestamp", false);
        t75Var.i(RazorpayModuleImpl.MAP_KEY_WALLET_NAME, false);
        t75Var.i("body", true);
        t75Var.i("severity", false);
        t75Var.i("attributes", true);
        t75Var.i("droppedAttributesCount", true);
        descriptor = t75Var;
    }

    public final void a(sr1 sr1Var, Object obj) {
        ex3 ex3Var = (ex3) obj;
        ex3Var.getClass();
        long j = ex3Var.a;
        pj6 pj6Var = descriptor;
        io0 io0VarB = sr1Var.b(pj6Var);
        if (io0VarB.e(pj6Var) || j != 0) {
            io0VarB.i(pj6Var, 0, j);
        }
        String str = ex3Var.b;
        int i = ex3Var.h;
        String str2 = ex3Var.g;
        String str3 = ex3Var.e;
        io0VarB.v(pj6Var, 1, str);
        io0VarB.v(pj6Var, 2, ex3Var.c);
        io0VarB.v(pj6Var, 3, ex3Var.d);
        if (io0VarB.e(pj6Var) || str3 != null) {
            io0VarB.y(pj6Var, 4, g17.a, str3);
        }
        io0VarB.v(pj6Var, 5, ex3Var.f);
        if (io0VarB.e(pj6Var) || str2 != null) {
            io0VarB.y(pj6Var, 6, g17.a, str2);
        }
        if (io0VarB.e(pj6Var) || i != 0) {
            io0VarB.u(7, i, pj6Var);
        }
        io0VarB.a(pj6Var);
    }

    public final ek3[] b() {
        g17 g17Var = g17.a;
        return new ek3[]{jy3.a, g17Var, g17Var, g17Var, vl8.r(g17Var), g17Var, vl8.r(g17Var), m63.a};
    }

    public final Object c(d61 d61Var) {
        pj6 pj6Var = descriptor;
        ho0 ho0VarB = d61Var.b(pj6Var);
        Object obj = null;
        int i = 0;
        int iR = 0;
        long jB = 0;
        String str = null;
        String strM = null;
        String strM2 = null;
        String strM3 = null;
        String str2 = null;
        String strM4 = null;
        boolean z = true;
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
                    str2 = (String) ho0VarB.v(pj6Var, 4, g17.a, str2);
                    i |= 16;
                    break;
                case 5:
                    strM4 = ho0VarB.m(pj6Var, 5);
                    i |= 32;
                    break;
                case 6:
                    str = (String) ho0VarB.v(pj6Var, 6, g17.a, str);
                    i |= 64;
                    break;
                case 7:
                    iR = ho0VarB.r(pj6Var, 7);
                    i |= 128;
                    continue;
                default:
                    x61.c(iH);
                    return obj;
            }
            obj = null;
        }
        ho0VarB.a(pj6Var);
        return new ex3(i, jB, strM, strM2, strM3, str2, strM4, str, iR);
    }

    public final pj6 d() {
        return descriptor;
    }
}
