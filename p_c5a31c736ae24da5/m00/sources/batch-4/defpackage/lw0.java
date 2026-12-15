package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class lw0 implements zl2 {
    public static final lw0 a;
    private static final pj6 descriptor;

    static {
        lw0 lw0Var = new lw0();
        a = lw0Var;
        t75 t75Var = new t75("expo.modules.appmetrics.crashreporting.CrashReport.CallStackTree.Frame", lw0Var, 1);
        t75Var.i("symbol", true);
        descriptor = t75Var;
    }

    public final void a(sr1 sr1Var, Object obj) {
        nw0 nw0Var = (nw0) obj;
        nw0Var.getClass();
        String str = nw0Var.a;
        pj6 pj6Var = descriptor;
        io0 io0VarB = sr1Var.b(pj6Var);
        if (io0VarB.e(pj6Var) || str != null) {
            io0VarB.y(pj6Var, 0, g17.a, str);
        }
        io0VarB.a(pj6Var);
    }

    public final ek3[] b() {
        return new ek3[]{vl8.r(g17.a)};
    }

    public final Object c(d61 d61Var) {
        pj6 pj6Var = descriptor;
        ho0 ho0VarB = d61Var.b(pj6Var);
        boolean z = true;
        int i = 0;
        String str = null;
        while (z) {
            int iH = ho0VarB.h(pj6Var);
            if (iH == -1) {
                z = false;
            } else {
                if (iH != 0) {
                    x61.c(iH);
                    return null;
                }
                str = (String) ho0VarB.v(pj6Var, 0, g17.a, str);
                i = 1;
            }
        }
        ho0VarB.a(pj6Var);
        return new nw0(i, str);
    }

    public final pj6 d() {
        return descriptor;
    }
}
