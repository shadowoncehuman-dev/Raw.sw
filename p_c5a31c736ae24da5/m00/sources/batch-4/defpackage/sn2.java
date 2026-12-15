package defpackage;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.WindowManager;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import com.testranker.android.MainApplication;
import expo.modules.filesystem.FileSystemDirectory;
import expo.modules.filesystem.FileSystemFile;
import expo.modules.filesystem.FileSystemPath;
import java.io.File;
import java.lang.reflect.Field;
import java.net.URI;
import java.net.URLConnection;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.GregorianCalendar;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class sn2 {
    public static final ic3 a = new ic3("RESUME_TOKEN", 1);
    public static final ic3 b = new ic3("NULL", 1);
    public static final ic3 c = new ic3("UNINITIALIZED", 1);
    public static final String[] d = {"ad_activeview", "ad_click", "ad_exposure", "ad_query", "ad_reward", "adunit_exposure", "app_clear_data", "app_exception", "app_remove", "app_store_refund", "app_store_subscription_cancel", "app_store_subscription_convert", "app_store_subscription_renew", "app_upgrade", "app_update", "ga_campaign", "error", "first_open", "first_visit", "in_app_purchase", "notification_dismiss", "notification_foreground", "notification_open", "notification_receive", "os_update", "session_start", "session_start_with_rollout", "user_engagement", "ad_impression", "screen_view", "ga_extra_parameter", "app_background", "firebase_campaign"};
    public static final String[] e = {"ad_impression"};
    public static final String[] f = {"_aa", "_ac", "_xa", "_aq", "_ar", "_xu", "_cd", "_ae", "_ui", "app_store_refund", "app_store_subscription_cancel", "app_store_subscription_convert", "app_store_subscription_renew", "_ug", "_au", "_cmp", "_err", "_f", "_v", "_iap", "_nd", "_nf", "_no", "_nr", "_ou", "_s", "_ssr", "_e", "_ai", "_vs", "_ep", "_ab", "_cmp"};
    public static final String[] g = {"purchase", "refund", "add_payment_info", "add_shipping_info", "add_to_cart", "add_to_wishlist", "begin_checkout", "remove_from_cart", "select_item", "select_promotion", "view_cart", "view_item", "view_item_list", "view_promotion", "ecommerce_purchase", "purchase_refund", "set_checkout_option", "checkout_progress", "select_content", "view_search_results"};
    public static DisplayMetrics h = null;
    public static boolean i = true;
    public static Field j;
    public static boolean k;

    public static void B(List list, s95 s95Var, int i2, int i3) {
        for (int size = list.size() - 1; size > i3; size--) {
            if (s95Var.apply(list.get(size))) {
                list.remove(size);
            }
        }
        for (int i4 = i3 - 1; i4 >= i2; i4--) {
            list.remove(i4);
        }
    }

    public static ArrayList C(String str) {
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        boolean z = false;
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = str.charAt(i2);
            if (cCharAt == '\"') {
                z = !z;
                sb.append(cCharAt);
            } else if (cCharAt != ',' || z) {
                sb.append(cCharAt);
            } else {
                String string = m17.O0(sb.toString()).toString();
                if (string.length() > 0) {
                    arrayList.add(string);
                }
                sb.setLength(0);
            }
        }
        String string2 = m17.O0(sb.toString()).toString();
        if (string2.length() > 0) {
            arrayList.add(string2);
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final ln7 D(ln7 ln7Var, vn3 vn3Var) {
        ln7Var.getClass();
        if (ln7Var instanceof ri7) {
            return D(((ri7) ln7Var).y(), vn3Var);
        }
        if (vn3Var == null || vn3Var.equals(ln7Var)) {
            return ln7Var;
        }
        if (ln7Var instanceof bq6) {
            return new fq6((bq6) ln7Var, vn3Var);
        }
        if (ln7Var instanceof ab2) {
            return new db2((ab2) ln7Var, vn3Var);
        }
        c82.b();
        return null;
    }

    public static void a(boolean z) {
        if (!z) {
            throw new AssertionError();
        }
    }

    public static void b(boolean z, String str) {
        if (z) {
            return;
        }
        p70.g(str);
    }

    public static void c(Object obj) {
        if (obj == null) {
            throw new AssertionError();
        }
    }

    public static void d(Object obj, String str) {
        if (obj != null) {
            return;
        }
        p70.g(str);
    }

    public static final void e(tx7 tx7Var, d74 d74Var, ir3 ir3Var) {
        AutoCloseable autoCloseable;
        d74Var.getClass();
        ir3Var.getClass();
        ux7 ux7Var = tx7Var.a;
        if (ux7Var != null) {
            synchronized (ux7Var.a) {
                autoCloseable = (AutoCloseable) ux7Var.b.get("androidx.lifecycle.savedstate.vm.tag");
            }
        } else {
            autoCloseable = null;
        }
        zc6 zc6Var = (zc6) autoCloseable;
        if (zc6Var == null || zc6Var.z) {
            return;
        }
        zc6Var.i(ir3Var, d74Var);
        vq3 vq3Var = ir3Var.d;
        if (vq3Var == vq3.y || vq3Var.compareTo(vq3.A) >= 0) {
            d74Var.b0();
        } else {
            ir3Var.a(new v91(ir3Var, d74Var));
        }
    }

    public static final void f(rz4 rz4Var, nf2 nf2Var, ArrayList arrayList) {
        rz4Var.getClass();
        nf2Var.getClass();
        rz4Var.b(nf2Var, arrayList);
    }

    public static WritableMap g(nm2 nm2Var) {
        nm2Var.getClass();
        WritableMap writableMapCreateMap = Arguments.createMap();
        nm2Var.a(writableMapCreateMap);
        writableMapCreateMap.putInt("handlerTag", nm2Var.a);
        writableMapCreateMap.putInt("state", nm2Var.b);
        return writableMapCreateMap;
    }

    public static int h(String str, int i2, int i3, boolean z) {
        while (i2 < i3) {
            char cCharAt = str.charAt(i2);
            if (((cCharAt < ' ' && cCharAt != '\t') || cCharAt >= 127 || ('0' <= cCharAt && cCharAt < ':') || (('a' <= cCharAt && cCharAt < '{') || (('A' <= cCharAt && cCharAt < '[') || cCharAt == ':'))) == (!z)) {
                return i2;
            }
            i2++;
        }
        return i3;
    }

    public static final int i(int i2, Object obj) {
        return (i2 * 31) + (obj != null ? obj.hashCode() : 0);
    }

    public static final HashSet j(Iterable iterable) {
        HashSet hashSet = new HashSet();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            Set setD = ((ja4) it.next()).d();
            if (setD == null) {
                return null;
            }
            ml0.n0(hashSet, setD);
        }
        return hashSet;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final vn3 k(vn3 vn3Var) {
        vn3Var.getClass();
        if (vn3Var instanceof ri7) {
            return ((ri7) vn3Var).j();
        }
        return null;
    }

    public static Object l(String str, AbstractCollection abstractCollection) {
        Iterator it = abstractCollection.iterator();
        return it.hasNext() ? it.next() : str;
    }

    public static Object m(Iterable iterable) {
        Object next;
        if (!(iterable instanceof List)) {
            Iterator it = iterable.iterator();
            do {
                next = it.next();
            } while (it.hasNext());
            return next;
        }
        List list = (List) iterable;
        if (!list.isEmpty()) {
            return list.get(list.size() - 1);
        }
        of7.c();
        return null;
    }

    public static final DisplayMetrics n() {
        DisplayMetrics displayMetrics = h;
        if (displayMetrics != null) {
            return displayMetrics;
        }
        a66.m("DisplayMetricsHolder must be initialized with initDisplayMetricsIfNotInitialized or initDisplayMetrics");
        return null;
    }

    public static final Uri o(qm5 qm5Var) {
        qm5Var.getClass();
        int identifier = qm5Var.getResources().getIdentifier("share_into_scheme", "string", qm5Var.getPackageName());
        String string = identifier == 0 ? null : qm5Var.getString(identifier);
        if (string == null) {
            return null;
        }
        return Uri.parse(string.concat("://expo-sharing"));
    }

    public static String q(LinkedHashMap linkedHashMap, String str) {
        Object next;
        String lowerCase;
        String lowerCase2 = str.toLowerCase(Locale.ROOT);
        lowerCase2.getClass();
        Iterator it = linkedHashMap.entrySet().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            lowerCase = ((String) ((Map.Entry) next).getKey()).toLowerCase(Locale.ROOT);
            lowerCase.getClass();
        } while (!lowerCase.equals(lowerCase2));
        Map.Entry entry = (Map.Entry) next;
        String str2 = entry != null ? (String) entry.getValue() : null;
        return str2 == null ? "" : str2;
    }

    public static final ln7 r(ln7 ln7Var, vn3 vn3Var) {
        ln7Var.getClass();
        vn3Var.getClass();
        return D(ln7Var, k(vn3Var));
    }

    public static final void s(Context context) {
        context.getClass();
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        DisplayMetrics displayMetrics2 = new DisplayMetrics();
        displayMetrics2.setTo(displayMetrics);
        try {
            Object systemService = context.getSystemService("window");
            systemService.getClass();
            ((WindowManager) systemService).getDefaultDisplay().getRealMetrics(displayMetrics2);
        } catch (Exception unused) {
        }
        displayMetrics2.scaledDensity = displayMetrics.scaledDensity;
        h = displayMetrics2;
    }

    public static final void t(Context context) {
        context.getClass();
        if (h != null) {
            return;
        }
        s(context);
    }

    public static final boolean u(rz4 rz4Var, nf2 nf2Var) {
        rz4Var.getClass();
        nf2Var.getClass();
        return rz4Var.a(nf2Var);
    }

    public static final boolean v(Intent intent) {
        intent.getClass();
        return intent.getType() != null && gl0.w0(hl0.T(new String[]{"android.intent.action.SEND", "android.intent.action.SEND_MULTIPLE"}), intent.getAction());
    }

    public static nj5 w(mm2 mm2Var, int i2, nm2 nm2Var, su1 su1Var) {
        nm2Var.getClass();
        nj5 nj5Var = (nj5) nj5.e.f();
        if (nj5Var == null) {
            nj5Var = new nj5();
            nj5Var.c = 2;
        }
        View viewQ = mm2Var.q();
        nj5Var.init(t73.s(viewQ), viewQ.getId());
        nj5Var.c = i2;
        nj5Var.a = nm2Var;
        nj5Var.d = su1Var;
        nj5Var.b = mm2Var.x;
        return nj5Var;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x009a */
    public static long x(int i2, String str) {
        int iH = h(str, 0, i2, false);
        Matcher matcher = cu0.m.matcher(str);
        int i3 = -1;
        int i4 = -1;
        int i5 = -1;
        int iQ0 = -1;
        int i6 = -1;
        int i7 = -1;
        while (iH < i2) {
            int iH2 = h(str, iH + 1, i2, true);
            matcher.region(iH, iH2);
            if (i4 == -1 && matcher.usePattern(cu0.m).matches()) {
                String strGroup = matcher.group(1);
                strGroup.getClass();
                i4 = Integer.parseInt(strGroup);
                String strGroup2 = matcher.group(2);
                strGroup2.getClass();
                i6 = Integer.parseInt(strGroup2);
                String strGroup3 = matcher.group(3);
                strGroup3.getClass();
                i7 = Integer.parseInt(strGroup3);
            } else if (i5 == -1 && matcher.usePattern(cu0.l).matches()) {
                String strGroup4 = matcher.group(1);
                strGroup4.getClass();
                i5 = Integer.parseInt(strGroup4);
            } else if (iQ0 == -1) {
                Pattern pattern = cu0.k;
                if (matcher.usePattern(pattern).matches()) {
                    String strGroup5 = matcher.group(1);
                    strGroup5.getClass();
                    Locale locale = Locale.US;
                    locale.getClass();
                    String lowerCase = strGroup5.toLowerCase(locale);
                    lowerCase.getClass();
                    String strPattern = pattern.pattern();
                    strPattern.getClass();
                    iQ0 = m17.q0(strPattern, lowerCase, 0, false, 6) / 4;
                } else if (i3 != -1 && matcher.usePattern(cu0.j).matches()) {
                    String strGroup6 = matcher.group(1);
                    strGroup6.getClass();
                    i3 = Integer.parseInt(strGroup6);
                }
            } else if (i3 != -1) {
            }
            iH = h(str, iH2 + 1, i2, false);
        }
        if (70 <= i3 && i3 < 100) {
            i3 += 1900;
        }
        if (i3 >= 0 && i3 < 70) {
            i3 += 2000;
        }
        if (i3 < 1601) {
            p70.s("Failed requirement.");
            return 0L;
        }
        if (iQ0 == -1) {
            p70.s("Failed requirement.");
            return 0L;
        }
        if (1 > i5 || i5 >= 32) {
            p70.s("Failed requirement.");
            return 0L;
        }
        if (i4 < 0 || i4 >= 24) {
            p70.s("Failed requirement.");
            return 0L;
        }
        if (i6 < 0 || i6 >= 60) {
            p70.s("Failed requirement.");
            return 0L;
        }
        if (i7 < 0 || i7 >= 60) {
            p70.s("Failed requirement.");
            return 0L;
        }
        GregorianCalendar gregorianCalendar = new GregorianCalendar(rq7.e);
        gregorianCalendar.setLenient(false);
        gregorianCalendar.set(1, i3);
        gregorianCalendar.set(2, iQ0 - 1);
        gregorianCalendar.set(5, i5);
        gregorianCalendar.set(11, i4);
        gregorianCalendar.set(12, i6);
        gregorianCalendar.set(13, i7);
        gregorianCalendar.set(14, 0);
        return gregorianCalendar.getTimeInMillis();
    }

    public static final ol7 y(FileSystemPath fileSystemPath, URI uri) throws el7 {
        uri.getClass();
        fileSystemPath.M0(s42.y);
        if (!(fileSystemPath instanceof FileSystemDirectory)) {
            if (fileSystemPath instanceof FileSystemFile) {
                return fileSystemPath.H0();
            }
            throw new el7("Invalid destination type");
        }
        String path = uri.getPath();
        if (path == null) {
            path = "";
        }
        String strH0 = m17.H0(path, '/');
        if (m17.s0(strH0)) {
            String lastPathSegment = Uri.parse(uri.toString()).getLastPathSegment();
            strH0 = lastPathSegment != null ? lastPathSegment : "";
        }
        if (m17.s0(strH0)) {
            strH0 = "download";
        }
        Object objH0 = fileSystemPath.H0();
        if (!(objH0 instanceof u76)) {
            if (objH0 instanceof ma3) {
                return new ma3(Uri.fromFile(new File((File) objH0, strH0)));
            }
            throw new el7("Invalid destination directory type");
        }
        u76 u76Var = (u76) objH0;
        u76 u76VarM = u76Var.m(strH0);
        if (u76VarM != null) {
            return u76VarM;
        }
        String strGuessContentTypeFromName = URLConnection.guessContentTypeFromName(strH0);
        if (strGuessContentTypeFromName == null) {
            strGuessContentTypeFromName = "application/octet-stream";
        }
        ol7 ol7VarI = u76Var.i(strGuessContentTypeFromName, strH0);
        if (ol7VarI != null) {
            return ol7VarI;
        }
        throw new el7("Unable to create destination file");
    }

    public static final so5 z(Context context) {
        so5 so5Var;
        context.getClass();
        Context applicationContext = context.getApplicationContext();
        MainApplication mainApplication = applicationContext instanceof MainApplication ? (MainApplication) applicationContext : null;
        return (mainApplication == null || (so5Var = (so5) mainApplication.x.getValue()) == null) ? (so5) eo7.k().j().get() : so5Var;
    }

    public void A(View view, float f2) {
        if (i) {
            try {
                view.setTransitionAlpha(f2);
                return;
            } catch (NoSuchMethodError unused) {
                i = false;
            }
        }
        view.setAlpha(f2);
    }

    public float p(View view) {
        if (i) {
            try {
                return view.getTransitionAlpha();
            } catch (NoSuchMethodError unused) {
                i = false;
            }
        }
        return view.getAlpha();
    }
}
