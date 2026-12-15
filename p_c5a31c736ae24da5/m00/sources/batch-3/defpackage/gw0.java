package defpackage;

import java.util.List;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class gw0 implements zl2 {
    public static final gw0 a;
    private static final pj6 descriptor;

    static {
        gw0 gw0Var = new gw0();
        a = gw0Var;
        t75 t75Var = new t75("expo.modules.appmetrics.crashreporting.CrashReport.CallStackTree", gw0Var, 1);
        t75Var.i("callStacks", true);
        descriptor = t75Var;
    }

    public final void a(sr1 sr1Var, Object obj) {
        ow0 ow0Var = (ow0) obj;
        ow0Var.getClass();
        List list = ow0Var.a;
        pj6 pj6Var = descriptor;
        io0 io0VarB = sr1Var.b(pj6Var);
        Lazy[] lazyArr = ow0.b;
        if (io0VarB.e(pj6Var) || list != null) {
            io0VarB.y(pj6Var, 0, (ek3) lazyArr[0].getValue(), list);
        }
        io0VarB.a(pj6Var);
    }

    public final ek3[] b() {
        return new ek3[]{vl8.r((ek3) ow0.b[0].getValue())};
    }

    public final Object c(d61 d61Var) {
        pj6 pj6Var = descriptor;
        ho0 ho0VarB = d61Var.b(pj6Var);
        Lazy[] lazyArr = ow0.b;
        boolean z = true;
        int i = 0;
        List list = null;
        while (z) {
            int iH = ho0VarB.h(pj6Var);
            if (iH == -1) {
                z = false;
            } else {
                if (iH != 0) {
                    x61.c(iH);
                    return null;
                }
                list = (List) ho0VarB.v(pj6Var, 0, (ek3) lazyArr[0].getValue(), list);
                i = 1;
            }
        }
        ho0VarB.a(pj6Var);
        return new ow0(i, list);
    }

    public final pj6 d() {
        return descriptor;
    }
}
