package defpackage;

import android.os.Trace;
import com.facebook.imageutils.TiffUtil;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract /* synthetic */ class bv0 {
    public static final /* synthetic */ int[] a = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29};

    public static /* synthetic */ int[] A(int i) {
        int[] iArr = new int[i];
        System.arraycopy(a, 0, iArr, 0, i);
        return iArr;
    }

    public static /* synthetic */ boolean a(int i, int i2) {
        if (i != 0) {
            return i == i2;
        }
        throw null;
    }

    public static /* synthetic */ String b(int i) {
        switch (i) {
            case 1:
                return "bluetooth";
            case 2:
                return "cellular";
            case TiffUtil.TIFF_TYPE_SHORT /* 3 */:
                return "ethernet";
            case 4:
                return "none";
            case 5:
                return "unknown";
            case 6:
                return "wifi";
            case 7:
                return "wimax";
            case 8:
                return "vpn";
            default:
                throw null;
        }
    }

    public static int c(int i, int i2, boolean z) {
        return (Boolean.hashCode(z) + i) * i2;
    }

    public static Object d(int i, ArrayList arrayList) {
        return arrayList.get(arrayList.size() - i);
    }

    public static String e(jz5 jz5Var, Class cls, StringBuilder sb) {
        sb.append(jz5Var.b(cls));
        return sb.toString();
    }

    public static String f(String str, int i, int i2, String str2) {
        return str + i + str2 + i2;
    }

    public static String g(String str, int i, String str2) {
        return str + i + str2;
    }

    public static String h(String str, a5 a5Var, String str2) {
        return str + a5Var + str2;
    }

    public static String i(String str, String str2, String str3) {
        return str + str2 + str3;
    }

    public static String j(StringBuilder sb, String str, String str2) {
        sb.append(str);
        sb.append(str2);
        return sb.toString();
    }

    public static String k(StringBuilder sb, boolean z, String str) {
        sb.append(z);
        sb.append(str);
        return sb.toString();
    }

    public static StringBuilder l(long j, String str, String str2) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(j);
        sb.append(str2);
        return sb;
    }

    public static StringBuilder m(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        return sb;
    }

    public static StringBuilder n(String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(str2);
        sb.append(str3);
        return sb;
    }

    public static HashMap o(Class cls, fn fnVar) {
        HashMap map = new HashMap();
        map.put(cls, fnVar);
        return map;
    }

    public static Map p(String str, String str2) {
        return y14.R(new Pair(str, str2));
    }

    public static Map q(HashMap map) {
        return Collections.unmodifiableMap(new HashMap(map));
    }

    public static Pair r(lh7 lh7Var, Pair pair) {
        return new Pair(pair, new kd(lh7Var, null));
    }

    public static void s(int i, HashMap map, String str, int i2, String str2) {
        map.put(str, Integer.valueOf(i));
        map.put(str2, Integer.valueOf(i2));
    }

    public static void t(String str, int i, String str2) {
        q40.I(str2, str + i);
    }

    public static void u(String str, String str2, Class cls) {
        Trace.beginSection(xq7.V(str2.concat(cls + str)));
    }

    public static void v(String str, String str2, String str3) {
        q40.I(str3, str + str2);
    }

    public static void w(HashMap map, String str, Integer num, int i, String str2) {
        map.put(str, num);
        map.put(str2, Integer.valueOf(i));
    }

    public static /* synthetic */ String x(int i) {
        switch (i) {
            case 1:
                return "NONE";
            case 2:
                return "LEFT";
            case TiffUtil.TIFF_TYPE_SHORT /* 3 */:
                return "TOP";
            case 4:
                return "RIGHT";
            case 5:
                return "BOTTOM";
            case 6:
                return "BASELINE";
            case 7:
                return "CENTER";
            case 8:
                return "CENTER_X";
            case 9:
                return "CENTER_Y";
            default:
                throw null;
        }
    }

    public static /* synthetic */ int y(int i) {
        if (i != 0) {
            return i - 1;
        }
        throw null;
    }

    public static /* synthetic */ String z(int i) {
        if (i == 1) {
            return "DECLARATION";
        }
        if (i == 2) {
            return "FAKE_OVERRIDE";
        }
        if (i != 3) {
            return i != 4 ? "null" : "SYNTHESIZED";
        }
        return "DELEGATION";
    }
}
