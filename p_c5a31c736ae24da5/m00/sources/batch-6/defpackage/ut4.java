package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class ut4 implements zl2 {
    public static final ut4 a;
    private static final pj6 descriptor;

    static {
        ut4 ut4Var = new ut4();
        a = ut4Var;
        t75 t75Var = new t75("expo.modules.observe.OTServiceResponse", ut4Var, 1);
        t75Var.i("partialSuccess", true);
        descriptor = t75Var;
    }

    public final void a(sr1 sr1Var, Object obj) {
        wt4 wt4Var = (wt4) obj;
        wt4Var.getClass();
        ys4 ys4Var = wt4Var.a;
        pj6 pj6Var = descriptor;
        io0 io0VarB = sr1Var.b(pj6Var);
        if (io0VarB.e(pj6Var) || ys4Var != null) {
            io0VarB.y(pj6Var, 0, ws4.a, ys4Var);
        }
        io0VarB.a(pj6Var);
    }

    public final ek3[] b() {
        return new ek3[]{vl8.r(ws4.a)};
    }

    public final Object c(d61 d61Var) {
        pj6 pj6Var = descriptor;
        ho0 ho0VarB = d61Var.b(pj6Var);
        boolean z = true;
        int i = 0;
        ys4 ys4Var = null;
        while (z) {
            int iH = ho0VarB.h(pj6Var);
            if (iH == -1) {
                z = false;
            } else {
                if (iH != 0) {
                    x61.c(iH);
                    return null;
                }
                ys4Var = (ys4) ho0VarB.v(pj6Var, 0, ws4.a, ys4Var);
                i = 1;
            }
        }
        ho0VarB.a(pj6Var);
        return new wt4(i, ys4Var);
    }

    public final pj6 d() {
        return descriptor;
    }
}
