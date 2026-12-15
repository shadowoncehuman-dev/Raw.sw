package com.razorpay;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
class AnalyticsUtil {
    static String BUILD_TYPE = null;
    static String FRAMEWORK = null;
    private static String IIII$1$_I = null;
    private static String I__1l = null;
    static String KEY_TYPE = null;
    static int MERCHANT_APP_BUILD = 0;
    static CharSequence MERCHANT_APP_NAME = null;
    static CharSequence MERCHANT_APP_NAMESPACE = null;
    static int MERCHANT_APP_TARGET_SDK = 0;
    static CharSequence MERCHANT_APP_VERSION = null;
    private static int _$_l_$1l$ = 0;
    private static long _1__ = 0;
    private static String __l1_ = null;
    private static final long _l_1l__ = 1800000;
    private static String _llI = null;
    private static boolean l$1_I$l$ = false;
    public static String libraryType;
    private static final Object $I__I = new Object();
    private static final List<PendingEvent> $l$I1I11I1 = new ArrayList();
    private static String lI_l1Il_ = "standealone";
    static int sessionErroredApiCalls = 0;

    /* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
    public static class PendingEvent {
        final String eventName;
        final Long metric;
        final JSONObject properties;

        public PendingEvent(String str, JSONObject jSONObject, Long l) {
            this.eventName = str;
            this.properties = jSONObject;
            this.metric = l;
        }
    }

    public static void addFilteredPropertiesFromPayload(JSONObject jSONObject) {
        Lumberjack.addFilteredPropertiesFromPayload(jSONObject);
    }

    public static void addProperty(String str, AnalyticsProperty analyticsProperty) {
        AnalyticsProperty.Scope scope = analyticsProperty.scope;
        if (scope == AnalyticsProperty.Scope.PAYMENT) {
            Lumberjack.addPaymentProperty(str, analyticsProperty.value);
        } else if (scope == AnalyticsProperty.Scope.ORDER) {
            Lumberjack.addOrderProperty(str, analyticsProperty.value);
        }
    }

    public static void clearQuickBuySession() {
        I__1l = null;
    }

    public static JSONObject getAnalyticsDataForCheckout(Context context) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("platform", "mobile_sdk");
            jSONObject.put("platform_version", IIII$1$_I);
            jSONObject.put("os", "android");
            jSONObject.put("os_version", Build.VERSION.RELEASE);
            if (ResourceUtils.isTablet(context)) {
                jSONObject.put("device", "tablet");
                return jSONObject;
            }
            jSONObject.put("device", "mobile");
            return jSONObject;
        } catch (Exception e) {
            reportError(e.getLocalizedMessage(), "critical", e.getMessage());
            return jSONObject;
        }
    }

    public static String getAppDetail() {
        if (!l$1_I$l$) {
            return null;
        }
        return ((Object) MERCHANT_APP_NAME) + "-" + ((Object) MERCHANT_APP_VERSION) + "-" + MERCHANT_APP_BUILD;
    }

    public static String getBuildType() {
        return BUILD_TYPE;
    }

    public static Map<String, Object> getErrorProperties(String str, String str2) {
        HashMap map = new HashMap();
        map.put("severity", str);
        map.put("unhandled", Boolean.TRUE);
        map.put("source", "self");
        map.put("stack", "");
        map.put("message", str2);
        return map;
    }

    public static JSONObject getExtraAnalyticsPayload() {
        return Lumberjack.getContextPayload();
    }

    public static String getFramework() {
        return isNullOrEmpty(FRAMEWORK) ? "native" : FRAMEWORK;
    }

    public static JSONObject getJSONErrorResponse(String str, Map<String, Object> map) {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("severity", map.get("severity"));
            jSONObject3.put("unhandled", map.get("unhandled"));
            jSONObject3.put("source", map.get("source"));
            JSONObject jSONObject4 = new JSONObject();
            if (str != null) {
                jSONObject4.put("stack", str);
            } else {
                jSONObject4.put("stack", "AbstractMethodError");
            }
            jSONObject4.put("message", map.get("message"));
            jSONObject4.put("tags", jSONObject3);
            jSONObject2.put("error", jSONObject4);
            jSONObject.put("data", jSONObject2);
            return jSONObject;
        } catch (JSONException e) {
            reportError(e.getLocalizedMessage(), "S0", "Error adding analytics property " + map.get("message") + " to JSONObject");
            return jSONObject;
        }
    }

    public static JSONObject getJSONResponse(Map<String, Object> map) {
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            try {
                jSONObject.put(entry.getKey(), entry.getValue());
            } catch (JSONException e) {
                reportError(e.getLocalizedMessage(), "S0", bv0.j(new StringBuilder("Error adding analytics property "), entry.getKey(), " to JSONObject"));
            }
        }
        return jSONObject;
    }

    public static String getKeyType(String str) {
        if (!isNullOrEmpty(str) && str.length() >= 8) {
            String strSubstring = str.substring(0, 8);
            if (strSubstring.equals("rzp_live")) {
                return "live";
            }
            if (strSubstring.equals("rzp_test")) {
                return "test";
            }
        }
        return null;
    }

    public static String getLocalOrderId() {
        if (_llI == null) {
            _llI = getUniqueId();
        }
        return _llI;
    }

    public static String getLocalPaymentId() {
        if (__l1_ == null) {
            __l1_ = getUniqueId();
        }
        return __l1_;
    }

    public static Map<String, Object> getPageLoadEndProperties(String str, long j) {
        HashMap map = new HashMap();
        map.put("url", str);
        map.put("page_load_time", Double.valueOf(j / 1.0E9d));
        return map;
    }

    public static Map<String, Object> getPageLoadStartProperties(String str) {
        HashMap map = new HashMap();
        map.put("url", str);
        return map;
    }

    public static List<String> getPendingEventNames() {
        ArrayList arrayList;
        synchronized ($I__I) {
            try {
                arrayList = new ArrayList();
                Iterator<PendingEvent> it = $l$I1I11I1.iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next().eventName);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return arrayList;
    }

    public static String getQuickBuySessionId() {
        if (I__1l != null && System.currentTimeMillis() - _1__ > _l_1l__) {
            I__1l = null;
        }
        return I__1l;
    }

    public static String getStackTrace(Throwable th) {
        StringWriter stringWriter = new StringWriter();
        th.printStackTrace(new PrintWriter((Writer) stringWriter, true));
        return stringWriter.getBuffer().toString();
    }

    public static String getUniqueId() {
        String str = tobase62((System.currentTimeMillis() - 1388534400000L) * 1000000) + tobase62((long) Math.floor(Math.random() * 1.4776336E7d));
        return str.length() > 14 ? str.substring(0, 14) : str;
    }

    public static boolean isCheckoutUrl(String str) {
        return str.indexOf(CoreConfig.getInstance().getCheckoutEndpoint()) == 0;
    }

    public static boolean isNullOrEmpty(CharSequence charSequence) {
        if (charSequence == null || charSequence.length() == 0) {
            return true;
        }
        int length = charSequence.length();
        int i = 0;
        while (i < length && charSequence.charAt(i) <= ' ') {
            i++;
        }
        while (length > i && charSequence.charAt(length - 1) <= ' ') {
            length--;
        }
        return length - i == 0;
    }

    private static boolean l$1_I$l$() {
        synchronized ($I__I) {
            try {
                List<PendingEvent> list = $l$I1I11I1;
                if (list.isEmpty()) {
                    return false;
                }
                ArrayList<PendingEvent> arrayList = new ArrayList(list);
                list.clear();
                Logger.d("Analytics pending event flush: count=" + arrayList.size());
                for (PendingEvent pendingEvent : arrayList) {
                    Logger.d("Analytics pending event flush: event=" + pendingEvent.eventName + ", properties=" + pendingEvent.properties + ", metric=" + pendingEvent.metric);
                    Long l = pendingEvent.metric;
                    String str = pendingEvent.eventName;
                    if (l == null) {
                        Lumberjack.trackEvent(str, l$1_I$l$(pendingEvent.properties));
                    } else {
                        Lumberjack.trackEventWithMetric(str, l$1_I$l$(pendingEvent.properties), pendingEvent.metric.longValue());
                    }
                }
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void logCheckoutFunctionEntry(String str, String str2, boolean z) {
        if (z) {
            try {
                HashMap map = new HashMap();
                map.put("class_name", str);
                map.put("function_name", str2);
                trackEvent(AnalyticsEvent.CHECKOUT_FUNCTION_ENTRY, map);
            } catch (Exception unused) {
            }
        }
    }

    public static void logCheckoutFunctionExit(String str, String str2, boolean z) {
        if (z) {
            try {
                HashMap map = new HashMap();
                map.put("class_name", str);
                map.put("function_name", str2);
                trackEvent(AnalyticsEvent.CHECKOUT_FUNCTION_EXIT, map);
            } catch (Exception unused) {
            }
        }
    }

    public static void logCustomUIFunctionEntry(String str, String str2, boolean z) {
        if (z) {
            try {
                HashMap map = new HashMap();
                map.put("class_name", str);
                map.put("function_name", str2);
                trackEvent(AnalyticsEvent.CUSTOMUI_FUNCTION_ENTRY, map);
            } catch (Exception unused) {
            }
        }
    }

    public static void logCustomUIFunctionExit(String str, String str2, boolean z) {
        if (z) {
            try {
                HashMap map = new HashMap();
                map.put("class_name", str);
                map.put("function_name", str2);
                trackEvent(AnalyticsEvent.CUSTOMUI_FUNCTION_EXIT, map);
            } catch (Exception unused) {
            }
        }
    }

    public static void postData() {
        if (l$1_I$l$) {
            Lumberjack.postData();
        }
    }

    public static void refreshOrderSession() {
        _llI = getUniqueId();
        __l1_ = getUniqueId();
        Lumberjack.clearOrderProperties();
        Lumberjack.clearPaymentProperties();
    }

    public static void refreshPaymentSession() {
        __l1_ = getUniqueId();
        Lumberjack.clearPaymentProperties();
    }

    public static void reportBlockingCaughtException(Context context, Throwable th) {
        MonitoringUtil.trackBlockingCaughtException(context, th, Thread.currentThread(), sanitizeStackTrace(getStackTrace(th)));
    }

    public static void reportCaughtException(Throwable th) {
        String stackTrace = getStackTrace(th);
        Logger.d(stackTrace);
        HashMap map = new HashMap(getErrorProperties("S1", th.getMessage()));
        Lumberjack.trackExceptionEvent(AnalyticsEvent.ERROR_LOGGED.getEventName(), getJSONResponse(map), sanitizeStackTrace(stackTrace));
    }

    public static void reportError(AbstractMethodError abstractMethodError, String str, String str2) {
        Lumberjack.trackErrorEvent(AnalyticsEvent.ERROR_LOGGED.getEventName(), getJSONErrorResponse(null, getErrorProperties(str, str2)), str);
        if ((str.equalsIgnoreCase("S0") || str.equalsIgnoreCase("S1")) && sessionErroredApiCalls < 1) {
            Lumberjack.logVajraCritialError(str);
            sessionErroredApiCalls++;
        }
    }

    public static void reportUncaughtException(Throwable th, Thread thread, Context context) {
        String stackTrace = getStackTrace(th);
        if (stackTrace.contains("com.razorpay")) {
            Logger.d(stackTrace);
            HashMap map = new HashMap(getErrorProperties("S0", th.getMessage()));
            String strSanitizeStackTrace = sanitizeStackTrace(stackTrace);
            MonitoringUtil.trackSdkCrash(context, th, thread, strSanitizeStackTrace);
            Lumberjack.trackExceptionEvent(AnalyticsEvent.EXCEPTION_LOGGED.getEventName(), getJSONResponse(map), strSanitizeStackTrace);
        }
    }

    public static void reset() {
        l$1_I$l$ = false;
        __l1_ = null;
        _llI = null;
        synchronized ($I__I) {
            try {
                List<PendingEvent> list = $l$I1I11I1;
                if (!list.isEmpty()) {
                    Logger.d("Analytics pending event clear on reset: count=" + list.size());
                }
                list.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
        MonitoringUtil.reset();
        Lumberjack.destroy();
    }

    public static CharSequence returnUndefinedIfNull(CharSequence charSequence) {
        return isNullOrEmpty(charSequence) ? "undefined" : charSequence;
    }

    public static String sanitizeStackTrace(String str) {
        if (isNullOrEmpty(str)) {
            return "";
        }
        try {
            String[] strArrSplit = str.split("\n");
            StringBuilder sb = new StringBuilder();
            int iMin = Math.min(strArrSplit.length, 20);
            for (int i = 0; i < iMin; i++) {
                String str2 = strArrSplit[i];
                if (!str2.trim().isEmpty()) {
                    String strReplaceAll = str2.replaceAll("\\b[a-zA-Z0-9_-]{32,}\\b", "<token>").replaceAll("[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}", "<email>").replaceAll("\\b\\d{13,19}\\b", "****").replaceAll("\\b\\d{10,12}\\b", "<phone>");
                    if (strReplaceAll.length() > 500) {
                        strReplaceAll = strReplaceAll.substring(0, 497) + "...";
                    }
                    sb.append(strReplaceAll);
                    sb.append("\n");
                    if (sb.length() > 5000) {
                        sb.append("... (truncated for size)");
                        break;
                    }
                }
            }
            return sb.toString().trim();
        } catch (Exception e) {
            return "Stack trace sanitization failed: ".concat(e.getClass().getSimpleName());
        }
    }

    public static void saveEventsToPreferences(Context context) {
        Lumberjack.saveEventsToPreferences(context);
    }

    public static void setAppDetails(Context context, String str) {
        try {
            PackageManager packageManager = context.getPackageManager();
            PackageInfo packageInfo = packageManager.getPackageInfo(context.getPackageName(), 0);
            MERCHANT_APP_NAME = returnUndefinedIfNull(packageInfo.applicationInfo.loadLabel(packageManager));
            MERCHANT_APP_VERSION = returnUndefinedIfNull(packageInfo.versionName);
            MERCHANT_APP_NAMESPACE = returnUndefinedIfNull(packageInfo.packageName);
            MERCHANT_APP_TARGET_SDK = packageInfo.applicationInfo.targetSdkVersion;
            MERCHANT_APP_BUILD = packageInfo.versionCode;
        } catch (PackageManager.NameNotFoundException e) {
            reportError(e.getMessage(), "S0", e.getMessage());
        }
        BUILD_TYPE = BaseUtils.getAppBuildType(context);
        KEY_TYPE = getKeyType(str);
    }

    public static void setFramework(String str) {
        FRAMEWORK = str;
    }

    public static void setLocalOrderId(String str) {
        _llI = str;
    }

    public static void setup(Context context, String str, String str2, int i, String str3) {
        lI_l1Il_ = str2;
        _$_l_$1l$ = i;
        IIII$1$_I = str3;
        MonitoringUtil.setSdkInfo(str2, str3);
        setAppDetails(context, str);
        l$1_I$l$(context, str);
    }

    public static void startQuickBuySession() {
        if (getQuickBuySessionId() == null) {
            I__1l = getUniqueId();
            _1__ = System.currentTimeMillis();
        }
    }

    public static String tobase62(long j) {
        String strConcat = "";
        String[] strArrSplit = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz".split("");
        while (j > 0) {
            strConcat = String.valueOf(strArrSplit[(int) (j % 62)]).concat(strConcat);
            j = (long) Math.floor(j / 62);
        }
        return strConcat;
    }

    public static void trackEvent(AnalyticsEvent analyticsEvent, Map<String, Object> map) {
        if (l$1_I$l$(analyticsEvent.getEventName(), map == null ? null : getJSONResponse(map), null)) {
            return;
        }
        Lumberjack.trackEvent(analyticsEvent.getEventName(), map);
    }

    public static void trackEventWithMetric(AnalyticsEvent analyticsEvent, JSONObject jSONObject, long j) {
        Logger.d(analyticsEvent.getEventName());
        if (l$1_I$l$(analyticsEvent.getEventName(), jSONObject, Long.valueOf(j))) {
            return;
        }
        Lumberjack.trackEventWithMetric(analyticsEvent.getEventName(), jSONObject, j);
    }

    public static void trackPage(String str, String str2) {
        Lumberjack.trackPage(str, str2);
    }

    public static void trackPageLoadEnd(String str, long j) {
        trackEvent(isCheckoutUrl(str) ? AnalyticsEvent.CHECKOUT_PAGE_LOAD_FINISH : AnalyticsEvent.PAGE_LOAD_FINISH, getJSONResponse(getPageLoadEndProperties(str, j)));
    }

    public static void trackPageLoadStart(String str) {
        trackEvent(isCheckoutUrl(str) ? AnalyticsEvent.CHECKOUT_PAGE_LOAD_START : AnalyticsEvent.PAGE_LOAD_START, getJSONResponse(getPageLoadStartProperties(str)));
    }

    public static void trackEvent(AnalyticsEvent analyticsEvent) {
        Logger.d(analyticsEvent.getEventName());
        if (l$1_I$l$(analyticsEvent.getEventName(), null, null)) {
            return;
        }
        Lumberjack.trackEvent(analyticsEvent.getEventName());
    }

    public static void trackEvent(AnalyticsEvent analyticsEvent, JSONObject jSONObject) {
        Logger.d(analyticsEvent.getEventName());
        if (l$1_I$l$(analyticsEvent.getEventName(), jSONObject, null)) {
            return;
        }
        Lumberjack.trackEvent(analyticsEvent.getEventName(), jSONObject);
    }

    public static String getKeyType() {
        return KEY_TYPE;
    }

    public static void reportError(String str, String str2, String str3) {
        Lumberjack.trackErrorEvent(AnalyticsEvent.ERROR_LOGGED.getEventName(), getJSONErrorResponse(str, getErrorProperties(str2, str3)), str2);
        if ((str2.equalsIgnoreCase("S0") || str2.equalsIgnoreCase("S1")) && sessionErroredApiCalls < 1) {
            Lumberjack.logVajraCritialError(str2);
            sessionErroredApiCalls++;
        }
    }

    public static void reportUncaughtException(Throwable th) {
        reportUncaughtException(th, null, null);
    }

    public static JSONObject getJSONResponse(String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("response", str);
            return jSONObject;
        } catch (JSONException unused) {
            return new JSONObject();
        }
    }

    private static void l$1_I$l$(Context context) {
        try {
            String value = SharedPreferenceUtil.getValue(context, "country_code");
            if (value == null || value.isEmpty()) {
                return;
            }
            Lumberjack.addOrderProperty("country_code", value);
            Logger.d("Loaded cached country code: ".concat(value));
        } catch (Exception e) {
            Logger.e("Failed to load cached country code", e);
        }
    }

    private static boolean l$1_I$l$(String str, JSONObject jSONObject, Long l) {
        if (l$1_I$l$) {
            return false;
        }
        synchronized ($I__I) {
            try {
                if (l$1_I$l$) {
                    return false;
                }
                List<PendingEvent> list = $l$I1I11I1;
                list.add(new PendingEvent(str, l$1_I$l$(jSONObject), l));
                Logger.d("Analytics pending event queued: event=" + str + ", pending_count=" + list.size() + ", properties=" + jSONObject + ", metric=" + l);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static void l$1_I$l$(Context context, String str) {
        if (context == null) {
            of7.n("Context not set");
            return;
        }
        if (str != null) {
            Lumberjack.init(context, lI_l1Il_, IIII$1$_I);
            Lumberjack.addOrderProperty("merchant_key", str);
            Lumberjack.addOrderProperty("merchant_package", context.getPackageName());
            l$1_I$l$(context);
            RazorpayExceptionHandler.register(context);
            l$1_I$l$ = true;
            if (l$1_I$l$()) {
                Lumberjack.postData();
            }
            MonitoringUtil.capturePreviousProcessExit(context);
            return;
        }
        of7.n("Merchant key not set");
    }

    private static JSONObject l$1_I$l$(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            return new JSONObject(jSONObject.toString());
        } catch (JSONException unused) {
            return new JSONObject();
        }
    }
}
