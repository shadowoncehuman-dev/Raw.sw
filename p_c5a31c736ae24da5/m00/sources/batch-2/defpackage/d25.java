package defpackage;

import java.util.List;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class d25 implements zl2 {
    public static final d25 a;
    private static final pj6 descriptor;

    static {
        d25 d25Var = new d25();
        a = d25Var;
        t75 t75Var = new t75("expo.modules.appmetrics.crashreporting.PendingJvmCrashPayload", d25Var, 7);
        t75Var.i("sessionId", true);
        t75Var.i("pid", false);
        t75Var.i("crashedAtMillis", false);
        t75Var.i("exceptionClass", false);
        t75Var.i("composedMessage", false);
        t75Var.i("threadName", true);
        t75Var.i("stackFrames", false);
        descriptor = t75Var;
    }

    public final void a(sr1 sr1Var, Object obj) {
        f25 f25Var = (f25) obj;
        f25Var.getClass();
        String str = f25Var.a;
        pj6 pj6Var = descriptor;
        io0 io0VarB = sr1Var.b(pj6Var);
        Lazy[] lazyArr = f25.h;
        if (io0VarB.e(pj6Var) || str != null) {
            io0VarB.y(pj6Var, 0, g17.a, str);
        }
        int i = f25Var.b;
        String str2 = f25Var.f;
        io0VarB.u(1, i, pj6Var);
        io0VarB.i(pj6Var, 2, f25Var.c);
        io0VarB.v(pj6Var, 3, f25Var.d);
        io0VarB.v(pj6Var, 4, f25Var.e);
        if (io0VarB.e(pj6Var) || str2 != null) {
            io0VarB.y(pj6Var, 5, g17.a, str2);
        }
        io0VarB.n(pj6Var, 6, (ek3) lazyArr[6].getValue(), f25Var.g);
        io0VarB.a(pj6Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final ek3[] b() {
        Lazy[] lazyArr = f25.h;
        g17 g17Var = g17.a;
        return new ek3[]{vl8.r(g17Var), m63.a, jy3.a, g17Var, g17Var, vl8.r(g17Var), lazyArr[6].getValue()};
    }

    public final Object c(d61 d61Var) {
        pj6 pj6Var = descriptor;
        ho0 ho0VarB = d61Var.b(pj6Var);
        Lazy[] lazyArr = f25.h;
        Object obj = null;
        List list = null;
        String str = null;
        String strM = null;
        String strM2 = null;
        long jB = 0;
        int i = 0;
        int iR = 0;
        boolean z = true;
        String str2 = null;
        while (z) {
            int iH = ho0VarB.h(pj6Var);
            switch (iH) {
                case -1:
                    z = false;
                    break;
                case 0:
                    str = (String) ho0VarB.v(pj6Var, 0, g17.a, str);
                    i |= 1;
                    break;
                case 1:
                    iR = ho0VarB.r(pj6Var, 1);
                    i |= 2;
                    break;
                case 2:
                    jB = ho0VarB.B(pj6Var, 2);
                    i |= 4;
                    break;
                case 3:
                    strM = ho0VarB.m(pj6Var, 3);
                    i |= 8;
                    break;
                case 4:
                    strM2 = ho0VarB.m(pj6Var, 4);
                    i |= 16;
                    break;
                case 5:
                    str2 = (String) ho0VarB.v(pj6Var, 5, g17.a, str2);
                    i |= 32;
                    break;
                case 6:
                    list = (List) ho0VarB.q(pj6Var, 6, (ek3) lazyArr[6].getValue(), list);
                    i |= 64;
                    break;
                default:
                    x61.c(iH);
                    return obj;
            }
            obj = null;
        }
        ho0VarB.a(pj6Var);
        return new f25(i, str, iR, jB, strM, strM2, str2, list);
    }

    public final pj6 d() {
        return descriptor;
    }
}
