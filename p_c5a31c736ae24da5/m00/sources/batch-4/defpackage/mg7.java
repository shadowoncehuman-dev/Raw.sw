package defpackage;

import android.text.Layout;
import android.text.TextUtils;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class mg7 implements v27 {
    public final XmlPullParserFactory x;
    public static final Pattern y = Pattern.compile("^([0-9][0-9]+):([0-9][0-9]):([0-9][0-9])(?:(\\.[0-9]+)|:([0-9][0-9])(?:\\.([0-9]+))?)?$");
    public static final Pattern z = Pattern.compile("^([0-9]+(?:\\.[0-9]+)?)(h|m|s|ms|f|t)$");
    public static final Pattern A = Pattern.compile("^(([0-9]*.)?[0-9]+)(px|em|%)$");
    public static final Pattern B = Pattern.compile("^([-+]?\\d+\\.?\\d*?)%$");
    public static final Pattern C = Pattern.compile("^([-+]?\\d+\\.?\\d*?)% ([-+]?\\d+\\.?\\d*?)%$");
    public static final Pattern D = Pattern.compile("^([-+]?\\d+\\.?\\d*?)px ([-+]?\\d+\\.?\\d*?)px$");
    public static final Pattern E = Pattern.compile("^(\\d+) (\\d+)$");
    public static final lg7 F = new lg7(30.0f, 1, 1);

    public mg7() {
        try {
            XmlPullParserFactory xmlPullParserFactoryNewInstance = XmlPullParserFactory.newInstance();
            this.x = xmlPullParserFactoryNewInstance;
            xmlPullParserFactoryNewInstance.setNamespaceAware(true);
        } catch (XmlPullParserException e) {
            a66.h("Couldn't create XmlPullParserFactory instance", e);
            throw null;
        }
    }

    public static og7 a(og7 og7Var) {
        return og7Var == null ? new og7() : og7Var;
    }

    public static boolean b(String str) {
        return str.equals("tt") || str.equals("head") || str.equals("body") || str.equals("div") || str.equals("p") || str.equals("span") || str.equals("br") || str.equals("style") || str.equals("styling") || str.equals("layout") || str.equals("region") || str.equals("metadata") || str.equals("image") || str.equals("data") || str.equals("information");
    }

    public static int d(XmlPullParser xmlPullParser) {
        String attributeValue = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "cellResolution");
        if (attributeValue == null) {
            return 15;
        }
        Matcher matcher = E.matcher(attributeValue);
        if (!matcher.matches()) {
            q40.I("TtmlParser", "Ignoring malformed cell resolution: ".concat(attributeValue));
            return 15;
        }
        boolean z2 = true;
        try {
            String strGroup = matcher.group(1);
            strGroup.getClass();
            int i = Integer.parseInt(strGroup);
            String strGroup2 = matcher.group(2);
            strGroup2.getClass();
            int i2 = Integer.parseInt(strGroup2);
            if (i == 0 || i2 == 0) {
                z2 = false;
            }
            t78.d("Invalid cell resolution %s %s", i, i2, z2);
            return i2;
        } catch (NumberFormatException unused) {
            q40.I("TtmlParser", "Ignoring malformed cell resolution: ".concat(attributeValue));
            return 15;
        }
    }

    public static void e(String str, og7 og7Var) throws n27 {
        Matcher matcher;
        String str2 = sq7.a;
        String[] strArrSplit = str.split("\\s+", -1);
        int length = strArrSplit.length;
        Pattern pattern = A;
        if (length == 1) {
            matcher = pattern.matcher(str);
        } else {
            if (strArrSplit.length != 2) {
                throw new n27(dr0.l(new StringBuilder("Invalid number of entries for fontSize: "), strArrSplit.length, "."));
            }
            matcher = pattern.matcher(strArrSplit[1]);
            q40.I("TtmlParser", "Multiple values in fontSize attribute. Picking the second value for vertical font size and ignoring the first.");
        }
        if (!matcher.matches()) {
            throw new n27(dr0.j("Invalid expression for fontSize: '", str, "'."));
        }
        String strGroup = matcher.group(3);
        strGroup.getClass();
        switch (strGroup) {
            case "%":
                og7Var.j = 3;
                break;
            case "em":
                og7Var.j = 2;
                break;
            case "px":
                og7Var.j = 1;
                break;
            default:
                throw new n27(dr0.j("Invalid unit for fontSize: '", strGroup, "'."));
        }
        String strGroup2 = matcher.group(1);
        strGroup2.getClass();
        og7Var.k = Float.parseFloat(strGroup2);
    }

    public static lg7 h(XmlPullParser xmlPullParser) {
        float f;
        String attributeValue = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "frameRate");
        int i = attributeValue != null ? Integer.parseInt(attributeValue) : 30;
        String attributeValue2 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "frameRateMultiplier");
        if (attributeValue2 != null) {
            String str = sq7.a;
            String[] strArrSplit = attributeValue2.split(" ", -1);
            t78.f("frameRateMultiplier doesn't have 2 parts", strArrSplit.length == 2);
            f = Integer.parseInt(strArrSplit[0]) / Integer.parseInt(strArrSplit[1]);
        } else {
            f = 1.0f;
        }
        lg7 lg7Var = F;
        int i2 = lg7Var.b;
        String attributeValue3 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "subFrameRate");
        if (attributeValue3 != null) {
            i2 = Integer.parseInt(attributeValue3);
        }
        int i3 = lg7Var.c;
        String attributeValue4 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "tickRate");
        if (attributeValue4 != null) {
            i3 = Integer.parseInt(attributeValue4);
        }
        return new lg7(i * f, i2, i3);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:101:0x020f */
    /* JADX WARN: Code duplicated, block: B:102:0x0212 */
    /* JADX WARN: Code duplicated, block: B:103:0x0215 */
    /* JADX WARN: Code duplicated, block: B:50:0x011d */
    /* JADX WARN: Code duplicated, block: B:57:0x0131 */
    /* JADX WARN: Code duplicated, block: B:59:0x0141 */
    /* JADX WARN: Code duplicated, block: B:62:0x0161 */
    /* JADX WARN: Code duplicated, block: B:64:0x0167 */
    /* JADX WARN: Code duplicated, block: B:65:0x0169 */
    /* JADX WARN: Code duplicated, block: B:66:0x016e */
    /* JADX WARN: Code duplicated, block: B:69:0x0193 */
    /* JADX WARN: Code duplicated, block: B:70:0x019a */
    /* JADX WARN: Code duplicated, block: B:73:0x01a4 */
    /* JADX WARN: Code duplicated, block: B:75:0x01b3 */
    /* JADX WARN: Code duplicated, block: B:78:0x01bc */
    /* JADX WARN: Code duplicated, block: B:80:0x01c2 */
    /* JADX WARN: Code duplicated, block: B:81:0x01ca */
    /* JADX WARN: Code duplicated, block: B:84:0x01d7 */
    /* JADX WARN: Code duplicated, block: B:86:0x01e5 */
    /* JADX WARN: Code duplicated, block: B:87:0x01e8 */
    /* JADX WARN: Code duplicated, block: B:90:0x01f1 */
    /* JADX WARN: Code duplicated, block: B:91:0x01f4 */
    /* JADX WARN: Code duplicated, block: B:94:0x01fd */
    /* JADX WARN: Code duplicated, block: B:95:0x0200 */
    /* JADX WARN: Code duplicated, block: B:98:0x0209 */
    public static void i(XmlPullParser xmlPullParser, HashMap map, int i, jl jlVar, HashMap map2, HashMap map3) throws XmlPullParserException, IOException {
        String strQ;
        float f;
        float f2;
        String strQ2;
        float f3;
        float f4;
        String strQ3;
        float f5;
        int i2;
        String strQ4;
        int i3;
        ng7 ng7Var;
        String strQ5;
        byte b;
        String strQ6;
        Matcher matcher;
        Matcher matcher2;
        float f6;
        float f7;
        String strQ7;
        og7 og7Var;
        String strQ8;
        og7 og7Var2;
        String[] strArrSplit;
        do {
            xmlPullParser.next();
            if (pb6.G(xmlPullParser, "style")) {
                String strQ9 = pb6.q(xmlPullParser, "style");
                og7 og7VarK = k(xmlPullParser, new og7());
                if (strQ9 != null) {
                    String strTrim = strQ9.trim();
                    if (strTrim.isEmpty()) {
                        strArrSplit = new String[0];
                    } else {
                        String str = sq7.a;
                        strArrSplit = strTrim.split("\\s+", -1);
                    }
                    for (String str2 : strArrSplit) {
                        og7VarK.a((og7) map.get(str2));
                    }
                }
                String str3 = og7VarK.l;
                if (str3 != null) {
                    map.put(str3, og7VarK);
                }
            } else if (pb6.G(xmlPullParser, "region")) {
                String strQ10 = pb6.q(xmlPullParser, "id");
                if (strQ10 != null) {
                    String strQ11 = pb6.q(xmlPullParser, "origin");
                    if (strQ11 == null && (strQ8 = pb6.q(xmlPullParser, "style")) != null && (og7Var2 = (og7) map.get(strQ8)) != null) {
                        strQ11 = og7Var2.t;
                    }
                    int i4 = 2;
                    Pattern pattern = D;
                    Pattern pattern2 = C;
                    if (strQ11 != null) {
                        Matcher matcher3 = pattern2.matcher(strQ11);
                        Matcher matcher4 = pattern.matcher(strQ11);
                        if (matcher3.matches()) {
                            try {
                                String strGroup = matcher3.group(1);
                                strGroup.getClass();
                                f2 = Float.parseFloat(strGroup) / 100.0f;
                                String strGroup2 = matcher3.group(2);
                                strGroup2.getClass();
                                f = Float.parseFloat(strGroup2) / 100.0f;
                                strQ2 = pb6.q(xmlPullParser, "extent");
                                if (strQ2 == null && (strQ7 = pb6.q(xmlPullParser, "style")) != null && (og7Var = (og7) map.get(strQ7)) != null) {
                                    strQ2 = og7Var.u;
                                }
                                if (strQ2 != null) {
                                    matcher = pattern2.matcher(strQ2);
                                    matcher2 = pattern.matcher(strQ2);
                                    try {
                                        if (matcher.matches()) {
                                            String strGroup3 = matcher.group(1);
                                            strGroup3.getClass();
                                            f7 = Float.parseFloat(strGroup3) / 100.0f;
                                            String strGroup4 = matcher.group(2);
                                            strGroup4.getClass();
                                            f6 = Float.parseFloat(strGroup4) / 100.0f;
                                            f3 = f7;
                                            f4 = f6;
                                            strQ3 = pb6.q(xmlPullParser, "displayAlign");
                                            if (strQ3 != null) {
                                                strQ6 = ml6.Q(strQ3);
                                                strQ6.getClass();
                                                if (strQ6.equals("center")) {
                                                    f5 = f + (f4 / 2.0f);
                                                    i2 = 1;
                                                } else if (strQ6.equals("after")) {
                                                    f5 = f + f4;
                                                    i2 = 2;
                                                } else {
                                                    f5 = f;
                                                    i2 = 0;
                                                }
                                            } else {
                                                f5 = f;
                                                i2 = 0;
                                            }
                                            float f8 = 1.0f / i;
                                            strQ4 = pb6.q(xmlPullParser, "writingMode");
                                            if (strQ4 != null) {
                                                strQ5 = ml6.Q(strQ4);
                                                strQ5.getClass();
                                                switch (strQ5.hashCode()) {
                                                    case 3694:
                                                        if (strQ5.equals("tb")) {
                                                            b = 0;
                                                        } else {
                                                            b = -1;
                                                        }
                                                        break;
                                                    case 3553396:
                                                        if (strQ5.equals("tblr")) {
                                                            b = 1;
                                                        } else {
                                                            b = -1;
                                                        }
                                                        break;
                                                    case 3553576:
                                                        if (strQ5.equals("tbrl")) {
                                                            b = 2;
                                                        } else {
                                                            b = -1;
                                                        }
                                                        break;
                                                    default:
                                                        b = -1;
                                                        break;
                                                }
                                                switch (b) {
                                                    case 0:
                                                    case 1:
                                                        i3 = i4;
                                                        break;
                                                    case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                                                        i3 = 1;
                                                        break;
                                                    default:
                                                        i4 = Integer.MIN_VALUE;
                                                        i3 = i4;
                                                        break;
                                                }
                                            } else {
                                                i4 = Integer.MIN_VALUE;
                                                i3 = i4;
                                            }
                                            ng7Var = new ng7(strQ10, f2, f5, 0, i2, f3, f4, 1, f8, i3);
                                        } else if (!matcher2.matches()) {
                                            bv0.v("Ignoring region with unsupported extent: ", strQ11, "TtmlParser");
                                            ng7Var = null;
                                        } else if (jlVar == null) {
                                            bv0.v("Ignoring region with missing tts:extent: ", strQ11, "TtmlParser");
                                            ng7Var = null;
                                        } else {
                                            String strGroup5 = matcher2.group(1);
                                            strGroup5.getClass();
                                            int i5 = Integer.parseInt(strGroup5);
                                            String strGroup6 = matcher2.group(2);
                                            strGroup6.getClass();
                                            int i6 = Integer.parseInt(strGroup6);
                                            float f9 = i5 / jlVar.a;
                                            f6 = i6 / jlVar.b;
                                            f7 = f9;
                                            f3 = f7;
                                            f4 = f6;
                                            strQ3 = pb6.q(xmlPullParser, "displayAlign");
                                            if (strQ3 != null) {
                                                strQ6 = ml6.Q(strQ3);
                                                strQ6.getClass();
                                                if (strQ6.equals("center")) {
                                                    f5 = f + (f4 / 2.0f);
                                                    i2 = 1;
                                                } else if (strQ6.equals("after")) {
                                                    f5 = f;
                                                    i2 = 0;
                                                } else {
                                                    f5 = f + f4;
                                                    i2 = 2;
                                                }
                                            } else {
                                                f5 = f;
                                                i2 = 0;
                                            }
                                            float f10 = 1.0f / i;
                                            strQ4 = pb6.q(xmlPullParser, "writingMode");
                                            if (strQ4 != null) {
                                                strQ5 = ml6.Q(strQ4);
                                                strQ5.getClass();
                                                switch (strQ5.hashCode()) {
                                                    case 3694:
                                                        if (strQ5.equals("tb")) {
                                                            b = -1;
                                                        } else {
                                                            b = 0;
                                                        }
                                                        break;
                                                    case 3553396:
                                                        if (strQ5.equals("tblr")) {
                                                            b = -1;
                                                        } else {
                                                            b = 1;
                                                        }
                                                        break;
                                                    case 3553576:
                                                        if (strQ5.equals("tbrl")) {
                                                            b = -1;
                                                        } else {
                                                            b = 2;
                                                        }
                                                        break;
                                                    default:
                                                        b = -1;
                                                        break;
                                                }
                                                switch (b) {
                                                    case 0:
                                                    case 1:
                                                        i3 = i4;
                                                        break;
                                                    case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                                                        i3 = 1;
                                                        break;
                                                    default:
                                                        i4 = Integer.MIN_VALUE;
                                                        i3 = i4;
                                                        break;
                                                }
                                            } else {
                                                i4 = Integer.MIN_VALUE;
                                                i3 = i4;
                                            }
                                            ng7Var = new ng7(strQ10, f2, f5, 0, i2, f3, f4, 1, f10, i3);
                                        }
                                    } catch (NumberFormatException unused) {
                                        bv0.v("Ignoring region with malformed extent: ", strQ11, "TtmlParser");
                                    }
                                } else {
                                    f3 = 1.0f;
                                    f4 = 1.0f;
                                    strQ3 = pb6.q(xmlPullParser, "displayAlign");
                                    if (strQ3 != null) {
                                        strQ6 = ml6.Q(strQ3);
                                        strQ6.getClass();
                                        if (strQ6.equals("center")) {
                                            f5 = f + (f4 / 2.0f);
                                            i2 = 1;
                                        } else if (strQ6.equals("after")) {
                                            f5 = f;
                                            i2 = 0;
                                        } else {
                                            f5 = f + f4;
                                            i2 = 2;
                                        }
                                    } else {
                                        f5 = f;
                                        i2 = 0;
                                    }
                                    float f11 = 1.0f / i;
                                    strQ4 = pb6.q(xmlPullParser, "writingMode");
                                    if (strQ4 != null) {
                                        strQ5 = ml6.Q(strQ4);
                                        strQ5.getClass();
                                        switch (strQ5.hashCode()) {
                                            case 3694:
                                                if (strQ5.equals("tb")) {
                                                    b = -1;
                                                } else {
                                                    b = 0;
                                                }
                                                break;
                                            case 3553396:
                                                if (strQ5.equals("tblr")) {
                                                    b = -1;
                                                } else {
                                                    b = 1;
                                                }
                                                break;
                                            case 3553576:
                                                if (strQ5.equals("tbrl")) {
                                                    b = -1;
                                                } else {
                                                    b = 2;
                                                }
                                                break;
                                            default:
                                                b = -1;
                                                break;
                                        }
                                        switch (b) {
                                            case 0:
                                            case 1:
                                                i3 = i4;
                                                break;
                                            case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                                                i3 = 1;
                                                break;
                                            default:
                                                i4 = Integer.MIN_VALUE;
                                                i3 = i4;
                                                break;
                                        }
                                    } else {
                                        i4 = Integer.MIN_VALUE;
                                        i3 = i4;
                                    }
                                    ng7Var = new ng7(strQ10, f2, f5, 0, i2, f3, f4, 1, f11, i3);
                                }
                            } catch (NumberFormatException unused2) {
                                q40.I("TtmlParser", "Ignoring region with malformed origin: ".concat(strQ11));
                            }
                        } else if (!matcher4.matches()) {
                            q40.I("TtmlParser", "Ignoring region with unsupported origin: ".concat(strQ11));
                            ng7Var = null;
                        } else if (jlVar == null) {
                            q40.I("TtmlParser", "Ignoring region with missing tts:extent: ".concat(strQ11));
                            ng7Var = null;
                        } else {
                            try {
                                String strGroup7 = matcher4.group(1);
                                strGroup7.getClass();
                                int i7 = Integer.parseInt(strGroup7);
                                String strGroup8 = matcher4.group(2);
                                strGroup8.getClass();
                                int i8 = Integer.parseInt(strGroup8);
                                float f12 = i7 / jlVar.a;
                                float f13 = i8 / jlVar.b;
                                f2 = f12;
                                f = f13;
                                strQ2 = pb6.q(xmlPullParser, "extent");
                                if (strQ2 == null) {
                                    strQ2 = og7Var.u;
                                }
                                if (strQ2 != null) {
                                    matcher = pattern2.matcher(strQ2);
                                    matcher2 = pattern.matcher(strQ2);
                                    try {
                                        if (matcher.matches()) {
                                            String strGroup9 = matcher.group(1);
                                            strGroup9.getClass();
                                            f7 = Float.parseFloat(strGroup9) / 100.0f;
                                            String strGroup10 = matcher.group(2);
                                            strGroup10.getClass();
                                            f6 = Float.parseFloat(strGroup10) / 100.0f;
                                            f3 = f7;
                                            f4 = f6;
                                            strQ3 = pb6.q(xmlPullParser, "displayAlign");
                                            if (strQ3 != null) {
                                                strQ6 = ml6.Q(strQ3);
                                                strQ6.getClass();
                                                if (strQ6.equals("center")) {
                                                    f5 = f + (f4 / 2.0f);
                                                    i2 = 1;
                                                } else if (strQ6.equals("after")) {
                                                    f5 = f;
                                                    i2 = 0;
                                                } else {
                                                    f5 = f + f4;
                                                    i2 = 2;
                                                }
                                            } else {
                                                f5 = f;
                                                i2 = 0;
                                            }
                                            float f14 = 1.0f / i;
                                            strQ4 = pb6.q(xmlPullParser, "writingMode");
                                            if (strQ4 != null) {
                                                strQ5 = ml6.Q(strQ4);
                                                strQ5.getClass();
                                                switch (strQ5.hashCode()) {
                                                    case 3694:
                                                        if (strQ5.equals("tb")) {
                                                            b = -1;
                                                        } else {
                                                            b = 0;
                                                        }
                                                        break;
                                                    case 3553396:
                                                        if (strQ5.equals("tblr")) {
                                                            b = -1;
                                                        } else {
                                                            b = 1;
                                                        }
                                                        break;
                                                    case 3553576:
                                                        if (strQ5.equals("tbrl")) {
                                                            b = -1;
                                                        } else {
                                                            b = 2;
                                                        }
                                                        break;
                                                    default:
                                                        b = -1;
                                                        break;
                                                }
                                                switch (b) {
                                                    case 0:
                                                    case 1:
                                                        i3 = i4;
                                                        break;
                                                    case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                                                        i3 = 1;
                                                        break;
                                                    default:
                                                        i4 = Integer.MIN_VALUE;
                                                        i3 = i4;
                                                        break;
                                                }
                                            } else {
                                                i4 = Integer.MIN_VALUE;
                                                i3 = i4;
                                            }
                                            ng7Var = new ng7(strQ10, f2, f5, 0, i2, f3, f4, 1, f14, i3);
                                        } else if (!matcher2.matches()) {
                                            bv0.v("Ignoring region with unsupported extent: ", strQ11, "TtmlParser");
                                            ng7Var = null;
                                        } else if (jlVar == null) {
                                            bv0.v("Ignoring region with missing tts:extent: ", strQ11, "TtmlParser");
                                            ng7Var = null;
                                        } else {
                                            String strGroup11 = matcher2.group(1);
                                            strGroup11.getClass();
                                            int i9 = Integer.parseInt(strGroup11);
                                            String strGroup12 = matcher2.group(2);
                                            strGroup12.getClass();
                                            int i10 = Integer.parseInt(strGroup12);
                                            float f15 = i9 / jlVar.a;
                                            f6 = i10 / jlVar.b;
                                            f7 = f15;
                                            f3 = f7;
                                            f4 = f6;
                                            strQ3 = pb6.q(xmlPullParser, "displayAlign");
                                            if (strQ3 != null) {
                                                strQ6 = ml6.Q(strQ3);
                                                strQ6.getClass();
                                                if (strQ6.equals("center")) {
                                                    f5 = f + (f4 / 2.0f);
                                                    i2 = 1;
                                                } else if (strQ6.equals("after")) {
                                                    f5 = f;
                                                    i2 = 0;
                                                } else {
                                                    f5 = f + f4;
                                                    i2 = 2;
                                                }
                                            } else {
                                                f5 = f;
                                                i2 = 0;
                                            }
                                            float f16 = 1.0f / i;
                                            strQ4 = pb6.q(xmlPullParser, "writingMode");
                                            if (strQ4 != null) {
                                                strQ5 = ml6.Q(strQ4);
                                                strQ5.getClass();
                                                switch (strQ5.hashCode()) {
                                                    case 3694:
                                                        if (strQ5.equals("tb")) {
                                                            b = -1;
                                                        } else {
                                                            b = 0;
                                                        }
                                                        break;
                                                    case 3553396:
                                                        if (strQ5.equals("tblr")) {
                                                            b = -1;
                                                        } else {
                                                            b = 1;
                                                        }
                                                        break;
                                                    case 3553576:
                                                        if (strQ5.equals("tbrl")) {
                                                            b = -1;
                                                        } else {
                                                            b = 2;
                                                        }
                                                        break;
                                                    default:
                                                        b = -1;
                                                        break;
                                                }
                                                switch (b) {
                                                    case 0:
                                                    case 1:
                                                        i3 = i4;
                                                        break;
                                                    case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                                                        i3 = 1;
                                                        break;
                                                    default:
                                                        i4 = Integer.MIN_VALUE;
                                                        i3 = i4;
                                                        break;
                                                }
                                            } else {
                                                i4 = Integer.MIN_VALUE;
                                                i3 = i4;
                                            }
                                            ng7Var = new ng7(strQ10, f2, f5, 0, i2, f3, f4, 1, f16, i3);
                                        }
                                    } catch (NumberFormatException unused3) {
                                        bv0.v("Ignoring region with malformed extent: ", strQ11, "TtmlParser");
                                    }
                                } else {
                                    f3 = 1.0f;
                                    f4 = 1.0f;
                                    strQ3 = pb6.q(xmlPullParser, "displayAlign");
                                    if (strQ3 != null) {
                                        strQ6 = ml6.Q(strQ3);
                                        strQ6.getClass();
                                        if (strQ6.equals("center")) {
                                            f5 = f + (f4 / 2.0f);
                                            i2 = 1;
                                        } else if (strQ6.equals("after")) {
                                            f5 = f;
                                            i2 = 0;
                                        } else {
                                            f5 = f + f4;
                                            i2 = 2;
                                        }
                                    } else {
                                        f5 = f;
                                        i2 = 0;
                                    }
                                    float f17 = 1.0f / i;
                                    strQ4 = pb6.q(xmlPullParser, "writingMode");
                                    if (strQ4 != null) {
                                        strQ5 = ml6.Q(strQ4);
                                        strQ5.getClass();
                                        switch (strQ5.hashCode()) {
                                            case 3694:
                                                if (strQ5.equals("tb")) {
                                                    b = -1;
                                                } else {
                                                    b = 0;
                                                }
                                                break;
                                            case 3553396:
                                                if (strQ5.equals("tblr")) {
                                                    b = -1;
                                                } else {
                                                    b = 1;
                                                }
                                                break;
                                            case 3553576:
                                                if (strQ5.equals("tbrl")) {
                                                    b = -1;
                                                } else {
                                                    b = 2;
                                                }
                                                break;
                                            default:
                                                b = -1;
                                                break;
                                        }
                                        switch (b) {
                                            case 0:
                                            case 1:
                                                i3 = i4;
                                                break;
                                            case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                                                i3 = 1;
                                                break;
                                            default:
                                                i4 = Integer.MIN_VALUE;
                                                i3 = i4;
                                                break;
                                        }
                                    } else {
                                        i4 = Integer.MIN_VALUE;
                                        i3 = i4;
                                    }
                                    ng7Var = new ng7(strQ10, f2, f5, 0, i2, f3, f4, 1, f17, i3);
                                }
                            } catch (NumberFormatException unused4) {
                                q40.I("TtmlParser", "Ignoring region with malformed origin: ".concat(strQ11));
                            }
                        }
                    } else {
                        f = 0.0f;
                        f2 = 0.0f;
                        strQ2 = pb6.q(xmlPullParser, "extent");
                        if (strQ2 == null) {
                            strQ2 = og7Var.u;
                        }
                        if (strQ2 != null) {
                            matcher = pattern2.matcher(strQ2);
                            matcher2 = pattern.matcher(strQ2);
                            try {
                                if (matcher.matches()) {
                                    String strGroup13 = matcher.group(1);
                                    strGroup13.getClass();
                                    f7 = Float.parseFloat(strGroup13) / 100.0f;
                                    String strGroup14 = matcher.group(2);
                                    strGroup14.getClass();
                                    f6 = Float.parseFloat(strGroup14) / 100.0f;
                                    f3 = f7;
                                    f4 = f6;
                                    strQ3 = pb6.q(xmlPullParser, "displayAlign");
                                    if (strQ3 != null) {
                                        strQ6 = ml6.Q(strQ3);
                                        strQ6.getClass();
                                        if (strQ6.equals("center")) {
                                            f5 = f + (f4 / 2.0f);
                                            i2 = 1;
                                        } else if (strQ6.equals("after")) {
                                            f5 = f;
                                            i2 = 0;
                                        } else {
                                            f5 = f + f4;
                                            i2 = 2;
                                        }
                                    } else {
                                        f5 = f;
                                        i2 = 0;
                                    }
                                    float f18 = 1.0f / i;
                                    strQ4 = pb6.q(xmlPullParser, "writingMode");
                                    if (strQ4 != null) {
                                        strQ5 = ml6.Q(strQ4);
                                        strQ5.getClass();
                                        switch (strQ5.hashCode()) {
                                            case 3694:
                                                if (strQ5.equals("tb")) {
                                                    b = -1;
                                                } else {
                                                    b = 0;
                                                }
                                                break;
                                            case 3553396:
                                                if (strQ5.equals("tblr")) {
                                                    b = -1;
                                                } else {
                                                    b = 1;
                                                }
                                                break;
                                            case 3553576:
                                                if (strQ5.equals("tbrl")) {
                                                    b = -1;
                                                } else {
                                                    b = 2;
                                                }
                                                break;
                                            default:
                                                b = -1;
                                                break;
                                        }
                                        switch (b) {
                                            case 0:
                                            case 1:
                                                i3 = i4;
                                                break;
                                            case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                                                i3 = 1;
                                                break;
                                            default:
                                                i4 = Integer.MIN_VALUE;
                                                i3 = i4;
                                                break;
                                        }
                                    } else {
                                        i4 = Integer.MIN_VALUE;
                                        i3 = i4;
                                    }
                                    ng7Var = new ng7(strQ10, f2, f5, 0, i2, f3, f4, 1, f18, i3);
                                } else if (!matcher2.matches()) {
                                    bv0.v("Ignoring region with unsupported extent: ", strQ11, "TtmlParser");
                                    ng7Var = null;
                                } else if (jlVar == null) {
                                    bv0.v("Ignoring region with missing tts:extent: ", strQ11, "TtmlParser");
                                    ng7Var = null;
                                } else {
                                    String strGroup15 = matcher2.group(1);
                                    strGroup15.getClass();
                                    int i11 = Integer.parseInt(strGroup15);
                                    String strGroup16 = matcher2.group(2);
                                    strGroup16.getClass();
                                    int i12 = Integer.parseInt(strGroup16);
                                    float f19 = i11 / jlVar.a;
                                    f6 = i12 / jlVar.b;
                                    f7 = f19;
                                    f3 = f7;
                                    f4 = f6;
                                    strQ3 = pb6.q(xmlPullParser, "displayAlign");
                                    if (strQ3 != null) {
                                        strQ6 = ml6.Q(strQ3);
                                        strQ6.getClass();
                                        if (strQ6.equals("center")) {
                                            f5 = f + (f4 / 2.0f);
                                            i2 = 1;
                                        } else if (strQ6.equals("after")) {
                                            f5 = f;
                                            i2 = 0;
                                        } else {
                                            f5 = f + f4;
                                            i2 = 2;
                                        }
                                    } else {
                                        f5 = f;
                                        i2 = 0;
                                    }
                                    float f110 = 1.0f / i;
                                    strQ4 = pb6.q(xmlPullParser, "writingMode");
                                    if (strQ4 != null) {
                                        strQ5 = ml6.Q(strQ4);
                                        strQ5.getClass();
                                        switch (strQ5.hashCode()) {
                                            case 3694:
                                                if (strQ5.equals("tb")) {
                                                    b = -1;
                                                } else {
                                                    b = 0;
                                                }
                                                break;
                                            case 3553396:
                                                if (strQ5.equals("tblr")) {
                                                    b = -1;
                                                } else {
                                                    b = 1;
                                                }
                                                break;
                                            case 3553576:
                                                if (strQ5.equals("tbrl")) {
                                                    b = -1;
                                                } else {
                                                    b = 2;
                                                }
                                                break;
                                            default:
                                                b = -1;
                                                break;
                                        }
                                        switch (b) {
                                            case 0:
                                            case 1:
                                                i3 = i4;
                                                break;
                                            case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                                                i3 = 1;
                                                break;
                                            default:
                                                i4 = Integer.MIN_VALUE;
                                                i3 = i4;
                                                break;
                                        }
                                    } else {
                                        i4 = Integer.MIN_VALUE;
                                        i3 = i4;
                                    }
                                    ng7Var = new ng7(strQ10, f2, f5, 0, i2, f3, f4, 1, f110, i3);
                                }
                            } catch (NumberFormatException unused5) {
                                bv0.v("Ignoring region with malformed extent: ", strQ11, "TtmlParser");
                            }
                        } else {
                            f3 = 1.0f;
                            f4 = 1.0f;
                            strQ3 = pb6.q(xmlPullParser, "displayAlign");
                            if (strQ3 != null) {
                                strQ6 = ml6.Q(strQ3);
                                strQ6.getClass();
                                if (strQ6.equals("center")) {
                                    f5 = f + (f4 / 2.0f);
                                    i2 = 1;
                                } else if (strQ6.equals("after")) {
                                    f5 = f;
                                    i2 = 0;
                                } else {
                                    f5 = f + f4;
                                    i2 = 2;
                                }
                            } else {
                                f5 = f;
                                i2 = 0;
                            }
                            float f111 = 1.0f / i;
                            strQ4 = pb6.q(xmlPullParser, "writingMode");
                            if (strQ4 != null) {
                                strQ5 = ml6.Q(strQ4);
                                strQ5.getClass();
                                switch (strQ5.hashCode()) {
                                    case 3694:
                                        if (strQ5.equals("tb")) {
                                            b = -1;
                                        } else {
                                            b = 0;
                                        }
                                        break;
                                    case 3553396:
                                        if (strQ5.equals("tblr")) {
                                            b = -1;
                                        } else {
                                            b = 1;
                                        }
                                        break;
                                    case 3553576:
                                        if (strQ5.equals("tbrl")) {
                                            b = -1;
                                        } else {
                                            b = 2;
                                        }
                                        break;
                                    default:
                                        b = -1;
                                        break;
                                }
                                switch (b) {
                                    case 0:
                                    case 1:
                                        i3 = i4;
                                        break;
                                    case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                                        i3 = 1;
                                        break;
                                    default:
                                        i4 = Integer.MIN_VALUE;
                                        i3 = i4;
                                        break;
                                }
                            } else {
                                i4 = Integer.MIN_VALUE;
                                i3 = i4;
                            }
                            ng7Var = new ng7(strQ10, f2, f5, 0, i2, f3, f4, 1, f111, i3);
                        }
                    }
                } else {
                    ng7Var = null;
                }
                if (ng7Var != null) {
                    map2.put(ng7Var.a, ng7Var);
                }
            } else if (pb6.G(xmlPullParser, "metadata")) {
                do {
                    xmlPullParser.next();
                    if (pb6.G(xmlPullParser, "image") && (strQ = pb6.q(xmlPullParser, "id")) != null) {
                        map3.put(strQ, xmlPullParser.nextText());
                    }
                } while (!pb6.F(xmlPullParser, "metadata"));
            }
        } while (!pb6.F(xmlPullParser, "head"));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:6:0x003c */
    public static kg7 j(XmlPullParser xmlPullParser, kg7 kg7Var, HashMap map, lg7 lg7Var) throws n27 {
        long j;
        String[] strArrSplit;
        int attributeCount = xmlPullParser.getAttributeCount();
        String[] strArr = null;
        og7 og7VarK = k(xmlPullParser, null);
        String strSubstring = null;
        String str = "";
        long jL = -9223372036854775807L;
        long jL2 = -9223372036854775807L;
        long jL3 = -9223372036854775807L;
        for (int i = 0; i < attributeCount; i++) {
            String attributeName = xmlPullParser.getAttributeName(i);
            String attributeValue = xmlPullParser.getAttributeValue(i);
            attributeName.getClass();
            switch (attributeName) {
                case "region":
                    if (map.containsKey(attributeValue)) {
                        str = attributeValue;
                        continue;
                    }
                    break;
                case "dur":
                    jL3 = l(attributeValue, lg7Var);
                    break;
                case "end":
                    jL2 = l(attributeValue, lg7Var);
                    break;
                case "begin":
                    jL = l(attributeValue, lg7Var);
                    break;
                case "style":
                    String strTrim = attributeValue.trim();
                    if (strTrim.isEmpty()) {
                        strArrSplit = new String[0];
                    } else {
                        String str2 = sq7.a;
                        strArrSplit = strTrim.split("\\s+", -1);
                    }
                    if (strArrSplit.length > 0) {
                        strArr = strArrSplit;
                        break;
                    }
                    break;
                case "backgroundImage":
                    if (attributeValue.startsWith("#")) {
                        strSubstring = attributeValue.substring(1);
                        break;
                    }
                    break;
            }
        }
        if (kg7Var != null) {
            long j2 = kg7Var.d;
            if (j2 != -9223372036854775807L) {
                if (jL != -9223372036854775807L) {
                    jL += j2;
                }
                if (jL2 != -9223372036854775807L) {
                    jL2 += j2;
                }
            }
        }
        if (jL2 != -9223372036854775807L) {
            j = jL2;
        } else {
            if (jL3 != -9223372036854775807L) {
                jL2 = jL + jL3;
            } else if (kg7Var != null) {
                long j3 = kg7Var.e;
                if (j3 != -9223372036854775807L) {
                    j = j3;
                }
            }
            j = jL2;
        }
        return new kg7(xmlPullParser.getName(), null, jL, j, og7VarK, strArr, str, strSubstring, kg7Var);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:120:0x01a6 */
    /* JADX WARN: Code duplicated, block: B:145:0x0212 */
    /* JADX WARN: Code duplicated, block: B:188:0x02c8 */
    /* JADX WARN: Code duplicated, block: B:6:0x001e */
    /* JADX WARN: Code duplicated, block: B:80:0x0120 */
    public static og7 k(XmlPullParser xmlPullParser, og7 og7Var) {
        byte b;
        int i;
        int i2;
        int i3;
        y87 y87Var;
        int i4;
        int attributeCount = xmlPullParser.getAttributeCount();
        og7 og7VarA = og7Var;
        for (int i5 = 0; i5 < attributeCount; i5++) {
            String attributeValue = xmlPullParser.getAttributeValue(i5);
            String attributeName = xmlPullParser.getAttributeName(i5);
            attributeName.getClass();
            switch (attributeName) {
                case "fontStyle":
                    b = 0;
                    break;
                case "extent":
                    b = 1;
                    break;
                case "fontFamily":
                    b = 2;
                    break;
                case "textAlign":
                    b = 3;
                    break;
                case "origin":
                    b = 4;
                    break;
                case "textDecoration":
                    b = 5;
                    break;
                case "fontWeight":
                    b = 6;
                    break;
                case "id":
                    b = 7;
                    break;
                case "ruby":
                    b = 8;
                    break;
                case "color":
                    b = 9;
                    break;
                case "shear":
                    b = 10;
                    break;
                case "textCombine":
                    b = 11;
                    break;
                case "fontSize":
                    b = 12;
                    break;
                case "textEmphasis":
                    b = 13;
                    break;
                case "rubyPosition":
                    b = 14;
                    break;
                case "backgroundColor":
                    b = 15;
                    break;
                case "multiRowAlign":
                    b = 16;
                    break;
                default:
                    b = -1;
                    break;
            }
            Layout.Alignment alignment = null;
            switch (b) {
                case 0:
                    og7VarA = a(og7VarA);
                    og7VarA.i = "italic".equalsIgnoreCase(attributeValue) ? 1 : 0;
                    break;
                case 1:
                    og7VarA = a(og7VarA);
                    og7VarA.u = attributeValue;
                    break;
                case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                    og7VarA = a(og7VarA);
                    og7VarA.a = attributeValue;
                    break;
                case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                    og7VarA = a(og7VarA);
                    String strQ = ml6.Q(attributeValue);
                    strQ.getClass();
                    switch (strQ) {
                        case "center":
                            alignment = Layout.Alignment.ALIGN_CENTER;
                            break;
                        case "end":
                        case "right":
                            alignment = Layout.Alignment.ALIGN_OPPOSITE;
                            break;
                        case "left":
                        case "start":
                            alignment = Layout.Alignment.ALIGN_NORMAL;
                            break;
                    }
                    og7VarA.o = alignment;
                    break;
                case ma5.LONG_FIELD_NUMBER /* 4 */:
                    og7VarA = a(og7VarA);
                    og7VarA.t = attributeValue;
                    break;
                case ma5.STRING_FIELD_NUMBER /* 5 */:
                    String strQ2 = ml6.Q(attributeValue);
                    strQ2.getClass();
                    switch (strQ2) {
                        case "nounderline":
                            og7VarA = a(og7VarA);
                            og7VarA.g = 0;
                            break;
                        case "underline":
                            og7VarA = a(og7VarA);
                            og7VarA.g = 1;
                            break;
                        case "nolinethrough":
                            og7VarA = a(og7VarA);
                            og7VarA.f = 0;
                            break;
                        case "linethrough":
                            og7VarA = a(og7VarA);
                            og7VarA.f = 1;
                            break;
                    }
                    break;
                case ma5.STRING_SET_FIELD_NUMBER /* 6 */:
                    og7VarA = a(og7VarA);
                    og7VarA.h = "bold".equalsIgnoreCase(attributeValue) ? 1 : 0;
                    break;
                case ma5.DOUBLE_FIELD_NUMBER /* 7 */:
                    if ("style".equals(xmlPullParser.getName())) {
                        og7VarA = a(og7VarA);
                        og7VarA.l = attributeValue;
                    }
                    break;
                case ma5.BYTES_FIELD_NUMBER /* 8 */:
                    String strQ3 = ml6.Q(attributeValue);
                    strQ3.getClass();
                    switch (strQ3) {
                        case "baseContainer":
                        case "base":
                            og7VarA = a(og7VarA);
                            og7VarA.m = 2;
                            break;
                        case "container":
                            og7VarA = a(og7VarA);
                            og7VarA.m = 1;
                            break;
                        case "delimiter":
                            og7VarA = a(og7VarA);
                            og7VarA.m = 4;
                            break;
                        case "textContainer":
                        case "text":
                            og7VarA = a(og7VarA);
                            og7VarA.m = 3;
                            break;
                    }
                    break;
                case 9:
                    og7VarA = a(og7VarA);
                    try {
                        og7VarA.b = ul0.a(attributeValue, false);
                        og7VarA.c = true;
                    } catch (IllegalArgumentException unused) {
                        bv0.v("Failed parsing color value: ", attributeValue, "TtmlParser");
                    }
                    break;
                case 10:
                    og7 og7VarA2 = a(og7VarA);
                    Matcher matcher = B.matcher(attributeValue);
                    float fMin = Float.MAX_VALUE;
                    if (matcher.matches()) {
                        try {
                            String strGroup = matcher.group(1);
                            strGroup.getClass();
                            fMin = Math.min(100.0f, Math.max(-100.0f, Float.parseFloat(strGroup)));
                        } catch (NumberFormatException e) {
                            q40.J("TtmlParser", "Failed to parse shear: " + attributeValue, e);
                        }
                    } else {
                        bv0.v("Invalid value for shear: ", attributeValue, "TtmlParser");
                    }
                    og7VarA2.s = fMin;
                    og7VarA = og7VarA2;
                    break;
                case 11:
                    String strQ4 = ml6.Q(attributeValue);
                    strQ4.getClass();
                    if (strQ4.equals("all")) {
                        og7VarA = a(og7VarA);
                        og7VarA.q = 1;
                    } else if (strQ4.equals("none")) {
                        og7VarA = a(og7VarA);
                        og7VarA.q = 0;
                    }
                    break;
                case 12:
                    try {
                        og7VarA = a(og7VarA);
                        e(attributeValue, og7VarA);
                    } catch (n27 unused2) {
                        bv0.v("Failed parsing fontSize value: ", attributeValue, "TtmlParser");
                    }
                    break;
                case 13:
                    og7VarA = a(og7VarA);
                    Pattern pattern = y87.d;
                    if (attributeValue == null) {
                        y87Var = null;
                    } else {
                        String strQ5 = ml6.Q(attributeValue.trim());
                        if (strQ5.isEmpty()) {
                            y87Var = null;
                        } else {
                            String[] strArrSplit = TextUtils.split(strQ5, y87.d);
                            int length = strArrSplit.length;
                            s33 s33VarJ = length != 0 ? length != 1 ? s33.j(strArrSplit.length, (Object[]) strArrSplit.clone()) : new xq6(strArrSplit[0]) : n06.G;
                            String str = (String) sn2.l("outside", ej2.v(y87.h, s33VarJ));
                            int iHashCode = str.hashCode();
                            if (iHashCode == -1392885889) {
                                str.equals("before");
                                i = 1;
                            } else if (iHashCode != -1106037339) {
                                if (iHashCode == 92734940 && str.equals("after")) {
                                    i = 2;
                                } else {
                                    i = 1;
                                }
                            } else if (str.equals("outside")) {
                                i = -2;
                            } else {
                                i = 1;
                            }
                            il6 il6VarV = ej2.v(y87.e, s33VarJ);
                            if (il6VarV.isEmpty()) {
                                il6 il6VarV2 = ej2.v(y87.g, s33VarJ);
                                il6 il6VarV3 = ej2.v(y87.f, s33VarJ);
                                if (il6VarV2.isEmpty() && il6VarV3.isEmpty()) {
                                    y87Var = new y87(-1, 0, i);
                                } else {
                                    String str2 = (String) sn2.l("filled", il6VarV2);
                                    int iHashCode2 = str2.hashCode();
                                    if (iHashCode2 == -1274499742) {
                                        str2.equals("filled");
                                        i2 = 1;
                                    } else if (iHashCode2 == 3417674 && str2.equals("open")) {
                                        i2 = 2;
                                    } else {
                                        i2 = 1;
                                    }
                                    String str3 = (String) sn2.l("circle", il6VarV3);
                                    int iHashCode3 = str3.hashCode();
                                    if (iHashCode3 == -1360216880) {
                                        str3.equals("circle");
                                        i3 = 1;
                                    } else if (iHashCode3 != -905816648) {
                                        if (iHashCode3 == 99657 && str3.equals("dot")) {
                                            i3 = 2;
                                        } else {
                                            i3 = 1;
                                        }
                                    } else if (str3.equals("sesame")) {
                                        i3 = 3;
                                    } else {
                                        i3 = 1;
                                    }
                                    y87Var = new y87(i3, i2, i);
                                }
                            } else {
                                String str4 = (String) new b93(il6VarV).next();
                                int iHashCode4 = str4.hashCode();
                                if (iHashCode4 == 3005871) {
                                    str4.equals("auto");
                                    i4 = -1;
                                } else if (iHashCode4 == 3387192 && str4.equals("none")) {
                                    i4 = 0;
                                } else {
                                    i4 = -1;
                                }
                                y87Var = new y87(i4, 0, i);
                            }
                        }
                    }
                    og7VarA.r = y87Var;
                    break;
                case 14:
                    String strQ6 = ml6.Q(attributeValue);
                    strQ6.getClass();
                    if (strQ6.equals("before")) {
                        og7VarA = a(og7VarA);
                        og7VarA.n = 1;
                    } else if (strQ6.equals("after")) {
                        og7VarA = a(og7VarA);
                        og7VarA.n = 2;
                    }
                    break;
                case 15:
                    og7VarA = a(og7VarA);
                    try {
                        og7VarA.d = ul0.a(attributeValue, false);
                        og7VarA.e = true;
                    } catch (IllegalArgumentException unused3) {
                        bv0.v("Failed parsing background value: ", attributeValue, "TtmlParser");
                    }
                    break;
                case 16:
                    og7VarA = a(og7VarA);
                    String strQ7 = ml6.Q(attributeValue);
                    strQ7.getClass();
                    switch (strQ7) {
                        case "center":
                            alignment = Layout.Alignment.ALIGN_CENTER;
                            break;
                        case "end":
                        case "right":
                            alignment = Layout.Alignment.ALIGN_OPPOSITE;
                            break;
                        case "left":
                        case "start":
                            alignment = Layout.Alignment.ALIGN_NORMAL;
                            break;
                    }
                    og7VarA.p = alignment;
                    break;
            }
        }
        return og7VarA;
    }

    public static long l(String str, lg7 lg7Var) throws n27 {
        double d;
        double d2;
        Matcher matcher = y.matcher(str);
        if (matcher.matches()) {
            String strGroup = matcher.group(1);
            strGroup.getClass();
            double d3 = Long.parseLong(strGroup) * 3600;
            String strGroup2 = matcher.group(2);
            strGroup2.getClass();
            double d4 = d3 + (Long.parseLong(strGroup2) * 60);
            String strGroup3 = matcher.group(3);
            strGroup3.getClass();
            double d5 = d4 + Long.parseLong(strGroup3);
            String strGroup4 = matcher.group(4);
            double d6 = d5 + (strGroup4 != null ? Double.parseDouble(strGroup4) : 0.0d);
            String strGroup5 = matcher.group(5);
            double d7 = d6 + (strGroup5 != null ? Long.parseLong(strGroup5) / lg7Var.a : 0.0d);
            String strGroup6 = matcher.group(6);
            return (long) ((d7 + (strGroup6 != null ? (Long.parseLong(strGroup6) / ((double) lg7Var.b)) / ((double) lg7Var.a) : 0.0d)) * 1000000.0d);
        }
        Matcher matcher2 = z.matcher(str);
        if (!matcher2.matches()) {
            throw new n27(dr0.i("Malformed time expression: ", str));
        }
        String strGroup7 = matcher2.group(1);
        strGroup7.getClass();
        double d8 = Double.parseDouble(strGroup7);
        String strGroup8 = matcher2.group(2);
        strGroup8.getClass();
        switch (strGroup8) {
            case "f":
                d = lg7Var.a;
                d8 /= d;
                return (long) (d8 * 1000000.0d);
            case "h":
                d2 = 3600.0d;
                break;
            case "m":
                d2 = 60.0d;
                break;
            case "t":
                d = lg7Var.c;
                d8 /= d;
                return (long) (d8 * 1000000.0d);
            case "ms":
                d = 1000.0d;
                d8 /= d;
                return (long) (d8 * 1000000.0d);
            default:
                return (long) (d8 * 1000000.0d);
        }
        d8 *= d2;
        return (long) (d8 * 1000000.0d);
    }

    public static jl m(XmlPullParser xmlPullParser) {
        String strQ = pb6.q(xmlPullParser, "extent");
        if (strQ == null) {
            return null;
        }
        Matcher matcher = D.matcher(strQ);
        if (!matcher.matches()) {
            q40.I("TtmlParser", "Ignoring non-pixel tts extent: ".concat(strQ));
            return null;
        }
        try {
            String strGroup = matcher.group(1);
            strGroup.getClass();
            int i = Integer.parseInt(strGroup);
            String strGroup2 = matcher.group(2);
            strGroup2.getClass();
            return new jl(i, Integer.parseInt(strGroup2));
        } catch (NumberFormatException unused) {
            q40.I("TtmlParser", "Ignoring malformed tts extent: ".concat(strQ));
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v12 */
    /* JADX WARN: Type inference failed for: r16v13 */
    /* JADX WARN: Type inference failed for: r16v14 */
    /* JADX WARN: Type inference failed for: r16v2, types: [l27] */
    /* JADX WARN: Type inference failed for: r16v3, types: [l27] */
    /* JADX WARN: Type inference failed for: r16v4 */
    /* JADX WARN: Type inference failed for: r16v5 */
    /* JADX WARN: Type inference failed for: r16v6 */
    /* JADX WARN: Type inference failed for: r16v7 */
    /* JADX WARN: Type inference failed for: r16v8 */
    public final l27 c(byte[] bArr, int i, int i2) {
        XmlPullParserException e;
        ?? r16;
        IOException e2;
        ?? r17;
        Object obj;
        Object obj2 = null;
        obj2 = null;
        obj2 = null;
        try {
            XmlPullParser xmlPullParserNewPullParser = this.x.newPullParser();
            HashMap map = new HashMap();
            HashMap map2 = new HashMap();
            HashMap map3 = new HashMap();
            ?? r18 = -2147483648;
            map2.put("", new ng7("", -3.4028235E38f, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, Integer.MIN_VALUE, -3.4028235E38f, Integer.MIN_VALUE));
            xmlPullParserNewPullParser.setInput(new ByteArrayInputStream(bArr, i, i2), null);
            ArrayDeque arrayDeque = new ArrayDeque();
            int eventType = xmlPullParserNewPullParser.getEventType();
            lg7 lg7VarH = F;
            int iD = 15;
            int i3 = 0;
            nc1 nc1Var = null;
            jl jlVarM = null;
            while (eventType != 1) {
                try {
                    kg7 kg7Var = (kg7) arrayDeque.peek();
                    if (i3 == 0) {
                        String name = xmlPullParserNewPullParser.getName();
                        obj = obj2;
                        if (eventType == 2) {
                            if ("tt".equals(name)) {
                                lg7VarH = h(xmlPullParserNewPullParser);
                                iD = d(xmlPullParserNewPullParser);
                                jlVarM = m(xmlPullParserNewPullParser);
                            }
                            lg7 lg7Var = lg7VarH;
                            int i4 = iD;
                            jl jlVar = jlVarM;
                            if (!b(name)) {
                                q40.u("TtmlParser", "Ignoring unsupported tag: " + xmlPullParserNewPullParser.getName());
                                i3++;
                            } else if ("head".equals(name)) {
                                i(xmlPullParserNewPullParser, map, i4, jlVar, map2, map3);
                            } else {
                                try {
                                    kg7 kg7VarJ = j(xmlPullParserNewPullParser, kg7Var, map2, lg7Var);
                                    arrayDeque.push(kg7VarJ);
                                    if (kg7Var != null) {
                                        if (kg7Var.m == null) {
                                            kg7Var.m = new ArrayList();
                                        }
                                        kg7Var.m.add(kg7VarJ);
                                    }
                                } catch (n27 e3) {
                                    q40.J("TtmlParser", "Suppressing parser error", e3);
                                    i3++;
                                }
                            }
                            jlVarM = jlVar;
                            iD = i4;
                            lg7VarH = lg7Var;
                        } else if (eventType == 4) {
                            kg7Var.getClass();
                            kg7 kg7VarA = kg7.a(xmlPullParserNewPullParser.getText());
                            if (kg7Var.m == null) {
                                kg7Var.m = new ArrayList();
                            }
                            kg7Var.m.add(kg7VarA);
                        } else if (eventType == 3) {
                            if (xmlPullParserNewPullParser.getName().equals("tt")) {
                                kg7 kg7Var2 = (kg7) arrayDeque.peek();
                                kg7Var2.getClass();
                                nc1Var = new nc1(kg7Var2, map, map2, map3);
                            }
                            arrayDeque.pop();
                        }
                    } else {
                        obj = obj2;
                        if (eventType == 2) {
                            i3++;
                        } else if (eventType == 3) {
                            i3--;
                        }
                    }
                    xmlPullParserNewPullParser.next();
                    eventType = xmlPullParserNewPullParser.getEventType();
                    obj2 = obj;
                    r18 = obj;
                } catch (IOException e4) {
                    e2 = e4;
                    r17 = r18;
                    c82.m("Unexpected error when reading input.", e2);
                    return r17;
                } catch (XmlPullParserException e5) {
                    e = e5;
                    r16 = r18;
                    c82.m("Unable to decode source", e);
                    return r16;
                }
            }
            r18 = obj2;
            nc1Var.getClass();
            return nc1Var;
        } catch (IOException e6) {
            e2 = e6;
            r17 = obj2;
        } catch (XmlPullParserException e7) {
            e = e7;
            r16 = obj2;
        }
    }

    public final void f(byte[] bArr, int i, int i2, u27 u27Var, bs0 bs0Var) {
        tn2.F(c(bArr, i, i2), u27Var, bs0Var);
    }

    public final int g() {
        return 1;
    }
}
