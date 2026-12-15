package defpackage;

import expo.modules.notifications.service.NotificationsService;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class fw0 implements zl2 {
    public static final fw0 a;
    private static final pj6 descriptor;

    static {
        fw0 fw0Var = new fw0();
        a = fw0Var;
        t75 t75Var = new t75("expo.modules.appmetrics.crashreporting.CrashReport", fw0Var, 7);
        t75Var.i("signal", true);
        t75Var.i("terminationReason", true);
        t75Var.i("exceptionReason", true);
        t75Var.i("callStackTree", true);
        t75Var.i("appVersion", false);
        t75Var.i("timestampBegin", false);
        t75Var.i("ingestedAt", false);
        descriptor = t75Var;
    }

    public final void a(sr1 sr1Var, Object obj) {
        qw0 qw0Var = (qw0) obj;
        qw0Var.getClass();
        ow0 ow0Var = qw0Var.d;
        String str = qw0Var.c;
        String str2 = qw0Var.b;
        Integer num = qw0Var.a;
        pj6 pj6Var = descriptor;
        io0 io0VarB = sr1Var.b(pj6Var);
        if (io0VarB.e(pj6Var) || num != null) {
            io0VarB.y(pj6Var, 0, m63.a, num);
        }
        if (io0VarB.e(pj6Var) || str2 != null) {
            io0VarB.y(pj6Var, 1, g17.a, str2);
        }
        if (io0VarB.e(pj6Var) || str != null) {
            io0VarB.y(pj6Var, 2, g17.a, str);
        }
        if (io0VarB.e(pj6Var) || ow0Var != null) {
            io0VarB.y(pj6Var, 3, gw0.a, ow0Var);
        }
        io0VarB.v(pj6Var, 4, qw0Var.e);
        io0VarB.v(pj6Var, 5, qw0Var.f);
        io0VarB.v(pj6Var, 6, qw0Var.g);
        io0VarB.a(pj6Var);
    }

    public final ek3[] b() {
        ek3 ek3VarR = vl8.r(m63.a);
        g17 g17Var = g17.a;
        return new ek3[]{ek3VarR, vl8.r(g17Var), vl8.r(g17Var), vl8.r(gw0.a), g17Var, g17Var, g17Var};
    }

    public final Object c(d61 d61Var) {
        pj6 pj6Var = descriptor;
        ho0 ho0VarB = d61Var.b(pj6Var);
        boolean z = true;
        int i = 0;
        Integer num = null;
        String str = null;
        String str2 = null;
        ow0 ow0Var = null;
        String strM = null;
        String strM2 = null;
        String strM3 = null;
        while (z) {
            int iH = ho0VarB.h(pj6Var);
            switch (iH) {
                case -1:
                    z = false;
                    break;
                case NotificationsService.SUCCESS_CODE /* 0 */:
                    num = (Integer) ho0VarB.v(pj6Var, 0, m63.a, num);
                    i |= 1;
                    break;
                case NotificationsService.ERROR_CODE /* 1 */:
                    str = (String) ho0VarB.v(pj6Var, 1, g17.a, str);
                    i |= 2;
                    break;
                case 2:
                    str2 = (String) ho0VarB.v(pj6Var, 2, g17.a, str2);
                    i |= 4;
                    break;
                case 3:
                    ow0Var = (ow0) ho0VarB.v(pj6Var, 3, gw0.a, ow0Var);
                    i |= 8;
                    break;
                case 4:
                    strM = ho0VarB.m(pj6Var, 4);
                    i |= 16;
                    break;
                case 5:
                    strM2 = ho0VarB.m(pj6Var, 5);
                    i |= 32;
                    break;
                case 6:
                    strM3 = ho0VarB.m(pj6Var, 6);
                    i |= 64;
                    break;
                default:
                    x61.c(iH);
                    return null;
            }
        }
        ho0VarB.a(pj6Var);
        return new qw0(i, num, str, str2, ow0Var, strM, strM2, strM3);
    }

    public final pj6 d() {
        return descriptor;
    }
}
