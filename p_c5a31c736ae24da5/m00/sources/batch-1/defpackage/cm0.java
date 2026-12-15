package defpackage;

import android.graphics.Color;
import com.facebook.imageutils.JfifUtil;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class cm0 {
    public static final LinkedHashMap a;
    public static final wz5 b;
    public static final wz5 c;
    public static final wz5 d;
    public static final wz5 e;
    public static final wz5 f;
    public static final wz5 g;
    public static final wz5 h;
    public static final wz5 i;

    static {
        Integer numValueOf = Integer.valueOf(JfifUtil.MARKER_FIRST_BYTE);
        Pair pair = new Pair("aliceblue", new Integer[]{240, 248, numValueOf, numValueOf});
        Pair pair2 = new Pair("antiquewhite", new Integer[]{250, 235, Integer.valueOf(JfifUtil.MARKER_RST7), numValueOf});
        Pair pair3 = new Pair("aqua", new Integer[]{0, numValueOf, numValueOf, numValueOf});
        Pair pair4 = new Pair("aquamarine", new Integer[]{127, numValueOf, 212, numValueOf});
        Pair pair5 = new Pair("azure", new Integer[]{240, numValueOf, numValueOf, numValueOf});
        Pair pair6 = new Pair("beige", new Integer[]{245, 245, 220, numValueOf});
        Pair pair7 = new Pair("bisque", new Integer[]{numValueOf, 228, 196, numValueOf});
        Pair pair8 = new Pair("black", new Integer[]{0, 0, 0, numValueOf});
        Pair pair9 = new Pair("blanchedalmond", new Integer[]{numValueOf, 235, 205, numValueOf});
        Pair pair10 = new Pair("blue", new Integer[]{0, 0, numValueOf, numValueOf});
        Pair pair11 = new Pair("blueviolet", new Integer[]{138, 43, 226, numValueOf});
        Pair pair12 = new Pair("brown", new Integer[]{165, 42, 42, numValueOf});
        Pair pair13 = new Pair("burlywood", new Integer[]{222, 184, 135, numValueOf});
        Pair pair14 = new Pair("cadetblue", new Integer[]{95, 158, 160, numValueOf});
        Pair pair15 = new Pair("chartreuse", new Integer[]{127, numValueOf, 0, numValueOf});
        Pair pair16 = new Pair("chocolate", new Integer[]{210, 105, 30, numValueOf});
        Pair pair17 = new Pair("coral", new Integer[]{numValueOf, 127, 80, numValueOf});
        Pair pair18 = new Pair("cornflowerblue", new Integer[]{100, 149, 237, numValueOf});
        Pair pair19 = new Pair("cornsilk", new Integer[]{numValueOf, 248, 220, numValueOf});
        Pair pair20 = new Pair("crimson", new Integer[]{220, 20, 60, numValueOf});
        Pair pair21 = new Pair("cyan", new Integer[]{0, numValueOf, numValueOf, numValueOf});
        Pair pair22 = new Pair("darkblue", new Integer[]{0, 0, 139, numValueOf});
        Pair pair23 = new Pair("darkcyan", new Integer[]{0, 139, 139, numValueOf});
        Pair pair24 = new Pair("darkgoldenrod", new Integer[]{184, 134, 11, numValueOf});
        Pair pair25 = new Pair("darkgray", new Integer[]{169, 169, 169, numValueOf});
        Pair pair26 = new Pair("darkgreen", new Integer[]{0, 100, 0, numValueOf});
        Pair pair27 = new Pair("darkgrey", new Integer[]{169, 169, 169, numValueOf});
        Pair pair28 = new Pair("darkkhaki", new Integer[]{189, 183, 107, numValueOf});
        Pair pair29 = new Pair("darkmagenta", new Integer[]{139, 0, 139, numValueOf});
        Pair pair30 = new Pair("darkolivegreen", new Integer[]{85, 107, 47, numValueOf});
        Pair pair31 = new Pair("darkorange", new Integer[]{numValueOf, 140, 0, numValueOf});
        Pair pair32 = new Pair("darkorchid", new Integer[]{153, 50, 204, numValueOf});
        Pair pair33 = new Pair("darkred", new Integer[]{139, 0, 0, numValueOf});
        Pair pair34 = new Pair("darksalmon", new Integer[]{233, 150, 122, numValueOf});
        Pair pair35 = new Pair("darkseagreen", new Integer[]{143, 188, 143, numValueOf});
        Pair pair36 = new Pair("darkslateblue", new Integer[]{72, 61, 139, numValueOf});
        Pair pair37 = new Pair("darkslategray", new Integer[]{47, 79, 79, numValueOf});
        Pair pair38 = new Pair("darkslategrey", new Integer[]{47, 79, 79, numValueOf});
        Pair pair39 = new Pair("darkturquoise", new Integer[]{0, 206, 209, numValueOf});
        Pair pair40 = new Pair("darkviolet", new Integer[]{148, 0, 211, numValueOf});
        Pair pair41 = new Pair("deeppink", new Integer[]{numValueOf, 20, 147, numValueOf});
        Pair pair42 = new Pair("deepskyblue", new Integer[]{0, 191, numValueOf, numValueOf});
        Pair pair43 = new Pair("dimgray", new Integer[]{105, 105, 105, numValueOf});
        Pair pair44 = new Pair("dimgrey", new Integer[]{105, 105, 105, numValueOf});
        Pair pair45 = new Pair("dodgerblue", new Integer[]{30, 144, numValueOf, numValueOf});
        Pair pair46 = new Pair("firebrick", new Integer[]{178, 34, 34, numValueOf});
        Pair pair47 = new Pair("floralwhite", new Integer[]{numValueOf, 250, 240, numValueOf});
        Pair pair48 = new Pair("forestgreen", new Integer[]{34, 139, 34, numValueOf});
        Pair pair49 = new Pair("fuchsia", new Integer[]{numValueOf, 0, numValueOf, numValueOf});
        Pair pair50 = new Pair("gainsboro", new Integer[]{220, 220, 220, numValueOf});
        Pair pair51 = new Pair("ghostwhite", new Integer[]{248, 248, numValueOf, numValueOf});
        Pair pair52 = new Pair("gold", new Integer[]{numValueOf, Integer.valueOf(JfifUtil.MARKER_RST7), 0, numValueOf});
        Pair pair53 = new Pair("goldenrod", new Integer[]{Integer.valueOf(JfifUtil.MARKER_SOS), 165, 32, numValueOf});
        Integer numValueOf2 = Integer.valueOf(IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT);
        Pair pair54 = new Pair("gray", new Integer[]{numValueOf2, numValueOf2, numValueOf2, numValueOf});
        Pair pair55 = new Pair("green", new Integer[]{0, numValueOf2, 0, numValueOf});
        Pair pair56 = new Pair("greenyellow", new Integer[]{173, numValueOf, 47, numValueOf});
        Pair pair57 = new Pair("grey", new Integer[]{numValueOf2, numValueOf2, numValueOf2, numValueOf});
        Pair pair58 = new Pair("honeydew", new Integer[]{240, numValueOf, 240, numValueOf});
        Pair pair59 = new Pair("hotpink", new Integer[]{numValueOf, 105, 180, numValueOf});
        Pair pair60 = new Pair("indianred", new Integer[]{205, 92, 92, numValueOf});
        Pair pair61 = new Pair("indigo", new Integer[]{75, 0, 130, numValueOf});
        Pair pair62 = new Pair("ivory", new Integer[]{numValueOf, numValueOf, 240, numValueOf});
        Pair pair63 = new Pair("khaki", new Integer[]{240, 230, 140, numValueOf});
        Pair pair64 = new Pair("lavender", new Integer[]{230, 230, 250, numValueOf});
        Pair pair65 = new Pair("lavenderblush", new Integer[]{numValueOf, 240, 245, numValueOf});
        Pair pair66 = new Pair("lawngreen", new Integer[]{124, 252, 0, numValueOf});
        Pair pair67 = new Pair("lemonchiffon", new Integer[]{numValueOf, 250, 205, numValueOf});
        Pair pair68 = new Pair("lightblue", new Integer[]{173, Integer.valueOf(JfifUtil.MARKER_SOI), 230, numValueOf});
        Pair pair69 = new Pair("lightcoral", new Integer[]{240, numValueOf2, numValueOf2, numValueOf});
        Pair pair70 = new Pair("lightcyan", new Integer[]{224, numValueOf, numValueOf, numValueOf});
        Pair pair71 = new Pair("lightgoldenrodyellow", new Integer[]{250, 250, 210, numValueOf});
        Pair pair72 = new Pair("lightgray", new Integer[]{211, 211, 211, numValueOf});
        Pair pair73 = new Pair("lightgreen", new Integer[]{144, 238, 144, numValueOf});
        Pair pair74 = new Pair("lightgrey", new Integer[]{211, 211, 211, numValueOf});
        Pair pair75 = new Pair("lightpink", new Integer[]{numValueOf, 182, 193, numValueOf});
        Pair pair76 = new Pair("lightsalmon", new Integer[]{numValueOf, 160, 122, numValueOf});
        Pair pair77 = new Pair("lightseagreen", new Integer[]{32, 178, 170, numValueOf});
        Pair pair78 = new Pair("lightskyblue", new Integer[]{135, 206, 250, numValueOf});
        Pair pair79 = new Pair("lightslategray", new Integer[]{119, 136, 153, numValueOf});
        Pair pair80 = new Pair("lightslategrey", new Integer[]{119, 136, 153, numValueOf});
        Pair pair81 = new Pair("lightsteelblue", new Integer[]{176, 196, 222, numValueOf});
        Pair pair82 = new Pair("lightyellow", new Integer[]{numValueOf, numValueOf, 224, numValueOf});
        Pair pair83 = new Pair("lime", new Integer[]{0, numValueOf, 0, numValueOf});
        Pair pair84 = new Pair("limegreen", new Integer[]{50, 205, 50, numValueOf});
        Pair pair85 = new Pair("linen", new Integer[]{250, 240, 230, numValueOf});
        Pair pair86 = new Pair("magenta", new Integer[]{numValueOf, 0, numValueOf, numValueOf});
        Pair pair87 = new Pair("maroon", new Integer[]{numValueOf2, 0, 0, numValueOf});
        Pair pair88 = new Pair("mediumaquamarine", new Integer[]{102, 205, 170, numValueOf});
        Pair pair89 = new Pair("mediumblue", new Integer[]{0, 0, 205, numValueOf});
        Pair pair90 = new Pair("mediumorchid", new Integer[]{186, 85, 211, numValueOf});
        Pair pair91 = new Pair("mediumpurple", new Integer[]{147, 112, 219, numValueOf});
        Pair pair92 = new Pair("mediumseagreen", new Integer[]{60, 179, 113, numValueOf});
        Pair pair93 = new Pair("mediumslateblue", new Integer[]{123, 104, 238, numValueOf});
        Pair pair94 = new Pair("mediumspringgreen", new Integer[]{0, 250, 154, numValueOf});
        Pair pair95 = new Pair("mediumturquoise", new Integer[]{72, 209, 204, numValueOf});
        Pair pair96 = new Pair("mediumvioletred", new Integer[]{199, 21, 133, numValueOf});
        Pair pair97 = new Pair("midnightblue", new Integer[]{25, 25, 112, numValueOf});
        Pair pair98 = new Pair("mintcream", new Integer[]{245, numValueOf, 250, numValueOf});
        Pair pair99 = new Pair("mistyrose", new Integer[]{numValueOf, 228, Integer.valueOf(JfifUtil.MARKER_APP1), numValueOf});
        Pair pair100 = new Pair("moccasin", new Integer[]{numValueOf, 228, 181, numValueOf});
        Pair pair101 = new Pair("navajowhite", new Integer[]{numValueOf, 222, 173, numValueOf});
        Pair pair102 = new Pair("navy", new Integer[]{0, 0, numValueOf2, numValueOf});
        Pair pair103 = new Pair("oldlace", new Integer[]{253, 245, 230, numValueOf});
        Pair pair104 = new Pair("olive", new Integer[]{numValueOf2, numValueOf2, 0, numValueOf});
        Pair pair105 = new Pair("olivedrab", new Integer[]{107, 142, 35, numValueOf});
        Pair pair106 = new Pair("orange", new Integer[]{numValueOf, 165, 0, numValueOf});
        Pair pair107 = new Pair("orangered", new Integer[]{numValueOf, 69, 0, numValueOf});
        Pair pair108 = new Pair("orchid", new Integer[]{Integer.valueOf(JfifUtil.MARKER_SOS), 112, 214, numValueOf});
        Pair pair109 = new Pair("palegoldenrod", new Integer[]{238, 232, 170, numValueOf});
        Pair pair110 = new Pair("palegreen", new Integer[]{152, 251, 152, numValueOf});
        Pair pair111 = new Pair("paleturquoise", new Integer[]{175, 238, 238, numValueOf});
        Pair pair112 = new Pair("palevioletred", new Integer[]{219, 112, 147, numValueOf});
        Pair pair113 = new Pair("papayawhip", new Integer[]{numValueOf, 239, 213, numValueOf});
        Pair pair114 = new Pair("peachpuff", new Integer[]{numValueOf, Integer.valueOf(JfifUtil.MARKER_SOS), 185, numValueOf});
        Pair pair115 = new Pair("peru", new Integer[]{205, 133, 63, numValueOf});
        Integer numValueOf3 = Integer.valueOf(JfifUtil.MARKER_SOFn);
        Map mapU = x14.U(new Pair[]{pair, pair2, pair3, pair4, pair5, pair6, pair7, pair8, pair9, pair10, pair11, pair12, pair13, pair14, pair15, pair16, pair17, pair18, pair19, pair20, pair21, pair22, pair23, pair24, pair25, pair26, pair27, pair28, pair29, pair30, pair31, pair32, pair33, pair34, pair35, pair36, pair37, pair38, pair39, pair40, pair41, pair42, pair43, pair44, pair45, pair46, pair47, pair48, pair49, pair50, pair51, pair52, pair53, pair54, pair55, pair56, pair57, pair58, pair59, pair60, pair61, pair62, pair63, pair64, pair65, pair66, pair67, pair68, pair69, pair70, pair71, pair72, pair73, pair74, pair75, pair76, pair77, pair78, pair79, pair80, pair81, pair82, pair83, pair84, pair85, pair86, pair87, pair88, pair89, pair90, pair91, pair92, pair93, pair94, pair95, pair96, pair97, pair98, pair99, pair100, pair101, pair102, pair103, pair104, pair105, pair106, pair107, pair108, pair109, pair110, pair111, pair112, pair113, pair114, pair115, new Pair("pink", new Integer[]{numValueOf, numValueOf3, 203, numValueOf}), new Pair("plum", new Integer[]{221, 160, 221, numValueOf}), new Pair("powderblue", new Integer[]{176, 224, 230, numValueOf}), new Pair("purple", new Integer[]{numValueOf2, 0, numValueOf2, numValueOf}), new Pair("rebeccapurple", new Integer[]{102, 51, 153, numValueOf}), new Pair("red", new Integer[]{numValueOf, 0, 0, numValueOf}), new Pair("rosybrown", new Integer[]{188, 143, 143, numValueOf}), new Pair("royalblue", new Integer[]{65, 105, Integer.valueOf(JfifUtil.MARKER_APP1), numValueOf}), new Pair("saddlebrown", new Integer[]{139, 69, 19, numValueOf}), new Pair("salmon", new Integer[]{250, numValueOf2, 114, numValueOf}), new Pair("sandybrown", new Integer[]{244, 164, 96, numValueOf}), new Pair("seagreen", new Integer[]{46, 139, 87, numValueOf}), new Pair("seashell", new Integer[]{numValueOf, 245, 238, numValueOf}), new Pair("sienna", new Integer[]{160, 82, 45, numValueOf}), new Pair("silver", new Integer[]{numValueOf3, numValueOf3, numValueOf3, numValueOf}), new Pair("skyblue", new Integer[]{135, 206, 235, numValueOf}), new Pair("slateblue", new Integer[]{106, 90, 205, numValueOf}), new Pair("slategray", new Integer[]{112, numValueOf2, 144, numValueOf}), new Pair("slategrey", new Integer[]{112, numValueOf2, 144, numValueOf}), new Pair("snow", new Integer[]{numValueOf, 250, 250, numValueOf}), new Pair("springgreen", new Integer[]{0, numValueOf, 127, numValueOf}), new Pair("steelblue", new Integer[]{70, 130, 180, numValueOf}), new Pair("tan", new Integer[]{210, 180, 140, numValueOf}), new Pair("teal", new Integer[]{0, numValueOf2, numValueOf2, numValueOf}), new Pair("thistle", new Integer[]{Integer.valueOf(JfifUtil.MARKER_SOI), 191, Integer.valueOf(JfifUtil.MARKER_SOI), numValueOf}), new Pair("tomato", new Integer[]{numValueOf, 99, 71, numValueOf}), new Pair("transparent", new Integer[]{0, 0, 0, 0}), new Pair("turquoise", new Integer[]{64, 224, Integer.valueOf(JfifUtil.MARKER_RST0), numValueOf}), new Pair("violet", new Integer[]{238, 130, 238, numValueOf}), new Pair("wheat", new Integer[]{245, 222, 179, numValueOf}), new Pair("white", new Integer[]{numValueOf, numValueOf, numValueOf, numValueOf}), new Pair("whitesmoke", new Integer[]{245, 245, 245, numValueOf}), new Pair("yellow", new Integer[]{numValueOf, numValueOf, 0, numValueOf}), new Pair("yellowgreen", new Integer[]{154, 205, 50, numValueOf})});
        LinkedHashMap linkedHashMap = new LinkedHashMap(y14.Q(mapU.size()));
        for (Map.Entry entry : mapU.entrySet()) {
            Object key = entry.getKey();
            Integer[] numArr = (Integer[]) entry.getValue();
            ArrayList arrayList = new ArrayList(numArr.length);
            for (Integer num : numArr) {
                arrayList.add(Float.valueOf(num.intValue() / 255.0f));
            }
            linkedHashMap.put(key, arrayList);
        }
        a = linkedHashMap;
        b = new wz5("rgba?\\(\\s*([-+]?\\d*\\.?\\d+%?)\\s*,\\s*([-+]?\\d*\\.?\\d+%?)\\s*,\\s*([-+]?\\d*\\.?\\d+%?)\\s*(?:,\\s*([-+]?\\d*\\.?\\d+%?)\\s*)?\\)", 0);
        c = new wz5("rgba?\\(\\s*([-+]?\\d*\\.?\\d+%?)\\s+([-+]?\\d*\\.?\\d+%?)\\s+([-+]?\\d*\\.?\\d+%?)\\s*(?:/\\s*([-+]?\\d*\\.?\\d+%?)\\s*)?\\)", 0);
        d = new wz5("hsla?\\(\\s*([-+]?\\d*\\.?\\d+)\\s*,\\s*([-+]?\\d*\\.?\\d+)%\\s*,\\s*([-+]?\\d*\\.?\\d+)%\\s*(?:,\\s*([-+]?\\d*\\.?\\d+%?)\\s*)?\\)", 0);
        e = new wz5("hsla?\\(\\s*([-+]?\\d*\\.?\\d+)\\s+([-+]?\\d*\\.?\\d+)%\\s+([-+]?\\d*\\.?\\d+)%\\s*(?:/\\s*([-+]?\\d*\\.?\\d+%?)\\s*)?\\)", 0);
        f = new wz5("hwb\\(\\s*([-+]?\\d*\\.?\\d+)\\s+([-+]?\\d*\\.?\\d+)%\\s+([-+]?\\d*\\.?\\d+)%\\s*(?:/\\s*([-+]?\\d*\\.?\\d+%?)\\s*)?\\)", 0);
        g = new wz5("^#([0-9a-fA-F])([0-9a-fA-F])([0-9a-fA-F])$");
        h = new wz5("^#([0-9a-fA-F])([0-9a-fA-F])([0-9a-fA-F])([0-9a-fA-F])$");
        i = new wz5("^#([0-9a-fA-F]{8})$");
    }

    public static final Color a(float f2, float f3, float f4, float f5) {
        float fB;
        float fB2;
        float f6 = (((f2 % 360.0f) + 360.0f) % 360.0f) / 360.0f;
        if (f3 == 0.0f) {
            fB2 = f4;
            fB = fB2;
        } else {
            float f7 = f4 < 0.5f ? (f3 + 1.0f) * f4 : (f4 + f3) - (f3 * f4);
            float f8 = (f4 * 2.0f) - f7;
            float fB3 = b(f8, f7, f6 + 0.33333334f);
            fB = b(f8, f7, f6);
            fB2 = b(f8, f7, f6 - 0.33333334f);
            f4 = fB3;
        }
        pl0 pl0Var = ql0.a;
        return vv.P(j93.g(f4, 0.0f, 1.0f), j93.g(fB, 0.0f, 1.0f), j93.g(fB2, 0.0f, 1.0f), f5);
    }

    public static final float b(float f2, float f3, float f4) {
        if (f4 < 0.0f) {
            f4 += 1.0f;
        } else if (f4 > 1.0f) {
            f4 -= 1.0f;
        }
        if (f4 < 0.16666667f) {
            return ((f3 - f2) * 6.0f * f4) + f2;
        }
        if (f4 < 0.5f) {
            return f3;
        }
        if (f4 >= 0.6666667f) {
            return f2;
        }
        return ((0.6666667f - f4) * (f3 - f2) * 6.0f) + f2;
    }

    public static final float c(String str) {
        if (str == null) {
            return 1.0f;
        }
        return j93.g(u17.a0(str, "%", false) ? Float.parseFloat(m17.m0(1, str)) / 100.0f : Float.parseFloat(str), 0.0f, 1.0f);
    }

    public static final float d(String str) {
        float f2;
        float f3;
        if (u17.a0(str, "%", false)) {
            f2 = Float.parseFloat(m17.m0(1, str));
            f3 = 100.0f;
        } else {
            f2 = Float.parseFloat(str);
            f3 = 255.0f;
        }
        return j93.g(f2 / f3, 0.0f, 1.0f);
    }
}
