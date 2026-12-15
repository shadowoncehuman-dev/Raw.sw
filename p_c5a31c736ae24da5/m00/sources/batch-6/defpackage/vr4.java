package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class vr4 implements zl2 {
    public static final vr4 a;
    private static final pj6 descriptor;

    static {
        vr4 vr4Var = new vr4();
        a = vr4Var;
        t75 t75Var = new t75("expo.modules.observe.OTAttribute", vr4Var, 2);
        t75Var.i("key", false);
        t75Var.i("value", false);
        descriptor = t75Var;
    }

    public final void a(sr1 sr1Var, Object obj) {
        xr4 xr4Var = (xr4) obj;
        xr4Var.getClass();
        pj6 pj6Var = descriptor;
        io0 io0VarB = sr1Var.b(pj6Var);
        io0VarB.v(pj6Var, 0, xr4Var.a);
        io0VarB.n(pj6Var, 1, ur4.a, xr4Var.b);
        io0VarB.a(pj6Var);
    }

    public final ek3[] b() {
        return new ek3[]{g17.a, ur4.a};
    }

    public final Object c(d61 d61Var) {
        pj6 pj6Var = descriptor;
        ho0 ho0VarB = d61Var.b(pj6Var);
        boolean z = true;
        int i = 0;
        String strM = null;
        tr4 tr4Var = null;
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
                tr4Var = (tr4) ho0VarB.q(pj6Var, 1, ur4.a, tr4Var);
                i |= 2;
            }
        }
        ho0VarB.a(pj6Var);
        return new xr4(i, strM, tr4Var);
    }

    public final pj6 d() {
        return descriptor;
    }
}
