package io.invertase.firebase.app;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableMap;
import defpackage.co6;
import io.github.expo.kolibri.binary.StringScratchKt;
import io.invertase.firebase.common.ReactNativeFirebaseModule;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class ReactNativeFirebaseAppModule extends ReactNativeFirebaseModule {
    private static final String TAG = "App";
    public static Map<String, String> authDomains = new HashMap();

    public ReactNativeFirebaseAppModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext, TAG);
    }

    public static void configureAuthDomain(String str, String str2) {
        if (str2 == null) {
            authDomains.remove(str);
            return;
        }
        Log.d(TAG, str + " custom authDomain " + str2);
        authDomains.put(str, str2);
    }

    @ReactMethod
    public void deleteApp(String str, Promise promise) {
        l92 l92VarE = l92.e(str);
        if (l92VarE.f.compareAndSet(false, true)) {
            synchronized (l92.k) {
                l92.l.remove(l92VarE.b);
            }
            Iterator it = l92VarE.j.iterator();
            if (it.hasNext()) {
                throw pa3.f(it);
            }
        }
        promise.resolve(null);
    }

    @ReactMethod
    public void eventsAddListener(String str) {
        lr5 lr5Var = lr5.g;
        synchronized (lr5Var.c) {
            try {
                lr5Var.f++;
                boolean zContainsKey = lr5Var.c.containsKey(str);
                HashMap map = lr5Var.c;
                if (zContainsKey) {
                    lr5Var.c.put(str, Integer.valueOf(((Integer) map.get(str)).intValue() + 1));
                } else {
                    map.put(str, 1);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        lr5Var.b.post(new h35(11, lr5Var));
    }

    @ReactMethod
    public void eventsGetListeners(Promise promise) {
        lr5 lr5Var = lr5.g;
        lr5Var.getClass();
        WritableMap writableMapCreateMap = Arguments.createMap();
        WritableMap writableMapCreateMap2 = Arguments.createMap();
        writableMapCreateMap.putInt("listeners", lr5Var.f);
        writableMapCreateMap.putInt("queued", lr5Var.a.size());
        synchronized (lr5Var.c) {
            try {
                for (Map.Entry entry : lr5Var.c.entrySet()) {
                    writableMapCreateMap2.putInt((String) entry.getKey(), ((Integer) entry.getValue()).intValue());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        writableMapCreateMap.putMap("events", writableMapCreateMap2);
        promise.resolve(writableMapCreateMap);
    }

    @ReactMethod
    public void eventsNotifyReady(Boolean bool) {
        lr5 lr5Var = lr5.g;
        lr5Var.b.post(new wp5(lr5Var, 2, bool));
    }

    @ReactMethod
    public void eventsPing(String str, ReadableMap readableMap, Promise promise) {
        lr5 lr5Var = lr5.g;
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.merge(readableMap);
        lr5Var.b(new kr5(str, writableMapCreateMap));
        WritableMap writableMapCreateMap2 = Arguments.createMap();
        writableMapCreateMap2.merge(readableMap);
        promise.resolve(writableMapCreateMap2);
    }

    @ReactMethod
    public void eventsRemoveListener(String str, Boolean bool) {
        lr5 lr5Var = lr5.g;
        synchronized (lr5Var.c) {
            try {
                if (lr5Var.c.containsKey(str)) {
                    int iIntValue = ((Integer) lr5Var.c.get(str)).intValue();
                    if (iIntValue <= 1 || bool.booleanValue()) {
                        lr5Var.c.remove(str);
                    } else {
                        lr5Var.c.put(str, Integer.valueOf(iIntValue - 1));
                    }
                    int i = lr5Var.f;
                    if (!bool.booleanValue()) {
                        iIntValue = 1;
                    }
                    lr5Var.f = i - iIntValue;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // io.invertase.firebase.common.ReactNativeFirebaseModule
    public Map<String, Object> getConstants() {
        ArrayList arrayList;
        HashMap map = new HashMap();
        ArrayList arrayList2 = new ArrayList();
        getReactApplicationContext();
        synchronized (l92.k) {
            arrayList = new ArrayList(l92.l.values());
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(ml6.n((l92) it.next()));
        }
        map.put("NATIVE_FIREBASE_APPS", arrayList2);
        mr5.b.getClass();
        map.put("FIREBASE_RAW_JSON", "{\"analytics_auto_collection_enabled\":true,\"google_analytics_automatic_screen_reporting_enabled\":false,\"messaging_android_notification_channel_id\":\"default\",\"messaging_android_notification_color\":\"@color/notification_icon_color\"}");
        return map;
    }

    @Override // io.invertase.firebase.common.ReactNativeFirebaseModule
    public void initialize() {
        super.initialize();
        lr5 lr5Var = lr5.g;
        lr5Var.b.post(new wp5(lr5Var, 3, getContext()));
    }

    @ReactMethod
    public void initializeApp(ReadableMap readableMap, ReadableMap readableMap2, Promise promise) {
        ReactContext context = getContext();
        String string = readableMap2.getString("name");
        String string2 = readableMap.getString("apiKey");
        lq7.j(string2, "ApiKey must be set.");
        String string3 = readableMap.getString("appId");
        lq7.j(string3, "ApplicationId must be set.");
        String string4 = readableMap.getString("projectId");
        String string5 = readableMap.getString("databaseURL");
        String string6 = readableMap.hasKey("measurementId") ? readableMap.getString("measurementId") : null;
        String string7 = readableMap.getString("storageBucket");
        String string8 = readableMap.getString("messagingSenderId");
        l92 l92VarH = string.equals("[DEFAULT]") ? l92.h(new y92(string3, string2, string5, string6, string8, string7, string4), context, "[DEFAULT]") : l92.h(new y92(string3, string2, string5, string6, string8, string7, string4), context, string);
        if (readableMap2.hasKey("automaticDataCollectionEnabled")) {
            l92VarH.l(Boolean.valueOf(readableMap2.getBoolean("automaticDataCollectionEnabled")));
        }
        if (readableMap2.hasKey("automaticResourceManagement")) {
            boolean z = readableMap2.getBoolean("automaticResourceManagement");
            l92VarH.a();
            if (l92VarH.e.compareAndSet(!z, z)) {
                boolean z2 = tv.B.x.get();
                if (z && z2) {
                    l92VarH.k(true);
                } else if (!z && z2) {
                    l92VarH.k(false);
                }
            }
        }
        configureAuthDomain(readableMap2.getString("name"), readableMap.getString("authDomain"));
        promise.resolve(Arguments.makeNativeMap(ml6.n(l92VarH)));
    }

    @ReactMethod
    public void jsonGetAll(Promise promise) {
        mr5 mr5Var = mr5.b;
        mr5Var.getClass();
        WritableMap writableMapCreateMap = Arguments.createMap();
        JSONObject jSONObject = mr5Var.a;
        JSONArray jSONArrayNames = jSONObject.names();
        for (int i = 0; i < jSONArrayNames.length(); i++) {
            try {
                String string = jSONArrayNames.getString(i);
                co6.e(writableMapCreateMap, jSONObject.get(string), string);
            } catch (JSONException unused) {
            }
        }
        promise.resolve(writableMapCreateMap);
    }

    @ReactMethod
    public void metaGetAll(Promise promise) {
        ApplicationInfo applicationInfo;
        Bundle bundle = null;
        try {
            Context context = qs5.e;
            PackageManager packageManager = context.getPackageManager();
            if (packageManager != null && (applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), StringScratchKt.STRING_SCRATCH_MIN_CAPACITY)) != null) {
                bundle = applicationInfo.metaData;
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        WritableMap writableMapCreateMap = Arguments.createMap();
        if (bundle != null) {
            for (String str : bundle.keySet()) {
                if (str.startsWith("rnfirebase_")) {
                    Object obj = bundle.get(str);
                    if (obj == null) {
                        writableMapCreateMap.putNull(str);
                    } else if (obj instanceof String) {
                        writableMapCreateMap.putString(str, (String) obj);
                    } else if (obj instanceof Boolean) {
                        writableMapCreateMap.putBoolean(str, ((Boolean) obj).booleanValue());
                    }
                }
            }
        }
        promise.resolve(writableMapCreateMap);
    }

    @ReactMethod
    public void preferencesClearAll(Promise promise) {
        rr5.z.O().edit().clear().apply();
        promise.resolve(null);
    }

    @ReactMethod
    public void preferencesGetAll(Promise promise) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        for (Map.Entry<String, ?> entry : rr5.z.O().getAll().entrySet()) {
            co6.e(writableMapCreateMap, entry.getValue(), entry.getKey());
        }
        promise.resolve(writableMapCreateMap);
    }

    @ReactMethod
    public void preferencesSetBool(String str, boolean z, Promise promise) {
        rr5.z.O().edit().putBoolean(str, z).apply();
        promise.resolve(null);
    }

    @ReactMethod
    public void preferencesSetString(String str, String str2, Promise promise) {
        rr5.z.O().edit().putString(str, str2).apply();
        promise.resolve(null);
    }

    @ReactMethod
    public void setAutomaticDataCollectionEnabled(String str, Boolean bool) {
        l92.e(str).l(bool);
    }

    @ReactMethod
    public void addListener(String str) {
    }

    @ReactMethod
    public void removeListeners(Integer num) {
    }
}
