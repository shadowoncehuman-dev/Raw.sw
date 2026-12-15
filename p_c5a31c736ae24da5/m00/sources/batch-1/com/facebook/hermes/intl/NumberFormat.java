package com.facebook.hermes.intl;

import android.icu.text.CompactDecimalFormat;
import android.icu.text.DecimalFormat;
import android.icu.text.DecimalFormatSymbols;
import android.icu.text.MeasureFormat;
import android.icu.text.NumberingSystem;
import android.icu.text.UFormat;
import android.icu.util.Currency;
import android.icu.util.Measure;
import android.icu.util.MeasureUnit;
import android.icu.util.ULocale;
import android.os.Build;
import defpackage.ak4;
import defpackage.bj2;
import java.text.AttributedCharacterIterator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class NumberFormat {
    public static final String[] v = {"acre", "bit", "byte", "celsius", "centimeter", "day", "degree", "fahrenheit", "fluid-ounce", "foot", "gallon", "gigabit", "gigabyte", "gram", "hectare", "hour", "inch", "kilobit", "kilobyte", "kilogram", "kilometer", "liter", "megabit", "megabyte", "meter", "mile", "mile-scandinavian", "milliliter", "millimeter", "millisecond", "minute", "month", "ounce", "percent", "petabyte", "pound", "second", "stone", "terabit", "terabyte", "week", "yard", "year"};
    public final ox2 a;
    public final String b;
    public final kx2 c;
    public final lx2 d;
    public final String e;
    public final px2 f;
    public final boolean g;
    public final int h;
    public final int i;
    public final int j;
    public final int k;
    public final int l;
    public final int m;
    public final nx2 n;
    public final k71 o;
    public final boolean p;
    public final String q;
    public final mx2 r;
    public final jx2 s;
    public final uv3 t;
    public final uv3 u;

    /* JADX WARN: Code duplicated, block: B:102:0x03dc */
    /* JADX WARN: Code duplicated, block: B:104:0x03e0 */
    /* JADX WARN: Code duplicated, block: B:108:0x03e8 */
    /* JADX WARN: Code duplicated, block: B:111:0x03ee */
    /* JADX WARN: Code duplicated, block: B:112:0x03f1 */
    /* JADX WARN: Code duplicated, block: B:114:0x040a */
    /* JADX WARN: Code duplicated, block: B:117:0x0414 */
    /* JADX WARN: Code duplicated, block: B:119:0x0417 */
    /* JADX WARN: Code duplicated, block: B:124:0x0420 */
    /* JADX WARN: Code duplicated, block: B:125:0x0422 */
    /* JADX WARN: Code duplicated, block: B:127:0x0426 */
    /* JADX WARN: Code duplicated, block: B:128:0x0428 */
    /* JADX WARN: Code duplicated, block: B:130:0x042c */
    /* JADX WARN: Code duplicated, block: B:131:0x042e */
    /* JADX WARN: Code duplicated, block: B:133:0x0436 */
    /* JADX WARN: Code duplicated, block: B:136:0x0442 */
    /* JADX WARN: Code duplicated, block: B:140:0x045d */
    /* JADX WARN: Code duplicated, block: B:143:0x046d */
    /* JADX WARN: Code duplicated, block: B:145:0x047d */
    /* JADX WARN: Code duplicated, block: B:147:0x0480 */
    /* JADX WARN: Code duplicated, block: B:151:0x048e */
    /* JADX WARN: Code duplicated, block: B:154:0x04a8 */
    /* JADX WARN: Code duplicated, block: B:157:0x04bd */
    /* JADX WARN: Code duplicated, block: B:161:0x04c4 */
    /* JADX WARN: Code duplicated, block: B:163:0x04c9 */
    /* JADX WARN: Code duplicated, block: B:165:0x04cf */
    /* JADX WARN: Code duplicated, block: B:167:0x04d4 */
    /* JADX WARN: Code duplicated, block: B:172:0x04e8 */
    /* JADX WARN: Code duplicated, block: B:173:0x04ea */
    /* JADX WARN: Code duplicated, block: B:175:0x04f3 */
    /* JADX WARN: Code duplicated, block: B:178:0x0502 */
    /* JADX WARN: Code duplicated, block: B:181:0x0512 */
    /* JADX WARN: Code duplicated, block: B:183:0x051e */
    /* JADX WARN: Code duplicated, block: B:185:0x0526 */
    /* JADX WARN: Code duplicated, block: B:186:0x0528 */
    /* JADX WARN: Code duplicated, block: B:189:0x052c */
    /* JADX WARN: Code duplicated, block: B:190:0x0530 */
    /* JADX WARN: Code duplicated, block: B:191:0x0534 */
    /* JADX WARN: Code duplicated, block: B:193:0x053d */
    /* JADX WARN: Code duplicated, block: B:194:0x053f */
    /* JADX WARN: Code duplicated, block: B:196:0x0542 */
    /* JADX WARN: Code duplicated, block: B:197:0x054f */
    /* JADX WARN: Code duplicated, block: B:199:0x0559 */
    /* JADX WARN: Code duplicated, block: B:200:0x056d */
    /* JADX WARN: Code duplicated, block: B:203:0x057a */
    /* JADX WARN: Code duplicated, block: B:206:0x0594 */
    /* JADX WARN: Code duplicated, block: B:209:0x05a2 */
    /* JADX WARN: Code duplicated, block: B:211:0x05b2 */
    /* JADX WARN: Code duplicated, block: B:215:0x05e6 */
    /* JADX WARN: Code duplicated, block: B:217:0x05e9 */
    /* JADX WARN: Code duplicated, block: B:218:0x05ec */
    /* JADX WARN: Code duplicated, block: B:219:0x05ef */
    /* JADX WARN: Code duplicated, block: B:224:0x0608 */
    /* JADX WARN: Code duplicated, block: B:231:0x03b1 */
    /* JADX WARN: Code duplicated, block: B:233:0x05fc */
    /* JADX WARN: Code duplicated, block: B:234:0x05d4 */
    /* JADX WARN: Code duplicated, block: B:42:0x018a */
    /* JADX WARN: Code duplicated, block: B:43:0x01b1 */
    /* JADX WARN: Code duplicated, block: B:44:0x01b3 */
    /* JADX WARN: Code duplicated, block: B:47:0x01c7 */
    /* JADX WARN: Code duplicated, block: B:52:0x01e3 */
    /* JADX WARN: Code duplicated, block: B:54:0x01e7 */
    /* JADX WARN: Code duplicated, block: B:55:0x01ea */
    /* JADX WARN: Code duplicated, block: B:60:0x0273 */
    /* JADX WARN: Code duplicated, block: B:86:0x0359 */
    /* JADX WARN: Code duplicated, block: B:89:0x039d */
    /* JADX WARN: Code duplicated, block: B:90:0x039f */
    /* JADX WARN: Code duplicated, block: B:95:0x03b7 */
    /* JADX WARN: Code duplicated, block: B:96:0x03c5 */
    /* JADX WARN: Instruction removed from duplicated block: B:211:0x05b2, please report this as an issue */
    public NumberFormat(List<String> list, Map<String, Object> map) throws t93 {
        Object objB;
        ox2 ox2Var;
        ox2 ox2Var2;
        Double dValueOf;
        Double dValueOf2;
        Double dValueOf3;
        Double dValueOf4;
        Object objB2;
        Object objB3;
        boolean z;
        mx2 mx2Var;
        mx2 mx2Var2;
        Object objB4;
        uv3 uv3Var;
        String str;
        ox2 ox2Var3;
        lx2 lx2Var;
        mx2 mx2Var3;
        jx2 jx2Var;
        ox2 ox2Var4;
        k71 k71Var;
        String name;
        kx2 kx2Var;
        int i;
        int i2;
        int i3;
        android.icu.text.NumberFormat numberFormat;
        int i4;
        int i5;
        int i6;
        nx2 nx2Var;
        android.icu.text.NumberFormat numberFormat2;
        String str2;
        px2 px2Var;
        Iterator<MeasureUnit> it;
        MeasureUnit next;
        int iOrdinal;
        MeasureFormat.FormatWidth formatWidth;
        DecimalFormat decimalFormat;
        DecimalFormatSymbols decimalFormatSymbols;
        int iOrdinal2;
        int i7;
        char c;
        int iOrdinal3;
        android.icu.text.NumberFormat numberFormat3;
        DecimalFormat decimalFormat2;
        Currency currency;
        android.icu.text.NumberFormat numberFormat4;
        int i8;
        int iOrdinal4;
        int i9;
        android.icu.text.NumberFormat numberFormat5;
        CompactDecimalFormat.CompactStyle compactStyle;
        this.b = null;
        this.c = kx2.x;
        lx2 lx2Var2 = lx2.x;
        this.d = lx2Var2;
        this.e = null;
        this.g = true;
        this.h = -1;
        this.i = -1;
        this.j = -1;
        this.k = -1;
        this.l = -1;
        this.n = nx2.x;
        this.q = null;
        this.r = null;
        this.t = null;
        this.u = null;
        k71 k71Var2 = new k71();
        this.o = k71Var2;
        Double dValueOf5 = Double.valueOf(0.0d);
        HashMap map2 = new HashMap();
        map2.put("localeMatcher", ve2.b(map, "localeMatcher", 2, q23.a, "best fit"));
        r93 r93Var = hl0.e;
        Object objB5 = ve2.b(map, "numberingSystem", 2, r93Var, r93Var);
        if (!(objB5 instanceof r93)) {
            String str3 = (String) objB5;
            if (!bj2.m(str3.length() - 1, str3)) {
                throw new t93("Invalid numbering system !");
            }
        }
        map2.put("nu", objB5);
        HashMap mapA0 = v05.a0(list, map2, Collections.singletonList("nu"));
        uv3 uv3Var2 = (uv3) mapA0.get("locale");
        this.t = uv3Var2;
        uv3Var2.a();
        this.u = new uv3(uv3Var2.a);
        Object objB6 = hl0.b(mapA0, "nu");
        if (objB6 instanceof q93) {
            this.p = true;
            uv3 uv3Var3 = this.t;
            uv3Var3.a();
            this.q = NumberingSystem.getInstance(uv3Var3.a).getName();
        } else {
            this.p = false;
            this.q = (String) objB6;
        }
        this.a = (ox2) ve2.C(ox2.class, (String) ve2.b(map, "style", 2, new String[]{"decimal", "percent", "currency", "unit"}, "decimal"));
        Object objB7 = ve2.b(map, "currency", 2, r93Var, r93Var);
        boolean z2 = objB7 instanceof r93;
        ox2 ox2Var5 = ox2.z;
        if (z2) {
            if (this.a == ox2Var5) {
                throw new t93("Expected currency style !");
            }
        } else if (!a((String) objB7).matches("^[A-Z][A-Z][A-Z]$")) {
            throw new t93("Malformed currency code !");
        }
        Object objB8 = ve2.b(map, "currencyDisplay", 2, new String[]{"symbol", "narrowSymbol", "code", "name"}, "symbol");
        Object objB9 = ve2.b(map, "currencySign", 2, new String[]{"accounting", "standard"}, "standard");
        Object objB10 = ve2.b(map, "unit", 2, r93Var, r93Var);
        boolean z3 = objB10 instanceof r93;
        ox2 ox2Var6 = ox2.A;
        if (!z3) {
            String str4 = (String) objB10;
            String[] strArr = v;
            if (Arrays.binarySearch(strArr, str4) < 0) {
                int iIndexOf = str4.indexOf("-per-");
                if (iIndexOf < 0 || str4.indexOf("-per-", iIndexOf + 1) >= 0 || Arrays.binarySearch(strArr, str4.substring(0, iIndexOf)) < 0 || Arrays.binarySearch(strArr, str4.substring(iIndexOf + 5)) < 0) {
                    throw new t93("Malformed unit identifier !");
                }
            }
            objB = ve2.b(map, "unitDisplay", 2, new String[]{"long", "short", "narrow"}, "short");
            ox2Var = this.a;
            if (ox2Var == ox2Var5) {
                this.b = a((String) objB7);
                this.c = (kx2) ve2.C(kx2.class, (String) objB8);
                this.d = (lx2) ve2.C(lx2.class, (String) objB9);
            } else if (ox2Var == ox2Var6) {
                this.e = (String) objB10;
                this.f = (px2) ve2.C(px2.class, (String) objB);
            }
            ox2Var2 = this.a;
            if (ox2Var2 == ox2Var5) {
                try {
                    double defaultFractionDigits = Currency.getInstance(this.b).getDefaultFractionDigits();
                    dValueOf2 = Double.valueOf(defaultFractionDigits);
                    dValueOf = Double.valueOf(defaultFractionDigits);
                } catch (IllegalArgumentException unused) {
                    throw new t93("Invalid currency code !");
                }
            } else if (ox2Var2 == ox2.y) {
                dValueOf2 = dValueOf5;
                dValueOf = dValueOf2;
            } else {
                dValueOf = Double.valueOf(3.0d);
                dValueOf2 = dValueOf5;
            }
            Double d = dValueOf2;
            this.r = (mx2) ve2.C(mx2.class, (String) ve2.b(map, "notation", 2, new String[]{"standard", "scientific", "engineering", "compact"}, "standard"));
            Double dValueOf6 = Double.valueOf(20.0d);
            dValueOf3 = Double.valueOf(1.0d);
            dValueOf4 = Double.valueOf(21.0d);
            Double d2 = dValueOf;
            Object objA = ve2.a("minimumIntegerDigits", hl0.b(map, "minimumIntegerDigits"), dValueOf3, dValueOf4, dValueOf3);
            Object objB11 = hl0.b(map, "minimumFractionDigits");
            Object objB12 = hl0.b(map, "maximumFractionDigits");
            objB2 = hl0.b(map, "minimumSignificantDigits");
            objB3 = hl0.b(map, "maximumSignificantDigits");
            this.h = (int) Math.floor(((Double) objA).doubleValue());
            z = objB2 instanceof r93;
            mx2Var = mx2.y;
            mx2Var2 = mx2.z;
            if (z || !(objB3 instanceof r93)) {
                this.m = 1;
                Object objA2 = ve2.a("minimumSignificantDigits", objB2, dValueOf3, dValueOf4, dValueOf3);
                Object objA3 = ve2.a("maximumSignificantDigits", objB3, objA2, dValueOf4, dValueOf4);
                this.k = (int) Math.floor(((Double) objA2).doubleValue());
                this.l = (int) Math.floor(((Double) objA3).doubleValue());
            } else if ((objB11 instanceof r93) && (objB12 instanceof r93)) {
                mx2 mx2Var4 = this.r;
                if (mx2Var4 == mx2Var2) {
                    this.m = 3;
                } else if (mx2Var4 == mx2Var) {
                    this.m = 2;
                    this.j = 5;
                } else {
                    this.m = 2;
                    this.i = (int) Math.floor(d.doubleValue());
                    this.j = (int) Math.floor(d2.doubleValue());
                }
            } else {
                this.m = 2;
                Object objA4 = ve2.a("minimumFractionDigits", objB11, dValueOf5, dValueOf6, r93Var);
                Object objA5 = ve2.a("maximumFractionDigits", objB12, dValueOf5, dValueOf6, r93Var);
                if (objA4 instanceof r93) {
                    objA4 = Double.valueOf(Math.min(d.doubleValue(), ((Double) objA5).doubleValue()));
                } else if (objA5 instanceof r93) {
                    objA5 = Double.valueOf(Math.max(d2.doubleValue(), ((Double) objA4).doubleValue()));
                } else if (((Double) objA4).doubleValue() > ((Double) objA5).doubleValue()) {
                    throw new t93("minimumFractionDigits is greater than maximumFractionDigits");
                }
                this.i = (int) Math.floor(((Double) objA4).doubleValue());
                this.j = (int) Math.floor(((Double) objA5).doubleValue());
            }
            objB4 = ve2.b(map, "compactDisplay", 2, new String[]{"short", "long"}, "short");
            if (this.r == mx2Var2) {
                this.s = (jx2) ve2.C(jx2.class, (String) objB4);
            }
            this.g = ((Boolean) ve2.b(map, "useGrouping", 1, r93Var, Boolean.TRUE)).booleanValue();
            this.n = (nx2) ve2.C(nx2.class, (String) ve2.b(map, "signDisplay", 2, new String[]{"auto", "never", "always", "exceptZero"}, "auto"));
            uv3Var = this.t;
            if (this.p) {
                str = "";
            } else {
                str = this.q;
            }
            ox2Var3 = this.a;
            lx2Var = this.d;
            mx2Var3 = this.r;
            jx2Var = this.s;
            if (!str.isEmpty()) {
                try {
                    if (NumberingSystem.getInstanceByName(str) != null) {
                        throw new t93("Invalid numbering system: ".concat(str));
                    }
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(str);
                    uv3Var.c("nu", arrayList);
                } catch (RuntimeException unused2) {
                    throw new t93("Invalid numbering system: ".concat(str));
                }
            }
            if (mx2Var3 == mx2Var2) {
                if (ox2Var3 != ox2.x) {
                    ox2Var4 = ox2Var6;
                    if (ox2Var3 == ox2Var4) {
                    }
                    name = this.b;
                    kx2Var = this.c;
                    if (((ox2) k71Var.B) == ox2Var5) {
                        currency = Currency.getInstance(name);
                        ((android.icu.text.NumberFormat) k71Var.z).setCurrency(currency);
                        if (kx2Var != kx2.y) {
                            uv3 uv3Var4 = (uv3) k71Var.A;
                            uv3Var4.a();
                            ULocale uLocale = uv3Var4.a;
                            if (kx2Var.ordinal() != 3) {
                                i8 = 0;
                            } else {
                                i8 = 1;
                            }
                            name = currency.getName(uLocale, i8, (boolean[]) null);
                        }
                        numberFormat4 = (android.icu.text.NumberFormat) k71Var.z;
                        if (numberFormat4 instanceof DecimalFormat) {
                            DecimalFormat decimalFormat3 = (DecimalFormat) numberFormat4;
                            DecimalFormatSymbols decimalFormatSymbols2 = decimalFormat3.getDecimalFormatSymbols();
                            decimalFormatSymbols2.setCurrencySymbol(name);
                            decimalFormat3.setDecimalFormatSymbols(decimalFormatSymbols2);
                        }
                    }
                    ((android.icu.text.NumberFormat) k71Var.z).setGroupingUsed(this.g);
                    i = this.h;
                    if (i != -1) {
                        ((android.icu.text.NumberFormat) k71Var.z).setMinimumIntegerDigits(i);
                    }
                    int i10 = this.m;
                    i2 = this.k;
                    i3 = this.l;
                    numberFormat = (android.icu.text.NumberFormat) k71Var.z;
                    if ((numberFormat instanceof DecimalFormat) && i10 == 1) {
                        decimalFormat2 = (DecimalFormat) numberFormat;
                        if (i2 >= 0) {
                            decimalFormat2.setMinimumSignificantDigits(i2);
                        }
                        if (i3 >= 0) {
                            if (i3 >= decimalFormat2.getMinimumSignificantDigits()) {
                                throw new t93("maximumSignificantDigits should be at least equal to minimumSignificantDigits");
                            }
                            decimalFormat2.setMaximumSignificantDigits(i3);
                        }
                        decimalFormat2.setSignificantDigitsUsed(true);
                    }
                    i4 = this.m;
                    i5 = this.i;
                    i6 = this.j;
                    if (i4 == 2) {
                        if (i5 >= 0) {
                            ((android.icu.text.NumberFormat) k71Var.z).setMinimumFractionDigits(i5);
                        }
                        if (i6 >= 0) {
                            ((android.icu.text.NumberFormat) k71Var.z).setMaximumFractionDigits(i6);
                        }
                        numberFormat3 = (android.icu.text.NumberFormat) k71Var.z;
                        if (numberFormat3 instanceof DecimalFormat) {
                            ((DecimalFormat) numberFormat3).setSignificantDigitsUsed(false);
                        }
                    }
                    nx2Var = this.n;
                    numberFormat2 = (android.icu.text.NumberFormat) k71Var.z;
                    if (numberFormat2 instanceof DecimalFormat) {
                        decimalFormat = (DecimalFormat) numberFormat2;
                        decimalFormatSymbols = decimalFormat.getDecimalFormatSymbols();
                        if (Build.VERSION.SDK_INT >= 31) {
                            iOrdinal3 = nx2Var.ordinal();
                            if (iOrdinal3 == 1) {
                                h64.B(decimalFormat);
                            } else if (iOrdinal3 != 2) {
                                h64.n(decimalFormat);
                            } else if (iOrdinal3 == 3) {
                                h64.B(decimalFormat);
                            }
                        } else {
                            iOrdinal2 = nx2Var.ordinal();
                            if (iOrdinal2 == 1) {
                                if (decimalFormat.getNegativePrefix().isEmpty()) {
                                    i7 = 1;
                                    c = 0;
                                } else {
                                    i7 = 1;
                                    c = 0;
                                    decimalFormat.setPositivePrefix(new String(new char[]{decimalFormatSymbols.getPlusSign()}));
                                }
                                if (!decimalFormat.getNegativeSuffix().isEmpty()) {
                                    char plusSign = decimalFormatSymbols.getPlusSign();
                                    char[] cArr = new char[i7];
                                    cArr[c] = plusSign;
                                    decimalFormat.setPositiveSuffix(new String(cArr));
                                }
                            } else if (iOrdinal2 != 2) {
                                decimalFormat.setPositivePrefix("");
                                decimalFormat.setPositiveSuffix("");
                                decimalFormat.setNegativePrefix("");
                                decimalFormat.setNegativeSuffix("");
                            } else if (iOrdinal2 == 3) {
                                if (decimalFormat.getNegativePrefix().isEmpty()) {
                                    i7 = 1;
                                    c = 0;
                                    decimalFormat.setPositivePrefix(new String(new char[]{decimalFormatSymbols.getPlusSign()}));
                                } else {
                                    i7 = 1;
                                    c = 0;
                                }
                                if (!decimalFormat.getNegativeSuffix().isEmpty()) {
                                    char plusSign2 = decimalFormatSymbols.getPlusSign();
                                    char[] cArr2 = new char[i7];
                                    cArr2[c] = plusSign2;
                                    decimalFormat.setPositiveSuffix(new String(cArr2));
                                }
                            }
                        }
                    }
                    str2 = this.e;
                    px2Var = this.f;
                    if (((ox2) k71Var.B) == ox2Var4) {
                        it = MeasureUnit.getAvailable().iterator();
                        do {
                            if (it.hasNext()) {
                                throw new t93(dr0.i("Unknown unit: ", str2));
                            }
                            next = it.next();
                            if (!next.getSubtype().equals(str2)) {
                                break;
                            }
                        } while (!next.getSubtype().equals(next.getType() + "-" + str2));
                        k71Var.C = next;
                        uv3 uv3Var5 = (uv3) k71Var.A;
                        uv3Var5.a();
                        ULocale uLocale2 = uv3Var5.a;
                        iOrdinal = px2Var.ordinal();
                        if (iOrdinal != 1) {
                            formatWidth = MeasureFormat.FormatWidth.NARROW;
                        } else if (iOrdinal != 2) {
                            formatWidth = MeasureFormat.FormatWidth.SHORT;
                        } else {
                            formatWidth = MeasureFormat.FormatWidth.WIDE;
                        }
                        k71Var.y = MeasureFormat.getInstance(uLocale2, formatWidth, (android.icu.text.NumberFormat) k71Var.z);
                    }
                }
                ox2Var4 = ox2Var6;
                if (jx2Var == jx2.x) {
                    compactStyle = CompactDecimalFormat.CompactStyle.SHORT;
                } else {
                    compactStyle = CompactDecimalFormat.CompactStyle.LONG;
                }
                uv3Var.a();
                CompactDecimalFormat compactDecimalFormat = CompactDecimalFormat.getInstance(uv3Var.a, compactStyle);
                k71Var = k71Var2;
                k71Var.z = compactDecimalFormat;
                k71Var.y = compactDecimalFormat;
                k71Var.A = uv3Var;
                k71Var.B = ox2Var3;
                compactDecimalFormat.setRoundingMode(4);
                name = this.b;
                kx2Var = this.c;
                if (((ox2) k71Var.B) == ox2Var5) {
                    currency = Currency.getInstance(name);
                    ((android.icu.text.NumberFormat) k71Var.z).setCurrency(currency);
                    if (kx2Var != kx2.y) {
                        uv3 uv3Var6 = (uv3) k71Var.A;
                        uv3Var6.a();
                        ULocale uLocale3 = uv3Var6.a;
                        if (kx2Var.ordinal() != 3) {
                            i8 = 0;
                        } else {
                            i8 = 1;
                        }
                        name = currency.getName(uLocale3, i8, (boolean[]) null);
                    }
                    numberFormat4 = (android.icu.text.NumberFormat) k71Var.z;
                    if (numberFormat4 instanceof DecimalFormat) {
                        DecimalFormat decimalFormat4 = (DecimalFormat) numberFormat4;
                        DecimalFormatSymbols decimalFormatSymbols3 = decimalFormat4.getDecimalFormatSymbols();
                        decimalFormatSymbols3.setCurrencySymbol(name);
                        decimalFormat4.setDecimalFormatSymbols(decimalFormatSymbols3);
                    }
                }
                ((android.icu.text.NumberFormat) k71Var.z).setGroupingUsed(this.g);
                i = this.h;
                if (i != -1) {
                    ((android.icu.text.NumberFormat) k71Var.z).setMinimumIntegerDigits(i);
                }
                int i11 = this.m;
                i2 = this.k;
                i3 = this.l;
                numberFormat = (android.icu.text.NumberFormat) k71Var.z;
                if (numberFormat instanceof DecimalFormat) {
                    decimalFormat2 = (DecimalFormat) numberFormat;
                    if (i2 >= 0) {
                        decimalFormat2.setMinimumSignificantDigits(i2);
                    }
                    if (i3 >= 0) {
                        if (i3 >= decimalFormat2.getMinimumSignificantDigits()) {
                            throw new t93("maximumSignificantDigits should be at least equal to minimumSignificantDigits");
                        }
                        decimalFormat2.setMaximumSignificantDigits(i3);
                    }
                    decimalFormat2.setSignificantDigitsUsed(true);
                }
                i4 = this.m;
                i5 = this.i;
                i6 = this.j;
                if (i4 == 2) {
                    if (i5 >= 0) {
                        ((android.icu.text.NumberFormat) k71Var.z).setMinimumFractionDigits(i5);
                    }
                    if (i6 >= 0) {
                        ((android.icu.text.NumberFormat) k71Var.z).setMaximumFractionDigits(i6);
                    }
                    numberFormat3 = (android.icu.text.NumberFormat) k71Var.z;
                    if (numberFormat3 instanceof DecimalFormat) {
                        ((DecimalFormat) numberFormat3).setSignificantDigitsUsed(false);
                    }
                }
                nx2Var = this.n;
                numberFormat2 = (android.icu.text.NumberFormat) k71Var.z;
                if (numberFormat2 instanceof DecimalFormat) {
                    decimalFormat = (DecimalFormat) numberFormat2;
                    decimalFormatSymbols = decimalFormat.getDecimalFormatSymbols();
                    if (Build.VERSION.SDK_INT >= 31) {
                        iOrdinal3 = nx2Var.ordinal();
                        if (iOrdinal3 == 1) {
                            h64.B(decimalFormat);
                        } else if (iOrdinal3 != 2) {
                            h64.n(decimalFormat);
                        } else if (iOrdinal3 == 3) {
                            h64.B(decimalFormat);
                        }
                    } else {
                        iOrdinal2 = nx2Var.ordinal();
                        if (iOrdinal2 == 1) {
                            if (decimalFormat.getNegativePrefix().isEmpty()) {
                                i7 = 1;
                                c = 0;
                                decimalFormat.setPositivePrefix(new String(new char[]{decimalFormatSymbols.getPlusSign()}));
                            } else {
                                i7 = 1;
                                c = 0;
                            }
                            if (!decimalFormat.getNegativeSuffix().isEmpty()) {
                                char plusSign3 = decimalFormatSymbols.getPlusSign();
                                char[] cArr3 = new char[i7];
                                cArr3[c] = plusSign3;
                                decimalFormat.setPositiveSuffix(new String(cArr3));
                            }
                        } else if (iOrdinal2 != 2) {
                            decimalFormat.setPositivePrefix("");
                            decimalFormat.setPositiveSuffix("");
                            decimalFormat.setNegativePrefix("");
                            decimalFormat.setNegativeSuffix("");
                        } else if (iOrdinal2 == 3) {
                            if (decimalFormat.getNegativePrefix().isEmpty()) {
                                i7 = 1;
                                c = 0;
                                decimalFormat.setPositivePrefix(new String(new char[]{decimalFormatSymbols.getPlusSign()}));
                            } else {
                                i7 = 1;
                                c = 0;
                            }
                            if (!decimalFormat.getNegativeSuffix().isEmpty()) {
                                char plusSign4 = decimalFormatSymbols.getPlusSign();
                                char[] cArr4 = new char[i7];
                                cArr4[c] = plusSign4;
                                decimalFormat.setPositiveSuffix(new String(cArr4));
                            }
                        }
                    }
                }
                str2 = this.e;
                px2Var = this.f;
                if (((ox2) k71Var.B) == ox2Var4) {
                    it = MeasureUnit.getAvailable().iterator();
                    do {
                        if (it.hasNext()) {
                            throw new t93(dr0.i("Unknown unit: ", str2));
                        }
                        next = it.next();
                        if (!next.getSubtype().equals(str2)) {
                            break;
                            break;
                        }
                    } while (!next.getSubtype().equals(next.getType() + "-" + str2));
                    k71Var.C = next;
                    uv3 uv3Var7 = (uv3) k71Var.A;
                    uv3Var7.a();
                    ULocale uLocale4 = uv3Var7.a;
                    iOrdinal = px2Var.ordinal();
                    if (iOrdinal != 1) {
                        formatWidth = MeasureFormat.FormatWidth.NARROW;
                    } else if (iOrdinal != 2) {
                        formatWidth = MeasureFormat.FormatWidth.SHORT;
                    } else {
                        formatWidth = MeasureFormat.FormatWidth.WIDE;
                    }
                    k71Var.y = MeasureFormat.getInstance(uLocale4, formatWidth, (android.icu.text.NumberFormat) k71Var.z);
                }
            }
            ox2Var4 = ox2Var6;
            k71Var = k71Var2;
            iOrdinal4 = ox2Var3.ordinal();
            if (iOrdinal4 != 1) {
                i9 = 2;
            } else if (iOrdinal4 != 2) {
                if (mx2Var3 != mx2.x || mx2Var3 == mx2Var) {
                    i9 = 3;
                } else {
                    i9 = 0;
                }
            } else if (lx2Var == lx2.y) {
                i9 = 7;
            } else {
                if (lx2Var == lx2Var2) {
                    throw new t93("Unrecognized formatting style requested.");
                }
                i9 = 1;
            }
            uv3Var.a();
            numberFormat5 = android.icu.text.NumberFormat.getInstance(uv3Var.a, i9);
            if (mx2Var3 == mx2Var) {
                numberFormat5.setMaximumIntegerDigits(3);
            }
            k71Var.z = numberFormat5;
            k71Var.y = numberFormat5;
            k71Var.A = uv3Var;
            k71Var.B = ox2Var3;
            numberFormat5.setRoundingMode(4);
            name = this.b;
            kx2Var = this.c;
            if (((ox2) k71Var.B) == ox2Var5) {
                currency = Currency.getInstance(name);
                ((android.icu.text.NumberFormat) k71Var.z).setCurrency(currency);
                if (kx2Var != kx2.y) {
                    uv3 uv3Var8 = (uv3) k71Var.A;
                    uv3Var8.a();
                    ULocale uLocale5 = uv3Var8.a;
                    if (kx2Var.ordinal() != 3) {
                        i8 = 0;
                    } else {
                        i8 = 1;
                    }
                    name = currency.getName(uLocale5, i8, (boolean[]) null);
                }
                numberFormat4 = (android.icu.text.NumberFormat) k71Var.z;
                if (numberFormat4 instanceof DecimalFormat) {
                    DecimalFormat decimalFormat5 = (DecimalFormat) numberFormat4;
                    DecimalFormatSymbols decimalFormatSymbols4 = decimalFormat5.getDecimalFormatSymbols();
                    decimalFormatSymbols4.setCurrencySymbol(name);
                    decimalFormat5.setDecimalFormatSymbols(decimalFormatSymbols4);
                }
            }
            ((android.icu.text.NumberFormat) k71Var.z).setGroupingUsed(this.g);
            i = this.h;
            if (i != -1) {
                ((android.icu.text.NumberFormat) k71Var.z).setMinimumIntegerDigits(i);
            }
            int i12 = this.m;
            i2 = this.k;
            i3 = this.l;
            numberFormat = (android.icu.text.NumberFormat) k71Var.z;
            if (numberFormat instanceof DecimalFormat) {
                decimalFormat2 = (DecimalFormat) numberFormat;
                if (i2 >= 0) {
                    decimalFormat2.setMinimumSignificantDigits(i2);
                }
                if (i3 >= 0) {
                    if (i3 >= decimalFormat2.getMinimumSignificantDigits()) {
                        throw new t93("maximumSignificantDigits should be at least equal to minimumSignificantDigits");
                    }
                    decimalFormat2.setMaximumSignificantDigits(i3);
                }
                decimalFormat2.setSignificantDigitsUsed(true);
            }
            i4 = this.m;
            i5 = this.i;
            i6 = this.j;
            if (i4 == 2) {
                if (i5 >= 0) {
                    ((android.icu.text.NumberFormat) k71Var.z).setMinimumFractionDigits(i5);
                }
                if (i6 >= 0) {
                    ((android.icu.text.NumberFormat) k71Var.z).setMaximumFractionDigits(i6);
                }
                numberFormat3 = (android.icu.text.NumberFormat) k71Var.z;
                if (numberFormat3 instanceof DecimalFormat) {
                    ((DecimalFormat) numberFormat3).setSignificantDigitsUsed(false);
                }
            }
            nx2Var = this.n;
            numberFormat2 = (android.icu.text.NumberFormat) k71Var.z;
            if (numberFormat2 instanceof DecimalFormat) {
                decimalFormat = (DecimalFormat) numberFormat2;
                decimalFormatSymbols = decimalFormat.getDecimalFormatSymbols();
                if (Build.VERSION.SDK_INT >= 31) {
                    iOrdinal3 = nx2Var.ordinal();
                    if (iOrdinal3 == 1) {
                        h64.B(decimalFormat);
                    } else if (iOrdinal3 != 2) {
                        h64.n(decimalFormat);
                    } else if (iOrdinal3 == 3) {
                        h64.B(decimalFormat);
                    }
                } else {
                    iOrdinal2 = nx2Var.ordinal();
                    if (iOrdinal2 == 1) {
                        if (decimalFormat.getNegativePrefix().isEmpty()) {
                            i7 = 1;
                            c = 0;
                            decimalFormat.setPositivePrefix(new String(new char[]{decimalFormatSymbols.getPlusSign()}));
                        } else {
                            i7 = 1;
                            c = 0;
                        }
                        if (!decimalFormat.getNegativeSuffix().isEmpty()) {
                            char plusSign5 = decimalFormatSymbols.getPlusSign();
                            char[] cArr5 = new char[i7];
                            cArr5[c] = plusSign5;
                            decimalFormat.setPositiveSuffix(new String(cArr5));
                        }
                    } else if (iOrdinal2 != 2) {
                        decimalFormat.setPositivePrefix("");
                        decimalFormat.setPositiveSuffix("");
                        decimalFormat.setNegativePrefix("");
                        decimalFormat.setNegativeSuffix("");
                    } else if (iOrdinal2 == 3) {
                        if (decimalFormat.getNegativePrefix().isEmpty()) {
                            i7 = 1;
                            c = 0;
                            decimalFormat.setPositivePrefix(new String(new char[]{decimalFormatSymbols.getPlusSign()}));
                        } else {
                            i7 = 1;
                            c = 0;
                        }
                        if (!decimalFormat.getNegativeSuffix().isEmpty()) {
                            char plusSign6 = decimalFormatSymbols.getPlusSign();
                            char[] cArr6 = new char[i7];
                            cArr6[c] = plusSign6;
                            decimalFormat.setPositiveSuffix(new String(cArr6));
                        }
                    }
                }
            }
            str2 = this.e;
            px2Var = this.f;
            if (((ox2) k71Var.B) == ox2Var4) {
                it = MeasureUnit.getAvailable().iterator();
                do {
                    if (it.hasNext()) {
                        throw new t93(dr0.i("Unknown unit: ", str2));
                    }
                    next = it.next();
                    if (!next.getSubtype().equals(str2)) {
                        break;
                        break;
                    }
                } while (!next.getSubtype().equals(next.getType() + "-" + str2));
                k71Var.C = next;
                uv3 uv3Var9 = (uv3) k71Var.A;
                uv3Var9.a();
                ULocale uLocale6 = uv3Var9.a;
                iOrdinal = px2Var.ordinal();
                if (iOrdinal != 1) {
                    formatWidth = MeasureFormat.FormatWidth.NARROW;
                } else if (iOrdinal != 2) {
                    formatWidth = MeasureFormat.FormatWidth.SHORT;
                } else {
                    formatWidth = MeasureFormat.FormatWidth.WIDE;
                }
                k71Var.y = MeasureFormat.getInstance(uLocale6, formatWidth, (android.icu.text.NumberFormat) k71Var.z);
            }
        }
        if (this.a == ox2Var6) {
            throw new t93("Expected unit !");
        }
        objB = ve2.b(map, "unitDisplay", 2, new String[]{"long", "short", "narrow"}, "short");
        ox2Var = this.a;
        if (ox2Var == ox2Var5) {
            this.b = a((String) objB7);
            this.c = (kx2) ve2.C(kx2.class, (String) objB8);
            this.d = (lx2) ve2.C(lx2.class, (String) objB9);
        } else if (ox2Var == ox2Var6) {
            this.e = (String) objB10;
            this.f = (px2) ve2.C(px2.class, (String) objB);
        }
        ox2Var2 = this.a;
        if (ox2Var2 == ox2Var5) {
            try {
                double defaultFractionDigits2 = Currency.getInstance(this.b).getDefaultFractionDigits();
                dValueOf2 = Double.valueOf(defaultFractionDigits2);
                dValueOf = Double.valueOf(defaultFractionDigits2);
            } catch (IllegalArgumentException unused3) {
                throw new t93("Invalid currency code !");
            }
        } else if (ox2Var2 == ox2.y) {
            dValueOf2 = dValueOf5;
            dValueOf = dValueOf2;
        } else {
            dValueOf = Double.valueOf(3.0d);
            dValueOf2 = dValueOf5;
        }
        Double d3 = dValueOf2;
        this.r = (mx2) ve2.C(mx2.class, (String) ve2.b(map, "notation", 2, new String[]{"standard", "scientific", "engineering", "compact"}, "standard"));
        Double dValueOf7 = Double.valueOf(20.0d);
        dValueOf3 = Double.valueOf(1.0d);
        dValueOf4 = Double.valueOf(21.0d);
        Double d4 = dValueOf;
        Object objA6 = ve2.a("minimumIntegerDigits", hl0.b(map, "minimumIntegerDigits"), dValueOf3, dValueOf4, dValueOf3);
        Object objB13 = hl0.b(map, "minimumFractionDigits");
        Object objB14 = hl0.b(map, "maximumFractionDigits");
        objB2 = hl0.b(map, "minimumSignificantDigits");
        objB3 = hl0.b(map, "maximumSignificantDigits");
        this.h = (int) Math.floor(((Double) objA6).doubleValue());
        z = objB2 instanceof r93;
        mx2Var = mx2.y;
        mx2Var2 = mx2.z;
        if (z) {
            this.m = 1;
            Object objA7 = ve2.a("minimumSignificantDigits", objB2, dValueOf3, dValueOf4, dValueOf3);
            Object objA8 = ve2.a("maximumSignificantDigits", objB3, objA7, dValueOf4, dValueOf4);
            this.k = (int) Math.floor(((Double) objA7).doubleValue());
            this.l = (int) Math.floor(((Double) objA8).doubleValue());
        } else {
            this.m = 1;
            Object objA9 = ve2.a("minimumSignificantDigits", objB2, dValueOf3, dValueOf4, dValueOf3);
            Object objA10 = ve2.a("maximumSignificantDigits", objB3, objA9, dValueOf4, dValueOf4);
            this.k = (int) Math.floor(((Double) objA9).doubleValue());
            this.l = (int) Math.floor(((Double) objA10).doubleValue());
        }
        objB4 = ve2.b(map, "compactDisplay", 2, new String[]{"short", "long"}, "short");
        if (this.r == mx2Var2) {
            this.s = (jx2) ve2.C(jx2.class, (String) objB4);
        }
        this.g = ((Boolean) ve2.b(map, "useGrouping", 1, r93Var, Boolean.TRUE)).booleanValue();
        this.n = (nx2) ve2.C(nx2.class, (String) ve2.b(map, "signDisplay", 2, new String[]{"auto", "never", "always", "exceptZero"}, "auto"));
        uv3Var = this.t;
        if (this.p) {
            str = "";
        } else {
            str = this.q;
        }
        ox2Var3 = this.a;
        lx2Var = this.d;
        mx2Var3 = this.r;
        jx2Var = this.s;
        if (!str.isEmpty()) {
            try {
                if (NumberingSystem.getInstanceByName(str) != null) {
                    throw new t93("Invalid numbering system: ".concat(str));
                }
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(str);
                uv3Var.c("nu", arrayList2);
            } catch (RuntimeException unused4) {
                throw new t93("Invalid numbering system: ".concat(str));
            }
        }
        if (mx2Var3 == mx2Var2) {
            if (ox2Var3 != ox2.x) {
                ox2Var4 = ox2Var6;
                if (ox2Var3 == ox2Var4) {
                }
                name = this.b;
                kx2Var = this.c;
                if (((ox2) k71Var.B) == ox2Var5) {
                    currency = Currency.getInstance(name);
                    ((android.icu.text.NumberFormat) k71Var.z).setCurrency(currency);
                    if (kx2Var != kx2.y) {
                        uv3 uv3Var10 = (uv3) k71Var.A;
                        uv3Var10.a();
                        ULocale uLocale7 = uv3Var10.a;
                        if (kx2Var.ordinal() != 3) {
                            i8 = 0;
                        } else {
                            i8 = 1;
                        }
                        name = currency.getName(uLocale7, i8, (boolean[]) null);
                    }
                    numberFormat4 = (android.icu.text.NumberFormat) k71Var.z;
                    if (numberFormat4 instanceof DecimalFormat) {
                        DecimalFormat decimalFormat6 = (DecimalFormat) numberFormat4;
                        DecimalFormatSymbols decimalFormatSymbols5 = decimalFormat6.getDecimalFormatSymbols();
                        decimalFormatSymbols5.setCurrencySymbol(name);
                        decimalFormat6.setDecimalFormatSymbols(decimalFormatSymbols5);
                    }
                }
                ((android.icu.text.NumberFormat) k71Var.z).setGroupingUsed(this.g);
                i = this.h;
                if (i != -1) {
                    ((android.icu.text.NumberFormat) k71Var.z).setMinimumIntegerDigits(i);
                }
                int i13 = this.m;
                i2 = this.k;
                i3 = this.l;
                numberFormat = (android.icu.text.NumberFormat) k71Var.z;
                if (numberFormat instanceof DecimalFormat) {
                    decimalFormat2 = (DecimalFormat) numberFormat;
                    if (i2 >= 0) {
                        decimalFormat2.setMinimumSignificantDigits(i2);
                    }
                    if (i3 >= 0) {
                        if (i3 >= decimalFormat2.getMinimumSignificantDigits()) {
                            throw new t93("maximumSignificantDigits should be at least equal to minimumSignificantDigits");
                        }
                        decimalFormat2.setMaximumSignificantDigits(i3);
                    }
                    decimalFormat2.setSignificantDigitsUsed(true);
                }
                i4 = this.m;
                i5 = this.i;
                i6 = this.j;
                if (i4 == 2) {
                    if (i5 >= 0) {
                        ((android.icu.text.NumberFormat) k71Var.z).setMinimumFractionDigits(i5);
                    }
                    if (i6 >= 0) {
                        ((android.icu.text.NumberFormat) k71Var.z).setMaximumFractionDigits(i6);
                    }
                    numberFormat3 = (android.icu.text.NumberFormat) k71Var.z;
                    if (numberFormat3 instanceof DecimalFormat) {
                        ((DecimalFormat) numberFormat3).setSignificantDigitsUsed(false);
                    }
                }
                nx2Var = this.n;
                numberFormat2 = (android.icu.text.NumberFormat) k71Var.z;
                if (numberFormat2 instanceof DecimalFormat) {
                    decimalFormat = (DecimalFormat) numberFormat2;
                    decimalFormatSymbols = decimalFormat.getDecimalFormatSymbols();
                    if (Build.VERSION.SDK_INT >= 31) {
                        iOrdinal3 = nx2Var.ordinal();
                        if (iOrdinal3 == 1) {
                            h64.B(decimalFormat);
                        } else if (iOrdinal3 != 2) {
                            h64.n(decimalFormat);
                        } else if (iOrdinal3 == 3) {
                            h64.B(decimalFormat);
                        }
                    } else {
                        iOrdinal2 = nx2Var.ordinal();
                        if (iOrdinal2 == 1) {
                            if (decimalFormat.getNegativePrefix().isEmpty()) {
                                i7 = 1;
                                c = 0;
                                decimalFormat.setPositivePrefix(new String(new char[]{decimalFormatSymbols.getPlusSign()}));
                            } else {
                                i7 = 1;
                                c = 0;
                            }
                            if (!decimalFormat.getNegativeSuffix().isEmpty()) {
                                char plusSign7 = decimalFormatSymbols.getPlusSign();
                                char[] cArr7 = new char[i7];
                                cArr7[c] = plusSign7;
                                decimalFormat.setPositiveSuffix(new String(cArr7));
                            }
                        } else if (iOrdinal2 != 2) {
                            decimalFormat.setPositivePrefix("");
                            decimalFormat.setPositiveSuffix("");
                            decimalFormat.setNegativePrefix("");
                            decimalFormat.setNegativeSuffix("");
                        } else if (iOrdinal2 == 3) {
                            if (decimalFormat.getNegativePrefix().isEmpty()) {
                                i7 = 1;
                                c = 0;
                                decimalFormat.setPositivePrefix(new String(new char[]{decimalFormatSymbols.getPlusSign()}));
                            } else {
                                i7 = 1;
                                c = 0;
                            }
                            if (!decimalFormat.getNegativeSuffix().isEmpty()) {
                                char plusSign8 = decimalFormatSymbols.getPlusSign();
                                char[] cArr8 = new char[i7];
                                cArr8[c] = plusSign8;
                                decimalFormat.setPositiveSuffix(new String(cArr8));
                            }
                        }
                    }
                }
                str2 = this.e;
                px2Var = this.f;
                if (((ox2) k71Var.B) == ox2Var4) {
                    it = MeasureUnit.getAvailable().iterator();
                    do {
                        if (it.hasNext()) {
                            throw new t93(dr0.i("Unknown unit: ", str2));
                        }
                        next = it.next();
                        if (!next.getSubtype().equals(str2)) {
                            break;
                            break;
                        }
                    } while (!next.getSubtype().equals(next.getType() + "-" + str2));
                    k71Var.C = next;
                    uv3 uv3Var11 = (uv3) k71Var.A;
                    uv3Var11.a();
                    ULocale uLocale8 = uv3Var11.a;
                    iOrdinal = px2Var.ordinal();
                    if (iOrdinal != 1) {
                        formatWidth = MeasureFormat.FormatWidth.NARROW;
                    } else if (iOrdinal != 2) {
                        formatWidth = MeasureFormat.FormatWidth.SHORT;
                    } else {
                        formatWidth = MeasureFormat.FormatWidth.WIDE;
                    }
                    k71Var.y = MeasureFormat.getInstance(uLocale8, formatWidth, (android.icu.text.NumberFormat) k71Var.z);
                }
            }
            ox2Var4 = ox2Var6;
            if (jx2Var == jx2.x) {
                compactStyle = CompactDecimalFormat.CompactStyle.SHORT;
            } else {
                compactStyle = CompactDecimalFormat.CompactStyle.LONG;
            }
            uv3Var.a();
            CompactDecimalFormat compactDecimalFormat2 = CompactDecimalFormat.getInstance(uv3Var.a, compactStyle);
            k71Var = k71Var2;
            k71Var.z = compactDecimalFormat2;
            k71Var.y = compactDecimalFormat2;
            k71Var.A = uv3Var;
            k71Var.B = ox2Var3;
            compactDecimalFormat2.setRoundingMode(4);
            name = this.b;
            kx2Var = this.c;
            if (((ox2) k71Var.B) == ox2Var5) {
                currency = Currency.getInstance(name);
                ((android.icu.text.NumberFormat) k71Var.z).setCurrency(currency);
                if (kx2Var != kx2.y) {
                    uv3 uv3Var12 = (uv3) k71Var.A;
                    uv3Var12.a();
                    ULocale uLocale9 = uv3Var12.a;
                    if (kx2Var.ordinal() != 3) {
                        i8 = 0;
                    } else {
                        i8 = 1;
                    }
                    name = currency.getName(uLocale9, i8, (boolean[]) null);
                }
                numberFormat4 = (android.icu.text.NumberFormat) k71Var.z;
                if (numberFormat4 instanceof DecimalFormat) {
                    DecimalFormat decimalFormat7 = (DecimalFormat) numberFormat4;
                    DecimalFormatSymbols decimalFormatSymbols6 = decimalFormat7.getDecimalFormatSymbols();
                    decimalFormatSymbols6.setCurrencySymbol(name);
                    decimalFormat7.setDecimalFormatSymbols(decimalFormatSymbols6);
                }
            }
            ((android.icu.text.NumberFormat) k71Var.z).setGroupingUsed(this.g);
            i = this.h;
            if (i != -1) {
                ((android.icu.text.NumberFormat) k71Var.z).setMinimumIntegerDigits(i);
            }
            int i14 = this.m;
            i2 = this.k;
            i3 = this.l;
            numberFormat = (android.icu.text.NumberFormat) k71Var.z;
            if (numberFormat instanceof DecimalFormat) {
                decimalFormat2 = (DecimalFormat) numberFormat;
                if (i2 >= 0) {
                    decimalFormat2.setMinimumSignificantDigits(i2);
                }
                if (i3 >= 0) {
                    if (i3 >= decimalFormat2.getMinimumSignificantDigits()) {
                        throw new t93("maximumSignificantDigits should be at least equal to minimumSignificantDigits");
                    }
                    decimalFormat2.setMaximumSignificantDigits(i3);
                }
                decimalFormat2.setSignificantDigitsUsed(true);
            }
            i4 = this.m;
            i5 = this.i;
            i6 = this.j;
            if (i4 == 2) {
                if (i5 >= 0) {
                    ((android.icu.text.NumberFormat) k71Var.z).setMinimumFractionDigits(i5);
                }
                if (i6 >= 0) {
                    ((android.icu.text.NumberFormat) k71Var.z).setMaximumFractionDigits(i6);
                }
                numberFormat3 = (android.icu.text.NumberFormat) k71Var.z;
                if (numberFormat3 instanceof DecimalFormat) {
                    ((DecimalFormat) numberFormat3).setSignificantDigitsUsed(false);
                }
            }
            nx2Var = this.n;
            numberFormat2 = (android.icu.text.NumberFormat) k71Var.z;
            if (numberFormat2 instanceof DecimalFormat) {
                decimalFormat = (DecimalFormat) numberFormat2;
                decimalFormatSymbols = decimalFormat.getDecimalFormatSymbols();
                if (Build.VERSION.SDK_INT >= 31) {
                    iOrdinal3 = nx2Var.ordinal();
                    if (iOrdinal3 == 1) {
                        h64.B(decimalFormat);
                    } else if (iOrdinal3 != 2) {
                        h64.n(decimalFormat);
                    } else if (iOrdinal3 == 3) {
                        h64.B(decimalFormat);
                    }
                } else {
                    iOrdinal2 = nx2Var.ordinal();
                    if (iOrdinal2 == 1) {
                        if (decimalFormat.getNegativePrefix().isEmpty()) {
                            i7 = 1;
                            c = 0;
                            decimalFormat.setPositivePrefix(new String(new char[]{decimalFormatSymbols.getPlusSign()}));
                        } else {
                            i7 = 1;
                            c = 0;
                        }
                        if (!decimalFormat.getNegativeSuffix().isEmpty()) {
                            char plusSign9 = decimalFormatSymbols.getPlusSign();
                            char[] cArr9 = new char[i7];
                            cArr9[c] = plusSign9;
                            decimalFormat.setPositiveSuffix(new String(cArr9));
                        }
                    } else if (iOrdinal2 != 2) {
                        decimalFormat.setPositivePrefix("");
                        decimalFormat.setPositiveSuffix("");
                        decimalFormat.setNegativePrefix("");
                        decimalFormat.setNegativeSuffix("");
                    } else if (iOrdinal2 == 3) {
                        if (decimalFormat.getNegativePrefix().isEmpty()) {
                            i7 = 1;
                            c = 0;
                            decimalFormat.setPositivePrefix(new String(new char[]{decimalFormatSymbols.getPlusSign()}));
                        } else {
                            i7 = 1;
                            c = 0;
                        }
                        if (!decimalFormat.getNegativeSuffix().isEmpty()) {
                            char plusSign10 = decimalFormatSymbols.getPlusSign();
                            char[] cArr10 = new char[i7];
                            cArr10[c] = plusSign10;
                            decimalFormat.setPositiveSuffix(new String(cArr10));
                        }
                    }
                }
            }
            str2 = this.e;
            px2Var = this.f;
            if (((ox2) k71Var.B) == ox2Var4) {
                it = MeasureUnit.getAvailable().iterator();
                do {
                    if (it.hasNext()) {
                        throw new t93(dr0.i("Unknown unit: ", str2));
                    }
                    next = it.next();
                    if (!next.getSubtype().equals(str2)) {
                        break;
                        break;
                    }
                } while (!next.getSubtype().equals(next.getType() + "-" + str2));
                k71Var.C = next;
                uv3 uv3Var13 = (uv3) k71Var.A;
                uv3Var13.a();
                ULocale uLocale10 = uv3Var13.a;
                iOrdinal = px2Var.ordinal();
                if (iOrdinal != 1) {
                    formatWidth = MeasureFormat.FormatWidth.NARROW;
                } else if (iOrdinal != 2) {
                    formatWidth = MeasureFormat.FormatWidth.SHORT;
                } else {
                    formatWidth = MeasureFormat.FormatWidth.WIDE;
                }
                k71Var.y = MeasureFormat.getInstance(uLocale10, formatWidth, (android.icu.text.NumberFormat) k71Var.z);
            }
        }
        ox2Var4 = ox2Var6;
        k71Var = k71Var2;
        iOrdinal4 = ox2Var3.ordinal();
        if (iOrdinal4 != 1) {
            i9 = 2;
        } else if (iOrdinal4 != 2) {
            if (mx2Var3 != mx2.x) {
                i9 = 3;
            } else {
                i9 = 3;
            }
        } else if (lx2Var == lx2.y) {
            i9 = 7;
        } else {
            if (lx2Var == lx2Var2) {
                throw new t93("Unrecognized formatting style requested.");
            }
            i9 = 1;
        }
        uv3Var.a();
        numberFormat5 = android.icu.text.NumberFormat.getInstance(uv3Var.a, i9);
        if (mx2Var3 == mx2Var) {
            numberFormat5.setMaximumIntegerDigits(3);
        }
        k71Var.z = numberFormat5;
        k71Var.y = numberFormat5;
        k71Var.A = uv3Var;
        k71Var.B = ox2Var3;
        numberFormat5.setRoundingMode(4);
        name = this.b;
        kx2Var = this.c;
        if (((ox2) k71Var.B) == ox2Var5) {
            currency = Currency.getInstance(name);
            ((android.icu.text.NumberFormat) k71Var.z).setCurrency(currency);
            if (kx2Var != kx2.y) {
                uv3 uv3Var14 = (uv3) k71Var.A;
                uv3Var14.a();
                ULocale uLocale11 = uv3Var14.a;
                if (kx2Var.ordinal() != 3) {
                    i8 = 0;
                } else {
                    i8 = 1;
                }
                name = currency.getName(uLocale11, i8, (boolean[]) null);
            }
            numberFormat4 = (android.icu.text.NumberFormat) k71Var.z;
            if (numberFormat4 instanceof DecimalFormat) {
                DecimalFormat decimalFormat8 = (DecimalFormat) numberFormat4;
                DecimalFormatSymbols decimalFormatSymbols7 = decimalFormat8.getDecimalFormatSymbols();
                decimalFormatSymbols7.setCurrencySymbol(name);
                decimalFormat8.setDecimalFormatSymbols(decimalFormatSymbols7);
            }
        }
        ((android.icu.text.NumberFormat) k71Var.z).setGroupingUsed(this.g);
        i = this.h;
        if (i != -1) {
            ((android.icu.text.NumberFormat) k71Var.z).setMinimumIntegerDigits(i);
        }
        int i15 = this.m;
        i2 = this.k;
        i3 = this.l;
        numberFormat = (android.icu.text.NumberFormat) k71Var.z;
        if (numberFormat instanceof DecimalFormat) {
            decimalFormat2 = (DecimalFormat) numberFormat;
            if (i2 >= 0) {
                decimalFormat2.setMinimumSignificantDigits(i2);
            }
            if (i3 >= 0) {
                if (i3 >= decimalFormat2.getMinimumSignificantDigits()) {
                    throw new t93("maximumSignificantDigits should be at least equal to minimumSignificantDigits");
                }
                decimalFormat2.setMaximumSignificantDigits(i3);
            }
            decimalFormat2.setSignificantDigitsUsed(true);
        }
        i4 = this.m;
        i5 = this.i;
        i6 = this.j;
        if (i4 == 2) {
            if (i5 >= 0) {
                ((android.icu.text.NumberFormat) k71Var.z).setMinimumFractionDigits(i5);
            }
            if (i6 >= 0) {
                ((android.icu.text.NumberFormat) k71Var.z).setMaximumFractionDigits(i6);
            }
            numberFormat3 = (android.icu.text.NumberFormat) k71Var.z;
            if (numberFormat3 instanceof DecimalFormat) {
                ((DecimalFormat) numberFormat3).setSignificantDigitsUsed(false);
            }
        }
        nx2Var = this.n;
        numberFormat2 = (android.icu.text.NumberFormat) k71Var.z;
        if (numberFormat2 instanceof DecimalFormat) {
            decimalFormat = (DecimalFormat) numberFormat2;
            decimalFormatSymbols = decimalFormat.getDecimalFormatSymbols();
            if (Build.VERSION.SDK_INT >= 31) {
                iOrdinal3 = nx2Var.ordinal();
                if (iOrdinal3 == 1) {
                    h64.B(decimalFormat);
                } else if (iOrdinal3 != 2) {
                    h64.n(decimalFormat);
                } else if (iOrdinal3 == 3) {
                    h64.B(decimalFormat);
                }
            } else {
                iOrdinal2 = nx2Var.ordinal();
                if (iOrdinal2 == 1) {
                    if (decimalFormat.getNegativePrefix().isEmpty()) {
                        i7 = 1;
                        c = 0;
                        decimalFormat.setPositivePrefix(new String(new char[]{decimalFormatSymbols.getPlusSign()}));
                    } else {
                        i7 = 1;
                        c = 0;
                    }
                    if (!decimalFormat.getNegativeSuffix().isEmpty()) {
                        char plusSign11 = decimalFormatSymbols.getPlusSign();
                        char[] cArr11 = new char[i7];
                        cArr11[c] = plusSign11;
                        decimalFormat.setPositiveSuffix(new String(cArr11));
                    }
                } else if (iOrdinal2 != 2) {
                    decimalFormat.setPositivePrefix("");
                    decimalFormat.setPositiveSuffix("");
                    decimalFormat.setNegativePrefix("");
                    decimalFormat.setNegativeSuffix("");
                } else if (iOrdinal2 == 3) {
                    if (decimalFormat.getNegativePrefix().isEmpty()) {
                        i7 = 1;
                        c = 0;
                        decimalFormat.setPositivePrefix(new String(new char[]{decimalFormatSymbols.getPlusSign()}));
                    } else {
                        i7 = 1;
                        c = 0;
                    }
                    if (!decimalFormat.getNegativeSuffix().isEmpty()) {
                        char plusSign12 = decimalFormatSymbols.getPlusSign();
                        char[] cArr12 = new char[i7];
                        cArr12[c] = plusSign12;
                        decimalFormat.setPositiveSuffix(new String(cArr12));
                    }
                }
            }
        }
        str2 = this.e;
        px2Var = this.f;
        if (((ox2) k71Var.B) == ox2Var4) {
            it = MeasureUnit.getAvailable().iterator();
            do {
                if (it.hasNext()) {
                    throw new t93(dr0.i("Unknown unit: ", str2));
                }
                next = it.next();
                if (!next.getSubtype().equals(str2)) {
                    break;
                    break;
                }
            } while (!next.getSubtype().equals(next.getType() + "-" + str2));
            k71Var.C = next;
            uv3 uv3Var15 = (uv3) k71Var.A;
            uv3Var15.a();
            ULocale uLocale12 = uv3Var15.a;
            iOrdinal = px2Var.ordinal();
            if (iOrdinal != 1) {
                formatWidth = MeasureFormat.FormatWidth.NARROW;
            } else if (iOrdinal != 2) {
                formatWidth = MeasureFormat.FormatWidth.SHORT;
            } else {
                formatWidth = MeasureFormat.FormatWidth.WIDE;
            }
            k71Var.y = MeasureFormat.getInstance(uLocale12, formatWidth, (android.icu.text.NumberFormat) k71Var.z);
        }
    }

    public static String a(String str) {
        StringBuilder sb = new StringBuilder(str.length());
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt < 'a' || cCharAt > 'z') {
                sb.append(cCharAt);
            } else {
                sb.append((char) (cCharAt - ' '));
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
        k71 k71Var = this.o;
        try {
            UFormat uFormat = (UFormat) k71Var.y;
            return (!(uFormat instanceof MeasureFormat) || ((MeasureUnit) k71Var.C) == null) ? uFormat.format(Double.valueOf(d)) : uFormat.format(new Measure(Double.valueOf(d), (MeasureUnit) k71Var.C));
        } catch (NumberFormatException unused) {
            try {
                return android.icu.text.NumberFormat.getInstance(ULocale.getDefault()).format(d);
            } catch (RuntimeException unused2) {
                return android.icu.text.NumberFormat.getInstance(ULocale.forLanguageTag("en")).format(d);
            }
        }
    }

    public List<Map<String, String>> formatToParts(double d) {
        AttributedCharacterIterator toCharacterIterator;
        ArrayList arrayList = new ArrayList();
        k71 k71Var = this.o;
        try {
            UFormat uFormat = (UFormat) k71Var.y;
            toCharacterIterator = (!(uFormat instanceof MeasureFormat) || ((MeasureUnit) k71Var.C) == null) ? uFormat.formatToCharacterIterator(Double.valueOf(d)) : uFormat.formatToCharacterIterator(new Measure(Double.valueOf(d), (MeasureUnit) k71Var.C));
        } catch (NumberFormatException unused) {
            try {
                toCharacterIterator = android.icu.text.NumberFormat.getInstance(ULocale.getDefault()).formatToCharacterIterator(Double.valueOf(d));
            } catch (RuntimeException unused2) {
                toCharacterIterator = android.icu.text.NumberFormat.getInstance(ULocale.forLanguageTag("en")).formatToCharacterIterator(Double.valueOf(d));
            }
        } catch (Exception unused3) {
            toCharacterIterator = android.icu.text.NumberFormat.getInstance(ULocale.forLanguageTag("en")).formatToCharacterIterator(Double.valueOf(d));
        }
        StringBuilder sb = new StringBuilder();
        for (char cFirst = toCharacterIterator.first(); cFirst != 65535; cFirst = toCharacterIterator.next()) {
            sb.append(cFirst);
            if (toCharacterIterator.getIndex() + 1 == toCharacterIterator.getRunLimit()) {
                Iterator<AttributedCharacterIterator.Attribute> it = toCharacterIterator.getAttributes().keySet().iterator();
                String str = "literal";
                if (it.hasNext()) {
                    AttributedCharacterIterator.Attribute next = it.next();
                    if (next == android.icu.text.NumberFormat.Field.SIGN) {
                        str = Double.compare(d, 0.0d) >= 0 ? "plusSign" : "minusSign";
                    } else if (next == android.icu.text.NumberFormat.Field.INTEGER) {
                        str = Double.isNaN(d) ? "nan" : Double.isInfinite(d) ? "infinity" : "integer";
                    } else if (next == android.icu.text.NumberFormat.Field.FRACTION) {
                        str = "fraction";
                    } else if (next == android.icu.text.NumberFormat.Field.EXPONENT) {
                        str = "exponentInteger";
                    } else if (next == android.icu.text.NumberFormat.Field.EXPONENT_SIGN) {
                        str = "exponentMinusSign";
                    } else if (next == android.icu.text.NumberFormat.Field.EXPONENT_SYMBOL) {
                        str = "exponentSeparator";
                    } else if (next == android.icu.text.NumberFormat.Field.DECIMAL_SEPARATOR) {
                        str = "decimal";
                    } else if (next == android.icu.text.NumberFormat.Field.GROUPING_SEPARATOR) {
                        str = "group";
                    } else if (next == android.icu.text.NumberFormat.Field.PERCENT) {
                        str = "percentSign";
                    } else if (next == android.icu.text.NumberFormat.Field.PERMILLE) {
                        str = "permilleSign";
                    } else if (next == android.icu.text.NumberFormat.Field.CURRENCY) {
                        str = "currency";
                    } else if (next.toString().equals("android.icu.text.NumberFormat$Field(compact)")) {
                        str = "compact";
                    }
                }
                String string = sb.toString();
                sb.setLength(0);
                HashMap map = new HashMap();
                map.put("type", str);
                map.put("value", string);
                arrayList.add(map);
            }
        }
        return arrayList;
    }

    public Map<String, Object> resolvedOptions() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        uv3 uv3Var = this.u;
        uv3Var.a();
        linkedHashMap.put("locale", uv3Var.a.toLanguageTag());
        linkedHashMap.put("numberingSystem", this.q);
        ox2 ox2Var = this.a;
        linkedHashMap.put("style", ox2Var.toString());
        if (ox2Var == ox2.z) {
            linkedHashMap.put("currency", this.b);
            linkedHashMap.put("currencyDisplay", this.c.toString());
            linkedHashMap.put("currencySign", this.d.toString());
        } else if (ox2Var == ox2.A) {
            linkedHashMap.put("unit", this.e);
            linkedHashMap.put("unitDisplay", this.f.toString());
        }
        int i = this.h;
        if (i != -1) {
            linkedHashMap.put("minimumIntegerDigits", Integer.valueOf(i));
        }
        int i2 = this.m;
        if (i2 == 1) {
            int i3 = this.l;
            if (i3 != -1) {
                linkedHashMap.put("maximumSignificantDigits", Integer.valueOf(i3));
            }
            int i4 = this.k;
            if (i4 != -1) {
                linkedHashMap.put("minimumSignificantDigits", Integer.valueOf(i4));
            }
        } else if (i2 == 2) {
            int i5 = this.i;
            if (i5 != -1) {
                linkedHashMap.put("minimumFractionDigits", Integer.valueOf(i5));
            }
            int i6 = this.j;
            if (i6 != -1) {
                linkedHashMap.put("maximumFractionDigits", Integer.valueOf(i6));
            }
        }
        linkedHashMap.put("useGrouping", Boolean.valueOf(this.g));
        mx2 mx2Var = this.r;
        linkedHashMap.put("notation", mx2Var.toString());
        if (mx2Var == mx2.z) {
            linkedHashMap.put("compactDisplay", this.s.toString());
        }
        linkedHashMap.put("signDisplay", this.n.toString());
        return linkedHashMap;
    }
}
