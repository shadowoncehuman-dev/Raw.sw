package defpackage;

import android.R;
import android.app.AppOpsManager;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Color;
import android.icu.util.ULocale;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.view.WindowInsetsController;
import com.facebook.react.bridge.CatalystInstance;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import expo.modules.adapters.react.NativeModulesProxy;
import java.io.File;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class ak4 {
    public static bk4 a;
    public static final qf1 b = new qf1();
    public static final gr5 c = new gr5();
    public static int d;

    public static final float A(float f) {
        if (Float.isNaN(f)) {
            return Float.NaN;
        }
        return f / sn2.n().density;
    }

    public static final long B(double d2, bo1 bo1Var) {
        double dF = qx4.f(d2, bo1Var, bo1.NANOSECONDS);
        if (Double.isNaN(dF)) {
            p70.s("Duration value cannot be NaN.");
            return 0L;
        }
        long jL = vl8.L(dF);
        return (-4611686018426999999L > jL || jL >= 4611686018427000000L) ? j(vl8.L(qx4.f(d2, bo1Var, bo1.MILLISECONDS))) : k(jL);
    }

    public static final long C(int i, bo1 bo1Var) {
        if (bo1Var.compareTo(bo1.SECONDS) > 0) {
            return D(i, bo1Var);
        }
        return k(TimeUnit.NANOSECONDS.convert(i, bo1Var.x));
    }

    public static final long D(long j, bo1 bo1Var) {
        TimeUnit timeUnit = bo1Var.x;
        TimeUnit timeUnit2 = TimeUnit.NANOSECONDS;
        long jConvert = timeUnit.convert(4611686018426999999L, timeUnit2);
        return ((-jConvert) > j || j > jConvert) ? i(j93.j(TimeUnit.MILLISECONDS.convert(j, timeUnit), -4611686018427387903L, 4611686018427387903L)) : k(timeUnit2.convert(j, timeUnit));
    }

    public static final float E(float f) {
        if (Float.isNaN(f)) {
            return Float.NaN;
        }
        return TypedValue.applyDimension(1, f, sn2.n());
    }

    public static final float F(float f, float f2) {
        if (Float.isNaN(f)) {
            return Float.NaN;
        }
        DisplayMetrics displayMetricsN = sn2.n();
        float fApplyDimension = TypedValue.applyDimension(2, f, displayMetricsN);
        return f2 >= 1.0f ? Math.min(fApplyDimension, f * displayMetricsN.density * f2) : fApplyDimension;
    }

    public static boolean G(int i, Context context, String str) {
        l11 l11VarA = m68.a(context);
        l11VarA.getClass();
        try {
            AppOpsManager appOpsManager = (AppOpsManager) l11VarA.a.getSystemService("appops");
            if (appOpsManager == null) {
                throw new NullPointerException("context.getSystemService(Context.APP_OPS_SERVICE) is null");
            }
            appOpsManager.checkPackage(i, str);
            return true;
        } catch (SecurityException unused) {
            return false;
        }
    }

    public static String a(String str, String[] strArr) {
        while (Arrays.asList(strArr).indexOf(str) <= -1) {
            int iLastIndexOf = str.lastIndexOf("-");
            if (iLastIndexOf < 0) {
                return "";
            }
            if (iLastIndexOf >= 2 && str.charAt(iLastIndexOf - 2) == '-') {
                iLastIndexOf -= 2;
            }
            str = str.substring(0, iLastIndexOf);
        }
        return str;
    }

    public static final String b(Method method) {
        StringBuilder sb = new StringBuilder();
        sb.append(method.getName());
        Class<?>[] parameterTypes = method.getParameterTypes();
        parameterTypes.getClass();
        sb.append(zk.k0(parameterTypes, "", "(", ")", di3.V, 24));
        Class<?> returnType = method.getReturnType();
        returnType.getClass();
        sb.append(by5.b(returnType));
        return sb.toString();
    }

    public static final long c(String str) {
        bo1 bo1Var;
        char cCharAt;
        int length = str.length();
        if (length == 0) {
            p70.s("The string is empty");
            return 0L;
        }
        int i = yn1.A;
        char cCharAt2 = str.charAt(0);
        int i2 = (cCharAt2 == '+' || cCharAt2 == '-') ? 1 : 0;
        boolean z = i2 > 0 && m17.F0(str, '-');
        if (length <= i2) {
            p70.s("No components");
            return 0L;
        }
        if (str.charAt(i2) != 'P') {
            a66.i();
            return 0L;
        }
        int i3 = i2 + 1;
        if (i3 == length) {
            a66.i();
            return 0L;
        }
        bo1 bo1Var2 = null;
        long jG = 0;
        boolean z2 = false;
        while (i3 < length) {
            if (str.charAt(i3) != 'T') {
                int i4 = i3;
                while (i4 < str.length() && (('0' <= (cCharAt = str.charAt(i4)) && cCharAt < ':') || m17.k0("+-.", cCharAt))) {
                    i4++;
                }
                String strSubstring = str.substring(i3, i4);
                if (strSubstring.length() == 0) {
                    a66.i();
                    return 0L;
                }
                int length2 = strSubstring.length() + i3;
                if (length2 < 0 || length2 >= str.length()) {
                    p70.s("Missing unit for value ".concat(strSubstring));
                    return 0L;
                }
                char cCharAt3 = str.charAt(length2);
                int i5 = length2 + 1;
                bo1 bo1Var3 = bo1.SECONDS;
                if (z2) {
                    if (cCharAt3 == 'H') {
                        bo1Var = bo1.HOURS;
                    } else if (cCharAt3 == 'M') {
                        bo1Var = bo1.MINUTES;
                    } else {
                        if (cCharAt3 != 'S') {
                            throw new IllegalArgumentException("Invalid duration ISO time unit: " + cCharAt3);
                        }
                        bo1Var = bo1Var3;
                    }
                } else {
                    if (cCharAt3 != 'D') {
                        throw new IllegalArgumentException("Invalid or unsupported duration ISO non-time unit: " + cCharAt3);
                    }
                    bo1Var = bo1.DAYS;
                }
                if (bo1Var2 != null && bo1Var2.compareTo(bo1Var) <= 0) {
                    p70.s("Unexpected order of duration components");
                    return 0L;
                }
                int iP0 = m17.p0(strSubstring, '.', 0, 6);
                jG = (bo1Var != bo1Var3 || iP0 <= 0) ? yn1.g(jG, D(v(strSubstring), bo1Var)) : yn1.g(yn1.g(jG, D(v(strSubstring.substring(0, iP0)), bo1Var)), B(Double.parseDouble(strSubstring.substring(iP0)), bo1Var));
                bo1Var2 = bo1Var;
                i3 = i5;
            } else {
                if (z2 || (i3 = i3 + 1) == length) {
                    a66.i();
                    return 0L;
                }
                z2 = true;
            }
        }
        return z ? yn1.k(jG) : jG;
    }

    public static final void d(Resources.Theme theme, View view, TypedValue typedValue) {
        int i = (!theme.resolveAttribute(R.attr.windowLightStatusBar, typedValue, true) || typedValue.data == 0) ? 0 : 8;
        if (theme.resolveAttribute(R.attr.windowLightNavigationBar, typedValue, true) && typedValue.data != 0) {
            i |= 16;
        }
        WindowInsetsController windowInsetsController = view.getWindowInsetsController();
        windowInsetsController.getClass();
        windowInsetsController.setSystemBarsAppearance(i, 24);
    }

    public static ba5 e(String[] strArr) {
        ba5 ba5Var = new ba5(20);
        for (String str : strArr) {
            uv3 uv3VarH = qx4.h(str);
            ULocale[] availableLocales = ULocale.getAvailableLocales();
            uv3VarH.a();
            ULocale.Builder builder = new ULocale.Builder();
            builder.setLocale(uv3VarH.a);
            builder.clearExtensions();
            boolean[] zArr = new boolean[1];
            ULocale uLocaleAcceptLanguage = ULocale.acceptLanguage(new ULocale[]{builder.build()}, availableLocales, zArr);
            if (zArr[0] || uLocaleAcceptLanguage == null) {
                uLocaleAcceptLanguage = null;
            }
            if (uLocaleAcceptLanguage != null) {
                ba5Var.x = new uv3(uLocaleAcceptLanguage);
                ba5Var.y = uv3VarH.b();
                return ba5Var;
            }
        }
        ba5Var.x = new uv3(ULocale.getDefault(ULocale.Category.FORMAT));
        return ba5Var;
    }

    public static String[] f(String[] strArr) {
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            uv3 uv3VarH = qx4.h(str);
            ULocale[] availableLocales = ULocale.getAvailableLocales();
            uv3VarH.a();
            ULocale.Builder builder = new ULocale.Builder();
            builder.setLocale(uv3VarH.a);
            builder.clearExtensions();
            ULocale[] uLocaleArr = {builder.build()};
            boolean[] zArr = new boolean[1];
            ULocale uLocaleAcceptLanguage = ULocale.acceptLanguage(uLocaleArr, availableLocales, zArr);
            if (zArr[0] || uLocaleAcceptLanguage == null) {
                uLocaleAcceptLanguage = null;
            }
            if (uLocaleAcceptLanguage != null) {
                arrayList.add(str);
            }
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    public static final void g(int i, int i2) {
        if (i <= 0 || i2 <= 0) {
            p70.q(i != i2 ? dr0.f(i, "Both size ", i2, " and step ", " must be greater than zero.") : bv0.g("size ", i, " must be greater than zero."));
        }
    }

    public static final long i(long j) {
        long j2 = (j << 1) + 1;
        int i = yn1.A;
        int i2 = zn1.a;
        return j2;
    }

    public static final long j(long j) {
        return (-4611686018426L > j || j >= 4611686018427L) ? i(j93.j(j, -4611686018427387903L, 4611686018427387903L)) : k(j * 1000000);
    }

    public static final long k(long j) {
        long j2 = j << 1;
        int i = yn1.A;
        int i2 = zn1.a;
        return j2;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0022 */
    /* JADX WARN: Code duplicated, block: B:19:0x002e */
    /* JADX WARN: Code duplicated, block: B:20:0x0030 */
    /* JADX WARN: Code duplicated, block: B:21:0x003a */
    /* JADX WARN: Code duplicated, block: B:24:0x0047 */
    /* JADX WARN: Code duplicated, block: B:27:0x0053 */
    /* JADX WARN: Code duplicated, block: B:30:0x0065 */
    /* JADX WARN: Code duplicated, block: B:45:0x0090 */
    /* JADX WARN: Code duplicated, block: B:51:0x008d */
    /* JADX WARN: Code duplicated, block: B:52:0x0078 */
    /* JADX WARN: Code duplicated, block: B:55:0x0071 */
    public static final List l(d66 d66Var, int i, int i2) {
        LinkedHashMap linkedHashMap;
        TreeMap treeMap;
        Pair pair;
        Iterator it;
        boolean z;
        int iIntValue;
        TreeMap treeMap2;
        d66Var.getClass();
        if (i == i2) {
            return dr1.x;
        }
        boolean z2 = i2 > i;
        ArrayList arrayList = new ArrayList();
        do {
            if (!z2) {
                if (i <= i2) {
                    return arrayList;
                }
                linkedHashMap = (LinkedHashMap) d66Var.x;
                if (z2) {
                    treeMap2 = (TreeMap) linkedHashMap.get(Integer.valueOf(i));
                    if (treeMap2 == null) {
                        pair = null;
                    } else {
                        pair = new Pair(treeMap2, treeMap2.descendingKeySet());
                    }
                } else {
                    treeMap = (TreeMap) linkedHashMap.get(Integer.valueOf(i));
                    if (treeMap == null) {
                        pair = null;
                    } else {
                        pair = new Pair(treeMap, treeMap.keySet());
                    }
                }
                if (pair == null) {
                    Map map = (Map) pair.x;
                    it = ((Iterable) pair.y).iterator();
                    while (true) {
                        if (it.hasNext()) {
                            z = false;
                            break;
                            break;
                        }
                        iIntValue = ((Number) it.next()).intValue();
                        if (!z2) {
                            if (i + 1 <= iIntValue) {
                                continue;
                            }
                        } else if (i2 <= iIntValue) {
                            continue;
                        }
                    }
                } else {
                    break;
                    break;
                }
            } else {
                if (i >= i2) {
                    return arrayList;
                }
                linkedHashMap = (LinkedHashMap) d66Var.x;
                if (z2) {
                    treeMap2 = (TreeMap) linkedHashMap.get(Integer.valueOf(i));
                    if (treeMap2 == null) {
                        pair = null;
                    } else {
                        pair = new Pair(treeMap2, treeMap2.descendingKeySet());
                    }
                } else {
                    treeMap = (TreeMap) linkedHashMap.get(Integer.valueOf(i));
                    if (treeMap == null) {
                        pair = null;
                    } else {
                        pair = new Pair(treeMap, treeMap.keySet());
                    }
                }
                if (pair == null) {
                    Map map2 = (Map) pair.x;
                    it = ((Iterable) pair.y).iterator();
                    while (true) {
                        if (it.hasNext()) {
                            z = false;
                            break;
                        }
                        iIntValue = ((Number) it.next()).intValue();
                        if (!z2) {
                            if (i2 <= iIntValue && iIntValue < i) {
                                Object obj = map2.get(Integer.valueOf(iIntValue));
                                obj.getClass();
                                arrayList.add(obj);
                                z = true;
                                i = iIntValue;
                                break;
                                break;
                            }
                        } else if (i + 1 <= iIntValue && iIntValue <= i2) {
                            Object obj2 = map2.get(Integer.valueOf(iIntValue));
                            obj2.getClass();
                            arrayList.add(obj2);
                            z = true;
                            i = iIntValue;
                            break;
                        }
                    }
                } else {
                    break;
                }
            }
        } while (z);
        return null;
    }

    public static String[] m() {
        ArrayList arrayList = new ArrayList();
        for (Locale locale : Locale.getAvailableLocales()) {
            arrayList.add(locale.toLanguageTag());
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    /* JADX WARN: Code duplicated, block: B:55:0x00f6 */
    /* JADX WARN: Code duplicated, block: B:61:0x0104 */
    /* JADX WARN: Code duplicated, block: B:65:? */
    public static dz5 n(jg5 jg5Var, boolean z, boolean z2, Boolean bool, boolean z3, pm4 pm4Var, td4 td4Var) {
        hg3 hg3Var;
        dz5 dz5Var;
        hg5 hg5Var;
        je5 je5Var;
        jg5Var.getClass();
        dt6 dt6Var = (dt6) jg5Var.d;
        td4Var.getClass();
        je5 je5Var2 = je5.z;
        if (z) {
            if (bool == null) {
                throw new IllegalStateException(("isConst should not be null for property (container=" + jg5Var + ')').toString());
            }
            if (jg5Var instanceof hg5) {
                hg5 hg5Var2 = (hg5) jg5Var;
                if (hg5Var2.h == je5Var2) {
                    return x78.k(pm4Var, hg5Var2.g.d(vi4.e("DefaultImpls")), td4Var);
                }
            }
            if (bool.booleanValue() && (jg5Var instanceof ig5)) {
                hg3 hg3Var2 = dt6Var instanceof hg3 ? (hg3) dt6Var : null;
                tf3 tf3Var = hg3Var2 != null ? hg3Var2.y : null;
                if (tf3Var != null) {
                    String strD = tf3Var.d();
                    strD.getClass();
                    String strReplace = strD.replace('/', '.');
                    strReplace.getClass();
                    nf2 nf2Var = new nf2(strReplace);
                    nf2 nf2VarB = nf2Var.b();
                    vi4 vi4VarF = nf2Var.a.f();
                    nf2 nf2Var2 = nf2.c;
                    of2 of2Var = oc8.E(vi4VarF).a;
                    of2Var.c();
                    String strE0 = u17.e0(of2Var.a, '.', '$');
                    if (!nf2VarB.a.c()) {
                        strE0 = nf2VarB + '.' + strE0;
                    }
                    no2 no2VarN = pm4Var.n(strE0);
                    if (no2VarN != null) {
                        return (dz5) no2VarN.x;
                    }
                    return null;
                }
            }
        }
        if (z2 && (jg5Var instanceof hg5)) {
            hg5 hg5Var3 = (hg5) jg5Var;
            if (hg5Var3.h == je5.C && (hg5Var = hg5Var3.f) != null && ((je5Var = hg5Var.h) == je5.y || je5Var == je5.A || (z3 && (je5Var == je5Var2 || je5Var == je5.B)))) {
                dt6 dt6Var2 = (dt6) ((jg5) hg5Var).d;
                on3 on3Var = dt6Var2 instanceof on3 ? (on3) dt6Var2 : null;
                if (on3Var != null) {
                    return on3Var.x;
                }
            } else if (jg5Var instanceof ig5) {
                hg3Var = (hg3) dt6Var;
                dz5Var = hg3Var.z;
                if (dz5Var == null) {
                    return x78.k(pm4Var, hg3Var.a(), td4Var);
                }
                return dz5Var;
            }
        } else if ((jg5Var instanceof ig5) && (dt6Var instanceof hg3)) {
            hg3Var = (hg3) dt6Var;
            dz5Var = hg3Var.z;
            if (dz5Var == null) {
                return x78.k(pm4Var, hg3Var.a(), td4Var);
            }
            return dz5Var;
        }
        return null;
    }

    public static final NativeModulesProxy o(ReactContext reactContext) {
        NativeModule nativeModule;
        Object next;
        if (reactContext.isBridgeless()) {
            Collection<NativeModule> nativeModules = ((z97) reactContext).a.getNativeModules();
            if (nativeModules != null) {
                Iterator<T> it = nativeModules.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!(((NativeModule) next) instanceof NativeModulesProxy));
                nativeModule = (NativeModule) next;
            } else {
                nativeModule = null;
            }
            if (nativeModule instanceof NativeModulesProxy) {
                return (NativeModulesProxy) nativeModule;
            }
        } else {
            CatalystInstance catalystInstance = reactContext.getCatalystInstance();
            NativeModule nativeModule2 = catalystInstance != null ? catalystInstance.getNativeModule("NativeUnimoduleProxy") : null;
            if (nativeModule2 instanceof NativeModulesProxy) {
                return (NativeModulesProxy) nativeModule2;
            }
        }
        return null;
    }

    public static int p(int i) {
        if (i == 1) {
            return 0;
        }
        if (i == 2) {
            return 1;
        }
        if (i == 4) {
            return 2;
        }
        if (i == 8) {
            return 3;
        }
        if (i == 16) {
            return 4;
        }
        if (i == 32) {
            return 5;
        }
        if (i == 64) {
            return 6;
        }
        if (i == 128) {
            return 7;
        }
        if (i == 256) {
            return 8;
        }
        if (i == 512) {
            return 9;
        }
        p70.s(pa3.g(i, "type needs to be >= FIRST and <= LAST, type="));
        return 0;
    }

    public static void q(bk4 bk4Var) {
        boolean z;
        synchronized (ak4.class) {
            z = a != null;
        }
        if (z) {
            return;
        }
        synchronized (ak4.class) {
            try {
                if (a != null) {
                    throw new IllegalStateException("Cannot re-initialize NativeLoader.");
                }
                a = bk4Var;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static boolean r(Context context, int i) {
        if (G(i, context, "com.google.android.gms")) {
            try {
                PackageInfo packageInfo = context.getPackageManager().getPackageInfo("com.google.android.gms", 64);
                ep2 ep2VarB = ep2.b(context);
                ep2VarB.getClass();
                if (packageInfo != null) {
                    if (!ep2.e(packageInfo, false)) {
                        if (ep2.e(packageInfo, true)) {
                            if (!bp2.a((Context) ep2VarB.x)) {
                                Log.w("GoogleSignatureVerifier", "Test-keys aren't accepted on this build.");
                            }
                        }
                    }
                    return true;
                }
                return false;
            } catch (PackageManager.NameNotFoundException unused) {
                if (Log.isLoggable("UidVerifier", 3)) {
                    Log.d("UidVerifier", "Package manager can't find google play services package, defaulting to false");
                }
            }
        }
        return false;
    }

    public static final boolean s(h41 h41Var, int i, int i2) {
        h41Var.getClass();
        if (i > i2 && h41Var.l) {
            return false;
        }
        Set set = h41Var.m;
        return h41Var.k && (set == null || !set.contains(Integer.valueOf(i)));
    }

    public static boolean t(String str) {
        bk4 bk4Var;
        synchronized (ak4.class) {
            bk4Var = a;
            if (bk4Var == null) {
                throw new IllegalStateException("NativeLoader has not been initialized.  To use standard native library loading, call NativeLoader.init(new SystemDelegate()).");
            }
        }
        return bk4Var.b(str);
    }

    public static String[] u(String[] strArr) {
        ArrayList arrayList = new ArrayList();
        String[] strArrM = m();
        for (String str : strArr) {
            uv3 uv3VarH = qx4.h(str);
            uv3VarH.a();
            ULocale.Builder builder = new ULocale.Builder();
            builder.setLocale(uv3VarH.a);
            builder.clearExtensions();
            String strA = a(builder.build().toLanguageTag(), strArrM);
            if (strA != null && !strA.isEmpty()) {
                arrayList.add(str);
            }
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    public static final long v(String str) {
        char cCharAt;
        int length = str.length();
        int i = (length <= 0 || !m17.k0("+-", str.charAt(0))) ? 0 : 1;
        if (length - i > 16) {
            int i2 = i;
            while (true) {
                if (i >= length) {
                    if (length - i2 <= 16) {
                        break;
                    }
                    return str.charAt(0) == '-' ? Long.MIN_VALUE : Long.MAX_VALUE;
                }
                char cCharAt2 = str.charAt(i);
                if (cCharAt2 == '0') {
                    if (i2 == i) {
                        i2++;
                    }
                } else if ('1' > cCharAt2 || cCharAt2 >= ':') {
                    break;
                }
                i++;
            }
        }
        return (!u17.h0(str, "+", false) || length <= 1 || '0' > (cCharAt = str.charAt(1)) || cCharAt >= ':') ? Long.parseLong(str) : Long.parseLong(m17.l0(1, str));
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static aw w(ReadableMap readableMap, String str) {
        String string;
        if (!readableMap.hasKey(str) || readableMap.getType(str) != ReadableType.String || (string = readableMap.getString(str)) == null) {
            return null;
        }
        switch (string.hashCode()) {
            case -934531685:
                if (string.equals("repeat")) {
                    return aw.x;
                }
                return null;
            case -724648153:
                if (string.equals("no-repeat")) {
                    return aw.A;
                }
                return null;
            case 108704142:
                if (string.equals("round")) {
                    return aw.z;
                }
                return null;
            case 109637894:
                if (string.equals("space")) {
                    return aw.y;
                }
                return null;
            default:
                return null;
        }
    }

    public static ib3 x(mi7 mi7Var, boolean z, vp3 vp3Var, int i) {
        boolean z2 = (i & 1) != 0 ? false : z;
        boolean z3 = (i & 2) == 0;
        if ((i & 4) != 0) {
            vp3Var = null;
        }
        return new ib3(mi7Var, z3, z2, vp3Var != null ? ml6.O(vp3Var) : null, 34);
    }

    public static final r42 y(File file) {
        int length;
        List list;
        int iP0;
        String path = file.getPath();
        path.getClass();
        char c2 = File.separatorChar;
        int iP1 = m17.p0(path, c2, 0, 4);
        if (iP1 == 0) {
            if (path.length() <= 1 || path.charAt(1) != c2 || (iP0 = m17.p0(path, c2, 2, 4)) < 0) {
                length = 1;
            } else {
                int iP2 = m17.p0(path, c2, iP0 + 1, 4);
                length = iP2 >= 0 ? iP2 + 1 : path.length();
            }
        } else if (iP1 <= 0 || path.charAt(iP1 - 1) != ':') {
            length = (iP1 == -1 && m17.n0(path, ':')) ? path.length() : 0;
        } else {
            length = iP1 + 1;
        }
        String strSubstring = path.substring(0, length);
        String strSubstring2 = path.substring(length);
        if (strSubstring2.length() == 0) {
            list = dr1.x;
        } else {
            List listE0 = m17.E0(strSubstring2, new char[]{c2});
            ArrayList arrayList = new ArrayList(il0.j0(listE0, 10));
            Iterator it = listE0.iterator();
            while (it.hasNext()) {
                arrayList.add(new File((String) it.next()));
            }
            list = arrayList;
        }
        return new r42(new File(strSubstring), list);
    }

    public static String z(int i) {
        Object[] objArr = {Integer.valueOf(Color.red(i)), Integer.valueOf(Color.green(i)), Integer.valueOf(Color.blue(i)), Double.valueOf(((double) Color.alpha(i)) / 255.0d)};
        String str = sq7.a;
        return String.format(Locale.US, "rgba(%d,%d,%d,%.3f)", objArr);
    }

    public abstract List h(String str, List list);
}
