package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class ws4 implements zl2 {
    public static final ws4 a;
    private static final pj6 descriptor;

    static {
        ws4 ws4Var = new ws4();
        a = ws4Var;
        t75 t75Var = new t75("expo.modules.observe.OTPartialSuccess", ws4Var, 4);
        t75Var.i("rejectedDataPoints", true);
        t75Var.i("rejectedLogRecords", true);
        t75Var.i("rejectedSpans", true);
        t75Var.i("errorMessage", true);
        descriptor = t75Var;
    }

    public final void a(sr1 sr1Var, Object obj) {
        ys4 ys4Var = (ys4) obj;
        ys4Var.getClass();
        String str = ys4Var.d;
        Integer num = ys4Var.c;
        Integer num2 = ys4Var.b;
        Integer num3 = ys4Var.a;
        pj6 pj6Var = descriptor;
        io0 io0VarB = sr1Var.b(pj6Var);
        if (io0VarB.e(pj6Var) || num3 != null) {
            io0VarB.y(pj6Var, 0, m63.a, num3);
        }
        if (io0VarB.e(pj6Var) || num2 != null) {
            io0VarB.y(pj6Var, 1, m63.a, num2);
        }
        if (io0VarB.e(pj6Var) || num != null) {
            io0VarB.y(pj6Var, 2, m63.a, num);
        }
        if (io0VarB.e(pj6Var) || str != null) {
            io0VarB.y(pj6Var, 3, g17.a, str);
        }
        io0VarB.a(pj6Var);
    }

    public final ek3[] b() {
        m63 m63Var = m63.a;
        return new ek3[]{vl8.r(m63Var), vl8.r(m63Var), vl8.r(m63Var), vl8.r(g17.a)};
    }

    public final Object c(d61 d61Var) {
        pj6 pj6Var = descriptor;
        ho0 ho0VarB = d61Var.b(pj6Var);
        boolean z = true;
        int i = 0;
        Integer num = null;
        Integer num2 = null;
        Integer num3 = null;
        String str = null;
        while (z) {
            int iH = ho0VarB.h(pj6Var);
            if (iH == -1) {
                z = false;
            } else if (iH == 0) {
                num = (Integer) ho0VarB.v(pj6Var, 0, m63.a, num);
                i |= 1;
            } else if (iH == 1) {
                num2 = (Integer) ho0VarB.v(pj6Var, 1, m63.a, num2);
                i |= 2;
            } else if (iH == 2) {
                num3 = (Integer) ho0VarB.v(pj6Var, 2, m63.a, num3);
                i |= 4;
            } else {
                if (iH != 3) {
                    x61.c(iH);
                    return null;
                }
                str = (String) ho0VarB.v(pj6Var, 3, g17.a, str);
                i |= 8;
            }
        }
        ho0VarB.a(pj6Var);
        return new ys4(i, num, num2, num3, str);
    }

    public final pj6 d() {
        return descriptor;
    }
}
