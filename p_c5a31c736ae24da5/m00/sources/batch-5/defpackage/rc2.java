package defpackage;

import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class rc2 {
    public static final rc2 p = new rc2();
    public final double a;
    public final String b;
    public final int c;
    public final ReadableMap d;
    public q97 e;
    public int f;
    public final String g;
    public final String h;
    public final int i;
    public final int j;
    public final r97 k;
    public final double l;
    public final double m;
    public final double n;
    public final boolean o;

    /* JADX WARN: Code duplicated, block: B:17:0x005b */
    /* JADX WARN: Code duplicated, block: B:23:0x0065 */
    public rc2(ReadableMap readableMap, rc2 rc2Var, double d) {
        int i;
        int i2;
        r97 r97Var;
        double d2;
        double dB;
        int i3;
        double d3 = rc2Var.a;
        if (readableMap.hasKey("fontSize")) {
            this.a = b(readableMap, "fontSize", 1.0d, d3, d3);
        } else {
            this.a = d3;
        }
        if (!readableMap.hasKey("fontWeight")) {
            this.f = rc2Var.f;
            this.e = rc2Var.e;
        } else if (readableMap.getType("fontWeight") == ReadableType.Number) {
            a(rc2Var, readableMap.getDouble("fontWeight"));
        } else {
            String string = readableMap.getString("fontWeight");
            HashMap map = q97.J;
            if (map.containsKey(string)) {
                q97 q97Var = (q97) map.get(string);
                q97[] q97VarArr = qc2.a;
                int i4 = 700;
                if (q97Var == q97.Bolder) {
                    i3 = rc2Var.f;
                    if (i3 < 350) {
                        i4 = 400;
                    } else if (i3 >= 550) {
                        i4 = 900;
                        if (i3 >= 900) {
                            i4 = i3;
                        }
                    }
                } else if (q97Var == q97.Lighter) {
                    i3 = rc2Var.f;
                    if (i3 < 100) {
                        i4 = i3;
                    } else if (i3 < 550) {
                        i4 = 100;
                    } else if (i3 < 750) {
                        i4 = 400;
                    }
                } else {
                    i4 = qc2.b[q97Var.ordinal()];
                }
                this.f = i4;
                this.e = qc2.a[Math.round(i4 / 100.0f)];
            } else if (string != null) {
                a(rc2Var, Double.parseDouble(string));
            } else {
                this.f = rc2Var.f;
                this.e = rc2Var.e;
            }
        }
        this.d = readableMap.hasKey("fontData") ? readableMap.getMap("fontData") : rc2Var.d;
        this.b = readableMap.hasKey("fontFamily") ? readableMap.getString("fontFamily") : rc2Var.b;
        int i5 = 3;
        boolean z = true;
        if (readableMap.hasKey("fontStyle")) {
            String string2 = readableMap.getString("fontStyle");
            if (string2 == null) {
                of7.p("Name is null");
            } else if (string2.equals("normal")) {
                i = 1;
            } else if (string2.equals("italic")) {
                i = 2;
            } else if (string2.equals("oblique")) {
                i = 3;
            } else {
                p70.s("No enum constant com.horcrux.svg.TextProperties.FontStyle.".concat(string2));
            }
            i = 0;
        } else {
            i = rc2Var.c;
        }
        this.c = i;
        this.g = readableMap.hasKey("fontFeatureSettings") ? readableMap.getString("fontFeatureSettings") : rc2Var.g;
        this.h = readableMap.hasKey("fontVariationSettings") ? readableMap.getString("fontVariationSettings") : rc2Var.h;
        if (readableMap.hasKey("fontVariantLigatures")) {
            String string3 = readableMap.getString("fontVariantLigatures");
            if (string3 == null) {
                of7.p("Name is null");
            } else if (string3.equals("normal")) {
                i2 = 1;
            } else if (string3.equals("none")) {
                i2 = 2;
            } else {
                p70.s("No enum constant com.horcrux.svg.TextProperties.FontVariantLigatures.".concat(string3));
            }
            i2 = 0;
        } else {
            i2 = rc2Var.i;
        }
        this.i = i2;
        if (readableMap.hasKey("textAnchor")) {
            String string4 = readableMap.getString("textAnchor");
            if (string4 == null) {
                of7.p("Name is null");
            } else if (string4.equals("start")) {
                i5 = 1;
            } else if (string4.equals("middle")) {
                i5 = 2;
            } else if (!string4.equals("end")) {
                p70.s("No enum constant com.horcrux.svg.TextProperties.TextAnchor.".concat(string4));
            }
            i5 = 0;
        } else {
            i5 = rc2Var.j;
        }
        this.j = i5;
        if (readableMap.hasKey("textDecoration")) {
            String string5 = readableMap.getString("textDecoration");
            HashMap map2 = r97.z;
            if (!map2.containsKey(string5)) {
                p70.s(dr0.i("Unknown String Value: ", string5));
                throw null;
            }
            r97Var = (r97) map2.get(string5);
        } else {
            r97Var = rc2Var.k;
        }
        this.k = r97Var;
        boolean zHasKey = readableMap.hasKey("kerning");
        if (!zHasKey && !rc2Var.o) {
            z = false;
        }
        this.o = z;
        if (zHasKey) {
            d2 = d;
            dB = b(readableMap, "kerning", d2, this.a, 0.0d);
        } else {
            d2 = d;
            dB = rc2Var.l;
        }
        this.l = dB;
        this.m = readableMap.hasKey("wordSpacing") ? b(readableMap, "wordSpacing", d2, this.a, 0.0d) : rc2Var.m;
        this.n = readableMap.hasKey("letterSpacing") ? b(readableMap, "letterSpacing", d2, this.a, 0.0d) : rc2Var.n;
    }

    public static double b(ReadableMap readableMap, String str, double d, double d2, double d3) {
        return readableMap.getType(str) == ReadableType.Number ? readableMap.getDouble(str) * d : to.j(readableMap.getString(str), d3, d, d2);
    }

    public final void a(rc2 rc2Var, double d) {
        long jRound = Math.round(d);
        if (jRound < 1 || jRound > 1000) {
            this.f = rc2Var.f;
            this.e = rc2Var.e;
        } else {
            int i = (int) jRound;
            this.f = i;
            this.e = qc2.a[Math.round(i / 100.0f)];
        }
    }

    public rc2() {
        this.d = null;
        this.b = "";
        this.c = 1;
        this.e = q97.Normal;
        this.f = 400;
        this.g = "";
        this.h = "";
        this.i = 1;
        this.j = 1;
        this.k = r97.None;
        this.o = false;
        this.l = 0.0d;
        this.a = 12.0d;
        this.m = 0.0d;
        this.n = 0.0d;
    }
}
