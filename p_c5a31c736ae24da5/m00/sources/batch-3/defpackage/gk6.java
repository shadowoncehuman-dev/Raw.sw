package defpackage;

import expo.modules.notifications.service.NotificationsService;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class gk6 implements zl2 {
    public static final gk6 a;
    private static final pj6 descriptor;

    static {
        gk6 gk6Var = new gk6();
        a = gk6Var;
        t75 t75Var = new t75("expo.modules.appmetrics.storage.Session", gk6Var, 21);
        t75Var.i("id", false);
        t75Var.i("startTimestamp", false);
        t75Var.i("endTimestamp", true);
        t75Var.i("isActive", true);
        t75Var.i("environment", true);
        t75Var.i("appName", true);
        t75Var.i("appIdentifier", true);
        t75Var.i("appVersion", true);
        t75Var.i("appBuildNumber", true);
        t75Var.i("appUpdateId", true);
        t75Var.i("appUpdateRuntimeVersion", true);
        t75Var.i("appUpdateRequestHeaders", true);
        t75Var.i("appEasBuildId", true);
        t75Var.i("deviceOs", true);
        t75Var.i("deviceOsVersion", true);
        t75Var.i("deviceModel", true);
        t75Var.i("deviceName", true);
        t75Var.i("expoSdkVersion", true);
        t75Var.i("reactNativeVersion", true);
        t75Var.i("clientVersion", true);
        t75Var.i("languageTag", true);
        descriptor = t75Var;
    }

    public final void a(sr1 sr1Var, Object obj) {
        ik6 ik6Var = (ik6) obj;
        ik6Var.getClass();
        String str = ik6Var.u;
        String str2 = ik6Var.t;
        String str3 = ik6Var.s;
        String str4 = ik6Var.r;
        String str5 = ik6Var.q;
        String str6 = ik6Var.p;
        String str7 = ik6Var.o;
        String str8 = ik6Var.n;
        String str9 = ik6Var.m;
        pj6 pj6Var = descriptor;
        io0 io0VarB = sr1Var.b(pj6Var);
        String str10 = ik6Var.a;
        String str11 = ik6Var.l;
        String str12 = ik6Var.k;
        String str13 = ik6Var.j;
        String str14 = ik6Var.i;
        String str15 = ik6Var.h;
        String str16 = ik6Var.g;
        String str17 = ik6Var.f;
        String str18 = ik6Var.e;
        boolean z = ik6Var.d;
        String str19 = ik6Var.c;
        io0VarB.v(pj6Var, 0, str10);
        io0VarB.v(pj6Var, 1, ik6Var.b);
        if (io0VarB.e(pj6Var) || str19 != null) {
            io0VarB.y(pj6Var, 2, g17.a, str19);
        }
        if (io0VarB.e(pj6Var) || !z) {
            io0VarB.m(pj6Var, 3, z);
        }
        if (io0VarB.e(pj6Var) || str18 != null) {
            io0VarB.y(pj6Var, 4, g17.a, str18);
        }
        if (io0VarB.e(pj6Var) || str17 != null) {
            io0VarB.y(pj6Var, 5, g17.a, str17);
        }
        if (io0VarB.e(pj6Var) || str16 != null) {
            io0VarB.y(pj6Var, 6, g17.a, str16);
        }
        if (io0VarB.e(pj6Var) || str15 != null) {
            io0VarB.y(pj6Var, 7, g17.a, str15);
        }
        if (io0VarB.e(pj6Var) || str14 != null) {
            io0VarB.y(pj6Var, 8, g17.a, str14);
        }
        if (io0VarB.e(pj6Var) || str13 != null) {
            io0VarB.y(pj6Var, 9, g17.a, str13);
        }
        if (io0VarB.e(pj6Var) || str12 != null) {
            io0VarB.y(pj6Var, 10, g17.a, str12);
        }
        if (io0VarB.e(pj6Var) || str11 != null) {
            io0VarB.y(pj6Var, 11, g17.a, str11);
        }
        if (io0VarB.e(pj6Var) || str9 != null) {
            io0VarB.y(pj6Var, 12, g17.a, str9);
        }
        if (io0VarB.e(pj6Var) || str8 != null) {
            io0VarB.y(pj6Var, 13, g17.a, str8);
        }
        if (io0VarB.e(pj6Var) || str7 != null) {
            io0VarB.y(pj6Var, 14, g17.a, str7);
        }
        if (io0VarB.e(pj6Var) || str6 != null) {
            io0VarB.y(pj6Var, 15, g17.a, str6);
        }
        if (io0VarB.e(pj6Var) || str5 != null) {
            io0VarB.y(pj6Var, 16, g17.a, str5);
        }
        if (io0VarB.e(pj6Var) || str4 != null) {
            io0VarB.y(pj6Var, 17, g17.a, str4);
        }
        if (io0VarB.e(pj6Var) || str3 != null) {
            io0VarB.y(pj6Var, 18, g17.a, str3);
        }
        if (io0VarB.e(pj6Var) || str2 != null) {
            io0VarB.y(pj6Var, 19, g17.a, str2);
        }
        if (io0VarB.e(pj6Var) || str != null) {
            io0VarB.y(pj6Var, 20, g17.a, str);
        }
        io0VarB.a(pj6Var);
    }

    public final ek3[] b() {
        g17 g17Var = g17.a;
        return new ek3[]{g17Var, g17Var, vl8.r(g17Var), n30.a, vl8.r(g17Var), vl8.r(g17Var), vl8.r(g17Var), vl8.r(g17Var), vl8.r(g17Var), vl8.r(g17Var), vl8.r(g17Var), vl8.r(g17Var), vl8.r(g17Var), vl8.r(g17Var), vl8.r(g17Var), vl8.r(g17Var), vl8.r(g17Var), vl8.r(g17Var), vl8.r(g17Var), vl8.r(g17Var), vl8.r(g17Var)};
    }

    public final Object c(d61 d61Var) {
        int i;
        pj6 pj6Var = descriptor;
        ho0 ho0VarB = d61Var.b(pj6Var);
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        int i2 = 0;
        String str6 = null;
        String str7 = null;
        String str8 = null;
        String str9 = null;
        String str10 = null;
        String str11 = null;
        String str12 = null;
        String str13 = null;
        boolean z = true;
        String strM = null;
        String strM2 = null;
        boolean zW = false;
        String str14 = null;
        String str15 = null;
        String str16 = null;
        String str17 = null;
        String str18 = null;
        while (z) {
            int iH = ho0VarB.h(pj6Var);
            switch (iH) {
                case -1:
                    z = false;
                    str5 = str5;
                    str = str;
                    break;
                case NotificationsService.SUCCESS_CODE /* 0 */:
                    strM = ho0VarB.m(pj6Var, 0);
                    i2 |= 1;
                    str5 = str5;
                    str3 = str3;
                    str = str;
                    break;
                case NotificationsService.ERROR_CODE /* 1 */:
                    str = str;
                    str3 = str3;
                    strM2 = ho0VarB.m(pj6Var, 1);
                    i2 |= 2;
                    str3 = str3;
                    str = str;
                    break;
                case 2:
                    str14 = (String) ho0VarB.v(pj6Var, 2, g17.a, str14);
                    i2 |= 4;
                    str5 = str5;
                    str3 = str3;
                    str = str;
                    break;
                case 3:
                    str = str;
                    str3 = str3;
                    zW = ho0VarB.w(pj6Var, 3);
                    i2 |= 8;
                    str3 = str3;
                    str = str;
                    break;
                case 4:
                    str15 = (String) ho0VarB.v(pj6Var, 4, g17.a, str15);
                    i2 |= 16;
                    str5 = str5;
                    str3 = str3;
                    str = str;
                    break;
                case 5:
                    str16 = (String) ho0VarB.v(pj6Var, 5, g17.a, str16);
                    i2 |= 32;
                    str5 = str5;
                    str3 = str3;
                    str = str;
                    break;
                case 6:
                    str17 = (String) ho0VarB.v(pj6Var, 6, g17.a, str17);
                    i2 |= 64;
                    str5 = str5;
                    str3 = str3;
                    str = str;
                    break;
                case 7:
                    str18 = (String) ho0VarB.v(pj6Var, 7, g17.a, str18);
                    i2 |= 128;
                    str5 = str5;
                    str3 = str3;
                    str = str;
                    break;
                case 8:
                    str = str;
                    str3 = str3;
                    str5 = (String) ho0VarB.v(pj6Var, 8, g17.a, str5);
                    i2 |= 256;
                    str3 = str3;
                    str = str;
                    break;
                case 9:
                    str3 = (String) ho0VarB.v(pj6Var, 9, g17.a, str3);
                    i2 |= 512;
                    str5 = str5;
                    str = str;
                    break;
                case 10:
                    str3 = str3;
                    str5 = str5;
                    str2 = (String) ho0VarB.v(pj6Var, 10, g17.a, str2);
                    i2 |= 1024;
                    str5 = str5;
                    str3 = str3;
                    break;
                case 11:
                    str3 = str3;
                    str5 = str5;
                    str = (String) ho0VarB.v(pj6Var, 11, g17.a, str);
                    i2 |= 2048;
                    str5 = str5;
                    str3 = str3;
                    break;
                case 12:
                    str3 = str3;
                    str5 = str5;
                    str4 = (String) ho0VarB.v(pj6Var, 12, g17.a, str4);
                    i2 |= 4096;
                    str5 = str5;
                    str3 = str3;
                    break;
                case 13:
                    str3 = str3;
                    str5 = str5;
                    str6 = (String) ho0VarB.v(pj6Var, 13, g17.a, str6);
                    i2 |= 8192;
                    str5 = str5;
                    str3 = str3;
                    break;
                case 14:
                    str3 = str3;
                    str5 = str5;
                    str7 = (String) ho0VarB.v(pj6Var, 14, g17.a, str7);
                    i2 |= 16384;
                    str5 = str5;
                    str3 = str3;
                    break;
                case 15:
                    str9 = (String) ho0VarB.v(pj6Var, 15, g17.a, str9);
                    i = 32768;
                    i2 |= i;
                    str5 = str5;
                    str3 = str3;
                    break;
                case 16:
                    str8 = (String) ho0VarB.v(pj6Var, 16, g17.a, str8);
                    i = 65536;
                    i2 |= i;
                    str5 = str5;
                    str3 = str3;
                    break;
                case 17:
                    str10 = (String) ho0VarB.v(pj6Var, 17, g17.a, str10);
                    i = 131072;
                    i2 |= i;
                    str5 = str5;
                    str3 = str3;
                    break;
                case 18:
                    str11 = (String) ho0VarB.v(pj6Var, 18, g17.a, str11);
                    i = 262144;
                    i2 |= i;
                    str5 = str5;
                    str3 = str3;
                    break;
                case 19:
                    str12 = (String) ho0VarB.v(pj6Var, 19, g17.a, str12);
                    i = 524288;
                    i2 |= i;
                    str5 = str5;
                    str3 = str3;
                    break;
                case 20:
                    str13 = (String) ho0VarB.v(pj6Var, 20, g17.a, str13);
                    i = 1048576;
                    i2 |= i;
                    str5 = str5;
                    str3 = str3;
                    break;
                default:
                    x61.c(iH);
                    return null;
            }
        }
        String str19 = str;
        String str20 = str5;
        String str21 = str14;
        ho0VarB.a(pj6Var);
        String str22 = str11;
        return new ik6(i2, strM, strM2, str21, zW, str15, str16, str17, str18, str20, str3, str2, str19, str4, str6, str7, str9, str8, str10, str22, str12, str13);
    }

    public final pj6 d() {
        return descriptor;
    }
}
