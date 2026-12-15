package defpackage;

import android.graphics.Matrix;
import android.util.Log;
import android.util.Xml;
import com.truecaller.android.sdk.oAuth.TcSdkOptions;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.zip.GZIPInputStream;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.parsers.SAXParserFactory;
import org.xml.sax.Attributes;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;
import org.xml.sax.XMLReader;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class eb6 {
    public int d;
    public ja6 a = null;
    public o96 b = null;
    public boolean c = false;
    public boolean e = false;
    public cb6 f = null;
    public StringBuilder g = null;
    public boolean h = false;
    public StringBuilder i = null;

    public static Matrix A(String str) throws va6 {
        Matrix matrix = new Matrix();
        z40 z40Var = new z40(str);
        z40Var.R();
        while (!z40Var.x()) {
            String str2 = (String) z40Var.c;
            String strSubstring = null;
            if (!z40Var.x()) {
                int i = z40Var.a;
                int iCharAt = str2.charAt(i);
                while (true) {
                    if ((iCharAt >= 97 && iCharAt <= 122) || (iCharAt >= 65 && iCharAt <= 90)) {
                        iCharAt = z40Var.h();
                    }
                }
                int i2 = z40Var.a;
                while (z40.A(iCharAt)) {
                    iCharAt = z40Var.h();
                }
                if (iCharAt == 40) {
                    z40Var.a++;
                    strSubstring = str2.substring(i, i2);
                } else {
                    z40Var.a = i;
                }
            }
            if (strSubstring == null) {
                throw new va6("Bad transform function encountered in transform list: ".concat(str));
            }
            switch (strSubstring) {
                case "matrix":
                    z40Var.R();
                    float fD = z40Var.D();
                    z40Var.Q();
                    float fD2 = z40Var.D();
                    z40Var.Q();
                    float fD3 = z40Var.D();
                    z40Var.Q();
                    float fD4 = z40Var.D();
                    z40Var.Q();
                    float fD5 = z40Var.D();
                    z40Var.Q();
                    float fD6 = z40Var.D();
                    z40Var.R();
                    if (Float.isNaN(fD6) || !z40Var.t(')')) {
                        throw new va6("Invalid transform list: ".concat(str));
                    }
                    Matrix matrix2 = new Matrix();
                    matrix2.setValues(new float[]{fD, fD3, fD5, fD2, fD4, fD6, 0.0f, 0.0f, 1.0f});
                    matrix.preConcat(matrix2);
                    break;
                    break;
                case "rotate":
                    z40Var.R();
                    float fD7 = z40Var.D();
                    float fN = z40Var.N();
                    float fN2 = z40Var.N();
                    z40Var.R();
                    if (Float.isNaN(fD7) || !z40Var.t(')')) {
                        throw new va6("Invalid transform list: ".concat(str));
                    }
                    if (Float.isNaN(fN)) {
                        matrix.preRotate(fD7);
                    } else {
                        if (Float.isNaN(fN2)) {
                            throw new va6("Invalid transform list: ".concat(str));
                        }
                        matrix.preRotate(fD7, fN, fN2);
                    }
                    break;
                    break;
                case "scale":
                    z40Var.R();
                    float fD8 = z40Var.D();
                    float fN3 = z40Var.N();
                    z40Var.R();
                    if (Float.isNaN(fD8) || !z40Var.t(')')) {
                        throw new va6("Invalid transform list: ".concat(str));
                    }
                    if (!Float.isNaN(fN3)) {
                        matrix.preScale(fD8, fN3);
                    } else {
                        matrix.preScale(fD8, fD8);
                    }
                    break;
                    break;
                case "skewX":
                    z40Var.R();
                    float fD9 = z40Var.D();
                    z40Var.R();
                    if (Float.isNaN(fD9) || !z40Var.t(')')) {
                        throw new va6("Invalid transform list: ".concat(str));
                    }
                    matrix.preSkew((float) Math.tan(Math.toRadians(fD9)), 0.0f);
                    break;
                    break;
                case "skewY":
                    z40Var.R();
                    float fD10 = z40Var.D();
                    z40Var.R();
                    if (Float.isNaN(fD10) || !z40Var.t(')')) {
                        throw new va6("Invalid transform list: ".concat(str));
                    }
                    matrix.preSkew(0.0f, (float) Math.tan(Math.toRadians(fD10)));
                    break;
                    break;
                case "translate":
                    z40Var.R();
                    float fD11 = z40Var.D();
                    float fN4 = z40Var.N();
                    z40Var.R();
                    if (Float.isNaN(fD11) || !z40Var.t(')')) {
                        throw new va6("Invalid transform list: ".concat(str));
                    }
                    if (!Float.isNaN(fN4)) {
                        matrix.preTranslate(fD11, fN4);
                    } else {
                        matrix.preTranslate(fD11, 0.0f);
                    }
                    break;
                    break;
                default:
                    throw new va6(dr0.j("Invalid transform list fn: ", strSubstring, ")"));
            }
            if (z40Var.x()) {
                return matrix;
            }
            z40Var.Q();
        }
        return matrix;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:150:0x0270 */
    /* JADX WARN: Code duplicated, block: B:174:0x02b2 */
    /* JADX WARN: Code duplicated, block: B:235:0x037e */
    /* JADX WARN: Code duplicated, block: B:310:0x0492 */
    /* JADX WARN: Code duplicated, block: B:343:0x04eb */
    /* JADX WARN: Code duplicated, block: B:388:0x058a */
    public static void D(k96 k96Var, String str, String str2) {
        Boolean bool;
        int i;
        String strH;
        w86 w86VarT;
        String strSubstring;
        w86 w86VarT2;
        int i2;
        int i3;
        w86 w86VarE;
        w86[] w86VarArr;
        int i4;
        int i5;
        if (str2.length() == 0 || str2.equals("inherit")) {
            return;
        }
        int iOrdinal = bb6.a(str).ordinal();
        int i6 = 5;
        if (iOrdinal == 1) {
            fk6 fk6Var = null;
            if (!"auto".equals(str2) && str2.startsWith("rect(")) {
                z40 z40Var = new z40(str2.substring(5));
                z40Var.R();
                w86 w86VarV = v(z40Var);
                z40Var.Q();
                w86 w86VarV2 = v(z40Var);
                z40Var.Q();
                w86 w86VarV3 = v(z40Var);
                z40Var.Q();
                w86 w86VarV4 = v(z40Var);
                z40Var.R();
                if (z40Var.t(')') || z40Var.x()) {
                    fk6Var = new fk6();
                    fk6Var.x = w86VarV;
                    fk6Var.y = w86VarV2;
                    fk6Var.z = w86VarV3;
                    fk6Var.A = w86VarV4;
                }
            }
            fk6 fk6Var2 = fk6Var;
            k96Var.M = fk6Var2;
            if (fk6Var2 != null) {
                k96Var.x |= 1048576;
                return;
            }
            return;
        }
        if (iOrdinal == 2) {
            k96Var.U = s(str2);
            k96Var.x |= 268435456;
            return;
        }
        if (iOrdinal == 4) {
            k96Var.h0 = "nonzero".equals(str2) ? 1 : "evenodd".equals(str2) ? 2 : 0;
            k96Var.x |= 536870912;
        }
        try {
            if (iOrdinal == 5) {
                k96Var.H = o(str2);
                k96Var.x |= 4096;
                return;
            }
            if (iOrdinal == 8) {
                int i7 = str2.equals("ltr") ? 1 : !str2.equals("rtl") ? 0 : 2;
                k96Var.f0 = i7;
                if (i7 != 0) {
                    k96Var.x |= 68719476736L;
                    return;
                }
                return;
            }
            if (iOrdinal == 35) {
                k96Var.V = s(str2);
                k96Var.x |= 1073741824;
                return;
            }
            if (iOrdinal == 40) {
                k96Var.G = w(str2);
                k96Var.x |= 2048;
                return;
            }
            if (iOrdinal == 42) {
                switch (str2) {
                    case "hidden":
                    case "scroll":
                        bool = Boolean.FALSE;
                        break;
                    case "auto":
                    case "visible":
                        bool = Boolean.TRUE;
                        break;
                    default:
                        bool = null;
                        break;
                }
                k96Var.L = bool;
                if (bool != null) {
                    k96Var.x |= 524288;
                    return;
                }
                return;
            }
            if (iOrdinal == 78) {
                int i8 = str2.equals("none") ? 1 : !str2.equals("non-scaling-stroke") ? 0 : 2;
                k96Var.i0 = i8;
                if (i8 != 0) {
                    k96Var.x |= 34359738368L;
                    return;
                }
                return;
            }
            o86 o86Var = o86.x;
            if (iOrdinal == 58) {
                if (str2.equals("currentColor")) {
                    k96Var.W = o86Var;
                } else {
                    try {
                        k96Var.W = o(str2);
                    } catch (va6 e) {
                        Log.w("SVGParser", e.getMessage());
                        return;
                    }
                }
                k96Var.x |= 2147483648L;
                return;
            }
            if (iOrdinal == 59) {
                k96Var.X = w(str2);
                k96Var.x |= 4294967296L;
                return;
            }
            if (iOrdinal == 74) {
                switch (str2) {
                    case "middle":
                        i = 2;
                        break;
                    case "end":
                        i = 3;
                        break;
                    case "start":
                        i = 1;
                        break;
                    default:
                        i = 0;
                        break;
                }
                k96Var.g0 = i;
                if (i != 0) {
                    k96Var.x |= 262144;
                    return;
                }
                return;
            }
            if (iOrdinal == 75) {
                switch (str2) {
                    case "line-through":
                        i6 = 4;
                        break;
                    case "underline":
                        i6 = 2;
                        break;
                    case "none":
                        i6 = 1;
                        break;
                    case "blink":
                        break;
                    case "overline":
                        i6 = 3;
                        break;
                    default:
                        i6 = 0;
                        break;
                }
                k96Var.e0 = i6;
                if (i6 != 0) {
                    k96Var.x |= 131072;
                    return;
                }
                return;
            }
            switch (iOrdinal) {
                case 14:
                    if (str2.indexOf(124) < 0) {
                        if ("|inline|block|list-item|run-in|compact|marker|table|inline-table|table-row-group|table-header-group|table-footer-group|table-row|table-column-group|table-column|table-cell|table-caption|none|".contains("|" + str2 + '|')) {
                            k96Var.Q = Boolean.valueOf(!str2.equals("none"));
                            k96Var.x |= 16777216;
                            break;
                        }
                    }
                    break;
                case 15:
                    t96 t96VarX = x(str2);
                    k96Var.y = t96VarX;
                    if (t96VarX != null) {
                        k96Var.x |= 1;
                    }
                    break;
                case 16:
                    int i9 = "nonzero".equals(str2) ? 1 : "evenodd".equals(str2) ? 2 : 0;
                    k96Var.a0 = i9;
                    if (i9 != 0) {
                        k96Var.x |= 2;
                    }
                    break;
                case 17:
                    Float fW = w(str2);
                    k96Var.z = fW;
                    if (fW != null) {
                        k96Var.x |= 4;
                    }
                    break;
                case TcSdkOptions.SDK_CONSENT_HEADING_MANAGE_YOUR_DETAILS_WITH /* 18 */:
                    if ("|caption|icon|menu|message-box|small-caption|status-bar|".contains("|" + str2 + '|')) {
                        z40 z40Var2 = new z40(str2);
                        Integer num = null;
                        String str3 = null;
                        int i10 = 0;
                        while (true) {
                            strH = z40Var2.H('/', false);
                            z40Var2.R();
                            if (strH == null) {
                                break;
                            } else if (num == null || i10 == 0) {
                                if (!strH.equals("normal") && (num != null || (num = (Integer) za6.a.get(strH)) == null)) {
                                    if (i10 == 0) {
                                        switch (strH) {
                                            case "oblique":
                                                i10 = 3;
                                                break;
                                            case "italic":
                                                i10 = 2;
                                                break;
                                            case "normal":
                                                i10 = 1;
                                                break;
                                            default:
                                                i10 = 0;
                                                break;
                                        }
                                        if (i10 != 0) {
                                            continue;
                                        }
                                    }
                                    if (str3 == null && strH.equals("small-caps")) {
                                        str3 = strH;
                                    }
                                }
                            }
                        }
                        try {
                            w86VarT = (w86) ya6.a.get(strH);
                            if (w86VarT == null) {
                                w86VarT = t(strH);
                            }
                        } catch (va6 unused) {
                            w86VarT = null;
                        }
                        if (z40Var2.t('/')) {
                            z40Var2.R();
                            String strG = z40Var2.G();
                            if (strG != null) {
                                t(strG);
                            }
                            z40Var2.R();
                        }
                        if (z40Var2.x()) {
                            strSubstring = null;
                        } else {
                            int i11 = z40Var2.a;
                            z40Var2.a = z40Var2.b;
                            strSubstring = ((String) z40Var2.c).substring(i11);
                        }
                        k96Var.I = r(strSubstring);
                        k96Var.J = w86VarT;
                        k96Var.K = Integer.valueOf(num == null ? 400 : num.intValue());
                        if (i10 == 0) {
                            i10 = 1;
                        }
                        k96Var.d0 = i10;
                        k96Var.x |= 122880;
                        break;
                    }
                    break;
                case TcSdkOptions.SDK_CONSENT_HEADING_LOGIN_TO_WITH_ONE_TAP /* 19 */:
                    ArrayList arrayListR = r(str2);
                    k96Var.I = arrayListR;
                    if (arrayListR != null) {
                        k96Var.x |= 8192;
                    }
                    break;
                case TcSdkOptions.SDK_CONSENT_HEADING_SUBSCRIBE_TO /* 20 */:
                    try {
                        w86 w86Var = (w86) ya6.a.get(str2);
                        w86VarT2 = w86Var == null ? t(str2) : w86Var;
                    } catch (va6 unused2) {
                        w86VarT2 = null;
                    }
                    k96Var.J = w86VarT2;
                    if (w86VarT2 != null) {
                        k96Var.x |= 16384;
                    }
                    break;
                case TcSdkOptions.SDK_CONSENT_HEADING_GET_UPDATES_FROM /* 21 */:
                    Integer num2 = (Integer) za6.a.get(str2);
                    k96Var.K = num2;
                    if (num2 != null) {
                        k96Var.x |= 32768;
                    }
                    break;
                case TcSdkOptions.SDK_CONSENT_HEADING_CONTINUE_READING_ON /* 22 */:
                    switch (str2) {
                        case "oblique":
                            i2 = 3;
                            break;
                        case "italic":
                            i2 = 2;
                            break;
                        case "normal":
                            i2 = 1;
                            break;
                        default:
                            i2 = 0;
                            break;
                    }
                    k96Var.d0 = i2;
                    if (i2 != 0) {
                        k96Var.x |= 65536;
                    }
                    break;
                default:
                    switch (iOrdinal) {
                        case 27:
                            switch (str2) {
                                case "optimizeQuality":
                                    i3 = 2;
                                    break;
                                case "auto":
                                    i3 = 1;
                                    break;
                                case "optimizeSpeed":
                                    i3 = 3;
                                    break;
                                default:
                                    i3 = 0;
                                    break;
                            }
                            k96Var.j0 = i3;
                            if (i3 != 0) {
                                k96Var.x |= 137438953472L;
                            }
                            break;
                        case 28:
                            String strS = s(str2);
                            k96Var.N = strS;
                            k96Var.O = strS;
                            k96Var.P = strS;
                            k96Var.x |= 14680064;
                            break;
                        case 29:
                            k96Var.N = s(str2);
                            k96Var.x |= 2097152;
                            break;
                        case 30:
                            k96Var.O = s(str2);
                            k96Var.x |= 4194304;
                            break;
                        case 31:
                            k96Var.P = s(str2);
                            k96Var.x |= 8388608;
                            break;
                        default:
                            switch (iOrdinal) {
                                case 62:
                                    if (str2.equals("currentColor")) {
                                        k96Var.S = o86Var;
                                    } else {
                                        try {
                                            k96Var.S = o(str2);
                                        } catch (va6 e2) {
                                            Log.w("SVGParser", e2.getMessage());
                                            return;
                                        }
                                    }
                                    k96Var.x |= 67108864;
                                    break;
                                case 63:
                                    k96Var.T = w(str2);
                                    k96Var.x |= 134217728;
                                    break;
                                case 64:
                                    t96 t96VarX2 = x(str2);
                                    k96Var.A = t96VarX2;
                                    if (t96VarX2 != null) {
                                        k96Var.x |= 8;
                                    }
                                    break;
                                case 65:
                                    if (!"none".equals(str2)) {
                                        z40 z40Var3 = new z40(str2);
                                        z40Var3.R();
                                        if (z40Var3.x() || (w86VarE = z40Var3.E()) == null || w86VarE.f()) {
                                            w86VarArr = null;
                                        } else {
                                            float f = w86VarE.x;
                                            ArrayList arrayList = new ArrayList();
                                            arrayList.add(w86VarE);
                                            while (true) {
                                                if (!z40Var3.x()) {
                                                    z40Var3.Q();
                                                    w86 w86VarE2 = z40Var3.E();
                                                    if (w86VarE2 != null && !w86VarE2.f()) {
                                                        arrayList.add(w86VarE2);
                                                        f += w86VarE2.x;
                                                    }
                                                } else if (f != 0.0f) {
                                                    w86VarArr = (w86[]) arrayList.toArray(new w86[arrayList.size()]);
                                                }
                                                w86VarArr = null;
                                            }
                                        }
                                        k96Var.E = w86VarArr;
                                        if (w86VarArr != null) {
                                            k96Var.x |= 512;
                                        }
                                    } else {
                                        k96Var.E = null;
                                        k96Var.x |= 512;
                                    }
                                    break;
                                case 66:
                                    k96Var.F = t(str2);
                                    k96Var.x |= 1024;
                                    break;
                                case 67:
                                    if ("butt".equals(str2)) {
                                        i4 = 1;
                                    } else if ("round".equals(str2)) {
                                        i4 = 2;
                                    } else {
                                        i4 = "square".equals(str2) ? 3 : 0;
                                    }
                                    k96Var.b0 = i4;
                                    if (i4 != 0) {
                                        k96Var.x |= 64;
                                    }
                                    break;
                                case 68:
                                    if ("miter".equals(str2)) {
                                        i5 = 1;
                                    } else if ("round".equals(str2)) {
                                        i5 = 2;
                                    } else {
                                        i5 = "bevel".equals(str2) ? 3 : 0;
                                    }
                                    k96Var.c0 = i5;
                                    if (i5 != 0) {
                                        k96Var.x |= 128;
                                    }
                                    break;
                                case 69:
                                    k96Var.D = Float.valueOf(q(str2));
                                    k96Var.x |= 256;
                                    break;
                                case 70:
                                    Float fW2 = w(str2);
                                    k96Var.B = fW2;
                                    if (fW2 != null) {
                                        k96Var.x |= 16;
                                    }
                                    break;
                                case 71:
                                    k96Var.C = t(str2);
                                    k96Var.x |= 32;
                                    break;
                                default:
                                    switch (iOrdinal) {
                                        case 88:
                                            if (str2.equals("currentColor")) {
                                                k96Var.Y = o86Var;
                                            } else {
                                                try {
                                                    k96Var.Y = o(str2);
                                                } catch (va6 e3) {
                                                    Log.w("SVGParser", e3.getMessage());
                                                    return;
                                                }
                                            }
                                            k96Var.x |= 8589934592L;
                                            break;
                                        case 89:
                                            k96Var.Z = w(str2);
                                            k96Var.x |= 17179869184L;
                                            break;
                                        case 90:
                                            if (str2.indexOf(124) < 0) {
                                                if ("|visible|hidden|collapse|".contains("|" + str2 + '|')) {
                                                    k96Var.R = Boolean.valueOf(str2.equals("visible"));
                                                    k96Var.x |= 33554432;
                                                    break;
                                                }
                                            }
                                            break;
                                    }
                                    break;
                            }
                            break;
                    }
                    break;
            }
        } catch (va6 unused3) {
        }
    }

    public static int b(float f) {
        if (f < 0.0f) {
            return 0;
        }
        if (f > 255.0f) {
            return 255;
        }
        return Math.round(f);
    }

    public static int d(float f, float f2, float f3) {
        float f4 = 0.0f;
        float f5 = f % 360.0f;
        if (f < 0.0f) {
            f5 += 360.0f;
        }
        float f6 = f5 / 60.0f;
        float f7 = f2 / 100.0f;
        float f8 = f3 / 100.0f;
        if (f7 < 0.0f) {
            f7 = 0.0f;
        } else if (f7 > 1.0f) {
            f7 = 1.0f;
        }
        if (f8 >= 0.0f) {
            f4 = f8 > 1.0f ? 1.0f : f8;
        }
        float f9 = f4 <= 0.5f ? (f7 + 1.0f) * f4 : (f4 + f7) - (f7 * f4);
        float f10 = (f4 * 2.0f) - f9;
        return b(e(f10, f9, f6 - 2.0f) * 256.0f) | (b(e(f10, f9, f6 + 2.0f) * 256.0f) << 16) | (b(e(f10, f9, f6) * 256.0f) << 8);
    }

    public static float e(float f, float f2, float f3) {
        if (f3 < 0.0f) {
            f3 += 6.0f;
        }
        if (f3 >= 6.0f) {
            f3 -= 6.0f;
        }
        if (f3 < 1.0f) {
            return dr0.a(f2, f, f3, f);
        }
        if (f3 < 3.0f) {
            return f2;
        }
        return f3 < 4.0f ? dr0.a(4.0f, f3, f2 - f, f) : f;
    }

    public static void g(m96 m96Var, Attributes attributes) {
        for (int i = 0; i < attributes.getLength(); i++) {
            String strTrim = attributes.getValue(i).trim();
            int iD = pa3.d(attributes, i);
            if (iD != 73) {
                switch (iD) {
                    case 52:
                        z40 z40Var = new z40(strTrim);
                        HashSet hashSet = new HashSet();
                        while (!z40Var.x()) {
                            String strG = z40Var.G();
                            if (strG.startsWith("http://www.w3.org/TR/SVG11/feature#")) {
                                hashSet.add(strG.substring(35));
                            } else {
                                hashSet.add("UNSUPPORTED");
                            }
                            z40Var.R();
                        }
                        m96Var.e(hashSet);
                        break;
                    case 53:
                        m96Var.i(strTrim);
                        break;
                    case 54:
                        z40 z40Var2 = new z40(strTrim);
                        HashSet hashSet2 = new HashSet();
                        while (!z40Var2.x()) {
                            hashSet2.add(z40Var2.G());
                            z40Var2.R();
                        }
                        m96Var.j(hashSet2);
                        break;
                    case 55:
                        ArrayList arrayListR = r(strTrim);
                        m96Var.h(arrayListR != null ? new HashSet(arrayListR) : new HashSet(0));
                        break;
                }
            } else {
                z40 z40Var3 = new z40(strTrim);
                HashSet hashSet3 = new HashSet();
                while (!z40Var3.x()) {
                    String strG2 = z40Var3.G();
                    int iIndexOf = strG2.indexOf(45);
                    if (iIndexOf != -1) {
                        strG2 = strG2.substring(0, iIndexOf);
                    }
                    hashSet3.add(new Locale(strG2, "", "").getLanguage());
                    z40Var3.R();
                }
                m96Var.k(hashSet3);
            }
        }
    }

    public static void h(q96 q96Var, Attributes attributes) throws va6 {
        for (int i = 0; i < attributes.getLength(); i++) {
            String qName = attributes.getQName(i);
            if (qName.equals("id") || qName.equals("xml:id")) {
                q96Var.c = attributes.getValue(i).trim();
                return;
            }
            if (qName.equals("xml:space")) {
                String strTrim = attributes.getValue(i).trim();
                if ("default".equals(strTrim)) {
                    q96Var.d = Boolean.FALSE;
                    return;
                } else {
                    if (!"preserve".equals(strTrim)) {
                        throw new va6(dr0.i("Invalid value for \"xml:space\" attribute: ", strTrim));
                    }
                    q96Var.d = Boolean.TRUE;
                    return;
                }
            }
        }
    }

    public static void i(r86 r86Var, Attributes attributes) throws va6 {
        int i;
        for (int i2 = 0; i2 < attributes.getLength(); i2++) {
            String strTrim = attributes.getValue(i2).trim();
            int iD = pa3.d(attributes, i2);
            if (iD == 23) {
                r86Var.j = A(strTrim);
            } else if (iD != 24) {
                if (iD != 26) {
                    if (iD != 60) {
                        continue;
                    } else {
                        try {
                            if (strTrim == null) {
                                of7.p("Name is null");
                                i = 0;
                            } else if (strTrim.equals("pad")) {
                                i = 1;
                            } else if (strTrim.equals("reflect")) {
                                i = 2;
                            } else if (strTrim.equals("repeat")) {
                                i = 3;
                            } else {
                                p70.s("No enum constant com.caverock.androidsvg.SVG.GradientSpread.".concat(strTrim));
                                i = 0;
                            }
                            r86Var.k = i;
                        } catch (IllegalArgumentException unused) {
                            throw new va6(dr0.j("Invalid spreadMethod attribute. \"", strTrim, "\" is not a valid value."));
                        }
                    }
                } else if ("".equals(attributes.getURI(i2)) || "http://www.w3.org/1999/xlink".equals(attributes.getURI(i2))) {
                    r86Var.l = strTrim;
                }
            } else if ("objectBoundingBox".equals(strTrim)) {
                r86Var.i = Boolean.FALSE;
            } else {
                if (!"userSpaceOnUse".equals(strTrim)) {
                    a66.f("Invalid value for attribute gradientUnits");
                    return;
                }
                r86Var.i = Boolean.TRUE;
            }
        }
    }

    public static void j(f96 f96Var, Attributes attributes, String str) throws va6 {
        for (int i = 0; i < attributes.getLength(); i++) {
            if (bb6.a(attributes.getLocalName(i)) == bb6.y) {
                z40 z40Var = new z40(attributes.getValue(i));
                ArrayList arrayList = new ArrayList();
                z40Var.R();
                while (!z40Var.x()) {
                    float fD = z40Var.D();
                    if (Float.isNaN(fD)) {
                        throw new va6(dr0.j("Invalid <", str, "> points attribute. Non-coordinate content found in list."));
                    }
                    z40Var.Q();
                    float fD2 = z40Var.D();
                    if (Float.isNaN(fD2)) {
                        throw new va6(dr0.j("Invalid <", str, "> points attribute. There should be an even number of coordinates."));
                    }
                    z40Var.Q();
                    arrayList.add(Float.valueOf(fD));
                    arrayList.add(Float.valueOf(fD2));
                }
                f96Var.o = new float[arrayList.size()];
                Iterator it = arrayList.iterator();
                int i2 = 0;
                while (it.hasNext()) {
                    f96Var.o[i2] = ((Float) it.next()).floatValue();
                    i2++;
                }
            }
        }
    }

    public static void k(q96 q96Var, Attributes attributes) {
        for (int i = 0; i < attributes.getLength(); i++) {
            String strTrim = attributes.getValue(i).trim();
            if (strTrim.length() != 0) {
                int iD = pa3.d(attributes, i);
                if (iD == 0) {
                    e90 e90Var = new e90(strTrim);
                    ArrayList arrayList = null;
                    while (!e90Var.x()) {
                        String strG = e90Var.G();
                        if (strG != null) {
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                            }
                            arrayList.add(strG);
                            e90Var.R();
                        }
                    }
                    q96Var.g = arrayList;
                } else if (iD != 72) {
                    if (q96Var.e == null) {
                        q96Var.e = new k96();
                    }
                    D(q96Var.e, attributes.getLocalName(i), attributes.getValue(i).trim());
                } else {
                    z40 z40Var = new z40(strTrim.replaceAll("/\\*.*?\\*/", ""));
                    while (true) {
                        String strH = z40Var.H(':', false);
                        z40Var.R();
                        if (!z40Var.t(':')) {
                            break;
                        }
                        z40Var.R();
                        String strH2 = z40Var.H(';', true);
                        if (strH2 == null) {
                            break;
                        }
                        z40Var.R();
                        if (z40Var.x() || z40Var.t(';')) {
                            if (q96Var.f == null) {
                                q96Var.f = new k96();
                            }
                            D(q96Var.f, strH, strH2);
                            z40Var.R();
                        }
                    }
                }
            }
        }
    }

    public static void l(fa6 fa6Var, Attributes attributes) {
        for (int i = 0; i < attributes.getLength(); i++) {
            String strTrim = attributes.getValue(i).trim();
            int iD = pa3.d(attributes, i);
            if (iD == 9) {
                fa6Var.p = u(strTrim);
            } else if (iD == 10) {
                fa6Var.q = u(strTrim);
            } else if (iD == 82) {
                fa6Var.n = u(strTrim);
            } else if (iD == 83) {
                fa6Var.o = u(strTrim);
            }
        }
    }

    public static void m(u86 u86Var, Attributes attributes) {
        for (int i = 0; i < attributes.getLength(); i++) {
            if (bb6.a(attributes.getLocalName(i)) == bb6.z) {
                u86Var.l(A(attributes.getValue(i)));
            }
        }
    }

    public static void n(w96 w96Var, Attributes attributes) throws va6 {
        for (int i = 0; i < attributes.getLength(); i++) {
            String strTrim = attributes.getValue(i).trim();
            int iD = pa3.d(attributes, i);
            if (iD == 48) {
                y(w96Var, strTrim);
            } else if (iD != 80) {
                continue;
            } else {
                z40 z40Var = new z40(strTrim);
                z40Var.R();
                float fD = z40Var.D();
                z40Var.Q();
                float fD2 = z40Var.D();
                z40Var.Q();
                float fD3 = z40Var.D();
                z40Var.Q();
                float fD4 = z40Var.D();
                if (Float.isNaN(fD) || Float.isNaN(fD2) || Float.isNaN(fD3) || Float.isNaN(fD4)) {
                    a66.f("Invalid viewBox definition - should have four numbers");
                    return;
                } else if (fD3 < 0.0f) {
                    a66.f("Invalid viewBox. width cannot be negative");
                    return;
                } else {
                    if (fD4 < 0.0f) {
                        a66.f("Invalid viewBox. height cannot be negative");
                        return;
                    }
                    w96Var.o = new k86(fD, fD2, fD3, fD4);
                }
            }
        }
    }

    public static n86 o(String str) throws va6 {
        long j;
        int i;
        if (str.charAt(0) == '#') {
            int length = str.length();
            x53 x53Var = null;
            if (1 < length) {
                long j2 = 0;
                int i2 = 1;
                while (true) {
                    if (i2 < length) {
                        char cCharAt = str.charAt(i2);
                        if (cCharAt < '0' || cCharAt > '9') {
                            if (cCharAt >= 'A' && cCharAt <= 'F') {
                                j = j2 * 16;
                                i = cCharAt - 'A';
                            } else if (cCharAt >= 'a' && cCharAt <= 'f') {
                                j = j2 * 16;
                                i = cCharAt - 'a';
                            }
                            j2 = j + ((long) i) + 10;
                        } else {
                            j2 = (j2 * 16) + ((long) (cCharAt - '0'));
                        }
                        if (j2 <= 4294967295L) {
                            i2++;
                        }
                    }
                    if (i2 != 1) {
                        x53Var = new x53(j2, i2);
                    }
                }
            }
            if (x53Var == null) {
                throw new va6("Bad hex colour value: ".concat(str));
            }
            long j3 = x53Var.y;
            int i3 = x53Var.x;
            if (i3 == 4) {
                int i4 = (int) j3;
                int i5 = i4 & 3840;
                int i6 = i4 & 240;
                int i7 = i4 & 15;
                return new n86(i7 | (i5 << 8) | (-16777216) | (i5 << 12) | (i6 << 8) | (i6 << 4) | (i7 << 4));
            }
            if (i3 != 5) {
                if (i3 == 7) {
                    return new n86(((int) j3) | (-16777216));
                }
                if (i3 != 9) {
                    throw new va6("Bad hex colour value: ".concat(str));
                }
                int i8 = (int) j3;
                return new n86((i8 >>> 8) | (i8 << 24));
            }
            int i9 = (int) j3;
            int i10 = 61440 & i9;
            int i11 = i9 & 3840;
            int i12 = i9 & 240;
            int i13 = i9 & 15;
            return new n86((i13 << 24) | (i13 << 28) | (i10 << 8) | (i10 << 4) | (i11 << 4) | i11 | i12 | (i12 >> 4));
        }
        String lowerCase = str.toLowerCase(Locale.US);
        boolean zStartsWith = lowerCase.startsWith("rgba(");
        if (zStartsWith || lowerCase.startsWith("rgb(")) {
            z40 z40Var = new z40(str.substring(zStartsWith ? 5 : 4));
            z40Var.R();
            float fD = z40Var.D();
            if (!Float.isNaN(fD) && z40Var.t('%')) {
                fD = (fD * 256.0f) / 100.0f;
            }
            float fJ = z40Var.j(fD);
            if (!Float.isNaN(fJ) && z40Var.t('%')) {
                fJ = (fJ * 256.0f) / 100.0f;
            }
            float fJ2 = z40Var.j(fJ);
            if (!Float.isNaN(fJ2) && z40Var.t('%')) {
                fJ2 = (fJ2 * 256.0f) / 100.0f;
            }
            if (!zStartsWith) {
                z40Var.R();
                if (Float.isNaN(fJ2) || !z40Var.t(')')) {
                    throw new va6("Bad rgb() colour value: ".concat(str));
                }
                return new n86((b(fD) << 16) | (-16777216) | (b(fJ) << 8) | b(fJ2));
            }
            float fJ3 = z40Var.j(fJ2);
            z40Var.R();
            if (Float.isNaN(fJ3) || !z40Var.t(')')) {
                throw new va6("Bad rgba() colour value: ".concat(str));
            }
            return new n86((b(fJ3 * 256.0f) << 24) | (b(fD) << 16) | (b(fJ) << 8) | b(fJ2));
        }
        boolean zStartsWith2 = lowerCase.startsWith("hsla(");
        if (!zStartsWith2 && !lowerCase.startsWith("hsl(")) {
            Integer num = (Integer) xa6.a.get(lowerCase);
            if (num != null) {
                return new n86(num.intValue());
            }
            throw new va6("Invalid colour keyword: ".concat(lowerCase));
        }
        z40 z40Var2 = new z40(str.substring(zStartsWith2 ? 5 : 4));
        z40Var2.R();
        float fD2 = z40Var2.D();
        float fJ4 = z40Var2.j(fD2);
        if (!Float.isNaN(fJ4)) {
            z40Var2.t('%');
        }
        float fJ5 = z40Var2.j(fJ4);
        if (!Float.isNaN(fJ5)) {
            z40Var2.t('%');
        }
        if (!zStartsWith2) {
            z40Var2.R();
            if (Float.isNaN(fJ5) || !z40Var2.t(')')) {
                throw new va6("Bad hsl() colour value: ".concat(str));
            }
            return new n86(d(fD2, fJ4, fJ5) | (-16777216));
        }
        float fJ6 = z40Var2.j(fJ5);
        z40Var2.R();
        if (Float.isNaN(fJ6) || !z40Var2.t(')')) {
            throw new va6("Bad hsla() colour value: ".concat(str));
        }
        return new n86((b(fJ6 * 256.0f) << 24) | d(fD2, fJ4, fJ5));
    }

    public static float p(int i, String str) throws va6 {
        float fQ = new fa2().q(0, i, str);
        if (Float.isNaN(fQ)) {
            throw new va6(dr0.i("Invalid float value: ", str));
        }
        return fQ;
    }

    public static float q(String str) {
        int length = str.length();
        if (length != 0) {
            return p(length, str);
        }
        a66.f("Invalid float value (empty string)");
        return 0.0f;
    }

    public static ArrayList r(String str) {
        z40 z40Var = new z40(str);
        ArrayList arrayList = null;
        do {
            String strF = z40Var.F();
            if (strF == null) {
                strF = z40Var.H(',', true);
            }
            if (strF == null) {
                return arrayList;
            }
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            arrayList.add(strF);
            z40Var.Q();
        } while (!z40Var.x());
        return arrayList;
    }

    public static String s(String str) {
        if (!str.equals("none") && str.startsWith("url(")) {
            return str.endsWith(")") ? str.substring(4, str.length() - 1).trim() : str.substring(4).trim();
        }
        return null;
    }

    public static w86 t(String str) throws va6 {
        int iV;
        if (str.length() == 0) {
            a66.f("Invalid length value (empty string)");
            return null;
        }
        int length = str.length();
        char cCharAt = str.charAt(length - 1);
        if (cCharAt == '%') {
            length--;
            iV = 9;
        } else if (length > 2 && Character.isLetter(cCharAt) && Character.isLetter(str.charAt(length - 2))) {
            length -= 2;
            try {
                iV = pa3.v(str.substring(length).toLowerCase(Locale.US));
            } catch (IllegalArgumentException unused) {
                throw new va6("Invalid length unit specifier: ".concat(str));
            }
        } else {
            iV = 1;
        }
        try {
            return new w86(p(length, str), iV);
        } catch (NumberFormatException e) {
            throw new va6("Invalid length value: ".concat(str), e);
        }
    }

    public static ArrayList u(String str) throws va6 {
        if (str.length() == 0) {
            a66.f("Invalid length list (empty string)");
            return null;
        }
        ArrayList arrayList = new ArrayList(1);
        z40 z40Var = new z40(str);
        z40Var.R();
        while (!z40Var.x()) {
            float fD = z40Var.D();
            if (Float.isNaN(fD)) {
                StringBuilder sb = new StringBuilder("Invalid length list value: ");
                String str2 = (String) z40Var.c;
                int i = z40Var.a;
                while (!z40Var.x() && !z40.A(str2.charAt(z40Var.a))) {
                    z40Var.a++;
                }
                String strSubstring = str2.substring(i, z40Var.a);
                z40Var.a = i;
                sb.append(strSubstring);
                throw new va6(sb.toString());
            }
            int I = z40Var.I();
            if (I == 0) {
                I = 1;
            }
            arrayList.add(new w86(fD, I));
            z40Var.Q();
        }
        return arrayList;
    }

    public static w86 v(z40 z40Var) {
        return z40Var.u("auto") ? new w86(0.0f) : z40Var.E();
    }

    public static Float w(String str) {
        try {
            float fQ = q(str);
            float f = 0.0f;
            if (fQ < 0.0f) {
                fQ = f;
            } else {
                f = 1.0f;
                if (fQ > 1.0f) {
                    fQ = f;
                }
            }
            return Float.valueOf(fQ);
        } catch (va6 unused) {
            return null;
        }
    }

    public static t96 x(String str) {
        boolean zStartsWith = str.startsWith("url(");
        t96 t96VarO = n86.z;
        o86 o86Var = o86.x;
        t96 t96Var = null;
        if (!zStartsWith) {
            if (str.equals("none")) {
                return t96VarO;
            }
            if (str.equals("currentColor")) {
                return o86Var;
            }
            try {
                return o(str);
            } catch (va6 unused) {
                return null;
            }
        }
        int iIndexOf = str.indexOf(")");
        if (iIndexOf == -1) {
            return new b96(str.substring(4).trim(), null);
        }
        String strTrim = str.substring(4, iIndexOf).trim();
        String strTrim2 = str.substring(iIndexOf + 1).trim();
        if (strTrim2.length() > 0) {
            if (!strTrim2.equals("none")) {
                if (strTrim2.equals("currentColor")) {
                    t96VarO = o86Var;
                } else {
                    try {
                        t96VarO = o(strTrim2);
                    } catch (va6 unused2) {
                        t96VarO = null;
                    }
                }
            }
            t96Var = t96VarO;
        }
        return new b96(strTrim, t96Var);
    }

    public static void y(u96 u96Var, String str) throws va6 {
        int i;
        z40 z40Var = new z40(str);
        z40Var.R();
        String strG = z40Var.G();
        if ("defer".equals(strG)) {
            z40Var.R();
            strG = z40Var.G();
        }
        sa5 sa5Var = (sa5) wa6.a.get(strG);
        z40Var.R();
        if (z40Var.x()) {
            i = 0;
        } else {
            String strG2 = z40Var.G();
            strG2.getClass();
            if (strG2.equals("meet")) {
                i = 1;
            } else {
                if (!strG2.equals("slice")) {
                    throw new va6("Invalid preserveAspectRatio definition: ".concat(str));
                }
                i = 2;
            }
        }
        u96Var.n = new ta5(sa5Var, i);
    }

    public static HashMap z(z40 z40Var) {
        HashMap map = new HashMap();
        z40Var.R();
        String strH = z40Var.H('=', false);
        while (strH != null) {
            z40Var.t('=');
            map.put(strH, z40Var.F());
            z40Var.R();
            strH = z40Var.H('=', false);
        }
        return map;
    }

    public final void B(InputStream inputStream) throws va6 {
        Log.d("SVGParser", "Falling back to SAX parser");
        try {
            SAXParserFactory sAXParserFactoryNewInstance = SAXParserFactory.newInstance();
            sAXParserFactoryNewInstance.setFeature("http://xml.org/sax/features/external-general-entities", false);
            sAXParserFactoryNewInstance.setFeature("http://xml.org/sax/features/external-parameter-entities", false);
            XMLReader xMLReader = sAXParserFactoryNewInstance.newSAXParser().getXMLReader();
            ab6 ab6Var = new ab6(this);
            xMLReader.setContentHandler(ab6Var);
            xMLReader.setProperty("http://xml.org/sax/properties/lexical-handler", ab6Var);
            xMLReader.parse(new InputSource(inputStream));
        } catch (IOException e) {
            throw new va6("Stream error", e);
        } catch (ParserConfigurationException e2) {
            throw new va6("XML parser problem", e2);
        } catch (SAXException e3) {
            throw new va6("SVG parse error", e3);
        }
    }

    public final void C(InputStream inputStream) throws va6 {
        try {
            try {
                XmlPullParser xmlPullParserNewPullParser = Xml.newPullParser();
                db6 db6Var = new db6();
                db6Var.a = xmlPullParserNewPullParser;
                xmlPullParserNewPullParser.setFeature("http://xmlpull.org/v1/doc/features.html#process-docdecl", false);
                xmlPullParserNewPullParser.setFeature("http://xmlpull.org/v1/doc/features.html#process-namespaces", true);
                xmlPullParserNewPullParser.setInput(inputStream, null);
                for (int eventType = xmlPullParserNewPullParser.getEventType(); eventType != 1; eventType = xmlPullParserNewPullParser.nextToken()) {
                    if (eventType == 0) {
                        E();
                    } else if (eventType == 8) {
                        Log.d("SVGParser", "PROC INSTR: " + xmlPullParserNewPullParser.getText());
                        z40 z40Var = new z40(xmlPullParserNewPullParser.getText());
                        String strG = z40Var.G();
                        z(z40Var);
                        strG.equals("xml-stylesheet");
                    } else if (eventType == 10) {
                        if (this.a.a == null && xmlPullParserNewPullParser.getText().contains("<!ENTITY ")) {
                            try {
                                Log.d("SVGParser", "Switching to SAX parser to process entities");
                                inputStream.reset();
                                B(inputStream);
                                return;
                            } catch (IOException unused) {
                                Log.w("SVGParser", "Detected internal entity definitions, but could not parse them.");
                                return;
                            }
                        }
                    } else if (eventType == 2) {
                        String name = xmlPullParserNewPullParser.getName();
                        if (xmlPullParserNewPullParser.getPrefix() != null) {
                            name = xmlPullParserNewPullParser.getPrefix() + ':' + name;
                        }
                        F(xmlPullParserNewPullParser.getNamespace(), xmlPullParserNewPullParser.getName(), name, db6Var);
                    } else if (eventType == 3) {
                        String name2 = xmlPullParserNewPullParser.getName();
                        if (xmlPullParserNewPullParser.getPrefix() != null) {
                            name2 = xmlPullParserNewPullParser.getPrefix() + ':' + name2;
                        }
                        c(xmlPullParserNewPullParser.getNamespace(), xmlPullParserNewPullParser.getName(), name2);
                    } else if (eventType == 4) {
                        int[] iArr = new int[2];
                        H(xmlPullParserNewPullParser.getTextCharacters(iArr), iArr[0], iArr[1]);
                    } else if (eventType == 5) {
                        G(xmlPullParserNewPullParser.getText());
                    }
                }
            } catch (IOException e) {
                throw new va6("Stream error", e);
            }
        } catch (XmlPullParserException e2) {
            throw new va6("XML parser problem", e2);
        }
    }

    public final void E() {
        ja6 ja6Var = new ja6();
        ja6Var.a = null;
        ja6Var.b = new o90();
        ja6Var.c = new HashMap();
        this.a = ja6Var;
    }

    /* JADX WARN: Code duplicated, block: B:375:0x06ca */
    /* JADX WARN: Code duplicated, block: B:456:0x0922 */
    /* JADX WARN: Code duplicated, block: B:459:0x0929 */
    /* JADX WARN: Code duplicated, block: B:829:0x0965 */
    /* JADX WARN: Code duplicated, block: B:836:0x0949 */
    public final void F(String str, String str2, String str3, Attributes attributes) throws va6 {
        int i;
        float fD;
        float f;
        int i2;
        char cCharAt;
        boolean z;
        if (this.c) {
            this.d++;
            return;
        }
        if ("http://www.w3.org/2000/svg".equals(str) || "".equals(str)) {
            cb6 cb6Var = (cb6) cb6.B.get(str2.length() > 0 ? str2 : str3);
            if (cb6Var == null) {
                cb6Var = cb6.A;
            }
            int i3 = 77;
            int i4 = 0;
            switch (cb6Var.ordinal()) {
                case 0:
                    l96 l96Var = new l96();
                    ((s96) l96Var).a = this.a;
                    ((s96) l96Var).b = this.b;
                    h(l96Var, attributes);
                    k(l96Var, attributes);
                    g(l96Var, attributes);
                    n(l96Var, attributes);
                    while (i4 < attributes.getLength()) {
                        String strTrim = attributes.getValue(i4).trim();
                        int iD = pa3.d(attributes, i4);
                        if (iD == 25) {
                            w86 w86VarT = t(strTrim);
                            l96Var.s = w86VarT;
                            if (w86VarT.f()) {
                                a66.f("Invalid <svg> element. height cannot be negative");
                                return;
                            }
                        } else if (iD != 79) {
                            switch (iD) {
                                case 81:
                                    w86 w86VarT2 = t(strTrim);
                                    l96Var.r = w86VarT2;
                                    if (w86VarT2.f()) {
                                        a66.f("Invalid <svg> element. width cannot be negative");
                                        return;
                                    }
                                    break;
                                    break;
                                case 82:
                                    l96Var.p = t(strTrim);
                                    break;
                                case 83:
                                    l96Var.q = t(strTrim);
                                    break;
                            }
                        } else {
                            continue;
                        }
                        i4++;
                    }
                    o96 o96Var = this.b;
                    if (o96Var == null) {
                        this.a.a = l96Var;
                    } else {
                        o96Var.f(l96Var);
                    }
                    this.b = l96Var;
                    return;
                case 1:
                case 7:
                    if (this.b == null) {
                        a66.f("Invalid document. Root element must be <svg>");
                        return;
                    }
                    t86 t86Var = new t86();
                    ((s96) t86Var).a = this.a;
                    ((s96) t86Var).b = this.b;
                    h(t86Var, attributes);
                    k(t86Var, attributes);
                    m(t86Var, attributes);
                    g(t86Var, attributes);
                    this.b.f(t86Var);
                    this.b = t86Var;
                    return;
                case 2:
                    o96 o96Var2 = this.b;
                    if (o96Var2 == null) {
                        a66.f("Invalid document. Root element must be <svg>");
                        return;
                    }
                    l86 l86Var = new l86();
                    ((s96) l86Var).a = this.a;
                    ((s96) l86Var).b = o96Var2;
                    h(l86Var, attributes);
                    k(l86Var, attributes);
                    m(l86Var, attributes);
                    g(l86Var, attributes);
                    for (int i5 = 0; i5 < attributes.getLength(); i5++) {
                        String strTrim2 = attributes.getValue(i5).trim();
                        int iD2 = pa3.d(attributes, i5);
                        if (iD2 == 6) {
                            l86Var.o = t(strTrim2);
                        } else if (iD2 == 7) {
                            l86Var.p = t(strTrim2);
                        } else if (iD2 != 49) {
                            continue;
                        } else {
                            w86 w86VarT3 = t(strTrim2);
                            l86Var.q = w86VarT3;
                            if (w86VarT3.f()) {
                                a66.f("Invalid <circle> element. r cannot be negative");
                                return;
                            }
                        }
                    }
                    this.b.f(l86Var);
                    return;
                case 3:
                    if (this.b == null) {
                        a66.f("Invalid document. Root element must be <svg>");
                        return;
                    }
                    m86 m86Var = new m86();
                    ((s96) m86Var).a = this.a;
                    ((s96) m86Var).b = this.b;
                    h(m86Var, attributes);
                    k(m86Var, attributes);
                    m(m86Var, attributes);
                    g(m86Var, attributes);
                    for (int i6 = 0; i6 < attributes.getLength(); i6++) {
                        String strTrim3 = attributes.getValue(i6).trim();
                        if (pa3.d(attributes, i6) == 3) {
                            if ("objectBoundingBox".equals(strTrim3)) {
                                m86Var.o = Boolean.FALSE;
                            } else {
                                if (!"userSpaceOnUse".equals(strTrim3)) {
                                    a66.f("Invalid value for attribute clipPathUnits");
                                    return;
                                }
                                m86Var.o = Boolean.TRUE;
                            }
                        }
                    }
                    this.b.f(m86Var);
                    this.b = m86Var;
                    return;
                case 4:
                    if (this.b == null) {
                        a66.f("Invalid document. Root element must be <svg>");
                        return;
                    }
                    p86 p86Var = new p86();
                    ((s96) p86Var).a = this.a;
                    ((s96) p86Var).b = this.b;
                    h(p86Var, attributes);
                    k(p86Var, attributes);
                    m(p86Var, attributes);
                    this.b.f(p86Var);
                    this.b = p86Var;
                    return;
                case 5:
                case 26:
                    this.e = true;
                    this.f = cb6Var;
                    return;
                case 6:
                    o96 o96Var3 = this.b;
                    if (o96Var3 == null) {
                        a66.f("Invalid document. Root element must be <svg>");
                        return;
                    }
                    q86 q86Var = new q86();
                    ((s96) q86Var).a = this.a;
                    ((s96) q86Var).b = o96Var3;
                    h(q86Var, attributes);
                    k(q86Var, attributes);
                    m(q86Var, attributes);
                    g(q86Var, attributes);
                    for (int i7 = 0; i7 < attributes.getLength(); i7++) {
                        String strTrim4 = attributes.getValue(i7).trim();
                        int iD3 = pa3.d(attributes, i7);
                        if (iD3 == 6) {
                            q86Var.o = t(strTrim4);
                        } else if (iD3 == 7) {
                            q86Var.p = t(strTrim4);
                        } else if (iD3 == 56) {
                            w86 w86VarT4 = t(strTrim4);
                            q86Var.q = w86VarT4;
                            if (w86VarT4.f()) {
                                a66.f("Invalid <ellipse> element. rx cannot be negative");
                                return;
                            }
                        } else if (iD3 != 57) {
                            continue;
                        } else {
                            w86 w86VarT5 = t(strTrim4);
                            q86Var.r = w86VarT5;
                            if (w86VarT5.f()) {
                                a66.f("Invalid <ellipse> element. ry cannot be negative");
                                return;
                            }
                        }
                    }
                    this.b.f(q86Var);
                    return;
                case 8:
                    if (this.b == null) {
                        a66.f("Invalid document. Root element must be <svg>");
                        return;
                    }
                    v86 v86Var = new v86();
                    ((s96) v86Var).a = this.a;
                    ((s96) v86Var).b = this.b;
                    h(v86Var, attributes);
                    k(v86Var, attributes);
                    m(v86Var, attributes);
                    g(v86Var, attributes);
                    for (int i8 = 0; i8 < attributes.getLength(); i8++) {
                        String strTrim5 = attributes.getValue(i8).trim();
                        int iD4 = pa3.d(attributes, i8);
                        if (iD4 == 25) {
                            w86 w86VarT6 = t(strTrim5);
                            v86Var.s = w86VarT6;
                            if (w86VarT6.f()) {
                                a66.f("Invalid <use> element. height cannot be negative");
                                return;
                            }
                        } else if (iD4 != 26) {
                            if (iD4 != 48) {
                                switch (iD4) {
                                    case 81:
                                        w86 w86VarT7 = t(strTrim5);
                                        v86Var.r = w86VarT7;
                                        if (w86VarT7.f()) {
                                            a66.f("Invalid <use> element. width cannot be negative");
                                            return;
                                        }
                                        break;
                                        break;
                                    case 82:
                                        v86Var.p = t(strTrim5);
                                        break;
                                    case 83:
                                        v86Var.q = t(strTrim5);
                                        break;
                                }
                            } else {
                                y(v86Var, strTrim5);
                            }
                        } else if ("".equals(attributes.getURI(i8)) || "http://www.w3.org/1999/xlink".equals(attributes.getURI(i8))) {
                            v86Var.o = strTrim5;
                        }
                    }
                    this.b.f(v86Var);
                    this.b = v86Var;
                    return;
                case 9:
                    o96 o96Var4 = this.b;
                    if (o96Var4 == null) {
                        a66.f("Invalid document. Root element must be <svg>");
                        return;
                    }
                    x86 x86Var = new x86();
                    ((s96) x86Var).a = this.a;
                    ((s96) x86Var).b = o96Var4;
                    h(x86Var, attributes);
                    k(x86Var, attributes);
                    m(x86Var, attributes);
                    g(x86Var, attributes);
                    for (int i9 = 0; i9 < attributes.getLength(); i9++) {
                        String strTrim6 = attributes.getValue(i9).trim();
                        switch (pa3.d(attributes, i9)) {
                            case 84:
                                x86Var.o = t(strTrim6);
                                break;
                            case 85:
                                x86Var.p = t(strTrim6);
                                break;
                            case 86:
                                x86Var.q = t(strTrim6);
                                break;
                            case 87:
                                x86Var.r = t(strTrim6);
                                break;
                        }
                    }
                    this.b.f(x86Var);
                    return;
                case 10:
                    if (this.b == null) {
                        a66.f("Invalid document. Root element must be <svg>");
                        return;
                    }
                    r96 r96Var = new r96();
                    ((s96) r96Var).a = this.a;
                    ((s96) r96Var).b = this.b;
                    h(r96Var, attributes);
                    k(r96Var, attributes);
                    i(r96Var, attributes);
                    for (int i10 = 0; i10 < attributes.getLength(); i10++) {
                        String strTrim7 = attributes.getValue(i10).trim();
                        switch (pa3.d(attributes, i10)) {
                            case 84:
                                r96Var.m = t(strTrim7);
                                break;
                            case 85:
                                r96Var.n = t(strTrim7);
                                break;
                            case 86:
                                r96Var.o = t(strTrim7);
                                break;
                            case 87:
                                r96Var.p = t(strTrim7);
                                break;
                        }
                    }
                    this.b.f(r96Var);
                    this.b = r96Var;
                    return;
                case 11:
                    if (this.b == null) {
                        a66.f("Invalid document. Root element must be <svg>");
                        return;
                    }
                    y86 y86Var = new y86();
                    ((s96) y86Var).a = this.a;
                    ((s96) y86Var).b = this.b;
                    h(y86Var, attributes);
                    k(y86Var, attributes);
                    g(y86Var, attributes);
                    n(y86Var, attributes);
                    for (int i11 = 0; i11 < attributes.getLength(); i11++) {
                        String strTrim8 = attributes.getValue(i11).trim();
                        int iD5 = pa3.d(attributes, i11);
                        if (iD5 != 41) {
                            if (iD5 == 50) {
                                y86Var.q = t(strTrim8);
                            } else if (iD5 != 51) {
                                switch (iD5) {
                                    case 32:
                                        w86 w86VarT8 = t(strTrim8);
                                        y86Var.t = w86VarT8;
                                        if (w86VarT8.f()) {
                                            a66.f("Invalid <marker> element. markerHeight cannot be negative");
                                            return;
                                        }
                                        continue;
                                    case 33:
                                        if ("strokeWidth".equals(strTrim8)) {
                                            y86Var.p = false;
                                            continue;
                                        } else {
                                            if (!"userSpaceOnUse".equals(strTrim8)) {
                                                a66.f("Invalid value for attribute markerUnits");
                                                return;
                                            }
                                            y86Var.p = true;
                                        }
                                        break;
                                    case 34:
                                        w86 w86VarT9 = t(strTrim8);
                                        y86Var.s = w86VarT9;
                                        if (w86VarT9.f()) {
                                            a66.f("Invalid <marker> element. markerWidth cannot be negative");
                                            return;
                                        }
                                        break;
                                }
                            } else {
                                y86Var.r = t(strTrim8);
                            }
                        } else if ("auto".equals(strTrim8)) {
                            y86Var.u = Float.valueOf(Float.NaN);
                        } else {
                            y86Var.u = Float.valueOf(q(strTrim8));
                        }
                    }
                    this.b.f(y86Var);
                    this.b = y86Var;
                    return;
                case 12:
                    if (this.b == null) {
                        a66.f("Invalid document. Root element must be <svg>");
                        return;
                    }
                    z86 z86Var = new z86();
                    ((s96) z86Var).a = this.a;
                    ((s96) z86Var).b = this.b;
                    h(z86Var, attributes);
                    k(z86Var, attributes);
                    g(z86Var, attributes);
                    for (int i12 = 0; i12 < attributes.getLength(); i12++) {
                        String strTrim9 = attributes.getValue(i12).trim();
                        int iD6 = pa3.d(attributes, i12);
                        if (iD6 == 25) {
                            w86 w86VarT10 = t(strTrim9);
                            z86Var.q = w86VarT10;
                            if (w86VarT10.f()) {
                                a66.f("Invalid <mask> element. height cannot be negative");
                                return;
                            }
                        } else if (iD6 != 36) {
                            if (iD6 != 37) {
                                switch (iD6) {
                                    case 81:
                                        w86 w86VarT11 = t(strTrim9);
                                        z86Var.p = w86VarT11;
                                        if (w86VarT11.f()) {
                                            a66.f("Invalid <mask> element. width cannot be negative");
                                            return;
                                        }
                                        break;
                                        break;
                                    case 82:
                                        t(strTrim9);
                                        break;
                                    case 83:
                                        t(strTrim9);
                                        break;
                                }
                            } else if ("objectBoundingBox".equals(strTrim9)) {
                                z86Var.n = Boolean.FALSE;
                            } else {
                                if (!"userSpaceOnUse".equals(strTrim9)) {
                                    a66.f("Invalid value for attribute maskUnits");
                                    return;
                                }
                                z86Var.n = Boolean.TRUE;
                            }
                        } else if ("objectBoundingBox".equals(strTrim9)) {
                            z86Var.o = Boolean.FALSE;
                        } else {
                            if (!"userSpaceOnUse".equals(strTrim9)) {
                                a66.f("Invalid value for attribute maskContentUnits");
                                return;
                            }
                            z86Var.o = Boolean.TRUE;
                        }
                    }
                    this.b.f(z86Var);
                    this.b = z86Var;
                    return;
                case 13:
                    o96 o96Var5 = this.b;
                    if (o96Var5 == null) {
                        a66.f("Invalid document. Root element must be <svg>");
                        return;
                    }
                    c96 c96Var = new c96();
                    ((s96) c96Var).a = this.a;
                    ((s96) c96Var).b = o96Var5;
                    h(c96Var, attributes);
                    k(c96Var, attributes);
                    m(c96Var, attributes);
                    g(c96Var, attributes);
                    int i13 = 0;
                    while (i13 < attributes.getLength()) {
                        String strTrim10 = attributes.getValue(i13).trim();
                        int iD7 = pa3.d(attributes, i13);
                        if (iD7 == 13) {
                            z40 z40Var = new z40(strTrim10);
                            z40 z40Var2 = new z40();
                            z40Var2.a = i4;
                            z40Var2.b = i4;
                            z40Var2.c = new byte[8];
                            z40Var2.d = new float[16];
                            if (z40Var.x()) {
                                i = i13;
                            } else {
                                int iIntValue = z40Var.C().intValue();
                                char c = 'm';
                                if (iIntValue == i3 || iIntValue == 109) {
                                    float f2 = 0.0f;
                                    float f3 = 0.0f;
                                    float f4 = 0.0f;
                                    float f5 = 0.0f;
                                    float f6 = 0.0f;
                                    float f7 = 0.0f;
                                    while (true) {
                                        z40Var.R();
                                        switch (iIntValue) {
                                            case 65:
                                            case 97:
                                                i = i13;
                                                float fD2 = z40Var.D();
                                                float fJ = z40Var.j(fD2);
                                                float fJ2 = z40Var.j(fJ);
                                                Boolean boolI = z40Var.i(Float.valueOf(fJ2));
                                                Boolean boolI2 = z40Var.i(boolI);
                                                if (boolI2 == null) {
                                                    fD = Float.NaN;
                                                } else {
                                                    z40Var.Q();
                                                    fD = z40Var.D();
                                                }
                                                float fJ3 = z40Var.j(fD);
                                                if (Float.isNaN(fJ3) || fD2 < 0.0f || fJ < 0.0f) {
                                                    Log.e("SVGParser", "Bad path coords for " + ((char) iIntValue) + " path segment");
                                                } else {
                                                    float f8 = fD;
                                                    if (iIntValue == 97) {
                                                        fJ3 += f4;
                                                        f = f8 + f2;
                                                    } else {
                                                        f = f8;
                                                    }
                                                    float f9 = fJ3;
                                                    z40Var2.d(fD2, fJ, fJ2, boolI.booleanValue(), boolI2.booleanValue(), f, f9);
                                                    f2 = f;
                                                    f3 = f2;
                                                    f4 = f9;
                                                    f5 = f4;
                                                    z40Var.Q();
                                                    if (z40Var.x()) {
                                                        i2 = z40Var.a;
                                                        if (i2 != z40Var.b && (((cCharAt = ((String) z40Var.c).charAt(i2)) >= 'a' && cCharAt <= 'z') || (cCharAt >= 'A' && cCharAt <= 'Z'))) {
                                                            iIntValue = z40Var.C().intValue();
                                                        }
                                                        c = c;
                                                        i13 = i;
                                                    }
                                                }
                                                break;
                                            case 67:
                                            case 99:
                                                i = i13;
                                                c = c;
                                                float fD3 = z40Var.D();
                                                float fJ4 = z40Var.j(fD3);
                                                float fJ5 = z40Var.j(fJ4);
                                                float fJ6 = z40Var.j(fJ5);
                                                float fJ7 = z40Var.j(fJ6);
                                                float fJ8 = z40Var.j(fJ7);
                                                if (Float.isNaN(fJ8)) {
                                                    Log.e("SVGParser", "Bad path coords for " + ((char) iIntValue) + " path segment");
                                                } else {
                                                    if (iIntValue == 99) {
                                                        fJ7 += f2;
                                                        fJ8 += f4;
                                                        fD3 += f2;
                                                        fJ4 += f4;
                                                        fJ5 += f2;
                                                        fJ6 += f4;
                                                    }
                                                    float f10 = fJ5;
                                                    float f11 = fJ8;
                                                    float f12 = fJ7;
                                                    z40Var2.c(fD3, fJ4, f10, fJ6, f12, f11);
                                                    f3 = f10;
                                                    f5 = fJ6;
                                                    f2 = f12;
                                                    f4 = f11;
                                                    z40Var.Q();
                                                    if (z40Var.x()) {
                                                        i2 = z40Var.a;
                                                        if (i2 != z40Var.b) {
                                                            iIntValue = z40Var.C().intValue();
                                                        }
                                                        c = c;
                                                        i13 = i;
                                                    }
                                                }
                                                break;
                                            case 72:
                                            case 104:
                                                i = i13;
                                                c = c;
                                                float fD4 = z40Var.D();
                                                if (Float.isNaN(fD4)) {
                                                    Log.e("SVGParser", "Bad path coords for " + ((char) iIntValue) + " path segment");
                                                } else {
                                                    if (iIntValue == 104) {
                                                        fD4 += f2;
                                                    }
                                                    f2 = fD4;
                                                    z40Var2.e(f2, f4);
                                                    f3 = f2;
                                                    z40Var.Q();
                                                    if (z40Var.x()) {
                                                        i2 = z40Var.a;
                                                        if (i2 != z40Var.b) {
                                                            iIntValue = z40Var.C().intValue();
                                                        }
                                                        c = c;
                                                        i13 = i;
                                                    }
                                                }
                                                break;
                                            case 76:
                                            case 108:
                                                i = i13;
                                                float fD5 = z40Var.D();
                                                float fJ9 = z40Var.j(fD5);
                                                if (Float.isNaN(fJ9)) {
                                                    Log.e("SVGParser", "Bad path coords for " + ((char) iIntValue) + " path segment");
                                                } else {
                                                    if (iIntValue == 108) {
                                                        fD5 += f2;
                                                        fJ9 += f4;
                                                    }
                                                    f2 = fD5;
                                                    f4 = fJ9;
                                                    z40Var2.e(f2, f4);
                                                    f3 = f2;
                                                    f5 = f4;
                                                    z40Var.Q();
                                                    if (z40Var.x()) {
                                                        i2 = z40Var.a;
                                                        if (i2 != z40Var.b) {
                                                            iIntValue = z40Var.C().intValue();
                                                        }
                                                        c = c;
                                                        i13 = i;
                                                    }
                                                }
                                                break;
                                            case 77:
                                            case 109:
                                                i = i13;
                                                float fD6 = z40Var.D();
                                                float fJ10 = z40Var.j(fD6);
                                                if (Float.isNaN(fJ10)) {
                                                    Log.e("SVGParser", "Bad path coords for " + ((char) iIntValue) + " path segment");
                                                } else {
                                                    if (iIntValue == 109 && z40Var2.a != 0) {
                                                        fD6 += f2;
                                                        fJ10 += f4;
                                                    }
                                                    f2 = fD6;
                                                    f4 = fJ10;
                                                    z40Var2.b(f2, f4);
                                                    f3 = f2;
                                                    f6 = f3;
                                                    f7 = f4;
                                                    c = 'm';
                                                    iIntValue = iIntValue != 109 ? 76 : 108;
                                                    f5 = f7;
                                                    z40Var.Q();
                                                    if (z40Var.x()) {
                                                        i2 = z40Var.a;
                                                        if (i2 != z40Var.b) {
                                                            iIntValue = z40Var.C().intValue();
                                                        }
                                                        c = c;
                                                        i13 = i;
                                                    }
                                                }
                                                break;
                                            case 81:
                                            case 113:
                                                i = i13;
                                                float fD7 = z40Var.D();
                                                float fJ11 = z40Var.j(fD7);
                                                float fJ12 = z40Var.j(fJ11);
                                                float fJ13 = z40Var.j(fJ12);
                                                if (Float.isNaN(fJ13)) {
                                                    Log.e("SVGParser", "Bad path coords for " + ((char) iIntValue) + " path segment");
                                                } else {
                                                    if (iIntValue == 113) {
                                                        fJ12 += f2;
                                                        fJ13 += f4;
                                                        fD7 += f2;
                                                        fJ11 += f4;
                                                    }
                                                    f2 = fJ12;
                                                    f4 = fJ13;
                                                    f5 = fJ11;
                                                    f3 = fD7;
                                                    z40Var2.a(f3, f5, f2, f4);
                                                    c = 'm';
                                                    z40Var.Q();
                                                    if (z40Var.x()) {
                                                        i2 = z40Var.a;
                                                        if (i2 != z40Var.b) {
                                                            iIntValue = z40Var.C().intValue();
                                                        }
                                                        c = c;
                                                        i13 = i;
                                                    }
                                                }
                                                break;
                                            case 83:
                                            case 115:
                                                float f13 = (f2 * 2.0f) - f3;
                                                float f14 = (2.0f * f4) - f5;
                                                float fD8 = z40Var.D();
                                                float fJ14 = z40Var.j(fD8);
                                                i = i13;
                                                float fJ15 = z40Var.j(fJ14);
                                                float fJ16 = z40Var.j(fJ15);
                                                if (Float.isNaN(fJ16)) {
                                                    Log.e("SVGParser", "Bad path coords for " + ((char) iIntValue) + " path segment");
                                                } else {
                                                    if (iIntValue == 115) {
                                                        fJ15 += f2;
                                                        fJ16 += f4;
                                                        fD8 += f2;
                                                        fJ14 += f4;
                                                    }
                                                    float f15 = fD8;
                                                    float f16 = fJ16;
                                                    float f17 = fJ15;
                                                    float f18 = fJ14;
                                                    z40Var2.c(f13, f14, f15, f18, f17, f16);
                                                    f3 = f15;
                                                    f5 = f18;
                                                    f2 = f17;
                                                    f4 = f16;
                                                    c = 'm';
                                                    z40Var.Q();
                                                    if (z40Var.x()) {
                                                        i2 = z40Var.a;
                                                        if (i2 != z40Var.b) {
                                                            iIntValue = z40Var.C().intValue();
                                                        }
                                                        c = c;
                                                        i13 = i;
                                                    }
                                                }
                                                break;
                                            case 84:
                                            case 116:
                                                f3 = (f2 * 2.0f) - f3;
                                                f5 = (2.0f * f4) - f5;
                                                float fD9 = z40Var.D();
                                                float fJ17 = z40Var.j(fD9);
                                                if (Float.isNaN(fJ17)) {
                                                    Log.e("SVGParser", "Bad path coords for " + ((char) iIntValue) + " path segment");
                                                    i = i13;
                                                } else {
                                                    if (iIntValue == 116) {
                                                        fD9 += f2;
                                                        fJ17 += f4;
                                                    }
                                                    f2 = fD9;
                                                    f4 = fJ17;
                                                    z40Var2.a(f3, f5, f2, f4);
                                                    i = i13;
                                                    c = c;
                                                    z40Var.Q();
                                                    if (z40Var.x()) {
                                                        i2 = z40Var.a;
                                                        if (i2 != z40Var.b) {
                                                            iIntValue = z40Var.C().intValue();
                                                        }
                                                        c = c;
                                                        i13 = i;
                                                    }
                                                }
                                                break;
                                            case 86:
                                            case 118:
                                                float fD10 = z40Var.D();
                                                if (Float.isNaN(fD10)) {
                                                    Log.e("SVGParser", "Bad path coords for " + ((char) iIntValue) + " path segment");
                                                    i = i13;
                                                } else {
                                                    if (iIntValue == 118) {
                                                        fD10 += f4;
                                                    }
                                                    f4 = fD10;
                                                    z40Var2.e(f2, f4);
                                                    i = i13;
                                                    f5 = f4;
                                                    z40Var.Q();
                                                    if (z40Var.x()) {
                                                        i2 = z40Var.a;
                                                        if (i2 != z40Var.b) {
                                                            iIntValue = z40Var.C().intValue();
                                                        }
                                                        c = c;
                                                        i13 = i;
                                                    }
                                                }
                                                break;
                                            case 90:
                                            case 122:
                                                z40Var2.close();
                                                i = i13;
                                                f2 = f6;
                                                f3 = f2;
                                                f4 = f7;
                                                f5 = f4;
                                                z40Var.Q();
                                                if (z40Var.x()) {
                                                    i2 = z40Var.a;
                                                    if (i2 != z40Var.b) {
                                                        iIntValue = z40Var.C().intValue();
                                                    }
                                                    c = c;
                                                    i13 = i;
                                                }
                                                break;
                                            default:
                                                i = i13;
                                                break;
                                        }
                                    }
                                } else {
                                    i = i13;
                                }
                            }
                            c96Var.o = z40Var2;
                        } else {
                            if (iD7 == 43 && q(strTrim10) < 0.0f) {
                                a66.f("Invalid <path> element. pathLength cannot be negative");
                                return;
                            }
                            i = i13;
                        }
                        i13 = i + 1;
                        i3 = 77;
                        i4 = 0;
                    }
                    this.b.f(c96Var);
                    return;
                case 14:
                    if (this.b == null) {
                        a66.f("Invalid document. Root element must be <svg>");
                        return;
                    }
                    e96 e96Var = new e96();
                    ((s96) e96Var).a = this.a;
                    ((s96) e96Var).b = this.b;
                    h(e96Var, attributes);
                    k(e96Var, attributes);
                    g(e96Var, attributes);
                    n(e96Var, attributes);
                    while (i4 < attributes.getLength()) {
                        String strTrim11 = attributes.getValue(i4).trim();
                        int iD8 = pa3.d(attributes, i4);
                        if (iD8 == 25) {
                            w86 w86VarT12 = t(strTrim11);
                            e96Var.v = w86VarT12;
                            if (w86VarT12.f()) {
                                a66.f("Invalid <pattern> element. height cannot be negative");
                                return;
                            }
                        } else if (iD8 != 26) {
                            switch (iD8) {
                                case 44:
                                    if ("objectBoundingBox".equals(strTrim11)) {
                                        e96Var.q = Boolean.FALSE;
                                    } else {
                                        if (!"userSpaceOnUse".equals(strTrim11)) {
                                            a66.f("Invalid value for attribute patternContentUnits");
                                            return;
                                        }
                                        e96Var.q = Boolean.TRUE;
                                    }
                                    break;
                                case 45:
                                    e96Var.r = A(strTrim11);
                                    break;
                                case 46:
                                    if ("objectBoundingBox".equals(strTrim11)) {
                                        e96Var.p = Boolean.FALSE;
                                    } else {
                                        if (!"userSpaceOnUse".equals(strTrim11)) {
                                            a66.f("Invalid value for attribute patternUnits");
                                            return;
                                        }
                                        e96Var.p = Boolean.TRUE;
                                    }
                                    break;
                                default:
                                    switch (iD8) {
                                        case 81:
                                            w86 w86VarT13 = t(strTrim11);
                                            e96Var.u = w86VarT13;
                                            if (w86VarT13.f()) {
                                                a66.f("Invalid <pattern> element. width cannot be negative");
                                                return;
                                            }
                                            break;
                                            break;
                                        case 82:
                                            e96Var.s = t(strTrim11);
                                            break;
                                        case 83:
                                            e96Var.t = t(strTrim11);
                                            break;
                                    }
                                    break;
                            }
                        } else if ("".equals(attributes.getURI(i4)) || "http://www.w3.org/1999/xlink".equals(attributes.getURI(i4))) {
                            e96Var.w = strTrim11;
                        }
                        i4++;
                    }
                    this.b.f(e96Var);
                    this.b = e96Var;
                    return;
                case 15:
                    o96 o96Var6 = this.b;
                    if (o96Var6 == null) {
                        a66.f("Invalid document. Root element must be <svg>");
                        return;
                    }
                    g96 g96Var = new g96();
                    ((s96) g96Var).a = this.a;
                    ((s96) g96Var).b = o96Var6;
                    h(g96Var, attributes);
                    k(g96Var, attributes);
                    m(g96Var, attributes);
                    g(g96Var, attributes);
                    j(g96Var, attributes, "polygon");
                    this.b.f(g96Var);
                    return;
                case 16:
                    o96 o96Var7 = this.b;
                    if (o96Var7 == null) {
                        a66.f("Invalid document. Root element must be <svg>");
                        return;
                    }
                    f96 f96Var = new f96();
                    ((s96) f96Var).a = this.a;
                    ((s96) f96Var).b = o96Var7;
                    h(f96Var, attributes);
                    k(f96Var, attributes);
                    m(f96Var, attributes);
                    g(f96Var, attributes);
                    j(f96Var, attributes, "polyline");
                    this.b.f(f96Var);
                    return;
                case 17:
                    if (this.b == null) {
                        a66.f("Invalid document. Root element must be <svg>");
                        return;
                    }
                    v96 v96Var = new v96();
                    ((s96) v96Var).a = this.a;
                    ((s96) v96Var).b = this.b;
                    h(v96Var, attributes);
                    k(v96Var, attributes);
                    i(v96Var, attributes);
                    while (i4 < attributes.getLength()) {
                        String strTrim12 = attributes.getValue(i4).trim();
                        int iD9 = pa3.d(attributes, i4);
                        if (iD9 == 6) {
                            v96Var.m = t(strTrim12);
                        } else if (iD9 == 7) {
                            v96Var.n = t(strTrim12);
                        } else if (iD9 == 11) {
                            v96Var.p = t(strTrim12);
                        } else if (iD9 == 12) {
                            v96Var.q = t(strTrim12);
                        } else if (iD9 != 49) {
                            continue;
                        } else {
                            w86 w86VarT14 = t(strTrim12);
                            v96Var.o = w86VarT14;
                            if (w86VarT14.f()) {
                                a66.f("Invalid <radialGradient> element. r cannot be negative");
                                return;
                            }
                        }
                        i4++;
                    }
                    this.b.f(v96Var);
                    this.b = v96Var;
                    return;
                case TcSdkOptions.SDK_CONSENT_HEADING_MANAGE_YOUR_DETAILS_WITH /* 18 */:
                    o96 o96Var8 = this.b;
                    if (o96Var8 == null) {
                        a66.f("Invalid document. Root element must be <svg>");
                        return;
                    }
                    h96 h96Var = new h96();
                    ((s96) h96Var).a = this.a;
                    ((s96) h96Var).b = o96Var8;
                    h(h96Var, attributes);
                    k(h96Var, attributes);
                    m(h96Var, attributes);
                    g(h96Var, attributes);
                    while (i4 < attributes.getLength()) {
                        String strTrim13 = attributes.getValue(i4).trim();
                        int iD10 = pa3.d(attributes, i4);
                        if (iD10 == 25) {
                            w86 w86VarT15 = t(strTrim13);
                            h96Var.r = w86VarT15;
                            if (w86VarT15.f()) {
                                a66.f("Invalid <rect> element. height cannot be negative");
                                return;
                            }
                        } else if (iD10 == 56) {
                            w86 w86VarT16 = t(strTrim13);
                            h96Var.s = w86VarT16;
                            if (w86VarT16.f()) {
                                a66.f("Invalid <rect> element. rx cannot be negative");
                                return;
                            }
                        } else if (iD10 != 57) {
                            switch (iD10) {
                                case 81:
                                    w86 w86VarT17 = t(strTrim13);
                                    h96Var.q = w86VarT17;
                                    if (w86VarT17.f()) {
                                        a66.f("Invalid <rect> element. width cannot be negative");
                                        return;
                                    }
                                    break;
                                    break;
                                case 82:
                                    h96Var.o = t(strTrim13);
                                    break;
                                case 83:
                                    h96Var.p = t(strTrim13);
                                    break;
                            }
                        } else {
                            w86 w86VarT18 = t(strTrim13);
                            h96Var.t = w86VarT18;
                            if (w86VarT18.f()) {
                                a66.f("Invalid <rect> element. ry cannot be negative");
                                return;
                            }
                        }
                        i4++;
                    }
                    this.b.f(h96Var);
                    return;
                case TcSdkOptions.SDK_CONSENT_HEADING_LOGIN_TO_WITH_ONE_TAP /* 19 */:
                    o96 o96Var9 = this.b;
                    if (o96Var9 == null) {
                        a66.f("Invalid document. Root element must be <svg>");
                        return;
                    }
                    i96 i96Var = new i96();
                    ((s96) i96Var).a = this.a;
                    ((s96) i96Var).b = o96Var9;
                    h(i96Var, attributes);
                    k(i96Var, attributes);
                    this.b.f(i96Var);
                    this.b = i96Var;
                    return;
                case TcSdkOptions.SDK_CONSENT_HEADING_SUBSCRIBE_TO /* 20 */:
                    o96 o96Var10 = this.b;
                    if (o96Var10 == null) {
                        a66.f("Invalid document. Root element must be <svg>");
                        return;
                    }
                    if (!(o96Var10 instanceof r86)) {
                        a66.f("Invalid document. <stop> elements are only valid inside <linearGradient> or <radialGradient> elements.");
                        return;
                    }
                    j96 j96Var = new j96();
                    ((s96) j96Var).a = this.a;
                    ((s96) j96Var).b = o96Var10;
                    h(j96Var, attributes);
                    k(j96Var, attributes);
                    for (int i14 = 0; i14 < attributes.getLength(); i14++) {
                        String strTrim14 = attributes.getValue(i14).trim();
                        if (pa3.d(attributes, i14) == 39) {
                            if (strTrim14.length() == 0) {
                                a66.f("Invalid offset value in <stop> (empty string)");
                                return;
                            }
                            int length = strTrim14.length();
                            if (strTrim14.charAt(strTrim14.length() - 1) == '%') {
                                length--;
                                z = true;
                            } else {
                                z = false;
                            }
                            try {
                                float fP = p(length, strTrim14);
                                float f19 = 100.0f;
                                if (z) {
                                    fP /= 100.0f;
                                }
                                if (fP < 0.0f) {
                                    f19 = 0.0f;
                                } else if (fP <= 100.0f) {
                                    f19 = fP;
                                }
                                j96Var.h = Float.valueOf(f19);
                            } catch (NumberFormatException e) {
                                throw new va6("Invalid offset value in <stop>: ".concat(strTrim14), e);
                            }
                        }
                    }
                    this.b.f(j96Var);
                    this.b = j96Var;
                    return;
                case TcSdkOptions.SDK_CONSENT_HEADING_GET_UPDATES_FROM /* 21 */:
                    if (this.b == null) {
                        a66.f("Invalid document. Root element must be <svg>");
                        return;
                    }
                    String str4 = "all";
                    boolean zEquals = true;
                    while (i4 < attributes.getLength()) {
                        String strTrim15 = attributes.getValue(i4).trim();
                        int iD11 = pa3.d(attributes, i4);
                        if (iD11 == 38) {
                            str4 = strTrim15;
                        } else if (iD11 == 77) {
                            zEquals = strTrim15.equals("text/css");
                        }
                        i4++;
                    }
                    if (zEquals) {
                        e90 e90Var = new e90(str4);
                        e90Var.R();
                        for (f90 f90Var : f21.h(e90Var)) {
                            if (f90Var == f90.x || f90Var == f90.y) {
                                this.h = true;
                                return;
                            }
                        }
                    }
                    this.c = true;
                    this.d = 1;
                    return;
                case TcSdkOptions.SDK_CONSENT_HEADING_CONTINUE_READING_ON /* 22 */:
                    if (this.b == null) {
                        a66.f("Invalid document. Root element must be <svg>");
                        return;
                    }
                    x96 x96Var = new x96();
                    ((s96) x96Var).a = this.a;
                    ((s96) x96Var).b = this.b;
                    h(x96Var, attributes);
                    k(x96Var, attributes);
                    m(x96Var, attributes);
                    g(x96Var, attributes);
                    this.b.f(x96Var);
                    this.b = x96Var;
                    return;
                case TcSdkOptions.SDK_CONSENT_HEADING_GET_NEW_UPDATES_FROM /* 23 */:
                    if (this.b == null) {
                        a66.f("Invalid document. Root element must be <svg>");
                        return;
                    }
                    y96 y96Var = new y96();
                    ((s96) y96Var).a = this.a;
                    ((s96) y96Var).b = this.b;
                    h(y96Var, attributes);
                    k(y96Var, attributes);
                    g(y96Var, attributes);
                    n(y96Var, attributes);
                    this.b.f(y96Var);
                    this.b = y96Var;
                    return;
                case TcSdkOptions.SDK_CONSENT_HEADING_LOGIN_SIGNUP_WITH /* 24 */:
                    if (this.b == null) {
                        a66.f("Invalid document. Root element must be <svg>");
                        return;
                    }
                    ba6 ba6Var = new ba6();
                    ((s96) ba6Var).a = this.a;
                    ((s96) ba6Var).b = this.b;
                    h(ba6Var, attributes);
                    k(ba6Var, attributes);
                    m(ba6Var, attributes);
                    g(ba6Var, attributes);
                    l(ba6Var, attributes);
                    this.b.f(ba6Var);
                    this.b = ba6Var;
                    return;
                case 25:
                    if (this.b == null) {
                        a66.f("Invalid document. Root element must be <svg>");
                        return;
                    }
                    ea6 ea6Var = new ea6();
                    ((s96) ea6Var).a = this.a;
                    ((s96) ea6Var).b = this.b;
                    h(ea6Var, attributes);
                    k(ea6Var, attributes);
                    g(ea6Var, attributes);
                    while (i4 < attributes.getLength()) {
                        String strTrim16 = attributes.getValue(i4).trim();
                        int iD12 = pa3.d(attributes, i4);
                        if (iD12 != 26) {
                            if (iD12 == 61) {
                                ea6Var.o = t(strTrim16);
                            }
                        } else if ("".equals(attributes.getURI(i4)) || "http://www.w3.org/1999/xlink".equals(attributes.getURI(i4))) {
                            ea6Var.n = strTrim16;
                        }
                        i4++;
                    }
                    this.b.f(ea6Var);
                    this.b = ea6Var;
                    o96 o96Var11 = ((s96) ea6Var).b;
                    if (o96Var11 instanceof ba6) {
                        ea6Var.p = (ba6) o96Var11;
                        return;
                    } else {
                        ea6Var.p = ((ca6) o96Var11).d();
                        return;
                    }
                case 27:
                    o96 o96Var12 = this.b;
                    if (o96Var12 == null) {
                        a66.f("Invalid document. Root element must be <svg>");
                        return;
                    }
                    if (!(o96Var12 instanceof da6)) {
                        a66.f("Invalid document. <tref> elements are only valid inside <text> or <tspan> elements.");
                        return;
                    }
                    z96 z96Var = new z96();
                    ((s96) z96Var).a = this.a;
                    ((s96) z96Var).b = this.b;
                    h(z96Var, attributes);
                    k(z96Var, attributes);
                    g(z96Var, attributes);
                    while (i4 < attributes.getLength()) {
                        String strTrim17 = attributes.getValue(i4).trim();
                        if (pa3.d(attributes, i4) == 26 && ("".equals(attributes.getURI(i4)) || "http://www.w3.org/1999/xlink".equals(attributes.getURI(i4)))) {
                            z96Var.n = strTrim17;
                        }
                        i4++;
                    }
                    this.b.f(z96Var);
                    o96 o96Var13 = ((s96) z96Var).b;
                    if (o96Var13 instanceof ba6) {
                        z96Var.o = (ba6) o96Var13;
                        return;
                    } else {
                        z96Var.o = ((ca6) o96Var13).d();
                        return;
                    }
                case 28:
                    o96 o96Var14 = this.b;
                    if (o96Var14 == null) {
                        a66.f("Invalid document. Root element must be <svg>");
                        return;
                    }
                    if (!(o96Var14 instanceof da6)) {
                        a66.f("Invalid document. <tspan> elements are only valid inside <text> or other <tspan> elements.");
                        return;
                    }
                    aa6 aa6Var = new aa6();
                    ((s96) aa6Var).a = this.a;
                    ((s96) aa6Var).b = this.b;
                    h(aa6Var, attributes);
                    k(aa6Var, attributes);
                    g(aa6Var, attributes);
                    l(aa6Var, attributes);
                    this.b.f(aa6Var);
                    this.b = aa6Var;
                    o96 o96Var15 = ((s96) aa6Var).b;
                    if (o96Var15 instanceof ba6) {
                        aa6Var.r = (ba6) o96Var15;
                        return;
                    } else {
                        aa6Var.r = ((ca6) o96Var15).d();
                        return;
                    }
                case 29:
                    if (this.b == null) {
                        a66.f("Invalid document. Root element must be <svg>");
                        return;
                    }
                    ha6 ha6Var = new ha6();
                    ((s96) ha6Var).a = this.a;
                    ((s96) ha6Var).b = this.b;
                    h(ha6Var, attributes);
                    k(ha6Var, attributes);
                    m(ha6Var, attributes);
                    g(ha6Var, attributes);
                    while (i4 < attributes.getLength()) {
                        String strTrim18 = attributes.getValue(i4).trim();
                        int iD13 = pa3.d(attributes, i4);
                        if (iD13 == 25) {
                            w86 w86VarT19 = t(strTrim18);
                            ha6Var.s = w86VarT19;
                            if (w86VarT19.f()) {
                                a66.f("Invalid <use> element. height cannot be negative");
                                return;
                            }
                        } else if (iD13 != 26) {
                            switch (iD13) {
                                case 81:
                                    w86 w86VarT20 = t(strTrim18);
                                    ha6Var.r = w86VarT20;
                                    if (w86VarT20.f()) {
                                        a66.f("Invalid <use> element. width cannot be negative");
                                        return;
                                    }
                                    break;
                                    break;
                                case 82:
                                    ha6Var.p = t(strTrim18);
                                    break;
                                case 83:
                                    ha6Var.q = t(strTrim18);
                                    break;
                            }
                        } else if ("".equals(attributes.getURI(i4)) || "http://www.w3.org/1999/xlink".equals(attributes.getURI(i4))) {
                            ha6Var.o = strTrim18;
                        }
                        i4++;
                    }
                    this.b.f(ha6Var);
                    this.b = ha6Var;
                    return;
                case 30:
                    if (this.b == null) {
                        a66.f("Invalid document. Root element must be <svg>");
                        return;
                    }
                    ia6 ia6Var = new ia6();
                    ((s96) ia6Var).a = this.a;
                    ((s96) ia6Var).b = this.b;
                    h(ia6Var, attributes);
                    g(ia6Var, attributes);
                    n(ia6Var, attributes);
                    this.b.f(ia6Var);
                    this.b = ia6Var;
                    return;
                default:
                    this.c = true;
                    this.d = 1;
                    return;
            }
        }
    }

    public final void G(String str) {
        if (this.c) {
            return;
        }
        if (this.e) {
            if (this.g == null) {
                this.g = new StringBuilder(str.length());
            }
            this.g.append(str);
        } else if (this.h) {
            if (this.i == null) {
                this.i = new StringBuilder(str.length());
            }
            this.i.append(str);
        } else if (this.b instanceof da6) {
            a(str);
        }
    }

    public final void H(char[] cArr, int i, int i2) {
        if (this.c) {
            return;
        }
        if (this.e) {
            if (this.g == null) {
                this.g = new StringBuilder(i2);
            }
            this.g.append(cArr, i, i2);
        } else if (this.h) {
            if (this.i == null) {
                this.i = new StringBuilder(i2);
            }
            this.i.append(cArr, i, i2);
        } else if (this.b instanceof da6) {
            a(new String(cArr, i, i2));
        }
    }

    public final void a(String str) {
        n96 n96Var = (n96) this.b;
        int size = n96Var.i.size();
        s96 s96Var = size == 0 ? null : (s96) n96Var.i.get(size - 1);
        if (s96Var instanceof ga6) {
            ga6 ga6Var = (ga6) s96Var;
            ga6Var.c = bv0.j(new StringBuilder(), ga6Var.c, str);
        } else {
            o96 o96Var = this.b;
            ga6 ga6Var2 = new ga6();
            ga6Var2.c = str;
            o96Var.f(ga6Var2);
        }
    }

    public final void c(String str, String str2, String str3) {
        if (this.c) {
            int i = this.d - 1;
            this.d = i;
            if (i == 0) {
                this.c = false;
            }
        }
        if ("http://www.w3.org/2000/svg".equals(str) || "".equals(str)) {
            if (str2.length() <= 0) {
                str2 = str3;
            }
            cb6 cb6Var = (cb6) cb6.B.get(str2);
            if (cb6Var == null) {
                cb6Var = cb6.A;
            }
            switch (cb6Var.ordinal()) {
                case 0:
                case 3:
                case 4:
                case 7:
                case 8:
                case 10:
                case 11:
                case 12:
                case 14:
                case 17:
                case TcSdkOptions.SDK_CONSENT_HEADING_LOGIN_TO_WITH_ONE_TAP /* 19 */:
                case TcSdkOptions.SDK_CONSENT_HEADING_SUBSCRIBE_TO /* 20 */:
                case TcSdkOptions.SDK_CONSENT_HEADING_CONTINUE_READING_ON /* 22 */:
                case TcSdkOptions.SDK_CONSENT_HEADING_GET_NEW_UPDATES_FROM /* 23 */:
                case TcSdkOptions.SDK_CONSENT_HEADING_LOGIN_SIGNUP_WITH /* 24 */:
                case 25:
                case 28:
                case 29:
                case 30:
                    this.b = ((s96) this.b).b;
                    break;
                case 5:
                case 26:
                    this.e = false;
                    if (this.g != null) {
                        cb6 cb6Var2 = this.f;
                        if (cb6Var2 == cb6.z || cb6Var2 == cb6.x) {
                            this.a.getClass();
                        }
                        this.g.setLength(0);
                    }
                    break;
                case TcSdkOptions.SDK_CONSENT_HEADING_GET_UPDATES_FROM /* 21 */:
                    StringBuilder sb = this.i;
                    if (sb != null) {
                        this.h = false;
                        String string = sb.toString();
                        f21 f21Var = new f21(1);
                        f21Var.y = false;
                        ja6 ja6Var = this.a;
                        e90 e90Var = new e90(string);
                        e90Var.R();
                        ja6Var.b.c(f21Var.j(e90Var));
                        this.i.setLength(0);
                    }
                    break;
            }
        }
    }

    public final ja6 f(ByteArrayInputStream byteArrayInputStream) {
        boolean zMarkSupported = byteArrayInputStream.markSupported();
        InputStream bufferedInputStream = byteArrayInputStream;
        if (!zMarkSupported) {
            bufferedInputStream = new BufferedInputStream(byteArrayInputStream);
        }
        try {
            bufferedInputStream.mark(3);
            int i = bufferedInputStream.read() + (bufferedInputStream.read() << 8);
            bufferedInputStream.reset();
            if (i == 35615) {
                bufferedInputStream = new BufferedInputStream(new GZIPInputStream(bufferedInputStream));
            }
        } catch (IOException unused) {
        }
        try {
            bufferedInputStream.mark(4096);
            C(bufferedInputStream);
            return this.a;
        } finally {
            try {
                bufferedInputStream.close();
            } catch (IOException unused2) {
                Log.e("SVGParser", "Exception thrown closing input stream");
            }
        }
    }
}
