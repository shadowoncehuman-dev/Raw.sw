package defpackage;

import android.content.res.AssetManager;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Build;
import android.text.BoringLayout;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;
import com.facebook.react.bridge.JavaOnlyArray;
import com.facebook.react.bridge.JavaOnlyMap;
import com.facebook.react.common.mapbuffer.ReadableMapBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class n97 {
    public static final r41 a = new r41(3);
    public static final ConcurrentHashMap b = new ConcurrentHashMap();

    static {
        new z47(new vm5(4));
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00e8 */
    /* JADX WARN: Code duplicated, block: B:40:0x00f8 */
    /* JADX WARN: Code duplicated, block: B:50:0x010c */
    public static final void a(Spannable spannable, float f, float f2, l78 l78Var, float f3, int i, boolean z, int i2, int i3, Layout.Alignment alignment, int i4, TextPaint textPaint) {
        int i5;
        int i6;
        int i7;
        int i8;
        Spannable spannable2 = spannable;
        TextPaint textPaint2 = textPaint;
        alignment.getClass();
        textPaint2.getClass();
        BoringLayout.Metrics metricsK = k(spannable2, textPaint2);
        int iE = (int) (Float.isNaN(f3) ? ak4.E(4.0f) : f3);
        int i9 = 0;
        Class<jm5> cls = jm5.class;
        a3 a3VarP = ua1.p((jm5[]) spannable2.getSpans(0, spannable2.length(), cls));
        int iMax = iE;
        while (a3VarP.hasNext()) {
            iMax = Math.max(iMax, ((jm5) a3VarP.next()).getSize());
        }
        int i10 = iMax;
        int i11 = iE;
        while (true) {
            int i12 = ((i11 + iMax) + 1) / 2;
            float f4 = i12 / i10;
            textPaint2.setTextSize(Math.max((int) (textPaint2.getTextSize() * f4), iE));
            a3 a3VarP2 = ua1.p((jm5[]) spannable2.getSpans(i9, spannable2.length(), cls));
            while (a3VarP2.hasNext()) {
                jm5 jm5Var = (jm5) a3VarP2.next();
                spannable2.setSpan(new jm5(Math.max((int) (jm5Var.getSize() * f4), iE)), spannable2.getSpanStart(jm5Var), spannable2.getSpanEnd(jm5Var), spannable2.getSpanFlags(jm5Var));
                spannable2.removeSpan(jm5Var);
            }
            if (metricsK != null) {
                metricsK = k(spannable2, textPaint2);
            }
            int i13 = iMax;
            int i14 = i11;
            Class<jm5> cls2 = cls;
            Layout layoutE = e(spannable2, metricsK, f, l78.y, z, i2, i3, alignment, i4, null, -1, textPaint2);
            if (i14 == i13) {
                return;
            }
            if (spannable.length() == 1) {
                i5 = 0;
                if (layoutE.getLineWidth(0) > f) {
                    i6 = 1;
                }
                if (l78Var != l78.x || layoutE.getHeight() <= f2) {
                    i7 = i5;
                } else {
                    i7 = 1;
                }
                if (i != -1 || i == 0 || layoutE.getLineCount() <= i) {
                    i8 = i5;
                } else {
                    i8 = 1;
                }
                if (i12 > iE || (i8 == 0 && i7 == 0 && i6 == 0)) {
                    i14 = i12;
                    iMax = i13;
                } else {
                    iMax = i13 - i14 == 1 ? i14 : i12;
                }
                cls = cls2;
                textPaint2 = textPaint;
                i10 = i12;
                i11 = i14;
                i9 = i5;
                spannable2 = spannable;
            } else {
                i5 = 0;
            }
            i6 = i5;
            if (l78Var != l78.x) {
                i7 = i5;
            } else {
                i7 = i5;
            }
            if (i != -1) {
                i8 = i5;
            } else {
                i8 = i5;
            }
            if (i12 > iE) {
                i14 = i12;
                iMax = i13;
            } else {
                i14 = i12;
                iMax = i13;
            }
            cls = cls2;
            textPaint2 = textPaint;
            i10 = i12;
            i11 = i14;
            i9 = i5;
            spannable2 = spannable;
        }
    }

    public static float b(Layout layout, float f, l78 l78Var, int i) {
        if (l78Var != l78.y) {
            float lineBottom = layout.getLineBottom(i - 1);
            if (l78Var != l78.z || lineBottom <= f) {
                return lineBottom;
            }
        }
        return f;
    }

    public static int c(Layout layout, int i) {
        return (i == -1 || i == 0) ? layout.getLineCount() : Math.min(i, layout.getLineCount());
    }

    /* JADX WARN: Code duplicated, block: B:4:0x000f */
    public static qv4 d(Spannable spannable, TextPaint textPaint, g14 g14Var, g14 g14Var2, float f, l78 l78Var, float f2, l78 l78Var2) {
        int i;
        String string;
        BoringLayout.Metrics metricsK = k(spannable, textPaint);
        String string2 = g14Var2.getString(2);
        if (string2 == null) {
            i = 1;
        } else if (string2.equals("simple")) {
            i = 0;
        } else if (string2.equals("balanced")) {
            i = 2;
        } else {
            i = 1;
        }
        boolean z = g14Var2.e(4) ? g14Var2.getBoolean(4) : true;
        String string3 = g14Var2.getString(5);
        int i2 = (string3 == null || string3.equals("none")) ? 0 : string3.equals("normal") ? 1 : 2;
        boolean z2 = g14Var2.e(3) ? g14Var2.getBoolean(3) : false;
        int i3 = g14Var2.e(0) ? g14Var2.getInt(0) : -1;
        TextUtils.TruncateAt truncateAt = null;
        if (g14Var2.e(1) && (string = g14Var2.getString(1)) != null) {
            switch (string.hashCode()) {
                case -1074341483:
                    if (string.equals("middle")) {
                        truncateAt = TextUtils.TruncateAt.MIDDLE;
                    }
                    break;
                case 3056464:
                    string.equals("clip");
                    break;
                case 3198432:
                    if (string.equals("head")) {
                        truncateAt = TextUtils.TruncateAt.START;
                    }
                    break;
                case 3552336:
                    if (string.equals("tail")) {
                        truncateAt = TextUtils.TruncateAt.END;
                    }
                    break;
            }
        }
        TextUtils.TruncateAt truncateAt2 = truncateAt;
        String strJ = j(g14Var);
        Layout.Alignment alignmentI = i(g14Var, spannable, strJ);
        int i4 = Build.VERSION.SDK_INT < 26 ? -1 : (strJ == null || !strJ.equals("justified")) ? 0 : 1;
        if (z2) {
            int i5 = i3;
            a(spannable, f, f2, l78Var2, g14Var2.e(6) ? (float) g14Var2.getDouble(6) : Float.NaN, i5, z, i, i2, alignmentI, i4, textPaint);
            i3 = i5;
        }
        int i6 = i4;
        Layout layoutE = e(spannable, metricsK, f, l78Var, z, i, i2, alignmentI, i6, truncateAt2, i3, textPaint);
        qv4 qv4Var = new qv4();
        qv4Var.z = layoutE;
        qv4Var.x = i;
        qv4Var.y = i6;
        return qv4Var;
    }

    public static Layout e(Spannable spannable, BoringLayout.Metrics metrics, float f, l78 l78Var, boolean z, int i, int i2, Layout.Alignment alignment, int i3, TextUtils.TruncateAt truncateAt, int i4, TextPaint textPaint) {
        if (metrics != null && (l78Var == l78.x || metrics.width <= ((float) Math.floor(f)))) {
            BoringLayout boringLayoutMake = BoringLayout.make(spannable, textPaint, l78Var == l78.y ? (int) Math.ceil(f) : metrics.width, alignment, 1.0f, 0.0f, metrics, z);
            boringLayoutMake.getClass();
            return boringLayoutMake;
        }
        int iCeil = (int) Math.ceil(Layout.getDesiredWidth(spannable, textPaint));
        int iOrdinal = l78Var.ordinal();
        if (iOrdinal == 1) {
            iCeil = (int) Math.ceil(f);
        } else if (iOrdinal == 2) {
            iCeil = Math.min(iCeil, (int) Math.floor(f));
        }
        StaticLayout.Builder hyphenationFrequency = StaticLayout.Builder.obtain(spannable, 0, spannable.length(), textPaint, iCeil).setAlignment(alignment).setLineSpacing(0.0f, 1.0f).setIncludePad(z).setBreakStrategy(i).setHyphenationFrequency(i2);
        hyphenationFrequency.getClass();
        if (i4 != -1 && i4 != 0) {
            hyphenationFrequency.setEllipsize(truncateAt).setMaxLines(i4);
        }
        int i5 = Build.VERSION.SDK_INT;
        if (i5 >= 26) {
            gu5.t(hyphenationFrequency, i3);
        }
        if (i5 >= 28) {
            vv3.s(hyphenationFrequency);
        }
        StaticLayout staticLayoutBuild = hyphenationFrequency.build();
        staticLayoutBuild.getClass();
        return staticLayoutBuild;
    }

    public static Layout f(AssetManager assetManager, int i, ReadableMapBuffer readableMapBuffer, ReadableMapBuffer readableMapBuffer2, float f, l78 l78Var, float f2, l78 l78Var2, nu5 nu5Var, x87 x87Var) {
        TextPaint textPaint;
        Spannable spannableH = h(assetManager, i, readableMapBuffer, nu5Var, x87Var);
        if (readableMapBuffer.e(3)) {
            textPaint = ((eu5[]) spannableH.getSpans(0, 0, eu5.class))[0].x;
        } else {
            q87 q87VarL = t73.l(readableMapBuffer.J(4));
            Object obj = a.get();
            if (obj == null) {
                a66.m("Required value was null.");
                return null;
            }
            TextPaint textPaint2 = (TextPaint) obj;
            textPaint2.setTypeface(null);
            textPaint2.setTextSize(12.0f);
            textPaint2.setFakeBoldText(false);
            textPaint2.setTextSkewX(0.0f);
            q(textPaint2, q87VarL, assetManager, i);
            textPaint = textPaint2;
        }
        return (Layout) d(spannableH, textPaint, readableMapBuffer, readableMapBuffer2, f, l78Var, f2, l78Var2).z;
    }

    /* JADX WARN: Code duplicated, block: B:146:0x0349 */
    /* JADX WARN: Code duplicated, block: B:148:0x034f */
    /* JADX WARN: Code duplicated, block: B:149:0x035d */
    /* JADX WARN: Code duplicated, block: B:204:0x04b9 */
    /* JADX WARN: Code duplicated, block: B:210:0x04cb */
    /* JADX WARN: Code duplicated, block: B:247:0x04dd */
    public static Spannable g(AssetManager assetManager, int i, g14 g14Var, nu5 nu5Var, int[] iArr, x87 x87Var) {
        SpannableStringBuilder spannableStringBuilder;
        int i2;
        lm5 lm5Var;
        lm5 lm5Var2;
        Integer num;
        Integer num2;
        List list;
        g14 g14Var2 = g14Var;
        gr5 gr5Var = ak4.c;
        boolean zEnableAndroidTextMeasurementOptimizations = gr5Var.enableAndroidTextMeasurementOptimizations();
        lm5 lm5Var3 = lm5.A;
        mm5 mm5Var = mm5.y;
        xe4 xe4Var = u97.x;
        List<p87> list2 = dr1.x;
        int i3 = 5;
        int i4 = 0;
        if (zEnableAndroidTextMeasurementOptimizations) {
            StringBuilder sb = new StringBuilder();
            ArrayList arrayList = new ArrayList(g14Var2.getCount());
            int count = g14Var2.getCount();
            int i5 = 0;
            while (i5 < count) {
                g14 g14VarJ = g14Var2.J(i5);
                q87 q87VarL = t73.l(g14VarJ.J(i3));
                String string = g14VarJ.getString(i4);
                u97 u97Var = q87VarL.k;
                xe4Var.getClass();
                String strE = xe4.e(string, u97Var);
                sb.append(strE);
                int length = strE.length();
                int i6 = g14VarJ.e(1) ? g14VarJ.getInt(1) : -1;
                boolean z = g14VarJ.e(2) && g14VarJ.getBoolean(2);
                double d = Double.NaN;
                double d2 = g14VarJ.e(3) ? g14VarJ.getDouble(3) : Double.NaN;
                if (g14VarJ.e(4)) {
                    d = g14VarJ.getDouble(4);
                }
                arrayList.add(new l97(q87VarL, length, i6, z, d2, d));
                i5++;
                i4 = 0;
                i3 = 5;
            }
            SpannableString spannableString = new SpannableString(sb);
            Iterator it = arrayList.iterator();
            int i7 = 0;
            int i8 = 0;
            while (it.hasNext()) {
                int i9 = i8 + 1;
                l97 l97Var = (l97) it.next();
                int i10 = l97Var.b;
                int i11 = l97Var.c;
                q87 q87Var = l97Var.a;
                int i12 = i10 + i7;
                int i13 = i7 == 0 ? 18 : 34;
                gr5 gr5Var2 = gr5Var;
                if (l97Var.d) {
                    spannableString.setSpan(new b97((int) Math.ceil(ak4.E((float) l97Var.e)), (int) Math.ceil(ak4.E((float) l97Var.f))), i7, i12, i13);
                    it = it;
                } else {
                    mm5 mm5Var2 = q87Var.q;
                    if (mm5Var2 == null ? q87Var.p == lm5Var3 : mm5Var2 == mm5Var) {
                        if (gr5Var2.enablePreparedTextLayout()) {
                            spannableString.setSpan(new aq5(i8), i7, i12, i13);
                        } else {
                            spannableString.setSpan(new kn5(i11), i7, i12, i13);
                        }
                    }
                    if (q87Var.b) {
                        Integer num3 = q87Var.x;
                        spannableString.setSpan(num3 != null ? new lo5(num3.intValue()) : null, i7, i12, i13);
                    }
                    if (q87Var.e) {
                        Integer num4 = q87Var.y;
                        spannableString.setSpan(num4 != null ? new fn5(num4.intValue()) : null, i7, i12, i13);
                    }
                    if (!Float.isNaN(q87Var.f)) {
                        spannableString.setSpan(new as5(q87Var.f), i7, i12, i13);
                    }
                    if (!Float.isNaN(q87Var.a())) {
                        spannableString.setSpan(new cz0(q87Var.a()), i7, i12, i13);
                    }
                    spannableString.setSpan(new jm5(q87Var.g), i7, i12, i13);
                    if (q87Var.s != -1 || q87Var.t != -1 || q87Var.w != null || q87Var.u != null) {
                        spannableString.setSpan(new iz0(q87Var.s, q87Var.t, q87Var.v, q87Var.w, q87Var.u, assetManager, i), i7, i12, i13);
                    }
                    if (q87Var.l) {
                        spannableString.setSpan(new ou5(q87Var.n, q87Var.o), i7, i12, i13);
                    }
                    if (q87Var.m) {
                        spannableString.setSpan(new nt5(q87Var.n, q87Var.o), i7, i12, i13);
                    }
                    if ((q87Var.z != 0.0f || q87Var.A != 0.0f || q87Var.B != 0.0f) && Color.alpha(q87Var.C) != 0) {
                        spannableString.setSpan(new xl6(q87Var.z, q87Var.A, q87Var.B, q87Var.C), i7, i12, i13);
                    }
                    if (!Float.isNaN(q87Var.a)) {
                        spannableString.setSpan(new dz0(q87Var.a), i7, i12, i13);
                    }
                    if (gr5Var2.enablePreparedTextLayout()) {
                        spannableString.setSpan(new mo5(i8), i7, i12, i13);
                        if (iArr != null) {
                            iArr[i8] = i11;
                        }
                    } else {
                        spannableString.setSpan(new wt5(i11), i7, i12, i13);
                    }
                }
                List list3 = q87Var.r;
                if (!t73.d(list3, list2)) {
                    if (!list2.isEmpty() && x87Var != null) {
                        for (p87 p87Var : list2) {
                            o(p87Var.b);
                            x87Var.a(p87Var.a);
                        }
                    }
                    list2 = list3;
                }
                it = it;
                i8 = i9;
                i7 = i12;
                gr5Var = gr5Var2;
            }
            if (!list2.isEmpty() && x87Var != null) {
                for (p87 p87Var2 : list2) {
                    o(p87Var2.b);
                    x87Var.a(p87Var2.a);
                }
            }
            if (nu5Var != null) {
                nu5Var.onPostProcessSpannable(spannableString);
            }
            return spannableString;
        }
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
        ArrayList arrayList2 = new ArrayList();
        int count2 = g14Var2.getCount();
        int i14 = 0;
        while (i14 < count2) {
            g14 g14VarJ2 = g14Var2.J(i14);
            int length2 = spannableStringBuilder2.length();
            q87 q87VarL2 = t73.l(g14VarJ2.J(5));
            String string2 = g14VarJ2.getString(0);
            u97 u97Var2 = q87VarL2.k;
            xe4Var.getClass();
            spannableStringBuilder2.append((CharSequence) xe4.e(string2, u97Var2));
            int length3 = spannableStringBuilder2.length();
            int i15 = g14VarJ2.e(1) ? g14VarJ2.getInt(1) : -1;
            if (g14VarJ2.e(2) && g14VarJ2.getBoolean(2)) {
                spannableStringBuilder = spannableStringBuilder2;
                i2 = count2;
                lm5Var = lm5Var3;
                arrayList2.add(new gl6(spannableStringBuilder2.length() - 1, spannableStringBuilder2.length(), new b97((int) Math.ceil(ak4.E((float) g14VarJ2.getDouble(3))), (int) Math.ceil(ak4.E((float) g14VarJ2.getDouble(4))))));
            } else {
                spannableStringBuilder = spannableStringBuilder2;
                i2 = count2;
                lm5Var = lm5Var3;
                if (length3 >= length2) {
                    mm5 mm5Var3 = q87VarL2.q;
                    if (mm5Var3 != null) {
                        lm5Var2 = lm5Var;
                        if (mm5Var3 == mm5Var) {
                            if (gr5Var.enablePreparedTextLayout()) {
                                arrayList2.add(new gl6(length2, length3, new aq5(i14)));
                            } else {
                                arrayList2.add(new gl6(length2, length3, new kn5(i15)));
                            }
                        }
                    } else {
                        lm5Var2 = lm5Var;
                        if (q87VarL2.p == lm5Var2) {
                            if (gr5Var.enablePreparedTextLayout()) {
                                arrayList2.add(new gl6(length2, length3, new aq5(i14)));
                            } else {
                                arrayList2.add(new gl6(length2, length3, new kn5(i15)));
                            }
                        }
                    }
                    if (q87VarL2.b && (num2 = q87VarL2.x) != null) {
                        arrayList2.add(new gl6(length2, length3, new lo5(num2.intValue())));
                    }
                    if (q87VarL2.e && (num = q87VarL2.y) != null) {
                        arrayList2.add(new gl6(length2, length3, new fn5(num.intValue())));
                    }
                    if (!Float.isNaN(q87VarL2.f)) {
                        arrayList2.add(new gl6(length2, length3, new as5(q87VarL2.f)));
                    }
                    if (!Float.isNaN(q87VarL2.a())) {
                        arrayList2.add(new gl6(length2, length3, new cz0(q87VarL2.a())));
                    }
                    arrayList2.add(new gl6(length2, length3, new jm5(q87VarL2.g)));
                    if (q87VarL2.s != -1 || q87VarL2.t != -1 || q87VarL2.w != null || q87VarL2.u != null) {
                        arrayList2.add(new gl6(length2, length3, new iz0(q87VarL2.s, q87VarL2.t, q87VarL2.v, q87VarL2.w, q87VarL2.u, assetManager, i)));
                    }
                    if (q87VarL2.l) {
                        arrayList2.add(new gl6(length2, length3, new ou5(q87VarL2.n, q87VarL2.o)));
                    }
                    if (q87VarL2.m) {
                        arrayList2.add(new gl6(length2, length3, new nt5(q87VarL2.n, q87VarL2.o)));
                    }
                    if ((q87VarL2.z != 0.0f || q87VarL2.A != 0.0f || q87VarL2.B != 0.0f) && Color.alpha(q87VarL2.C) != 0) {
                        arrayList2.add(new gl6(length2, length3, new xl6(q87VarL2.z, q87VarL2.A, q87VarL2.B, q87VarL2.C)));
                    }
                    if (!Float.isNaN(q87VarL2.a)) {
                        arrayList2.add(new gl6(length2, length3, new dz0(q87VarL2.a)));
                    }
                    if (gr5Var.enablePreparedTextLayout()) {
                        arrayList2.add(new gl6(length2, length3, new mo5(i14)));
                        if (iArr != null) {
                            iArr[i14] = i15;
                        }
                    } else {
                        arrayList2.add(new gl6(length2, length3, new wt5(i15)));
                    }
                }
                list = q87VarL2.r;
                if (t73.d(list, list2)) {
                    if (!list2.isEmpty() && x87Var != null) {
                        for (p87 p87Var3 : list2) {
                            o(p87Var3.b);
                            x87Var.a(p87Var3.a);
                        }
                    }
                    list2 = list;
                }
                i14++;
                g14Var2 = g14Var;
                spannableStringBuilder2 = spannableStringBuilder;
                count2 = i2;
                lm5Var3 = lm5Var2;
            }
            lm5Var2 = lm5Var;
            list = q87VarL2.r;
            if (t73.d(list, list2)) {
                if (!list2.isEmpty()) {
                    while (r1.hasNext()) {
                        o(p87Var3.b);
                        x87Var.a(p87Var3.a);
                    }
                }
                list2 = list;
            }
            i14++;
            g14Var2 = g14Var;
            spannableStringBuilder2 = spannableStringBuilder;
            count2 = i2;
            lm5Var3 = lm5Var2;
        }
        SpannableStringBuilder spannableStringBuilder3 = spannableStringBuilder2;
        if (!list2.isEmpty() && x87Var != null) {
            for (p87 p87Var4 : list2) {
                o(p87Var4.b);
                x87Var.a(p87Var4.a);
            }
        }
        int size = arrayList2.size();
        for (int i16 = 0; i16 < size; i16++) {
            gl6 gl6Var = (gl6) arrayList2.get((arrayList2.size() - i16) - 1);
            int i17 = gl6Var.a;
            if (i16 < 0) {
                a66.m("Check failed.");
                return null;
            }
            int i18 = i17 == 0 ? 18 : 34;
            int i19 = 255 - i16;
            if (i19 < 0) {
                g12.s("SetSpanOperation", "Text tree size exceeded the limit, styling may become unpredictable");
            }
            spannableStringBuilder3.setSpan(gl6Var.c, i17, gl6Var.b, (i18 & (-16711681)) | ((Math.max(i19, 0) << 16) & 16711680));
        }
        if (nu5Var != null) {
            nu5Var.onPostProcessSpannable(spannableStringBuilder3);
        }
        return spannableStringBuilder3;
    }

    public static Spannable h(AssetManager assetManager, int i, g14 g14Var, nu5 nu5Var, x87 x87Var) {
        g14Var.getClass();
        if (!g14Var.e(3)) {
            return g(assetManager, i, g14Var.J(2), nu5Var, null, x87Var);
        }
        Object obj = b.get(Integer.valueOf(g14Var.getInt(3)));
        if (obj != null) {
            return (Spannable) obj;
        }
        a66.m("Required value was null.");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0044 */
    /* JADX WARN: Code duplicated, block: B:26:0x0047 */
    public static Layout.Alignment i(g14 g14Var, Spannable spannable, String str) {
        boolean z = l(g14Var) != TextDirectionHeuristics.FIRSTSTRONG_LTR.isRtl(spannable, 0, spannable.length());
        Layout.Alignment alignment = z ? Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL;
        if (str != null) {
            int iHashCode = str.hashCode();
            if (iHashCode != -1364013995) {
                if (iHashCode != 100571) {
                    return z ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_OPPOSITE;
                }
                if (z) {
                }
            }
            if (str.equals("center")) {
                return Layout.Alignment.ALIGN_CENTER;
            }
        }
        return alignment;
    }

    public static String j(g14 g14Var) {
        if (!g14Var.e(2)) {
            return null;
        }
        g14 g14VarJ = g14Var.J(2);
        if (g14VarJ.getCount() == 0) {
            return null;
        }
        g14 g14VarJ2 = g14VarJ.J(0).J(5);
        if (g14VarJ2.e(12)) {
            return g14VarJ2.getString(12);
        }
        return null;
    }

    public static BoringLayout.Metrics k(Spannable spannable, TextPaint textPaint) {
        BoringLayout.Metrics metricsIsBoring;
        if (Build.VERSION.SDK_INT < 33) {
            metricsIsBoring = BoringLayout.isBoring(spannable, textPaint);
        } else {
            TextDirectionHeuristic textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_LTR;
            metricsIsBoring = BoringLayout.isBoring(spannable, textPaint, TextDirectionHeuristics.FIRSTSTRONG_LTR, true, null);
        }
        if (metricsIsBoring == null || metricsIsBoring.width < 0) {
            return null;
        }
        return metricsIsBoring;
    }

    public static boolean l(g14 g14Var) {
        String string;
        g14Var.getClass();
        if (g14Var.e(2)) {
            g14 g14VarJ = g14Var.J(2);
            if (g14VarJ.getCount() != 0) {
                g14 g14VarJ2 = g14VarJ.J(0).J(5);
                if (g14VarJ2.e(23) && (string = g14VarJ2.getString(23)) != null) {
                    int iHashCode = string.hashCode();
                    if (iHashCode != -1038130864) {
                        if (iHashCode != 107498) {
                            if (iHashCode == 113258 && string.equals("rtl")) {
                                return true;
                            }
                        } else if (string.equals("ltr")) {
                            return false;
                        }
                        g12.s("ReactNative", "Invalid layoutDirection: ".concat(string));
                    } else if (!string.equals("undefined")) {
                        g12.s("ReactNative", "Invalid layoutDirection: ".concat(string));
                    }
                }
            }
        }
        return false;
    }

    public static JavaOnlyArray m(JSONArray jSONArray) throws JSONException {
        JavaOnlyArray javaOnlyArray = new JavaOnlyArray();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            Object obj = jSONArray.get(i);
            obj.getClass();
            if (obj.equals(JSONObject.NULL)) {
                javaOnlyArray.pushNull();
            } else if (obj instanceof Boolean) {
                javaOnlyArray.pushBoolean(((Boolean) obj).booleanValue());
            } else if (obj instanceof Number) {
                javaOnlyArray.pushDouble(((Number) obj).doubleValue());
            } else if (obj instanceof String) {
                javaOnlyArray.pushString((String) obj);
            } else if (obj instanceof JSONObject) {
                javaOnlyArray.pushMap(n((JSONObject) obj));
            } else if (obj instanceof JSONArray) {
                javaOnlyArray.pushArray(m((JSONArray) obj));
            } else {
                g12.s("ReactNative", "Unsupported text effect prop type: ".concat(obj.getClass().getName()));
            }
        }
        return javaOnlyArray;
    }

    public static JavaOnlyMap n(JSONObject jSONObject) throws JSONException {
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            next.getClass();
            Object obj = jSONObject.get(next);
            obj.getClass();
            if (obj.equals(JSONObject.NULL)) {
                javaOnlyMap.putNull(next);
            } else if (obj instanceof Boolean) {
                javaOnlyMap.putBoolean(next, ((Boolean) obj).booleanValue());
            } else if (obj instanceof Number) {
                javaOnlyMap.putDouble(next, ((Number) obj).doubleValue());
            } else if (obj instanceof String) {
                javaOnlyMap.putString(next, (String) obj);
            } else if (obj instanceof JSONObject) {
                javaOnlyMap.putMap(next, n((JSONObject) obj));
            } else if (obj instanceof JSONArray) {
                javaOnlyMap.putArray(next, m((JSONArray) obj));
            } else {
                g12.s("ReactNative", "Unsupported text effect prop type for key " + next + ": " + obj.getClass().getName());
            }
        }
        return javaOnlyMap;
    }

    public static JavaOnlyMap o(String str) {
        if (str == null) {
            return null;
        }
        try {
            return n(new JSONObject(str));
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x006f */
    public static int p(Layout layout, Spanned spanned, int i, int i2, float f, k97 k97Var) {
        int iNextSpanTransition = spanned.nextSpanTransition(i2, spanned.length(), b97.class);
        b97[] b97VarArr = (b97[]) spanned.getSpans(i2, iNextSpanTransition, b97.class);
        if (b97VarArr.length == 0) {
            k97Var.a = false;
            return iNextSpanTransition;
        }
        sn2.a(b97VarArr.length == 1);
        b97 b97Var = b97VarArr[0];
        int spanStart = spanned.getSpanStart(b97Var);
        int lineForOffset = layout.getLineForOffset(spanStart);
        boolean z = layout.getEllipsisCount(lineForOffset) > 0;
        if (lineForOffset > i) {
            k97Var.b = Float.NaN;
            k97Var.c = Float.NaN;
        } else {
            if (z) {
                if (spanStart >= layout.getEllipsisStart(lineForOffset) + layout.getLineStart(lineForOffset)) {
                    k97Var.b = Float.NaN;
                    k97Var.c = Float.NaN;
                }
            }
            float f2 = b97Var.x;
            float f3 = b97Var.y;
            boolean zIsRtlCharAt = layout.isRtlCharAt(spanStart);
            float primaryHorizontal = (layout.getParagraphDirection(lineForOffset) == -1) == zIsRtlCharAt ? layout.getPrimaryHorizontal(spanStart) : layout.getSecondaryHorizontal(spanStart);
            if (zIsRtlCharAt) {
                primaryHorizontal -= f2;
            }
            k97Var.b = layout.getLineBaseline(lineForOffset) - f3;
            k97Var.c = primaryHorizontal;
        }
        k97Var.b += f;
        k97Var.a = true;
        k97Var.d = b97Var.x;
        k97Var.e = b97Var.y;
        return iNextSpanTransition;
    }

    public static void q(TextPaint textPaint, q87 q87Var, AssetManager assetManager, int i) {
        int i2 = q87Var.g;
        if (i2 != -1) {
            textPaint.setTextSize(i2);
        }
        int i3 = q87Var.s;
        if (i3 == -1 && q87Var.t == -1 && q87Var.w == null && q87Var.u == null) {
            Typeface typefaceC = yh7.c(null, i);
            if (typefaceC != null) {
                textPaint.setTypeface(typefaceC);
            }
        } else {
            Typeface typefaceD = yh7.d(null, i3, q87Var.t, q87Var.u, assetManager);
            textPaint.setTypeface(yh7.c(typefaceD, i));
            int i4 = q87Var.s;
            if (i4 != -1 && i4 != typefaceD.getStyle()) {
                int i5 = (~typefaceD.getStyle()) & q87Var.s;
                textPaint.setFakeBoldText((i5 & 1) != 0);
                textPaint.setTextSkewX((i5 & 2) != 0 ? -0.25f : 0.0f);
            }
        }
        String str = q87Var.w;
        if (Build.VERSION.SDK_INT < 26) {
            return;
        }
        try {
            gu5.o(textPaint, str);
        } catch (IllegalArgumentException e) {
            gu5.n(textPaint);
            g12.t("ReactNative", "Invalid fontVariationSettings: " + str, e);
        }
    }
}
