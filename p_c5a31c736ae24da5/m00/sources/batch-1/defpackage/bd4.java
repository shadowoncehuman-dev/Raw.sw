package defpackage;

import java.util.Map;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class bd4 implements zl2 {
    public static final bd4 a;
    private static final pj6 descriptor;

    static {
        bd4 bd4Var = new bd4();
        a = bd4Var;
        t75 t75Var = new t75("expo.modules.observe.Metadata.AppUpdatesInfo", bd4Var, 3);
        t75Var.i("updateId", false);
        t75Var.i("runtimeVersion", false);
        t75Var.i("requestHeaders", false);
        descriptor = t75Var;
    }

    public final void a(sr1 sr1Var, Object obj) {
        dd4 dd4Var = (dd4) obj;
        dd4Var.getClass();
        pj6 pj6Var = descriptor;
        io0 io0VarB = sr1Var.b(pj6Var);
        Lazy[] lazyArr = dd4.d;
        g17 g17Var = g17.a;
        io0VarB.y(pj6Var, 0, g17Var, dd4Var.a);
        io0VarB.y(pj6Var, 1, g17Var, dd4Var.b);
        io0VarB.y(pj6Var, 2, (ek3) lazyArr[2].getValue(), dd4Var.c);
        io0VarB.a(pj6Var);
    }

    public final ek3[] b() {
        Lazy[] lazyArr = dd4.d;
        g17 g17Var = g17.a;
        return new ek3[]{vl8.r(g17Var), vl8.r(g17Var), vl8.r((ek3) lazyArr[2].getValue())};
    }

    public final Object c(d61 d61Var) {
        pj6 pj6Var = descriptor;
        ho0 ho0VarB = d61Var.b(pj6Var);
        Lazy[] lazyArr = dd4.d;
        boolean z = true;
        int i = 0;
        String str = null;
        String str2 = null;
        Map map = null;
        while (z) {
            int iH = ho0VarB.h(pj6Var);
            if (iH == -1) {
                z = false;
            } else if (iH == 0) {
                str = (String) ho0VarB.v(pj6Var, 0, g17.a, str);
                i |= 1;
            } else if (iH == 1) {
                str2 = (String) ho0VarB.v(pj6Var, 1, g17.a, str2);
                i |= 2;
            } else {
                if (iH != 2) {
                    x61.c(iH);
                    return null;
                }
                map = (Map) ho0VarB.v(pj6Var, 2, (ek3) lazyArr[2].getValue(), map);
                i |= 4;
            }
        }
        ho0VarB.a(pj6Var);
        return new dd4(i, str, str2, map);
    }

    public final pj6 d() {
        return descriptor;
    }
}
