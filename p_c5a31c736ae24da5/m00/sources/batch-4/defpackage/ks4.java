package defpackage;

import java.util.List;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class ks4 implements zl2 {
    public static final ks4 a;
    private static final pj6 descriptor;

    static {
        ks4 ks4Var = new ks4();
        a = ks4Var;
        t75 t75Var = new t75("expo.modules.observe.OTLogRecord", ks4Var, 7);
        t75Var.i("timeUnixNano", false);
        t75Var.i("observedTimeUnixNano", false);
        t75Var.i("severityNumber", false);
        t75Var.i("severityText", false);
        t75Var.i("body", false);
        t75Var.i("attributes", false);
        t75Var.i("droppedAttributesCount", true);
        descriptor = t75Var;
    }

    public final void a(sr1 sr1Var, Object obj) {
        ms4 ms4Var = (ms4) obj;
        ms4Var.getClass();
        pj6 pj6Var = descriptor;
        io0 io0VarB = sr1Var.b(pj6Var);
        Lazy[] lazyArr = ms4.h;
        long j = ms4Var.a;
        Integer num = ms4Var.g;
        io0VarB.i(pj6Var, 0, j);
        io0VarB.i(pj6Var, 1, ms4Var.b);
        io0VarB.u(2, ms4Var.c, pj6Var);
        io0VarB.v(pj6Var, 3, ms4Var.d);
        io0VarB.n(pj6Var, 4, gu4.a, ms4Var.e);
        io0VarB.n(pj6Var, 5, (ek3) lazyArr[5].getValue(), ms4Var.f);
        if (io0VarB.e(pj6Var) || num != null) {
            io0VarB.y(pj6Var, 6, m63.a, num);
        }
        io0VarB.a(pj6Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final ek3[] b() {
        Lazy[] lazyArr = ms4.h;
        jy3 jy3Var = jy3.a;
        m63 m63Var = m63.a;
        return new ek3[]{jy3Var, jy3Var, m63Var, g17.a, gu4.a, lazyArr[5].getValue(), vl8.r(m63Var)};
    }

    public final Object c(d61 d61Var) {
        pj6 pj6Var = descriptor;
        ho0 ho0VarB = d61Var.b(pj6Var);
        Lazy[] lazyArr = ms4.h;
        long jB = 0;
        long jB2 = 0;
        boolean z = true;
        iu4 iu4Var = null;
        Integer num = null;
        List list = null;
        int i = 0;
        int iR = 0;
        String strM = null;
        while (z) {
            int iH = ho0VarB.h(pj6Var);
            switch (iH) {
                case -1:
                    z = false;
                    break;
                case 0:
                    jB = ho0VarB.B(pj6Var, 0);
                    i |= 1;
                    break;
                case 1:
                    jB2 = ho0VarB.B(pj6Var, 1);
                    i |= 2;
                    break;
                case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                    iR = ho0VarB.r(pj6Var, 2);
                    i |= 4;
                    break;
                case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                    strM = ho0VarB.m(pj6Var, 3);
                    i |= 8;
                    break;
                case ma5.LONG_FIELD_NUMBER /* 4 */:
                    iu4Var = (iu4) ho0VarB.q(pj6Var, 4, gu4.a, iu4Var);
                    i |= 16;
                    break;
                case ma5.STRING_FIELD_NUMBER /* 5 */:
                    list = (List) ho0VarB.q(pj6Var, 5, (ek3) lazyArr[5].getValue(), list);
                    i |= 32;
                    break;
                case ma5.STRING_SET_FIELD_NUMBER /* 6 */:
                    num = (Integer) ho0VarB.v(pj6Var, 6, m63.a, num);
                    i |= 64;
                    break;
                default:
                    x61.c(iH);
                    return null;
            }
        }
        ho0VarB.a(pj6Var);
        return new ms4(i, jB, jB2, iR, strM, iu4Var, list, num);
    }

    public final pj6 d() {
        return descriptor;
    }
}
