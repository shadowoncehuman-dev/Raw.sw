package defpackage;

import com.facebook.imageutils.JfifUtil;
import com.facebook.imageutils.TiffUtil;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class ad4 implements zl2 {
    public static final ad4 a;
    private static final pj6 descriptor;

    static {
        ad4 ad4Var = new ad4();
        a = ad4Var;
        t75 t75Var = new t75("expo.modules.observe.Metadata", ad4Var, 15);
        t75Var.i("appName", false);
        t75Var.i("appIdentifier", false);
        t75Var.i("appVersion", false);
        t75Var.i("appBuildNumber", false);
        t75Var.i("appEasBuildId", false);
        t75Var.i("appUpdatesInfo", false);
        t75Var.i("languageTag", false);
        t75Var.i("deviceOs", false);
        t75Var.i("deviceOsVersion", false);
        t75Var.i("deviceModel", false);
        t75Var.i("deviceName", false);
        t75Var.i("expoSdkVersion", false);
        t75Var.i("reactNativeVersion", false);
        t75Var.i("clientVersion", false);
        t75Var.i("environment", true);
        descriptor = t75Var;
    }

    public final void a(sr1 sr1Var, Object obj) {
        id4 id4Var = (id4) obj;
        id4Var.getClass();
        pj6 pj6Var = descriptor;
        io0 io0VarB = sr1Var.b(pj6Var);
        g17 g17Var = g17.a;
        String str = id4Var.a;
        String str2 = id4Var.o;
        io0VarB.y(pj6Var, 0, g17Var, str);
        io0VarB.v(pj6Var, 1, id4Var.b);
        io0VarB.y(pj6Var, 2, g17Var, id4Var.c);
        io0VarB.y(pj6Var, 3, g17Var, id4Var.d);
        io0VarB.y(pj6Var, 4, g17Var, id4Var.e);
        io0VarB.y(pj6Var, 5, bd4.a, id4Var.f);
        io0VarB.y(pj6Var, 6, g17Var, id4Var.g);
        io0VarB.y(pj6Var, 7, g17Var, id4Var.h);
        io0VarB.y(pj6Var, 8, g17Var, id4Var.i);
        io0VarB.y(pj6Var, 9, g17Var, id4Var.j);
        io0VarB.y(pj6Var, 10, g17Var, id4Var.k);
        io0VarB.v(pj6Var, 11, id4Var.l);
        io0VarB.v(pj6Var, 12, id4Var.m);
        io0VarB.y(pj6Var, 13, g17Var, id4Var.n);
        if (io0VarB.e(pj6Var) || str2 != null) {
            io0VarB.y(pj6Var, 14, g17Var, str2);
        }
        io0VarB.a(pj6Var);
    }

    public final ek3[] b() {
        g17 g17Var = g17.a;
        return new ek3[]{vl8.r(g17Var), g17Var, vl8.r(g17Var), vl8.r(g17Var), vl8.r(g17Var), vl8.r(bd4.a), vl8.r(g17Var), vl8.r(g17Var), vl8.r(g17Var), vl8.r(g17Var), vl8.r(g17Var), g17Var, g17Var, vl8.r(g17Var), vl8.r(g17Var)};
    }

    public final Object c(d61 d61Var) {
        pj6 pj6Var = descriptor;
        ho0 ho0VarB = d61Var.b(pj6Var);
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        int i = 0;
        String str6 = null;
        String strM = null;
        String str7 = null;
        String str8 = null;
        String str9 = null;
        dd4 dd4Var = null;
        String str10 = null;
        String str11 = null;
        boolean z = true;
        String strM2 = null;
        String strM3 = null;
        while (z) {
            int iH = ho0VarB.h(pj6Var);
            switch (iH) {
                case -1:
                    z = false;
                    str = str;
                    break;
                case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                    str6 = (String) ho0VarB.v(pj6Var, 0, g17.a, str6);
                    i |= 1;
                    strM = strM;
                    str = str;
                    break;
                case 1:
                    str6 = str6;
                    strM = ho0VarB.m(pj6Var, 1);
                    i |= 2;
                    str6 = str6;
                    break;
                case 2:
                    str7 = (String) ho0VarB.v(pj6Var, 2, g17.a, str7);
                    i |= 4;
                    strM = strM;
                    str6 = str6;
                    break;
                case TiffUtil.TIFF_TYPE_SHORT /* 3 */:
                    str8 = (String) ho0VarB.v(pj6Var, 3, g17.a, str8);
                    i |= 8;
                    strM = strM;
                    str6 = str6;
                    break;
                case 4:
                    str9 = (String) ho0VarB.v(pj6Var, 4, g17.a, str9);
                    i |= 16;
                    strM = strM;
                    str6 = str6;
                    break;
                case 5:
                    dd4Var = (dd4) ho0VarB.v(pj6Var, 5, bd4.a, dd4Var);
                    i |= 32;
                    strM = strM;
                    str6 = str6;
                    break;
                case 6:
                    str10 = (String) ho0VarB.v(pj6Var, 6, g17.a, str10);
                    i |= 64;
                    strM = strM;
                    str6 = str6;
                    break;
                case 7:
                    str11 = (String) ho0VarB.v(pj6Var, 7, g17.a, str11);
                    i |= IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT;
                    strM = strM;
                    str6 = str6;
                    break;
                case 8:
                    str5 = (String) ho0VarB.v(pj6Var, 8, g17.a, str5);
                    i |= IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER;
                    strM = strM;
                    str6 = str6;
                    break;
                case 9:
                    str3 = (String) ho0VarB.v(pj6Var, 9, g17.a, str3);
                    i |= IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING;
                    strM = strM;
                    str6 = str6;
                    break;
                case 10:
                    str2 = (String) ho0VarB.v(pj6Var, 10, g17.a, str2);
                    i |= IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET;
                    strM = strM;
                    str6 = str6;
                    break;
                case 11:
                    str6 = str6;
                    strM2 = ho0VarB.m(pj6Var, 11);
                    i |= 2048;
                    str6 = str6;
                    break;
                case 12:
                    str6 = str6;
                    strM3 = ho0VarB.m(pj6Var, 12);
                    i |= 4096;
                    str6 = str6;
                    break;
                case 13:
                    str = (String) ho0VarB.v(pj6Var, 13, g17.a, str);
                    i |= 8192;
                    strM = strM;
                    str6 = str6;
                    break;
                case 14:
                    str4 = (String) ho0VarB.v(pj6Var, 14, g17.a, str4);
                    i |= 16384;
                    strM = strM;
                    str6 = str6;
                    break;
                default:
                    x61.c(iH);
                    return null;
            }
        }
        ho0VarB.a(pj6Var);
        return new id4(i, str6, strM, str7, str8, str9, dd4Var, str10, str11, str5, str3, str2, strM2, strM3, str, str4);
    }

    public final pj6 d() {
        return descriptor;
    }
}
