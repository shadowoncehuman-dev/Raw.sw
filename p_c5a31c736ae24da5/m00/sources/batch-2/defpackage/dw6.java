package defpackage;

import android.graphics.PointF;
import android.text.Layout;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import com.razorpay.rn.RazorpayModuleImpl;
import io.sentry.a2;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class dw6 implements v27 {
    public static final Pattern D = Pattern.compile("(?:(\\d+):)?(\\d+):(\\d+)[:.](\\d+)");
    public LinkedHashMap A;
    public final boolean x;
    public final do1 y;
    public float B = -3.4028235E38f;
    public float C = -3.4028235E38f;
    public final y05 z = new y05();

    public dw6(List list) {
        if (list == null || list.isEmpty()) {
            this.x = false;
            this.y = null;
            return;
        }
        this.x = true;
        String strQ = sq7.q((byte[]) list.get(0));
        t78.g(strQ.startsWith("Format:"));
        do1 do1VarA = do1.a(strQ);
        do1VarA.getClass();
        this.y = do1VarA;
        b(new y05((byte[]) list.get(1)), StandardCharsets.UTF_8);
    }

    public static int a(long j, ArrayList arrayList, ArrayList arrayList2) {
        int i;
        int size = arrayList.size() - 1;
        while (true) {
            if (size < 0) {
                i = 0;
                break;
            }
            if (((Long) arrayList.get(size)).longValue() == j) {
                return size;
            }
            if (((Long) arrayList.get(size)).longValue() < j) {
                i = size + 1;
                break;
            }
            size--;
        }
        arrayList.add(i, Long.valueOf(j));
        arrayList2.add(i, i == 0 ? new ArrayList() : new ArrayList((Collection) arrayList2.get(i - 1)));
        return i;
    }

    public static long d(String str) {
        Matcher matcher = D.matcher(str.trim());
        if (!matcher.matches()) {
            return -9223372036854775807L;
        }
        String strGroup = matcher.group(1);
        String str2 = sq7.a;
        return (Long.parseLong(matcher.group(4)) * 10000) + (Long.parseLong(matcher.group(3)) * 1000000) + (Long.parseLong(matcher.group(2)) * 60000000) + (Long.parseLong(strGroup) * 3600000000L);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void b(y05 y05Var, Charset charset) {
        int i;
        gw6 gw6Var;
        while (true) {
            String strN = y05Var.n(charset);
            if (strN == null) {
                return;
            }
            int i2 = 0;
            int i3 = 91;
            if ("[Script Info]".equalsIgnoreCase(strN)) {
                while (true) {
                    String strN2 = y05Var.n(charset);
                    if (strN2 == null) {
                        break;
                    }
                    if (y05Var.a() != 0) {
                        int iH = y05Var.h(charset);
                        if ((iH != 0 ? ml6.c(iH >>> 8) : 1114112) == 91) {
                            break;
                        }
                    }
                    String[] strArrSplit = strN2.split(":");
                    if (strArrSplit.length == 2) {
                        String strQ = ml6.Q(strArrSplit[0].trim());
                        strQ.getClass();
                        try {
                            if (strQ.equals("playresx")) {
                                this.B = Float.parseFloat(strArrSplit[1].trim());
                            } else if (strQ.equals("playresy")) {
                                this.C = Float.parseFloat(strArrSplit[1].trim());
                            }
                        } catch (NumberFormatException unused) {
                        }
                    }
                }
            } else if ("[V4+ Styles]".equalsIgnoreCase(strN)) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                ew6 ew6Var = null;
                while (true) {
                    String strN3 = y05Var.n(charset);
                    if (strN3 != null) {
                        if (y05Var.a() != 0) {
                            int iH2 = y05Var.h(charset);
                            if ((iH2 != 0 ? ml6.c(iH2 >>> 8) : 1114112) == i3) {
                            }
                        }
                        int i4 = -1;
                        if (strN3.startsWith("Format:")) {
                            String[] strArrSplit2 = TextUtils.split(strN3.substring(7), ",");
                            int i5 = -1;
                            int i6 = -1;
                            int i7 = -1;
                            int i8 = -1;
                            int i9 = -1;
                            int i10 = -1;
                            int i11 = -1;
                            int i12 = -1;
                            int i13 = -1;
                            int i14 = -1;
                            for (int i15 = i2; i15 < strArrSplit2.length; i15++) {
                                String strQ2 = ml6.Q(strArrSplit2[i15].trim());
                                strQ2.getClass();
                                switch (strQ2.hashCode()) {
                                    case -1178781136:
                                        i = strQ2.equals("italic") ? i2 : -1;
                                        break;
                                    case -1026963764:
                                        i = strQ2.equals("underline") ? 1 : -1;
                                        break;
                                    case -192095652:
                                        i = strQ2.equals("strikeout") ? 2 : -1;
                                        break;
                                    case -70925746:
                                        i = strQ2.equals("primarycolour") ? 3 : -1;
                                        break;
                                    case 3029637:
                                        i = strQ2.equals("bold") ? 4 : -1;
                                        break;
                                    case 3373707:
                                        i = strQ2.equals(RazorpayModuleImpl.MAP_KEY_WALLET_NAME) ? 5 : -1;
                                        break;
                                    case 366554320:
                                        i = strQ2.equals("fontsize") ? 6 : -1;
                                        break;
                                    case 767321349:
                                        i = strQ2.equals("borderstyle") ? 7 : -1;
                                        break;
                                    case 1767875043:
                                        i = strQ2.equals("alignment") ? 8 : -1;
                                        break;
                                    case 1988365454:
                                        i = strQ2.equals("outlinecolour") ? 9 : -1;
                                        break;
                                    default:
                                        i = -1;
                                        break;
                                }
                                switch (i) {
                                    case 0:
                                        i11 = i15;
                                        break;
                                    case 1:
                                        i12 = i15;
                                        break;
                                    case 2:
                                        i13 = i15;
                                        break;
                                    case 3:
                                        i7 = i15;
                                        break;
                                    case 4:
                                        i10 = i15;
                                        break;
                                    case 5:
                                        i5 = i15;
                                        break;
                                    case 6:
                                        i9 = i15;
                                        break;
                                    case 7:
                                        i14 = i15;
                                        break;
                                    case 8:
                                        i6 = i15;
                                        break;
                                    case 9:
                                        i8 = i15;
                                        break;
                                }
                            }
                            ew6Var = i5 != -1 ? new ew6(i5, i6, i7, i8, i9, i10, i11, i12, i13, i14, strArrSplit2.length) : null;
                        } else {
                            if (strN3.startsWith("Style:")) {
                                if (ew6Var == null) {
                                    q40.I("SsaParser", "Skipping 'Style:' line before 'Format:' line: ".concat(strN3));
                                } else {
                                    t78.g(strN3.startsWith("Style:"));
                                    String[] strArrSplit3 = TextUtils.split(strN3.substring(6), ",");
                                    int length = strArrSplit3.length;
                                    int i16 = ew6Var.k;
                                    if (length != i16) {
                                        int length2 = strArrSplit3.length;
                                        String str = sq7.a;
                                        Locale locale = Locale.US;
                                        StringBuilder sbN = dr0.n(i16, "Skipping malformed 'Style:' line (expected ", length2, " values, found ", "): '");
                                        sbN.append(strN3);
                                        sbN.append("'");
                                        q40.I("SsaStyle", sbN.toString());
                                        gw6Var = null;
                                    } else {
                                        try {
                                            String strTrim = strArrSplit3[ew6Var.a].trim();
                                            int i17 = ew6Var.b;
                                            int iA = i17 != -1 ? gw6.a(strArrSplit3[i17].trim()) : -1;
                                            int i18 = ew6Var.c;
                                            Integer numC = i18 != -1 ? gw6.c(strArrSplit3[i18].trim()) : null;
                                            int i19 = ew6Var.d;
                                            Integer numC2 = i19 != -1 ? gw6.c(strArrSplit3[i19].trim()) : null;
                                            int i20 = ew6Var.e;
                                            float f = -3.4028235E38f;
                                            if (i20 != -1) {
                                                String strTrim2 = strArrSplit3[i20].trim();
                                                try {
                                                    f = Float.parseFloat(strTrim2);
                                                } catch (NumberFormatException e) {
                                                    q40.J("SsaStyle", "Failed to parse font size: '" + strTrim2 + "'", e);
                                                }
                                            }
                                            float f2 = f;
                                            int i21 = ew6Var.f;
                                            boolean z = i21 != -1 && gw6.b(strArrSplit3[i21].trim());
                                            int i22 = ew6Var.g;
                                            boolean z2 = i22 != -1 && gw6.b(strArrSplit3[i22].trim());
                                            int i23 = ew6Var.h;
                                            boolean z3 = i23 != -1 && gw6.b(strArrSplit3[i23].trim());
                                            int i24 = ew6Var.i;
                                            boolean z4 = i24 != -1 && gw6.b(strArrSplit3[i24].trim());
                                            int i25 = ew6Var.j;
                                            if (i25 != -1) {
                                                String strTrim3 = strArrSplit3[i25].trim();
                                                try {
                                                    int i26 = Integer.parseInt(strTrim3.trim());
                                                    if (i26 == 1 || i26 == 3) {
                                                        i4 = i26;
                                                    } else {
                                                        q40.I("SsaStyle", "Ignoring unknown BorderStyle: " + strTrim3);
                                                    }
                                                } catch (NumberFormatException unused2) {
                                                }
                                            }
                                            gw6Var = new gw6(strTrim, iA, numC, numC2, f2, z, z2, z3, z4, i4);
                                        } catch (RuntimeException e2) {
                                            q40.J("SsaStyle", "Skipping malformed 'Style:' line: '" + strN3 + "'", e2);
                                            gw6Var = null;
                                        }
                                    }
                                    if (gw6Var != null) {
                                        linkedHashMap.put(gw6Var.a, gw6Var);
                                    }
                                }
                            }
                            i2 = 0;
                            i3 = 91;
                        }
                    }
                }
                this.A = linkedHashMap;
            } else if ("[V4 Styles]".equalsIgnoreCase(strN)) {
                q40.u("SsaParser", "[V4 Styles] are not supported");
            } else if ("[Events]".equalsIgnoreCase(strN)) {
                return;
            }
        }
    }

    public final void f(byte[] bArr, int i, int i2, u27 u27Var, bs0 bs0Var) {
        Charset charset;
        y05 y05Var;
        long j;
        int i3;
        int i4;
        float f;
        int i5;
        Layout.Alignment alignment;
        Layout.Alignment alignment2;
        int i6;
        int i7;
        int i8;
        float f2;
        float f3;
        float f4;
        int i9;
        int i10;
        float f5;
        int i11;
        int i12;
        float f6;
        int i13;
        int iA;
        int i14;
        dw6 dw6Var = this;
        long j2 = u27Var.b;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        y05 y05Var2 = dw6Var.z;
        y05Var2.L(bArr, i + i2);
        y05Var2.N(i);
        Charset charsetJ = y05Var2.J();
        if (charsetJ == null) {
            charsetJ = StandardCharsets.UTF_8;
        }
        boolean z = dw6Var.x;
        if (!z) {
            dw6Var.b(y05Var2, charsetJ);
        }
        do1 do1VarA = z ? dw6Var.y : null;
        while (true) {
            String strN = y05Var2.n(charsetJ);
            if (strN == null) {
                long j3 = j2;
                ArrayList arrayList3 = (j3 == -9223372036854775807L || !u27Var.a) ? null : new ArrayList();
                for (int i15 = 0; i15 < arrayList.size(); i15++) {
                    List list = (List) arrayList.get(i15);
                    if (!list.isEmpty() || i15 == 0) {
                        if (i15 == arrayList.size() - 1) {
                            a2.f();
                            return;
                        }
                        long jLongValue = ((Long) arrayList2.get(i15)).longValue();
                        long jLongValue2 = ((Long) arrayList2.get(i15 + 1)).longValue();
                        oy0 oy0Var = new oy0(jLongValue, jLongValue2 - jLongValue, list);
                        if (j3 == -9223372036854775807L || jLongValue2 >= j3) {
                            bs0Var.accept(oy0Var);
                        } else if (arrayList3 != null) {
                            arrayList3.add(oy0Var);
                        }
                    }
                }
                if (arrayList3 != null) {
                    Iterator it = arrayList3.iterator();
                    while (it.hasNext()) {
                        bs0Var.accept((oy0) it.next());
                    }
                    return;
                }
                return;
            }
            if (strN.startsWith("Format:")) {
                do1VarA = do1.a(strN);
            } else {
                if (strN.startsWith("Dialogue:")) {
                    if (do1VarA == null) {
                        q40.I("SsaParser", "Skipping dialogue line before complete format: ".concat(strN));
                    } else {
                        int i16 = do1VarA.f;
                        t78.g(strN.startsWith("Dialogue:"));
                        String strSubstring = strN.substring(9);
                        int i17 = do1VarA.a;
                        String[] strArrSplit = strSubstring.split(",", i16);
                        if (strArrSplit.length != i16) {
                            q40.I("SsaParser", "Skipping dialogue line with fewer columns than format: ".concat(strN));
                        } else {
                            if (i17 != -1) {
                                try {
                                    i3 = Integer.parseInt(strArrSplit[i17].trim());
                                } catch (RuntimeException unused) {
                                    q40.I("SsaParser", "Fail to parse layer: " + strArrSplit[i17]);
                                    i3 = 0;
                                }
                            } else {
                                i3 = 0;
                            }
                            long jD = d(strArrSplit[do1VarA.b]);
                            charset = charsetJ;
                            if (jD == -9223372036854775807L) {
                                q40.I("SsaParser", "Skipping invalid timing: ".concat(strN));
                                j = j2;
                                y05Var = y05Var2;
                            } else {
                                j = j2;
                                long jD2 = d(strArrSplit[do1VarA.c]);
                                if (jD2 == -9223372036854775807L || jD2 <= jD) {
                                    y05Var = y05Var2;
                                    q40.I("SsaParser", "Skipping invalid timing: ".concat(strN));
                                } else {
                                    LinkedHashMap linkedHashMap = dw6Var.A;
                                    gw6 gw6Var = (linkedHashMap == null || (i14 = do1VarA.d) == -1) ? null : (gw6) linkedHashMap.get(strArrSplit[i14].trim());
                                    String str = strArrSplit[do1VarA.e];
                                    Matcher matcher = fw6.a.matcher(str);
                                    PointF pointF = null;
                                    int i18 = -1;
                                    while (matcher.find()) {
                                        y05 y05Var3 = y05Var2;
                                        String strGroup = matcher.group(1);
                                        strGroup.getClass();
                                        try {
                                            PointF pointFA = fw6.a(strGroup);
                                            if (pointFA != null) {
                                                pointF = pointFA;
                                            }
                                        } catch (RuntimeException unused2) {
                                        }
                                        try {
                                            Matcher matcher2 = fw6.d.matcher(strGroup);
                                            if (matcher2.find()) {
                                                String strGroup2 = matcher2.group(1);
                                                strGroup2.getClass();
                                                iA = gw6.a(strGroup2);
                                            } else {
                                                iA = -1;
                                            }
                                            if (iA != -1) {
                                                i18 = iA;
                                            }
                                        } catch (RuntimeException unused3) {
                                        }
                                        y05Var2 = y05Var3;
                                    }
                                    y05Var = y05Var2;
                                    String strReplace = fw6.a.matcher(str).replaceAll("").replace("\\N", "\n").replace("\\n", "\n").replace("\\h", " ");
                                    float f7 = dw6Var.B;
                                    float f8 = dw6Var.C;
                                    SpannableString spannableString = new SpannableString(strReplace);
                                    if (gw6Var != null) {
                                        boolean z2 = gw6Var.g;
                                        Integer num = gw6Var.d;
                                        Integer num2 = gw6Var.c;
                                        if (num2 != null) {
                                            i9 = 33;
                                            i10 = 0;
                                            spannableString.setSpan(new ForegroundColorSpan(num2.intValue()), 0, spannableString.length(), 33);
                                        } else {
                                            i9 = 33;
                                            i10 = 0;
                                        }
                                        if (gw6Var.j == 3 && num != null) {
                                            spannableString.setSpan(new BackgroundColorSpan(num.intValue()), i10, spannableString.length(), i9);
                                        }
                                        float f9 = gw6Var.e;
                                        if (f9 == -3.4028235E38f || f8 == -3.4028235E38f) {
                                            f5 = -3.4028235E38f;
                                            i11 = Integer.MIN_VALUE;
                                        } else {
                                            f5 = f9 / f8;
                                            i11 = 1;
                                        }
                                        boolean z3 = gw6Var.f;
                                        if (z3 && z2) {
                                            i12 = i11;
                                            f6 = f5;
                                            i13 = 33;
                                            i4 = 0;
                                            spannableString.setSpan(new StyleSpan(3), 0, spannableString.length(), 33);
                                        } else {
                                            i12 = i11;
                                            f6 = f5;
                                            i13 = 33;
                                            i4 = 0;
                                            if (z3) {
                                                spannableString.setSpan(new StyleSpan(1), 0, spannableString.length(), 33);
                                            } else if (z2) {
                                                spannableString.setSpan(new StyleSpan(2), 0, spannableString.length(), 33);
                                            }
                                        }
                                        if (gw6Var.h) {
                                            spannableString.setSpan(new UnderlineSpan(), i4, spannableString.length(), i13);
                                        }
                                        if (gw6Var.i) {
                                            spannableString.setSpan(new StrikethroughSpan(), i4, spannableString.length(), i13);
                                        }
                                        i5 = i12;
                                        f = f6;
                                    } else {
                                        f7 = f7;
                                        f8 = f8;
                                        i4 = 0;
                                        f = -3.4028235E38f;
                                        i5 = Integer.MIN_VALUE;
                                    }
                                    if (i18 == -1) {
                                        i18 = gw6Var != null ? gw6Var.b : -1;
                                    }
                                    switch (i18) {
                                        case 0:
                                        default:
                                            bv0.t("Unknown alignment: ", i18, "SsaParser");
                                        case -1:
                                            alignment2 = null;
                                            break;
                                        case 1:
                                        case 4:
                                        case 7:
                                            alignment = Layout.Alignment.ALIGN_NORMAL;
                                            alignment2 = alignment;
                                            break;
                                        case 2:
                                        case 5:
                                        case 8:
                                            alignment = Layout.Alignment.ALIGN_CENTER;
                                            alignment2 = alignment;
                                            break;
                                        case 3:
                                        case 6:
                                        case 9:
                                            alignment = Layout.Alignment.ALIGN_OPPOSITE;
                                            alignment2 = alignment;
                                            break;
                                    }
                                    int i19 = Integer.MIN_VALUE;
                                    switch (i18) {
                                        case 0:
                                        default:
                                            bv0.t("Unknown alignment: ", i18, "SsaParser");
                                        case -1:
                                            i6 = Integer.MIN_VALUE;
                                            break;
                                        case 1:
                                        case 4:
                                        case 7:
                                            i6 = i4;
                                            break;
                                        case 2:
                                        case 5:
                                        case 8:
                                            i6 = 1;
                                            break;
                                        case 3:
                                        case 6:
                                        case 9:
                                            i6 = 2;
                                            break;
                                    }
                                    switch (i18) {
                                        case -1:
                                            break;
                                        case 0:
                                        default:
                                            bv0.t("Unknown alignment: ", i18, "SsaParser");
                                            break;
                                        case 1:
                                        case 2:
                                        case 3:
                                            i19 = 2;
                                            break;
                                        case 4:
                                        case 5:
                                        case 6:
                                            i19 = 1;
                                            break;
                                        case 7:
                                        case 8:
                                        case 9:
                                            i19 = i4;
                                            break;
                                    }
                                    if (pointF == null || f8 == -3.4028235E38f || f7 == -3.4028235E38f) {
                                        float f10 = 0.95f;
                                        if (i6 != 0) {
                                            i7 = 1;
                                            if (i6 != 1) {
                                                i8 = 2;
                                                f2 = i6 != 2 ? -3.4028235E38f : 0.95f;
                                            } else {
                                                i8 = 2;
                                                f2 = 0.5f;
                                            }
                                        } else {
                                            i7 = 1;
                                            i8 = 2;
                                            f2 = 0.05f;
                                        }
                                        if (i19 == 0) {
                                            f10 = 0.05f;
                                        } else if (i19 == i7) {
                                            f10 = 0.5f;
                                        } else if (i19 != i8) {
                                            f10 = -3.4028235E38f;
                                        }
                                        f3 = f10;
                                        f4 = f2;
                                    } else {
                                        f4 = pointF.x / f7;
                                        f3 = pointF.y / f8;
                                    }
                                    ly0 ly0Var = new ly0(spannableString, alignment2, null, null, f3, i4, i19, f4, i6, i5, f, -3.4028235E38f, -3.4028235E38f, false, -16777216, Integer.MIN_VALUE, 0.0f, i3);
                                    int iA2 = a(jD2, arrayList2, arrayList);
                                    for (int iA3 = a(jD, arrayList2, arrayList); iA3 < iA2; iA3++) {
                                        ((List) arrayList.get(iA3)).add(ly0Var);
                                    }
                                }
                            }
                        }
                    }
                    charset = charsetJ;
                    j = j2;
                    y05Var = y05Var2;
                } else {
                    charset = charsetJ;
                    j = j2;
                    y05Var = y05Var2;
                }
                dw6Var = this;
                charsetJ = charset;
                j2 = j;
                do1VarA = do1VarA;
                y05Var2 = y05Var;
            }
        }
    }

    public final int g() {
        return 1;
    }
}
