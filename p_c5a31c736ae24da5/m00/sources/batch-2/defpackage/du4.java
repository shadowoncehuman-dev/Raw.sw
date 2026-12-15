package defpackage;

import com.razorpay.rn.RazorpayModuleImpl;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class du4 implements zl2 {
    public static final du4 a;
    private static final pj6 descriptor;

    static {
        du4 du4Var = new du4();
        a = du4Var;
        t75 t75Var = new t75("expo.modules.observe.OTSpanStatus", du4Var, 2);
        t75Var.i(RazorpayModuleImpl.MAP_KEY_ERROR_CODE, false);
        t75Var.i("message", true);
        descriptor = t75Var;
    }

    public final void a(sr1 sr1Var, Object obj) {
        fu4 fu4Var = (fu4) obj;
        fu4Var.getClass();
        pj6 pj6Var = descriptor;
        io0 io0VarB = sr1Var.b(pj6Var);
        int i = fu4Var.a;
        String str = fu4Var.b;
        io0VarB.u(0, i, pj6Var);
        if (io0VarB.e(pj6Var) || str != null) {
            io0VarB.y(pj6Var, 1, g17.a, str);
        }
        io0VarB.a(pj6Var);
    }

    public final ek3[] b() {
        return new ek3[]{m63.a, vl8.r(g17.a)};
    }

    public final Object c(d61 d61Var) {
        pj6 pj6Var = descriptor;
        ho0 ho0VarB = d61Var.b(pj6Var);
        boolean z = true;
        int i = 0;
        int iR = 0;
        String str = null;
        while (z) {
            int iH = ho0VarB.h(pj6Var);
            if (iH == -1) {
                z = false;
            } else if (iH == 0) {
                iR = ho0VarB.r(pj6Var, 0);
                i |= 1;
            } else {
                if (iH != 1) {
                    x61.c(iH);
                    return null;
                }
                str = (String) ho0VarB.v(pj6Var, 1, g17.a, str);
                i |= 2;
            }
        }
        ho0VarB.a(pj6Var);
        return new fu4(i, iR, str);
    }

    public final pj6 d() {
        return descriptor;
    }
}
