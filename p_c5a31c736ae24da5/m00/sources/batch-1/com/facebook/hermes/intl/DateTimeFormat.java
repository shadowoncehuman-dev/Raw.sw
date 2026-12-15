package com.facebook.hermes.intl;

import android.icu.text.DateFormat;
import android.icu.text.NumberingSystem;
import android.icu.text.SimpleDateFormat;
import android.icu.util.Calendar;
import com.facebook.imageutils.JfifUtil;
import com.facebook.imageutils.TiffUtil;
import defpackage.a66;
import defpackage.ak4;
import defpackage.ax2;
import defpackage.bj2;
import defpackage.bx2;
import java.text.AttributedCharacterIterator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class DateTimeFormat {
    public final z98 a;
    public final uv3 b;
    public final uv3 c;
    public final boolean d;
    public final String e;
    public final boolean f;
    public final String g;
    public final Object h;
    public final bx2 i;
    public final hx2 j;
    public final yw2 k;
    public final ix2 l;
    public final dx2 m;
    public final xw2 n;
    public final ax2 o;
    public final cx2 p;
    public final ex2 q;
    public final gx2 r;
    public final ww2 s;
    public final fx2 t;
    public final String u;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r43v10 */
    /* JADX WARN: Type inference failed for: r43v11 */
    /* JADX WARN: Type inference failed for: r43v12 */
    /* JADX WARN: Type inference failed for: r43v13 */
    /* JADX WARN: Type inference failed for: r43v14 */
    /* JADX WARN: Type inference failed for: r43v15 */
    /* JADX WARN: Type inference failed for: r43v18 */
    /* JADX WARN: Type inference failed for: r43v19 */
    /* JADX WARN: Type inference failed for: r43v20 */
    /* JADX WARN: Type inference failed for: r43v3 */
    /* JADX WARN: Type inference failed for: r43v4 */
    /* JADX WARN: Type inference failed for: r43v5 */
    /* JADX WARN: Type inference failed for: r43v6 */
    /* JADX WARN: Type inference failed for: r43v7 */
    /* JADX WARN: Type inference failed for: r43v8 */
    /* JADX WARN: Type inference failed for: r43v9 */
    /* JADX WARN: Type inference failed for: r6v5 */
    public DateTimeFormat(List<String> list, Map<String, Object> map) throws t93 {
        String str;
        String id;
        Object obj;
        ?? r43;
        bx2 bx2Var;
        ?? r44;
        ?? r45;
        String localizedPattern;
        int i;
        char c;
        Calendar calendar;
        z98 z98Var;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        r93 r93Var = hl0.e;
        this.b = null;
        this.c = null;
        this.u = null;
        z98 z98Var2 = new z98(26);
        z98Var2.y = null;
        this.a = z98Var2;
        String str12 = "ca";
        String str13 = "nu";
        List listAsList = Arrays.asList("ca", "nu", "hc");
        if (!(map instanceof HashMap)) {
            throw new t93("Invalid options object !");
        }
        String[] strArr = {"weekday", "year", "month", "day"};
        boolean z = true;
        for (int i2 = 0; i2 < 4; i2++) {
            if (!(hl0.b(map, strArr[i2]) instanceof r93)) {
                z = false;
            }
        }
        String[] strArr2 = {"hour", "minute", "second"};
        for (int i3 = 0; i3 < 3; i3++) {
            if (!(hl0.b(map, strArr2[i3]) instanceof r93)) {
                z = false;
            }
        }
        if (hl0.b(map, "dateStyle") instanceof r93) {
            str = "dateStyle";
            z = hl0.b(map, "timeStyle") instanceof r93 ? z : false;
        } else {
            str = "dateStyle";
        }
        if (z) {
            String[] strArr3 = {"year", "month", "day"};
            for (int i4 = 0; i4 < 3; i4++) {
                ((HashMap) map).put(strArr3[i4], "numeric");
            }
        }
        HashMap map2 = new HashMap();
        map2.put("localeMatcher", ve2.b(map, "localeMatcher", 2, q23.a, "best fit"));
        Object objB = ve2.b(map, "calendar", 2, r93Var, r93Var);
        if (!(objB instanceof r93)) {
            String str14 = (String) objB;
            if (!bj2.m(str14.length() - 1, str14)) {
                throw new t93("Invalid calendar option !");
            }
        }
        map2.put("ca", objB);
        Object objB2 = ve2.b(map, "numberingSystem", 2, r93Var, r93Var);
        if (!(objB2 instanceof r93)) {
            String str15 = (String) objB2;
            if (!bj2.m(str15.length() - 1, str15)) {
                throw new t93("Invalid numbering system !");
            }
        }
        map2.put("nu", objB2);
        Object objB3 = ve2.b(map, "hour12", 1, r93Var, r93Var);
        String str16 = "h23";
        String str17 = "numeric";
        String str18 = "weekday";
        boolean z2 = objB3 instanceof r93;
        map2.put("hc", z2 ? ve2.b(map, "hourCycle", 2, new String[]{"h11", "h12", "h23", "h24"}, r93Var) : hl0.f);
        HashMap mapA0 = v05.a0(list, map2, listAsList);
        uv3 uv3Var = (uv3) mapA0.get("locale");
        this.b = uv3Var;
        uv3Var.a();
        this.c = new uv3(uv3Var.a);
        Object objB4 = hl0.b(mapA0, "ca");
        if (objB4 instanceof q93) {
            this.d = true;
            uv3 uv3Var2 = this.b;
            uv3Var2.a();
            String type = DateFormat.getDateInstance(3, uv3Var2.a).getCalendar().getType();
            ml7 ml7Var = nl7.d;
            this.e = ml7Var.containsKey(type) ? (String) ml7Var.get(type) : type;
        } else {
            this.d = false;
            this.e = (String) objB4;
        }
        Object objB5 = hl0.b(mapA0, "nu");
        if (objB5 instanceof q93) {
            this.f = true;
            uv3 uv3Var3 = this.b;
            uv3Var3.a();
            this.g = NumberingSystem.getInstance(uv3Var3.a).getName();
        } else {
            this.f = false;
            this.g = (String) objB5;
        }
        Object objB6 = hl0.b(mapA0, "hc");
        Object objB7 = hl0.b(map, "timeZone");
        if (objB7 instanceof r93) {
            uv3 uv3Var4 = this.b;
            uv3Var4.a();
            id = Calendar.getInstance(uv3Var4.a).getTimeZone().getID();
            obj = list;
        } else {
            String string = objB7.toString();
            String[] availableIDs = TimeZone.getAvailableIDs();
            int length = availableIDs.length;
            String str19 = string;
            int i5 = 0;
            while (true) {
                if (i5 >= length) {
                    throw new t93("Invalid timezone name!");
                }
                String str20 = availableIDs[i5];
                int i6 = i5;
                String[] strArr4 = availableIDs;
                if (a(str20).equals(a(str19))) {
                    id = str20;
                    obj = str19;
                    break;
                }
                i5 = i6 + 1;
                str12 = str12;
                str16 = str16;
                availableIDs = strArr4;
                str18 = str18;
                str17 = str17;
                z2 = z2;
                str13 = str13;
            }
        }
        this.u = id;
        boolean z3 = z2;
        String str21 = str13;
        this.j = (hx2) ve2.C(hx2.class, ve2.b(map, str18, 2, new String[]{"long", "short", "narrow"}, r93Var));
        this.k = (yw2) ve2.C(yw2.class, ve2.b(map, "era", 2, new String[]{"long", "short", "narrow"}, r93Var));
        String str22 = str17;
        String str23 = str12;
        String str24 = str16;
        this.l = (ix2) ve2.C(ix2.class, ve2.b(map, "year", 2, new String[]{str22, "2-digit"}, r93Var));
        this.m = (dx2) ve2.C(dx2.class, ve2.b(map, "month", 2, new String[]{str22, "2-digit", "long", "short", "narrow"}, r93Var));
        this.n = (xw2) ve2.C(xw2.class, ve2.b(map, "day", 2, new String[]{str22, "2-digit"}, r93Var));
        Object objB8 = ve2.b(map, "hour", 2, new String[]{str22, "2-digit"}, r93Var);
        this.o = (ax2) ve2.C(ax2.class, objB8);
        this.p = (cx2) ve2.C(cx2.class, ve2.b(map, "minute", 2, new String[]{str22, "2-digit"}, r93Var));
        this.q = (ex2) ve2.C(ex2.class, ve2.b(map, "second", 2, new String[]{str22, "2-digit"}, r93Var));
        this.r = (gx2) ve2.C(gx2.class, ve2.b(map, "timeZoneName", 2, new String[]{"long", "longOffset", "longGeneric", "short", "shortOffset", "shortGeneric"}, r93Var));
        this.s = (ww2) ve2.C(ww2.class, ve2.b(map, str, 2, new String[]{"full", "long", "medium", "short"}, r93Var));
        Object objB9 = ve2.b(map, "timeStyle", 2, new String[]{"full", "long", "medium", "short"}, r93Var);
        this.t = (fx2) ve2.C(fx2.class, objB9);
        boolean z4 = objB8 instanceof r93;
        bx2 bx2Var2 = bx2.y;
        bx2 bx2Var3 = bx2.A;
        bx2 bx2Var4 = bx2.x;
        bx2 bx2Var5 = bx2.z;
        if (z4 && (objB9 instanceof r93)) {
            this.i = bx2.B;
            r45 = 104;
        } else {
            uv3 uv3Var5 = this.b;
            try {
                uv3Var5.a();
                boolean z5 = false;
                String pattern = ((SimpleDateFormat) DateFormat.getTimeInstance(0, uv3Var5.a)).toPattern();
                StringBuilder sb = new StringBuilder();
                r43 = obj;
                for (int i7 = 0; i7 < pattern.length(); i7++) {
                    try {
                        char cCharAt = pattern.charAt(i7);
                        r43 = 104;
                        if (cCharAt == '\'') {
                            z5 = !z5;
                        } else if (!z5 && ((cCharAt >= 'A' && cCharAt <= 'Z') || (cCharAt >= 'a' && cCharAt <= 'z'))) {
                            sb.append(pattern.charAt(i7));
                        }
                    } catch (ClassCastException unused) {
                    }
                }
                r43 = 104;
                r44 = 104;
                r44 = 104;
                r44 = 104;
                r43 = 104;
                String string2 = sb.toString();
                if (string2.contains(String.valueOf('h'))) {
                    bx2Var = bx2Var2;
                } else if (string2.contains(String.valueOf('K'))) {
                    bx2Var = bx2Var4;
                } else if (string2.contains(String.valueOf('H'))) {
                    bx2Var = bx2Var5;
                } else {
                    bx2Var = bx2Var3;
                    r44 = r43;
                }
            } catch (ClassCastException unused2) {
                r43 = 104;
            }
            this.i = z3 ? objB6 instanceof q93 ? bx2Var : (bx2) ve2.C(bx2.class, objB6) : ((Boolean) objB3).booleanValue() ? (bx2Var == bx2Var4 || bx2Var == bx2Var5) ? bx2Var4 : bx2Var2 : (bx2Var == bx2Var4 || bx2Var == bx2Var5) ? bx2Var5 : bx2Var3;
            r45 = r44;
        }
        this.h = objB3;
        z98 z98Var3 = this.a;
        uv3 uv3Var6 = this.b;
        String str25 = this.d ? "" : this.e;
        String str26 = this.f ? "" : this.g;
        hx2 hx2Var = this.j;
        yw2 yw2Var = this.k;
        ix2 ix2Var = this.l;
        dx2 dx2Var = this.m;
        xw2 xw2Var = this.n;
        ax2 ax2Var = this.o;
        cx2 cx2Var = this.p;
        ex2 ex2Var = this.q;
        gx2 gx2Var = this.r;
        bx2 bx2Var6 = this.i;
        String str27 = this.u;
        ww2 ww2Var = this.s;
        fx2 fx2Var = this.t;
        StringBuilder sb2 = new StringBuilder();
        fx2 fx2Var2 = fx2.x;
        String str28 = str26;
        ww2 ww2Var2 = ww2.x;
        if (ww2Var == ww2Var2 && fx2Var == fx2Var2) {
            int iOrdinal = hx2Var.ordinal();
            if (iOrdinal == 0) {
                str2 = "EEEE";
            } else if (iOrdinal == 1) {
                str2 = "EEE";
            } else if (iOrdinal == 2) {
                str2 = "EEEEE";
            } else {
                if (iOrdinal != 3) {
                    a66.i();
                    throw null;
                }
                str2 = "";
            }
            sb2.append(str2);
            int iOrdinal2 = yw2Var.ordinal();
            if (iOrdinal2 == 0) {
                str3 = "GGGG";
            } else if (iOrdinal2 == 1) {
                str3 = "GGG";
            } else if (iOrdinal2 == 2) {
                str3 = "G5";
            } else {
                if (iOrdinal2 != 3) {
                    a66.i();
                    throw null;
                }
                str3 = "";
            }
            sb2.append(str3);
            int iOrdinal3 = ix2Var.ordinal();
            if (iOrdinal3 == 0) {
                str4 = "yyyy";
            } else if (iOrdinal3 == 1) {
                str4 = "yy";
            } else {
                if (iOrdinal3 != 2) {
                    a66.i();
                    throw null;
                }
                str4 = "";
            }
            sb2.append(str4);
            int iOrdinal4 = dx2Var.ordinal();
            if (iOrdinal4 == 0) {
                str5 = "M";
            } else if (iOrdinal4 == 1) {
                str5 = "MM";
            } else if (iOrdinal4 == 2) {
                str5 = "MMMM";
            } else if (iOrdinal4 == 3) {
                str5 = "MMM";
            } else if (iOrdinal4 == 4) {
                str5 = "MMMMM";
            } else {
                if (iOrdinal4 != 5) {
                    a66.i();
                    throw null;
                }
                str5 = "";
            }
            sb2.append(str5);
            int iOrdinal5 = xw2Var.ordinal();
            if (iOrdinal5 == 0) {
                str6 = "d";
            } else if (iOrdinal5 == 1) {
                str6 = "dd";
            } else {
                if (iOrdinal5 != 2) {
                    a66.i();
                    throw null;
                }
                str6 = "";
            }
            sb2.append(str6);
            if (bx2Var6 == bx2Var4 || bx2Var6 == bx2Var2) {
                int iOrdinal6 = ax2Var.ordinal();
                if (iOrdinal6 == 0) {
                    str7 = "h";
                } else if (iOrdinal6 == 1) {
                    str7 = "hh";
                } else {
                    if (iOrdinal6 != 2) {
                        a66.i();
                        throw null;
                    }
                    str7 = "";
                }
                sb2.append(str7);
            } else {
                int iOrdinal7 = ax2Var.ordinal();
                if (iOrdinal7 == 0) {
                    str11 = "k";
                } else if (iOrdinal7 == 1) {
                    str11 = "kk";
                } else {
                    if (iOrdinal7 != 2) {
                        a66.i();
                        throw null;
                    }
                    str11 = "";
                }
                sb2.append(str11);
            }
            int iOrdinal8 = cx2Var.ordinal();
            if (iOrdinal8 == 0) {
                str8 = "m";
            } else if (iOrdinal8 == 1) {
                str8 = "mm";
            } else {
                if (iOrdinal8 != 2) {
                    a66.i();
                    throw null;
                }
                str8 = "";
            }
            sb2.append(str8);
            int iOrdinal9 = ex2Var.ordinal();
            if (iOrdinal9 == 0) {
                str9 = "s";
            } else if (iOrdinal9 == 1) {
                str9 = "ss";
            } else {
                if (iOrdinal9 != 2) {
                    a66.i();
                    throw null;
                }
                str9 = "";
            }
            sb2.append(str9);
            switch (gx2Var.ordinal()) {
                case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                    str10 = "zzzz";
                    break;
                case 1:
                    str10 = "OOOO";
                    break;
                case 2:
                    str10 = "vvvv";
                    break;
                case TiffUtil.TIFF_TYPE_SHORT /* 3 */:
                    str10 = "z";
                    break;
                case 4:
                    str10 = "O";
                    break;
                case 5:
                    str10 = "v";
                    break;
                case 6:
                    str10 = "";
                    break;
                default:
                    a66.i();
                    throw null;
            }
            sb2.append(str10);
        } else {
            if (ww2Var == ww2Var2) {
                int iR = z98.r(fx2Var);
                uv3Var6.a();
                localizedPattern = ((SimpleDateFormat) DateFormat.getTimeInstance(iR, uv3Var6.a)).toLocalizedPattern();
            } else if (fx2Var == fx2Var2) {
                int iQ = z98.q(ww2Var);
                uv3Var6.a();
                localizedPattern = ((SimpleDateFormat) DateFormat.getDateInstance(iQ, uv3Var6.a)).toLocalizedPattern();
            } else {
                int iQ2 = z98.q(ww2Var);
                int iR2 = z98.r(fx2Var);
                uv3Var6.a();
                localizedPattern = ((SimpleDateFormat) DateFormat.getDateTimeInstance(iQ2, iR2, uv3Var6.a)).toLocalizedPattern();
            }
            sb2.append(localizedPattern);
            HashMap mapB = uv3Var6.b();
            if (mapB.containsKey("hc")) {
                String str29 = (String) mapB.get("hc");
                if (str29 == "h11" || str29 == "h12") {
                    z98.p(sb2, new char[]{'H', 'K', 'k'}, r45 == true ? (char) 1 : (char) 0);
                } else if (str29 == str24 || str29 == "h24") {
                    z98.p(sb2, new char[]{'h', 'H', 'K'}, 'k');
                }
            }
            if (bx2Var6 == bx2Var4 || bx2Var6 == bx2Var2) {
                i = 3;
                c = 'h';
                z98.p(sb2, new char[]{'H', 'K', 'k'}, 'h');
            } else {
                if (bx2Var6 == bx2Var5 || bx2Var6 == bx2Var3) {
                    i = 3;
                    z98.p(sb2, new char[]{'h', 'H', 'K'}, 'k');
                } else {
                    i = 3;
                }
                c = 'h';
            }
            if (!z3 && !(objB3 instanceof q93)) {
                if (((Boolean) objB3).booleanValue()) {
                    char[] cArr = new char[i];
                    // fill-array-data instruction
                    cArr[0] = 'H';
                    cArr[1] = 'K';
                    cArr[2] = 'k';
                    z98.p(sb2, cArr, c);
                } else {
                    char[] cArr2 = new char[i];
                    // fill-array-data instruction
                    cArr2[0] = 'h';
                    cArr2[1] = 'H';
                    cArr2[2] = 'K';
                    z98.p(sb2, cArr2, 'k');
                }
            }
        }
        String string3 = sb2.toString();
        if (str25.isEmpty()) {
            calendar = null;
        } else {
            ArrayList arrayList = new ArrayList();
            arrayList.add(str25);
            uv3Var6.a();
            uv3 uv3Var7 = new uv3(uv3Var6.a);
            uv3Var7.c(str23, arrayList);
            uv3Var7.a();
            calendar = Calendar.getInstance(uv3Var7.a);
        }
        if (!str28.isEmpty()) {
            try {
                if (NumberingSystem.getInstanceByName(str28) == null) {
                    throw new t93("Invalid numbering system: ".concat(str28));
                }
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(str28);
                uv3Var6.c(str21, arrayList2);
            } catch (RuntimeException unused3) {
                throw new t93("Invalid numbering system: ".concat(str28));
            }
        }
        if (calendar != null) {
            uv3Var6.a();
            z98Var = z98Var3;
            z98Var.y = DateFormat.getPatternInstance(calendar, string3, uv3Var6.a);
        } else {
            z98Var = z98Var3;
            uv3Var6.a();
            z98Var.y = DateFormat.getPatternInstance(string3, uv3Var6.a);
        }
        ((DateFormat) z98Var.y).setTimeZone(android.icu.util.TimeZone.getTimeZone(str27));
    }

    public static String a(String str) {
        StringBuilder sb = new StringBuilder(str.length());
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt < 'A' || cCharAt > 'Z') {
                sb.append(cCharAt);
            } else {
                sb.append((char) (cCharAt + ' '));
            }
        }
        return sb.toString();
    }

    public static List<String> supportedLocalesOf(List<String> list, Map<String, Object> map) {
        String str = (String) ve2.b(map, "localeMatcher", 2, q23.a, "best fit");
        String[] strArr = new String[list.size()];
        return str.equals("best fit") ? Arrays.asList(ak4.f((String[]) list.toArray(strArr))) : Arrays.asList(ak4.u((String[]) list.toArray(strArr)));
    }

    public String format(double d) {
        return ((DateFormat) this.a.y).format(new Date((long) d));
    }

    public List<Map<String, String>> formatToParts(double d) {
        ArrayList arrayList = new ArrayList();
        AttributedCharacterIterator toCharacterIterator = ((DateFormat) this.a.y).formatToCharacterIterator(Double.valueOf(d));
        StringBuilder sb = new StringBuilder();
        for (char cFirst = toCharacterIterator.first(); cFirst != 65535; cFirst = toCharacterIterator.next()) {
            sb.append(cFirst);
            if (toCharacterIterator.getIndex() + 1 == toCharacterIterator.getRunLimit()) {
                Iterator<AttributedCharacterIterator.Attribute> it = toCharacterIterator.getAttributes().keySet().iterator();
                String str = "literal";
                if (it.hasNext()) {
                    AttributedCharacterIterator.Attribute next = it.next();
                    String string = sb.toString();
                    if (next == DateFormat.Field.DAY_OF_WEEK) {
                        str = "weekday";
                    } else if (next == DateFormat.Field.ERA) {
                        str = "era";
                    } else if (next == DateFormat.Field.YEAR) {
                        try {
                            Double.parseDouble(string);
                            str = "year";
                        } catch (NumberFormatException unused) {
                            str = "yearName";
                        }
                    } else if (next == DateFormat.Field.MONTH) {
                        str = "month";
                    } else if (next == DateFormat.Field.DAY_OF_MONTH) {
                        str = "day";
                    } else if (next == DateFormat.Field.HOUR0 || next == DateFormat.Field.HOUR1 || next == DateFormat.Field.HOUR_OF_DAY0 || next == DateFormat.Field.HOUR_OF_DAY1) {
                        str = "hour";
                    } else if (next == DateFormat.Field.MINUTE) {
                        str = "minute";
                    } else if (next == DateFormat.Field.SECOND) {
                        str = "second";
                    } else if (next == DateFormat.Field.TIME_ZONE) {
                        str = "timeZoneName";
                    } else if (next == DateFormat.Field.AM_PM) {
                        str = "dayPeriod";
                    } else if (next.toString().equals("android.icu.text.DateFormat$Field(related year)")) {
                        str = "relatedYear";
                    }
                }
                String string2 = sb.toString();
                sb.setLength(0);
                HashMap map = new HashMap();
                map.put("type", str);
                map.put("value", string2);
                arrayList.add(map);
            }
        }
        return arrayList;
    }

    public Map<String, Object> resolvedOptions() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        uv3 uv3Var = this.c;
        uv3Var.a();
        linkedHashMap.put("locale", uv3Var.a.toLanguageTag());
        linkedHashMap.put("numberingSystem", this.g);
        linkedHashMap.put("calendar", this.e);
        linkedHashMap.put("timeZone", this.u);
        bx2 bx2Var = bx2.B;
        bx2 bx2Var2 = this.i;
        if (bx2Var2 != bx2Var) {
            linkedHashMap.put("hourCycle", bx2Var2.toString());
            if (bx2Var2 == bx2.x || bx2Var2 == bx2.y) {
                linkedHashMap.put("hour12", Boolean.TRUE);
            } else {
                linkedHashMap.put("hour12", Boolean.FALSE);
            }
        }
        hx2 hx2Var = hx2.x;
        hx2 hx2Var2 = this.j;
        if (hx2Var2 != hx2Var) {
            linkedHashMap.put("weekday", hx2Var2.toString());
        }
        yw2 yw2Var = yw2.x;
        yw2 yw2Var2 = this.k;
        if (yw2Var2 != yw2Var) {
            linkedHashMap.put("era", yw2Var2.toString());
        }
        ix2 ix2Var = ix2.x;
        ix2 ix2Var2 = this.l;
        if (ix2Var2 != ix2Var) {
            linkedHashMap.put("year", ix2Var2.toString());
        }
        dx2 dx2Var = dx2.x;
        dx2 dx2Var2 = this.m;
        if (dx2Var2 != dx2Var) {
            linkedHashMap.put("month", dx2Var2.toString());
        }
        xw2 xw2Var = xw2.x;
        xw2 xw2Var2 = this.n;
        if (xw2Var2 != xw2Var) {
            linkedHashMap.put("day", xw2Var2.toString());
        }
        ax2 ax2Var = ax2.x;
        ax2 ax2Var2 = this.o;
        if (ax2Var2 != ax2Var) {
            linkedHashMap.put("hour", ax2Var2.toString());
        }
        cx2 cx2Var = cx2.x;
        cx2 cx2Var2 = this.p;
        if (cx2Var2 != cx2Var) {
            linkedHashMap.put("minute", cx2Var2.toString());
        }
        ex2 ex2Var = ex2.x;
        ex2 ex2Var2 = this.q;
        if (ex2Var2 != ex2Var) {
            linkedHashMap.put("second", ex2Var2.toString());
        }
        gx2 gx2Var = gx2.x;
        gx2 gx2Var2 = this.r;
        if (gx2Var2 != gx2Var) {
            linkedHashMap.put("timeZoneName", gx2Var2.toString());
        }
        ww2 ww2Var = ww2.x;
        ww2 ww2Var2 = this.s;
        if (ww2Var2 != ww2Var) {
            linkedHashMap.put("dateStyle", ww2Var2.toString());
        }
        fx2 fx2Var = fx2.x;
        fx2 fx2Var2 = this.t;
        if (fx2Var2 != fx2Var) {
            linkedHashMap.put("timeStyle", fx2Var2.toString());
        }
        return linkedHashMap;
    }
}
