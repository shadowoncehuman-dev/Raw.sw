package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class gu4 implements zl2 {
    public static final gu4 a;
    private static final pj6 descriptor;

    static {
        gu4 gu4Var = new gu4();
        a = gu4Var;
        t75 t75Var = new t75("expo.modules.observe.OTStringValue", gu4Var, 1);
        t75Var.i("stringValue", false);
        descriptor = t75Var;
    }

    public final void a(sr1 sr1Var, Object obj) {
        iu4 iu4Var = (iu4) obj;
        iu4Var.getClass();
        pj6 pj6Var = descriptor;
        io0 io0VarB = sr1Var.b(pj6Var);
        io0VarB.v(pj6Var, 0, iu4Var.a);
        io0VarB.a(pj6Var);
    }

    public final ek3[] b() {
        return new ek3[]{g17.a};
    }

    public final Object c(d61 d61Var) {
        pj6 pj6Var = descriptor;
        ho0 ho0VarB = d61Var.b(pj6Var);
        boolean z = true;
        int i = 0;
        String strM = null;
        while (z) {
            int iH = ho0VarB.h(pj6Var);
            if (iH == -1) {
                z = false;
            } else {
                if (iH != 0) {
                    x61.c(iH);
                    return null;
                }
                strM = ho0VarB.m(pj6Var, 0);
                i = 1;
            }
        }
        ho0VarB.a(pj6Var);
        return new iu4(i, strM);
    }

    public final pj6 d() {
        return descriptor;
    }
}
