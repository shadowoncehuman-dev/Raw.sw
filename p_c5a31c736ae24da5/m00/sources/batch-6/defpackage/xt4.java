package defpackage;

import java.util.List;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class xt4 implements zl2 {
    public static final xt4 a;
    private static final pj6 descriptor;

    static {
        xt4 xt4Var = new xt4();
        a = xt4Var;
        t75 t75Var = new t75("expo.modules.observe.OTSpan", xt4Var, 11);
        t75Var.i("traceId", false);
        t75Var.i("spanId", false);
        t75Var.i("parentSpanId", true);
        t75Var.i("name", false);
        t75Var.i("kind", false);
        t75Var.i("startTimeUnixNano", false);
        t75Var.i("endTimeUnixNano", false);
        t75Var.i("attributes", false);
        t75Var.i("events", false);
        t75Var.i("droppedEventsCount", true);
        t75Var.i("status", true);
        descriptor = t75Var;
    }

    public final void a(sr1 sr1Var, Object obj) {
        zt4 zt4Var = (zt4) obj;
        zt4Var.getClass();
        pj6 pj6Var = descriptor;
        io0 io0VarB = sr1Var.b(pj6Var);
        Lazy[] lazyArr = zt4.l;
        String str = zt4Var.a;
        fu4 fu4Var = zt4Var.k;
        int i = zt4Var.j;
        String str2 = zt4Var.c;
        io0VarB.v(pj6Var, 0, str);
        io0VarB.v(pj6Var, 1, zt4Var.b);
        if (io0VarB.e(pj6Var) || str2 != null) {
            io0VarB.y(pj6Var, 2, g17.a, str2);
        }
        io0VarB.v(pj6Var, 3, zt4Var.d);
        io0VarB.u(4, zt4Var.e, pj6Var);
        io0VarB.i(pj6Var, 5, zt4Var.f);
        io0VarB.i(pj6Var, 6, zt4Var.g);
        io0VarB.n(pj6Var, 7, (ek3) lazyArr[7].getValue(), zt4Var.h);
        io0VarB.n(pj6Var, 8, (ek3) lazyArr[8].getValue(), zt4Var.i);
        if (io0VarB.e(pj6Var) || i != 0) {
            io0VarB.u(9, i, pj6Var);
        }
        if (io0VarB.e(pj6Var) || fu4Var != null) {
            io0VarB.y(pj6Var, 10, du4.a, fu4Var);
        }
        io0VarB.a(pj6Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final ek3[] b() {
        Lazy[] lazyArr = zt4.l;
        g17 g17Var = g17.a;
        m63 m63Var = m63.a;
        jy3 jy3Var = jy3.a;
        return new ek3[]{g17Var, g17Var, vl8.r(g17Var), g17Var, m63Var, jy3Var, jy3Var, lazyArr[7].getValue(), lazyArr[8].getValue(), m63Var, vl8.r(du4.a)};
    }

    public final Object c(d61 d61Var) {
        pj6 pj6Var = descriptor;
        ho0 ho0VarB = d61Var.b(pj6Var);
        Lazy[] lazyArr = zt4.l;
        long jB = 0;
        long jB2 = 0;
        fu4 fu4Var = null;
        boolean z = true;
        List list = null;
        List list2 = null;
        int i = 0;
        String strM = null;
        String strM2 = null;
        String str = null;
        String strM3 = null;
        int iR = 0;
        int iR2 = 0;
        while (z) {
            int iH = ho0VarB.h(pj6Var);
            switch (iH) {
                case -1:
                    z = false;
                    break;
                case 0:
                    strM = ho0VarB.m(pj6Var, 0);
                    i |= 1;
                    break;
                case 1:
                    strM2 = ho0VarB.m(pj6Var, 1);
                    i |= 2;
                    break;
                case 2:
                    str = (String) ho0VarB.v(pj6Var, 2, g17.a, str);
                    i |= 4;
                    break;
                case 3:
                    strM3 = ho0VarB.m(pj6Var, 3);
                    i |= 8;
                    break;
                case 4:
                    iR = ho0VarB.r(pj6Var, 4);
                    i |= 16;
                    break;
                case 5:
                    jB = ho0VarB.B(pj6Var, 5);
                    i |= 32;
                    break;
                case 6:
                    jB2 = ho0VarB.B(pj6Var, 6);
                    i |= 64;
                    break;
                case 7:
                    list = (List) ho0VarB.q(pj6Var, 7, (ek3) lazyArr[7].getValue(), list);
                    i |= 128;
                    break;
                case 8:
                    list2 = (List) ho0VarB.q(pj6Var, 8, (ek3) lazyArr[8].getValue(), list2);
                    i |= 256;
                    break;
                case 9:
                    iR2 = ho0VarB.r(pj6Var, 9);
                    i |= 512;
                    break;
                case 10:
                    fu4Var = (fu4) ho0VarB.v(pj6Var, 10, du4.a, fu4Var);
                    i |= 1024;
                    break;
                default:
                    x61.c(iH);
                    return null;
            }
        }
        ho0VarB.a(pj6Var);
        return new zt4(i, strM, strM2, str, strM3, iR, jB, jB2, list, list2, iR2, fu4Var);
    }

    public final pj6 d() {
        return descriptor;
    }
}
