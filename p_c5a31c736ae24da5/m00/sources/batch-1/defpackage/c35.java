package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class c35 implements zl2 {
    public static final c35 a;
    private static final pj6 descriptor;

    static {
        c35 c35Var = new c35();
        a = c35Var;
        t75 t75Var = new t75("expo.modules.observe.PersistedConfig", c35Var, 3);
        t75Var.i("dispatchingEnabled", true);
        t75Var.i("dispatchInDebug", true);
        t75Var.i("sampleRate", true);
        descriptor = t75Var;
    }

    public final void a(sr1 sr1Var, Object obj) {
        e35 e35Var = (e35) obj;
        e35Var.getClass();
        Double d = e35Var.c;
        Boolean bool = e35Var.b;
        Boolean bool2 = e35Var.a;
        pj6 pj6Var = descriptor;
        io0 io0VarB = sr1Var.b(pj6Var);
        if (io0VarB.e(pj6Var) || bool2 != null) {
            io0VarB.y(pj6Var, 0, n30.a, bool2);
        }
        if (io0VarB.e(pj6Var) || bool != null) {
            io0VarB.y(pj6Var, 1, n30.a, bool);
        }
        if (io0VarB.e(pj6Var) || d != null) {
            io0VarB.y(pj6Var, 2, dl1.a, d);
        }
        io0VarB.a(pj6Var);
    }

    public final ek3[] b() {
        n30 n30Var = n30.a;
        return new ek3[]{vl8.r(n30Var), vl8.r(n30Var), vl8.r(dl1.a)};
    }

    public final Object c(d61 d61Var) {
        pj6 pj6Var = descriptor;
        ho0 ho0VarB = d61Var.b(pj6Var);
        boolean z = true;
        int i = 0;
        Boolean bool = null;
        Boolean bool2 = null;
        Double d = null;
        while (z) {
            int iH = ho0VarB.h(pj6Var);
            if (iH == -1) {
                z = false;
            } else if (iH == 0) {
                bool = (Boolean) ho0VarB.v(pj6Var, 0, n30.a, bool);
                i |= 1;
            } else if (iH == 1) {
                bool2 = (Boolean) ho0VarB.v(pj6Var, 1, n30.a, bool2);
                i |= 2;
            } else {
                if (iH != 2) {
                    x61.c(iH);
                    return null;
                }
                d = (Double) ho0VarB.v(pj6Var, 2, dl1.a, d);
                i |= 4;
            }
        }
        ho0VarB.a(pj6Var);
        return new e35(i, bool, bool2, d);
    }

    public final pj6 d() {
        return descriptor;
    }
}
