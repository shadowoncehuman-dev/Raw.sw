package io.sentry.react;

import android.app.Activity;
import android.content.Context;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapKeySetIterator;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.common.JavascriptException;
import defpackage.pa3;
import io.sentry.ILogger;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.android.core.b2;
import io.sentry.android.core.d2;
import io.sentry.android.core.h2;
import io.sentry.android.core.t0;
import io.sentry.m4;
import io.sentry.p5;
import io.sentry.protocol.u;
import io.sentry.q4;
import io.sentry.r5;
import io.sentry.u3;
import io.sentry.v6;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class c {
    public static final t0 a = new t0("RNSentry.MapConverter");

    public static Object a(Object obj) {
        boolean z = obj instanceof List;
        t0 t0Var = a;
        if (z) {
            WritableArray writableArrayCreateArray = Arguments.createArray();
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                Object objA = a(it.next());
                if (objA == null) {
                    writableArrayCreateArray.pushNull();
                } else if (objA instanceof Boolean) {
                    writableArrayCreateArray.pushBoolean(((Boolean) objA).booleanValue());
                } else if (objA instanceof Double) {
                    writableArrayCreateArray.pushDouble(((Double) objA).doubleValue());
                } else if (objA instanceof Float) {
                    writableArrayCreateArray.pushDouble(((Float) objA).doubleValue());
                } else if (objA instanceof Integer) {
                    writableArrayCreateArray.pushInt(((Integer) objA).intValue());
                } else if (objA instanceof Short) {
                    writableArrayCreateArray.pushInt(((Short) objA).intValue());
                } else if (objA instanceof Byte) {
                    writableArrayCreateArray.pushInt(((Byte) objA).intValue());
                } else if (objA instanceof Long) {
                    writableArrayCreateArray.pushDouble(((Long) objA).doubleValue());
                } else if (objA instanceof BigInteger) {
                    writableArrayCreateArray.pushDouble(((BigInteger) objA).doubleValue());
                } else if (objA instanceof BigDecimal) {
                    writableArrayCreateArray.pushDouble(((BigDecimal) objA).doubleValue());
                } else if (objA instanceof String) {
                    writableArrayCreateArray.pushString((String) objA);
                } else if (objA instanceof ReadableMap) {
                    writableArrayCreateArray.pushMap((ReadableMap) objA);
                } else if (objA instanceof ReadableArray) {
                    writableArrayCreateArray.pushArray((ReadableArray) objA);
                } else {
                    t0Var.t(r5.ERROR, pa3.h(objA, "Could not convert object: "), new Object[0]);
                }
            }
            return writableArrayCreateArray;
        }
        if (!(obj instanceof Map)) {
            if (obj instanceof Byte) {
                return Integer.valueOf(((Byte) obj).byteValue());
            }
            if (obj instanceof Short) {
                return Integer.valueOf(((Short) obj).shortValue());
            }
            if (obj instanceof Float) {
                return Double.valueOf(((Float) obj).floatValue());
            }
            if (obj instanceof Long) {
                return Double.valueOf(((Long) obj).longValue());
            }
            if (obj instanceof BigInteger) {
                return Double.valueOf(((BigInteger) obj).doubleValue());
            }
            if (obj instanceof BigDecimal) {
                return Double.valueOf(((BigDecimal) obj).doubleValue());
            }
            if ((obj instanceof Integer) || (obj instanceof Double) || (obj instanceof Boolean) || obj == null || (obj instanceof String)) {
                return obj;
            }
            t0Var.t(r5.ERROR, pa3.h(obj, "Supplied serialized value could not be converted."), new Object[0]);
            return null;
        }
        WritableMap writableMapCreateMap = Arguments.createMap();
        for (Map.Entry entry : ((Map) obj).entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (key instanceof String) {
                String str = (String) key;
                Object objA2 = a(value);
                if (objA2 == null) {
                    writableMapCreateMap.putNull(str);
                } else if (objA2 instanceof Boolean) {
                    writableMapCreateMap.putBoolean(str, ((Boolean) objA2).booleanValue());
                } else if (objA2 instanceof Double) {
                    writableMapCreateMap.putDouble(str, ((Double) objA2).doubleValue());
                } else if (objA2 instanceof Float) {
                    writableMapCreateMap.putDouble(str, ((Float) objA2).doubleValue());
                } else if (objA2 instanceof Integer) {
                    writableMapCreateMap.putInt(str, ((Integer) objA2).intValue());
                } else if (objA2 instanceof Short) {
                    writableMapCreateMap.putInt(str, ((Short) objA2).intValue());
                } else if (objA2 instanceof Byte) {
                    writableMapCreateMap.putInt(str, ((Byte) objA2).intValue());
                } else if (objA2 instanceof Long) {
                    writableMapCreateMap.putDouble(str, ((Long) objA2).doubleValue());
                } else if (objA2 instanceof BigInteger) {
                    writableMapCreateMap.putDouble(str, ((BigInteger) objA2).doubleValue());
                } else if (objA2 instanceof BigDecimal) {
                    writableMapCreateMap.putDouble(str, ((BigDecimal) objA2).doubleValue());
                } else if (objA2 instanceof String) {
                    writableMapCreateMap.putString(str, (String) objA2);
                } else if (objA2 instanceof ReadableArray) {
                    writableMapCreateMap.putArray(str, (ReadableArray) objA2);
                } else if (objA2 instanceof ReadableMap) {
                    writableMapCreateMap.putMap(str, (ReadableMap) objA2);
                } else {
                    t0Var.t(r5.ERROR, pa3.h(objA2, "Could not convert object"), new Object[0]);
                }
            } else {
                t0Var.t(r5.ERROR, "Only String keys are supported in Map.", new Object[]{key});
            }
        }
        return writableMapCreateMap;
    }

    public static void b(Context context, final ReadableMap readableMap, final Activity activity, b2 b2Var, final ILogger iLogger) {
        final String string = readableMap.hasKey("sdkVersion") ? readableMap.getString("sdkVersion") : null;
        final int i = 0;
        q4 q4Var = new q4() { // from class: io.sentry.react.n
            public final void a(SentryAndroidOptions sentryAndroidOptions) {
                ReadableMap map;
                ReadableArray array;
                ReadableArray array2;
                String str;
                String string2;
                ReadableMap map2;
                ReadableMap map3;
                ReadableMap map4;
                ReadableArray array3;
                ReadableArray array4;
                int i2 = i;
                Object obj = string;
                Object obj2 = activity;
                switch (i2) {
                    case 0:
                        Activity activity2 = (Activity) obj2;
                        String str2 = (String) obj;
                        u sdkVersion = sentryAndroidOptions.getSdkVersion();
                        if (sdkVersion == null) {
                            sdkVersion = new u("sentry.java.android.react-native", "8.57.0");
                        } else {
                            sdkVersion.x = "sentry.java.android.react-native";
                        }
                        p5.d().b("npm:@sentry/react-native", "8.28.0");
                        if (str2 != null && !str2.equals("8.28.0")) {
                            p5.d().b("npm:@sentry/react-native:ota", str2);
                        }
                        sentryAndroidOptions.setSentryClientName(sdkVersion.x + "/" + sdkVersion.y);
                        sentryAndroidOptions.setNativeSdkName("sentry.native.android.react-native");
                        sentryAndroidOptions.setSdkVersion(sdkVersion);
                        sentryAndroidOptions.setTracesSampleRate(null);
                        sentryAndroidOptions.setTracesSampler(null);
                        sentryAndroidOptions.addIgnoredExceptionForType(JavascriptException.class);
                        if (activity2 != null) {
                            t0.y.d(activity2);
                        }
                        break;
                    default:
                        ReadableMap readableMap2 = (ReadableMap) obj2;
                        ILogger iLogger2 = (ILogger) obj;
                        boolean z = true;
                        if (readableMap2.hasKey("debug") && readableMap2.getBoolean("debug")) {
                            sentryAndroidOptions.setDebug(true);
                        }
                        if (!readableMap2.hasKey("dsn") || readableMap2.getString("dsn") == null) {
                            sentryAndroidOptions.setDsn("");
                        } else {
                            String string3 = readableMap2.getString("dsn");
                            iLogger2.t(r5.INFO, dr0.j("Starting with DSN: '", string3, "'"), new Object[0]);
                            sentryAndroidOptions.setDsn(string3);
                        }
                        if (readableMap2.hasKey("sampleRate")) {
                            sentryAndroidOptions.setSampleRate(Double.valueOf(readableMap2.getDouble("sampleRate")));
                        }
                        if (readableMap2.hasKey("sendClientReports")) {
                            sentryAndroidOptions.setSendClientReports(readableMap2.getBoolean("sendClientReports"));
                        }
                        if (readableMap2.hasKey("maxBreadcrumbs")) {
                            sentryAndroidOptions.setMaxBreadcrumbs(readableMap2.getInt("maxBreadcrumbs"));
                        }
                        if (readableMap2.hasKey("maxCacheItems")) {
                            sentryAndroidOptions.setMaxCacheItems(readableMap2.getInt("maxCacheItems"));
                        }
                        if (readableMap2.hasKey("environment") && readableMap2.getString("environment") != null) {
                            sentryAndroidOptions.setEnvironment(readableMap2.getString("environment"));
                        }
                        if (readableMap2.hasKey("release") && readableMap2.getString("release") != null) {
                            sentryAndroidOptions.setRelease(readableMap2.getString("release"));
                        }
                        if (readableMap2.hasKey("dist") && readableMap2.getString("dist") != null) {
                            sentryAndroidOptions.setDist(readableMap2.getString("dist"));
                        }
                        if (readableMap2.hasKey("enableAutoSessionTracking")) {
                            sentryAndroidOptions.setEnableAutoSessionTracking(readableMap2.getBoolean("enableAutoSessionTracking"));
                        }
                        if (readableMap2.hasKey("sessionTrackingIntervalMillis")) {
                            sentryAndroidOptions.setSessionTrackingIntervalMillis(readableMap2.getInt("sessionTrackingIntervalMillis"));
                        }
                        if (readableMap2.hasKey("shutdownTimeout")) {
                            sentryAndroidOptions.setShutdownTimeoutMillis(readableMap2.getInt("shutdownTimeout"));
                        }
                        if (readableMap2.hasKey("enableNdkScopeSync")) {
                            sentryAndroidOptions.setEnableScopeSync(readableMap2.getBoolean("enableNdkScopeSync"));
                        }
                        if (readableMap2.hasKey("attachStacktrace")) {
                            sentryAndroidOptions.setAttachStacktrace(readableMap2.getBoolean("attachStacktrace"));
                        }
                        if (readableMap2.hasKey("attachThreads")) {
                            sentryAndroidOptions.setAttachThreads(readableMap2.getBoolean("attachThreads"));
                        }
                        if (readableMap2.hasKey("attachScreenshot")) {
                            sentryAndroidOptions.setAttachScreenshot(readableMap2.getBoolean("attachScreenshot"));
                        }
                        if (readableMap2.hasKey("screenshot") && (map4 = readableMap2.getMap("screenshot")) != null) {
                            if (map4.hasKey("maskAllText")) {
                                sentryAndroidOptions.getScreenshot().o(map4.getBoolean("maskAllText"));
                            }
                            if (map4.hasKey("maskAllImages")) {
                                sentryAndroidOptions.getScreenshot().n(map4.getBoolean("maskAllImages"));
                            }
                            if (map4.hasKey("maskedViewClasses") && (array4 = map4.getArray("maskedViewClasses")) != null) {
                                for (int i3 = 0; i3 < array4.size(); i3++) {
                                    sentryAndroidOptions.getScreenshot().b(array4.getString(i3));
                                }
                            }
                            if (map4.hasKey("unmaskedViewClasses") && (array3 = map4.getArray("unmaskedViewClasses")) != null) {
                                for (int i4 = 0; i4 < array3.size(); i4++) {
                                    h2 screenshot = sentryAndroidOptions.getScreenshot();
                                    String string4 = array3.getString(i4);
                                    ((CopyOnWriteArraySet) ((vv6) screenshot).d).add(string4);
                                    ((CopyOnWriteArraySet) ((vv6) screenshot).c).remove(string4);
                                }
                            }
                        }
                        if (readableMap2.hasKey("attachViewHierarchy")) {
                            sentryAndroidOptions.setAttachViewHierarchy(readableMap2.getBoolean("attachViewHierarchy"));
                        }
                        if (readableMap2.hasKey("sendDefaultPii")) {
                            sentryAndroidOptions.setSendDefaultPii(readableMap2.getBoolean("sendDefaultPii"));
                        }
                        if (readableMap2.hasKey("strictTraceContinuation")) {
                            sentryAndroidOptions.setStrictTraceContinuation(readableMap2.getBoolean("strictTraceContinuation"));
                        }
                        if (readableMap2.hasKey("orgId")) {
                            if (readableMap2.getType("orgId") == ReadableType.String) {
                                sentryAndroidOptions.setOrgId(readableMap2.getString("orgId"));
                            } else if (readableMap2.getType("orgId") == ReadableType.Number) {
                                sentryAndroidOptions.setOrgId(String.valueOf((long) readableMap2.getDouble("orgId")));
                            }
                        }
                        if (readableMap2.hasKey("maxQueueSize")) {
                            sentryAndroidOptions.setMaxQueueSize(readableMap2.getInt("maxQueueSize"));
                        }
                        if (readableMap2.hasKey("enableNdk")) {
                            sentryAndroidOptions.setEnableNdk(readableMap2.getBoolean("enableNdk"));
                        }
                        if (readableMap2.hasKey("enableTombstone")) {
                            sentryAndroidOptions.setTombstoneEnabled(readableMap2.getBoolean("enableTombstone"));
                        }
                        if (readableMap2.hasKey("enableHistoricalTombstoneReporting")) {
                            sentryAndroidOptions.setReportHistoricalTombstones(readableMap2.getBoolean("enableHistoricalTombstoneReporting"));
                        }
                        if (readableMap2.hasKey("enableAnrFingerprinting")) {
                            sentryAndroidOptions.setEnableAnrFingerprinting(readableMap2.getBoolean("enableAnrFingerprinting"));
                        }
                        if (readableMap2.hasKey("anrProfilingSampleRate") && readableMap2.getType("anrProfilingSampleRate") == ReadableType.Number) {
                            sentryAndroidOptions.setAnrProfilingSampleRate(Double.valueOf(readableMap2.getDouble("anrProfilingSampleRate")));
                        }
                        if (readableMap2.hasKey("enableNdkAppHangTracking")) {
                            sentryAndroidOptions.setEnableNdkAppHangTracking(readableMap2.getBoolean("enableNdkAppHangTracking"));
                        }
                        if (readableMap2.hasKey("ndkAppHangTimeoutIntervalMillis")) {
                            sentryAndroidOptions.setNdkAppHangTimeoutIntervalMillis(readableMap2.getInt("ndkAppHangTimeoutIntervalMillis"));
                        }
                        if (readableMap2.hasKey("enableNetworkEventBreadcrumbs")) {
                            sentryAndroidOptions.setEnableNetworkEventBreadcrumbs(readableMap2.getBoolean("enableNetworkEventBreadcrumbs"));
                        }
                        if (readableMap2.hasKey("enableActivityLifecycleBreadcrumbs")) {
                            sentryAndroidOptions.setEnableActivityLifecycleBreadcrumbs(readableMap2.getBoolean("enableActivityLifecycleBreadcrumbs"));
                        }
                        if (readableMap2.hasKey("enableAppLifecycleBreadcrumbs")) {
                            sentryAndroidOptions.setEnableAppLifecycleBreadcrumbs(readableMap2.getBoolean("enableAppLifecycleBreadcrumbs"));
                        }
                        if (readableMap2.hasKey("enableSystemEventBreadcrumbs")) {
                            sentryAndroidOptions.setEnableSystemEventBreadcrumbs(readableMap2.getBoolean("enableSystemEventBreadcrumbs"));
                        }
                        if (readableMap2.hasKey("enableAppComponentBreadcrumbs")) {
                            sentryAndroidOptions.setEnableAppComponentBreadcrumbs(readableMap2.getBoolean("enableAppComponentBreadcrumbs"));
                        }
                        if (readableMap2.hasKey("spotlight")) {
                            if (readableMap2.getType("spotlight") == ReadableType.Boolean) {
                                sentryAndroidOptions.setEnableSpotlight(readableMap2.getBoolean("spotlight"));
                                if (readableMap2.hasKey("defaultSidecarUrl")) {
                                    sentryAndroidOptions.setSpotlightConnectionUrl(readableMap2.getString("defaultSidecarUrl"));
                                }
                            } else if (readableMap2.getType("spotlight") == ReadableType.String) {
                                sentryAndroidOptions.setEnableSpotlight(true);
                                sentryAndroidOptions.setSpotlightConnectionUrl(readableMap2.getString("spotlight"));
                            }
                        }
                        v6 v6Var = new v6(false, new u("sentry.javascript.react-native", "8.28.0"));
                        if (readableMap2.hasKey("replaysSessionSampleRate") || readableMap2.hasKey("replaysOnErrorSampleRate")) {
                            v6Var.C(readableMap2.hasKey("replaysSessionSampleRate") ? Double.valueOf(readableMap2.getDouble("replaysSessionSampleRate")) : null);
                            v6Var.B(readableMap2.hasKey("replaysOnErrorSampleRate") ? Double.valueOf(readableMap2.getDouble("replaysOnErrorSampleRate")) : null);
                            if (readableMap2.hasKey("mobileReplayOptions") && (map = readableMap2.getMap("mobileReplayOptions")) != null) {
                                v6Var.o(!map.hasKey("maskAllText") || map.getBoolean("maskAllText"));
                                if (map.hasKey("maskAllImages") && !map.getBoolean("maskAllImages")) {
                                    z = false;
                                }
                                v6Var.n(z);
                                if (!map.hasKey("maskAllVectors") || map.getBoolean("maskAllVectors")) {
                                    v6Var.b("com.horcrux.svg.SvgView");
                                }
                                if (map.hasKey("maskedViewClasses") && (array2 = map.getArray("maskedViewClasses")) != null) {
                                    for (int i5 = 0; i5 < array2.size(); i5++) {
                                        v6Var.b(array2.getString(i5));
                                    }
                                }
                                boolean zHasKey = map.hasKey("unmaskedViewClasses");
                                Object obj3 = ((vv6) v6Var).c;
                                if (zHasKey && (array = map.getArray("unmaskedViewClasses")) != null) {
                                    for (int i6 = 0; i6 < array.size(); i6++) {
                                        String string5 = array.getString(i6);
                                        v6Var.p();
                                        ((CopyOnWriteArraySet) ((vv6) v6Var).d).add(string5);
                                        ((CopyOnWriteArraySet) obj3).remove(string5);
                                    }
                                }
                                if (map.hasKey("captureSurfaceViews")) {
                                    v6Var.q = map.getBoolean("captureSurfaceViews");
                                }
                                if (map.hasKey("screenshotStrategy")) {
                                    if ("canvas".equals(map.getString("screenshotStrategy"))) {
                                        v6Var.p = m4.CANVAS;
                                    } else {
                                        v6Var.p = m4.PIXEL_COPY;
                                    }
                                }
                                if (map.hasKey("networkDetailAllowUrls")) {
                                    v6Var.r = Collections.unmodifiableList(new ArrayList(c.d(map.getArray("networkDetailAllowUrls"))));
                                }
                                if (map.hasKey("networkDetailDenyUrls")) {
                                    v6Var.s = Collections.unmodifiableList(new ArrayList(c.d(map.getArray("networkDetailDenyUrls"))));
                                }
                                if (map.hasKey("networkCaptureBodies")) {
                                    v6Var.t = map.getBoolean("networkCaptureBodies");
                                }
                                if (map.hasKey("networkRequestHeaders")) {
                                    ArrayList arrayListD = c.d(map.getArray("networkRequestHeaders"));
                                    List list = v6.w;
                                    LinkedHashSet linkedHashSet = new LinkedHashSet();
                                    linkedHashSet.addAll(list);
                                    linkedHashSet.addAll(arrayListD);
                                    v6Var.u = Collections.unmodifiableList(new ArrayList(linkedHashSet));
                                }
                                if (map.hasKey("networkResponseHeaders")) {
                                    ArrayList arrayListD2 = c.d(map.getArray("networkResponseHeaders"));
                                    List list2 = v6.w;
                                    LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                                    linkedHashSet2.addAll(list2);
                                    linkedHashSet2.addAll(arrayListD2);
                                    v6Var.v = Collections.unmodifiableList(new ArrayList(linkedHashSet2));
                                }
                                String name = io.sentry.react.replay.a.class.getName();
                                ((CopyOnWriteArraySet) obj3).add(name);
                                ((vv6) v6Var).a = name;
                                ((vv6) v6Var).b = io.sentry.react.replay.b.class.getName();
                            }
                        }
                        sentryAndroidOptions.setSessionReplay(v6Var);
                        if (v6Var.f != null || v6Var.g != null) {
                            sentryAndroidOptions.getReplayController().J(new m());
                        }
                        if (readableMap2.hasKey("_experiments") && (map2 = readableMap2.getMap("_experiments")) != null && map2.hasKey("profilingOptions") && (map3 = map2.getMap("profilingOptions")) != null) {
                            if (map3.hasKey("profileSessionSampleRate")) {
                                if (map3.getType("profileSessionSampleRate") == ReadableType.Number) {
                                    double d = map3.getDouble("profileSessionSampleRate");
                                    sentryAndroidOptions.setProfileSessionSampleRate(Double.valueOf(d));
                                    iLogger2.t(r5.INFO, String.format("UI Profiling profileSessionSampleRate set to: %.2f", Double.valueOf(d)), new Object[0]);
                                } else {
                                    iLogger2.t(r5.WARNING, "UI Profiling profileSessionSampleRate must be a number, ignoring invalid value", new Object[0]);
                                }
                            }
                            if (map3.hasKey("lifecycle")) {
                                if (map3.getType("lifecycle") == ReadableType.String) {
                                    String string6 = map3.getString("lifecycle");
                                    if ("manual".equalsIgnoreCase(string6)) {
                                        sentryAndroidOptions.setProfileLifecycle(u3.MANUAL);
                                        iLogger2.t(r5.INFO, "UI Profile Lifecycle set to MANUAL", new Object[0]);
                                    } else if ("trace".equalsIgnoreCase(string6)) {
                                        sentryAndroidOptions.setProfileLifecycle(u3.TRACE);
                                        iLogger2.t(r5.INFO, "UI Profile Lifecycle set to TRACE", new Object[0]);
                                    }
                                } else {
                                    iLogger2.t(r5.WARNING, "UI Profiling lifecycle must be a string, ignoring invalid value", new Object[0]);
                                }
                            }
                            if (map3.hasKey("startOnAppStart")) {
                                if (map3.getType("startOnAppStart") == ReadableType.Boolean) {
                                    boolean z2 = map3.getBoolean("startOnAppStart");
                                    sentryAndroidOptions.setStartProfilerOnAppStart(z2);
                                    iLogger2.t(r5.INFO, "UI Profiling startOnAppStart set to " + z2, new Object[0]);
                                } else {
                                    iLogger2.t(r5.WARNING, "UI Profiling startOnAppStart must be a boolean, ignoring invalid value", new Object[0]);
                                }
                            }
                        }
                        if (!readableMap2.hasKey("dsn") || (string2 = readableMap2.getString("dsn")) == null) {
                            str = null;
                        } else {
                            try {
                                URI uri = new URI(string2);
                                str = uri.getScheme() + "://" + uri.getHost();
                            } catch (URISyntaxException unused) {
                                str = null;
                            }
                        }
                        sentryAndroidOptions.setBeforeBreadcrumb(new g(str, 3, readableMap2.hasKey("devServerUrl") ? readableMap2.getString("devServerUrl") : null));
                        if (readableMap2.hasKey("enableNativeCrashHandling") && !readableMap2.getBoolean("enableNativeCrashHandling")) {
                            sentryAndroidOptions.getIntegrations().removeIf(new o());
                        }
                        iLogger2.t(r5.INFO, String.format("Native Integrations '%s'", sentryAndroidOptions.getIntegrations()), new Object[0]);
                        break;
                }
            }
        };
        final int i2 = 1;
        d2.b(context, new a(new q4() { // from class: io.sentry.react.n
            public final void a(SentryAndroidOptions sentryAndroidOptions) {
                ReadableMap map;
                ReadableArray array;
                ReadableArray array2;
                String str;
                String string2;
                ReadableMap map2;
                ReadableMap map3;
                ReadableMap map4;
                ReadableArray array3;
                ReadableArray array4;
                int i3 = i2;
                Object obj = iLogger;
                Object obj2 = readableMap;
                switch (i3) {
                    case 0:
                        Activity activity2 = (Activity) obj2;
                        String str2 = (String) obj;
                        u sdkVersion = sentryAndroidOptions.getSdkVersion();
                        if (sdkVersion == null) {
                            sdkVersion = new u("sentry.java.android.react-native", "8.57.0");
                        } else {
                            sdkVersion.x = "sentry.java.android.react-native";
                        }
                        p5.d().b("npm:@sentry/react-native", "8.28.0");
                        if (str2 != null && !str2.equals("8.28.0")) {
                            p5.d().b("npm:@sentry/react-native:ota", str2);
                        }
                        sentryAndroidOptions.setSentryClientName(sdkVersion.x + "/" + sdkVersion.y);
                        sentryAndroidOptions.setNativeSdkName("sentry.native.android.react-native");
                        sentryAndroidOptions.setSdkVersion(sdkVersion);
                        sentryAndroidOptions.setTracesSampleRate(null);
                        sentryAndroidOptions.setTracesSampler(null);
                        sentryAndroidOptions.addIgnoredExceptionForType(JavascriptException.class);
                        if (activity2 != null) {
                            t0.y.d(activity2);
                        }
                        break;
                    default:
                        ReadableMap readableMap2 = (ReadableMap) obj2;
                        ILogger iLogger2 = (ILogger) obj;
                        boolean z = true;
                        if (readableMap2.hasKey("debug") && readableMap2.getBoolean("debug")) {
                            sentryAndroidOptions.setDebug(true);
                        }
                        if (!readableMap2.hasKey("dsn") || readableMap2.getString("dsn") == null) {
                            sentryAndroidOptions.setDsn("");
                        } else {
                            String string3 = readableMap2.getString("dsn");
                            iLogger2.t(r5.INFO, dr0.j("Starting with DSN: '", string3, "'"), new Object[0]);
                            sentryAndroidOptions.setDsn(string3);
                        }
                        if (readableMap2.hasKey("sampleRate")) {
                            sentryAndroidOptions.setSampleRate(Double.valueOf(readableMap2.getDouble("sampleRate")));
                        }
                        if (readableMap2.hasKey("sendClientReports")) {
                            sentryAndroidOptions.setSendClientReports(readableMap2.getBoolean("sendClientReports"));
                        }
                        if (readableMap2.hasKey("maxBreadcrumbs")) {
                            sentryAndroidOptions.setMaxBreadcrumbs(readableMap2.getInt("maxBreadcrumbs"));
                        }
                        if (readableMap2.hasKey("maxCacheItems")) {
                            sentryAndroidOptions.setMaxCacheItems(readableMap2.getInt("maxCacheItems"));
                        }
                        if (readableMap2.hasKey("environment") && readableMap2.getString("environment") != null) {
                            sentryAndroidOptions.setEnvironment(readableMap2.getString("environment"));
                        }
                        if (readableMap2.hasKey("release") && readableMap2.getString("release") != null) {
                            sentryAndroidOptions.setRelease(readableMap2.getString("release"));
                        }
                        if (readableMap2.hasKey("dist") && readableMap2.getString("dist") != null) {
                            sentryAndroidOptions.setDist(readableMap2.getString("dist"));
                        }
                        if (readableMap2.hasKey("enableAutoSessionTracking")) {
                            sentryAndroidOptions.setEnableAutoSessionTracking(readableMap2.getBoolean("enableAutoSessionTracking"));
                        }
                        if (readableMap2.hasKey("sessionTrackingIntervalMillis")) {
                            sentryAndroidOptions.setSessionTrackingIntervalMillis(readableMap2.getInt("sessionTrackingIntervalMillis"));
                        }
                        if (readableMap2.hasKey("shutdownTimeout")) {
                            sentryAndroidOptions.setShutdownTimeoutMillis(readableMap2.getInt("shutdownTimeout"));
                        }
                        if (readableMap2.hasKey("enableNdkScopeSync")) {
                            sentryAndroidOptions.setEnableScopeSync(readableMap2.getBoolean("enableNdkScopeSync"));
                        }
                        if (readableMap2.hasKey("attachStacktrace")) {
                            sentryAndroidOptions.setAttachStacktrace(readableMap2.getBoolean("attachStacktrace"));
                        }
                        if (readableMap2.hasKey("attachThreads")) {
                            sentryAndroidOptions.setAttachThreads(readableMap2.getBoolean("attachThreads"));
                        }
                        if (readableMap2.hasKey("attachScreenshot")) {
                            sentryAndroidOptions.setAttachScreenshot(readableMap2.getBoolean("attachScreenshot"));
                        }
                        if (readableMap2.hasKey("screenshot") && (map4 = readableMap2.getMap("screenshot")) != null) {
                            if (map4.hasKey("maskAllText")) {
                                sentryAndroidOptions.getScreenshot().o(map4.getBoolean("maskAllText"));
                            }
                            if (map4.hasKey("maskAllImages")) {
                                sentryAndroidOptions.getScreenshot().n(map4.getBoolean("maskAllImages"));
                            }
                            if (map4.hasKey("maskedViewClasses") && (array4 = map4.getArray("maskedViewClasses")) != null) {
                                for (int i4 = 0; i4 < array4.size(); i4++) {
                                    sentryAndroidOptions.getScreenshot().b(array4.getString(i4));
                                }
                            }
                            if (map4.hasKey("unmaskedViewClasses") && (array3 = map4.getArray("unmaskedViewClasses")) != null) {
                                for (int i5 = 0; i5 < array3.size(); i5++) {
                                    h2 screenshot = sentryAndroidOptions.getScreenshot();
                                    String string4 = array3.getString(i5);
                                    ((CopyOnWriteArraySet) ((vv6) screenshot).d).add(string4);
                                    ((CopyOnWriteArraySet) ((vv6) screenshot).c).remove(string4);
                                }
                            }
                        }
                        if (readableMap2.hasKey("attachViewHierarchy")) {
                            sentryAndroidOptions.setAttachViewHierarchy(readableMap2.getBoolean("attachViewHierarchy"));
                        }
                        if (readableMap2.hasKey("sendDefaultPii")) {
                            sentryAndroidOptions.setSendDefaultPii(readableMap2.getBoolean("sendDefaultPii"));
                        }
                        if (readableMap2.hasKey("strictTraceContinuation")) {
                            sentryAndroidOptions.setStrictTraceContinuation(readableMap2.getBoolean("strictTraceContinuation"));
                        }
                        if (readableMap2.hasKey("orgId")) {
                            if (readableMap2.getType("orgId") == ReadableType.String) {
                                sentryAndroidOptions.setOrgId(readableMap2.getString("orgId"));
                            } else if (readableMap2.getType("orgId") == ReadableType.Number) {
                                sentryAndroidOptions.setOrgId(String.valueOf((long) readableMap2.getDouble("orgId")));
                            }
                        }
                        if (readableMap2.hasKey("maxQueueSize")) {
                            sentryAndroidOptions.setMaxQueueSize(readableMap2.getInt("maxQueueSize"));
                        }
                        if (readableMap2.hasKey("enableNdk")) {
                            sentryAndroidOptions.setEnableNdk(readableMap2.getBoolean("enableNdk"));
                        }
                        if (readableMap2.hasKey("enableTombstone")) {
                            sentryAndroidOptions.setTombstoneEnabled(readableMap2.getBoolean("enableTombstone"));
                        }
                        if (readableMap2.hasKey("enableHistoricalTombstoneReporting")) {
                            sentryAndroidOptions.setReportHistoricalTombstones(readableMap2.getBoolean("enableHistoricalTombstoneReporting"));
                        }
                        if (readableMap2.hasKey("enableAnrFingerprinting")) {
                            sentryAndroidOptions.setEnableAnrFingerprinting(readableMap2.getBoolean("enableAnrFingerprinting"));
                        }
                        if (readableMap2.hasKey("anrProfilingSampleRate") && readableMap2.getType("anrProfilingSampleRate") == ReadableType.Number) {
                            sentryAndroidOptions.setAnrProfilingSampleRate(Double.valueOf(readableMap2.getDouble("anrProfilingSampleRate")));
                        }
                        if (readableMap2.hasKey("enableNdkAppHangTracking")) {
                            sentryAndroidOptions.setEnableNdkAppHangTracking(readableMap2.getBoolean("enableNdkAppHangTracking"));
                        }
                        if (readableMap2.hasKey("ndkAppHangTimeoutIntervalMillis")) {
                            sentryAndroidOptions.setNdkAppHangTimeoutIntervalMillis(readableMap2.getInt("ndkAppHangTimeoutIntervalMillis"));
                        }
                        if (readableMap2.hasKey("enableNetworkEventBreadcrumbs")) {
                            sentryAndroidOptions.setEnableNetworkEventBreadcrumbs(readableMap2.getBoolean("enableNetworkEventBreadcrumbs"));
                        }
                        if (readableMap2.hasKey("enableActivityLifecycleBreadcrumbs")) {
                            sentryAndroidOptions.setEnableActivityLifecycleBreadcrumbs(readableMap2.getBoolean("enableActivityLifecycleBreadcrumbs"));
                        }
                        if (readableMap2.hasKey("enableAppLifecycleBreadcrumbs")) {
                            sentryAndroidOptions.setEnableAppLifecycleBreadcrumbs(readableMap2.getBoolean("enableAppLifecycleBreadcrumbs"));
                        }
                        if (readableMap2.hasKey("enableSystemEventBreadcrumbs")) {
                            sentryAndroidOptions.setEnableSystemEventBreadcrumbs(readableMap2.getBoolean("enableSystemEventBreadcrumbs"));
                        }
                        if (readableMap2.hasKey("enableAppComponentBreadcrumbs")) {
                            sentryAndroidOptions.setEnableAppComponentBreadcrumbs(readableMap2.getBoolean("enableAppComponentBreadcrumbs"));
                        }
                        if (readableMap2.hasKey("spotlight")) {
                            if (readableMap2.getType("spotlight") == ReadableType.Boolean) {
                                sentryAndroidOptions.setEnableSpotlight(readableMap2.getBoolean("spotlight"));
                                if (readableMap2.hasKey("defaultSidecarUrl")) {
                                    sentryAndroidOptions.setSpotlightConnectionUrl(readableMap2.getString("defaultSidecarUrl"));
                                }
                            } else if (readableMap2.getType("spotlight") == ReadableType.String) {
                                sentryAndroidOptions.setEnableSpotlight(true);
                                sentryAndroidOptions.setSpotlightConnectionUrl(readableMap2.getString("spotlight"));
                            }
                        }
                        v6 v6Var = new v6(false, new u("sentry.javascript.react-native", "8.28.0"));
                        if (readableMap2.hasKey("replaysSessionSampleRate") || readableMap2.hasKey("replaysOnErrorSampleRate")) {
                            v6Var.C(readableMap2.hasKey("replaysSessionSampleRate") ? Double.valueOf(readableMap2.getDouble("replaysSessionSampleRate")) : null);
                            v6Var.B(readableMap2.hasKey("replaysOnErrorSampleRate") ? Double.valueOf(readableMap2.getDouble("replaysOnErrorSampleRate")) : null);
                            if (readableMap2.hasKey("mobileReplayOptions") && (map = readableMap2.getMap("mobileReplayOptions")) != null) {
                                v6Var.o(!map.hasKey("maskAllText") || map.getBoolean("maskAllText"));
                                if (map.hasKey("maskAllImages") && !map.getBoolean("maskAllImages")) {
                                    z = false;
                                }
                                v6Var.n(z);
                                if (!map.hasKey("maskAllVectors") || map.getBoolean("maskAllVectors")) {
                                    v6Var.b("com.horcrux.svg.SvgView");
                                }
                                if (map.hasKey("maskedViewClasses") && (array2 = map.getArray("maskedViewClasses")) != null) {
                                    for (int i6 = 0; i6 < array2.size(); i6++) {
                                        v6Var.b(array2.getString(i6));
                                    }
                                }
                                boolean zHasKey = map.hasKey("unmaskedViewClasses");
                                Object obj3 = ((vv6) v6Var).c;
                                if (zHasKey && (array = map.getArray("unmaskedViewClasses")) != null) {
                                    for (int i7 = 0; i7 < array.size(); i7++) {
                                        String string5 = array.getString(i7);
                                        v6Var.p();
                                        ((CopyOnWriteArraySet) ((vv6) v6Var).d).add(string5);
                                        ((CopyOnWriteArraySet) obj3).remove(string5);
                                    }
                                }
                                if (map.hasKey("captureSurfaceViews")) {
                                    v6Var.q = map.getBoolean("captureSurfaceViews");
                                }
                                if (map.hasKey("screenshotStrategy")) {
                                    if ("canvas".equals(map.getString("screenshotStrategy"))) {
                                        v6Var.p = m4.CANVAS;
                                    } else {
                                        v6Var.p = m4.PIXEL_COPY;
                                    }
                                }
                                if (map.hasKey("networkDetailAllowUrls")) {
                                    v6Var.r = Collections.unmodifiableList(new ArrayList(c.d(map.getArray("networkDetailAllowUrls"))));
                                }
                                if (map.hasKey("networkDetailDenyUrls")) {
                                    v6Var.s = Collections.unmodifiableList(new ArrayList(c.d(map.getArray("networkDetailDenyUrls"))));
                                }
                                if (map.hasKey("networkCaptureBodies")) {
                                    v6Var.t = map.getBoolean("networkCaptureBodies");
                                }
                                if (map.hasKey("networkRequestHeaders")) {
                                    ArrayList arrayListD = c.d(map.getArray("networkRequestHeaders"));
                                    List list = v6.w;
                                    LinkedHashSet linkedHashSet = new LinkedHashSet();
                                    linkedHashSet.addAll(list);
                                    linkedHashSet.addAll(arrayListD);
                                    v6Var.u = Collections.unmodifiableList(new ArrayList(linkedHashSet));
                                }
                                if (map.hasKey("networkResponseHeaders")) {
                                    ArrayList arrayListD2 = c.d(map.getArray("networkResponseHeaders"));
                                    List list2 = v6.w;
                                    LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                                    linkedHashSet2.addAll(list2);
                                    linkedHashSet2.addAll(arrayListD2);
                                    v6Var.v = Collections.unmodifiableList(new ArrayList(linkedHashSet2));
                                }
                                String name = io.sentry.react.replay.a.class.getName();
                                ((CopyOnWriteArraySet) obj3).add(name);
                                ((vv6) v6Var).a = name;
                                ((vv6) v6Var).b = io.sentry.react.replay.b.class.getName();
                            }
                        }
                        sentryAndroidOptions.setSessionReplay(v6Var);
                        if (v6Var.f != null || v6Var.g != null) {
                            sentryAndroidOptions.getReplayController().J(new m());
                        }
                        if (readableMap2.hasKey("_experiments") && (map2 = readableMap2.getMap("_experiments")) != null && map2.hasKey("profilingOptions") && (map3 = map2.getMap("profilingOptions")) != null) {
                            if (map3.hasKey("profileSessionSampleRate")) {
                                if (map3.getType("profileSessionSampleRate") == ReadableType.Number) {
                                    double d = map3.getDouble("profileSessionSampleRate");
                                    sentryAndroidOptions.setProfileSessionSampleRate(Double.valueOf(d));
                                    iLogger2.t(r5.INFO, String.format("UI Profiling profileSessionSampleRate set to: %.2f", Double.valueOf(d)), new Object[0]);
                                } else {
                                    iLogger2.t(r5.WARNING, "UI Profiling profileSessionSampleRate must be a number, ignoring invalid value", new Object[0]);
                                }
                            }
                            if (map3.hasKey("lifecycle")) {
                                if (map3.getType("lifecycle") == ReadableType.String) {
                                    String string6 = map3.getString("lifecycle");
                                    if ("manual".equalsIgnoreCase(string6)) {
                                        sentryAndroidOptions.setProfileLifecycle(u3.MANUAL);
                                        iLogger2.t(r5.INFO, "UI Profile Lifecycle set to MANUAL", new Object[0]);
                                    } else if ("trace".equalsIgnoreCase(string6)) {
                                        sentryAndroidOptions.setProfileLifecycle(u3.TRACE);
                                        iLogger2.t(r5.INFO, "UI Profile Lifecycle set to TRACE", new Object[0]);
                                    }
                                } else {
                                    iLogger2.t(r5.WARNING, "UI Profiling lifecycle must be a string, ignoring invalid value", new Object[0]);
                                }
                            }
                            if (map3.hasKey("startOnAppStart")) {
                                if (map3.getType("startOnAppStart") == ReadableType.Boolean) {
                                    boolean z2 = map3.getBoolean("startOnAppStart");
                                    sentryAndroidOptions.setStartProfilerOnAppStart(z2);
                                    iLogger2.t(r5.INFO, "UI Profiling startOnAppStart set to " + z2, new Object[0]);
                                } else {
                                    iLogger2.t(r5.WARNING, "UI Profiling startOnAppStart must be a boolean, ignoring invalid value", new Object[0]);
                                }
                            }
                        }
                        if (!readableMap2.hasKey("dsn") || (string2 = readableMap2.getString("dsn")) == null) {
                            str = null;
                        } else {
                            try {
                                URI uri = new URI(string2);
                                str = uri.getScheme() + "://" + uri.getHost();
                            } catch (URISyntaxException unused) {
                                str = null;
                            }
                        }
                        sentryAndroidOptions.setBeforeBreadcrumb(new g(str, 3, readableMap2.hasKey("devServerUrl") ? readableMap2.getString("devServerUrl") : null));
                        if (readableMap2.hasKey("enableNativeCrashHandling") && !readableMap2.getBoolean("enableNativeCrashHandling")) {
                            sentryAndroidOptions.getIntegrations().removeIf(new o());
                        }
                        iLogger2.t(r5.INFO, String.format("Native Integrations '%s'", sentryAndroidOptions.getIntegrations()), new Object[0]);
                        break;
                }
            }
        }, q4Var, b2Var, new b2(2)), new t0(1));
    }

    public static HashMap c(ReadableMap readableMap) {
        ReadableMap map;
        HashMap hashMap = readableMap.toHashMap();
        ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = readableMap.keySetIterator();
        while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
            String strNextKey = readableMapKeySetIteratorKeySetIterator.nextKey();
            if (readableMap.getType(strNextKey) == ReadableType.Map && (map = readableMap.getMap(strNextKey)) != null) {
                hashMap.put(strNextKey, c(map));
            }
        }
        return hashMap;
    }

    public static ArrayList d(ReadableArray readableArray) {
        String string;
        ArrayList arrayList = new ArrayList();
        if (readableArray != null) {
            for (int i = 0; i < readableArray.size(); i++) {
                if (readableArray.getType(i) == ReadableType.String && (string = readableArray.getString(i)) != null) {
                    arrayList.add(string);
                }
            }
        }
        return arrayList;
    }
}
