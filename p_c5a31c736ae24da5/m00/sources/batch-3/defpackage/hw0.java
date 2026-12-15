package defpackage;

import java.util.List;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class hw0 implements zl2 {
    public static final hw0 a;
    private static final pj6 descriptor;

    static {
        hw0 hw0Var = new hw0();
        a = hw0Var;
        t75 t75Var = new t75("expo.modules.appmetrics.crashreporting.CrashReport.CallStackTree.CallStack", hw0Var, 2);
        t75Var.i("threadAttributed", true);
        t75Var.i("callStackRootFrames", true);
        descriptor = t75Var;
    }

    public final void a(sr1 sr1Var, Object obj) {
        jw0 jw0Var = (jw0) obj;
        jw0Var.getClass();
        List list = jw0Var.b;
        Boolean bool = jw0Var.a;
        pj6 pj6Var = descriptor;
        io0 io0VarB = sr1Var.b(pj6Var);
        Lazy[] lazyArr = jw0.c;
        if (io0VarB.e(pj6Var) || bool != null) {
            io0VarB.y(pj6Var, 0, n30.a, bool);
        }
        if (io0VarB.e(pj6Var) || list != null) {
            io0VarB.y(pj6Var, 1, (ek3) lazyArr[1].getValue(), list);
        }
        io0VarB.a(pj6Var);
    }

    public final ek3[] b() {
        return new ek3[]{vl8.r(n30.a), vl8.r((ek3) jw0.c[1].getValue())};
    }

    public final Object c(d61 d61Var) {
        pj6 pj6Var = descriptor;
        ho0 ho0VarB = d61Var.b(pj6Var);
        Lazy[] lazyArr = jw0.c;
        boolean z = true;
        int i = 0;
        Boolean bool = null;
        List list = null;
        while (z) {
            int iH = ho0VarB.h(pj6Var);
            if (iH == -1) {
                z = false;
            } else if (iH == 0) {
                bool = (Boolean) ho0VarB.v(pj6Var, 0, n30.a, bool);
                i |= 1;
            } else {
                if (iH != 1) {
                    x61.c(iH);
                    return null;
                }
                list = (List) ho0VarB.v(pj6Var, 1, (ek3) lazyArr[1].getValue(), list);
                i |= 2;
            }
        }
        ho0VarB.a(pj6Var);
        return new jw0(i, bool, list);
    }

    public final pj6 d() {
        return descriptor;
    }
}
