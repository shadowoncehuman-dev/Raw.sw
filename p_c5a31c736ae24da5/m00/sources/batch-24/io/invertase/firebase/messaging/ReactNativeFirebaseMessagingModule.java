package io.invertase.firebase.messaging;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.facebook.react.bridge.ActivityEventListener;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapKeySetIterator;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.bridge.WritableNativeMap;
import com.google.firebase.messaging.FirebaseMessaging;
import defpackage.qr5;
import io.invertase.firebase.common.ReactNativeFirebaseModule;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class ReactNativeFirebaseMessagingModule extends ReactNativeFirebaseModule implements ActivityEventListener {
    private static final String TAG = "Messaging";
    ReadableMap initialNotification;
    private HashMap<String, Boolean> initialNotificationMap;

    public ReactNativeFirebaseMessagingModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext, TAG);
        this.initialNotification = null;
        this.initialNotificationMap = new HashMap<>();
        reactApplicationContext.addActivityEventListener(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object lambda$deleteToken$8(FirebaseMessaging firebaseMessaging) {
        q23.d(firebaseMessaging.b());
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$deleteToken$9(Promise promise, p77 p77Var) {
        if (p77Var.g()) {
            promise.resolve(p77Var.e());
        } else {
            ReactNativeFirebaseModule.rejectPromiseWithExceptionMap(promise, p77Var.d());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String lambda$getToken$6(FirebaseMessaging firebaseMessaging) {
        return (String) q23.d(firebaseMessaging.g());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getToken$7(Promise promise, p77 p77Var) {
        if (p77Var.g()) {
            promise.resolve(p77Var.e());
        } else {
            ReactNativeFirebaseModule.rejectPromiseWithExceptionMap(promise, p77Var.d());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Boolean lambda$hasPermission$10() {
        return Boolean.valueOf(new kq4(getReactApplicationContext()).b.areNotificationsEnabled());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$hasPermission$11(Promise promise, p77 p77Var) {
        if (p77Var.g()) {
            promise.resolve(Integer.valueOf(((Boolean) p77Var.e()).booleanValue() ? 1 : 0));
        } else {
            ReactNativeFirebaseModule.rejectPromiseWithExceptionMap(promise, p77Var.d());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Object lambda$isNotificationDelegationEnabled$2() {
        ua1.o(FirebaseMessaging.d().b);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$isNotificationDelegationEnabled$3(Promise promise, p77 p77Var) {
        if (p77Var.g()) {
            promise.resolve(p77Var.e());
        } else {
            ReactNativeFirebaseModule.rejectPromiseWithExceptionMap(promise, p77Var.d());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Object lambda$sendMessage$12(ReadableMap readableMap) {
        FirebaseMessaging firebaseMessagingD = FirebaseMessaging.d();
        String string = readableMap.getString("to");
        Bundle bundle = new Bundle();
        ok okVar = new ok(0);
        if (TextUtils.isEmpty(string)) {
            p70.s(dr0.i("Invalid to: ", string));
            return null;
        }
        bundle.putString("google.to", string);
        if (readableMap.hasKey("ttl")) {
            bundle.putString("google.ttl", String.valueOf(readableMap.getInt("ttl")));
        }
        if (readableMap.hasKey("messageId")) {
            bundle.putString("google.message_id", readableMap.getString("messageId"));
        }
        if (readableMap.hasKey("messageType")) {
            bundle.putString("message_type", readableMap.getString("messageType"));
        }
        if (readableMap.hasKey("collapseKey")) {
            bundle.putString("collapse_key", readableMap.getString("collapseKey"));
        }
        if (readableMap.hasKey("data")) {
            ReadableMap map = readableMap.getMap("data");
            ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = map.keySetIterator();
            while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
                String strNextKey = readableMapKeySetIteratorKeySetIterator.nextKey();
                okVar.put(strNextKey, map.getString(strNextKey));
            }
        }
        Bundle bundle2 = new Bundle();
        Iterator it = ((ik) okVar.entrySet()).iterator();
        while (true) {
            lk lkVar = (lk) it;
            if (!lkVar.hasNext()) {
                break;
            }
            lkVar.next();
            bundle2.putString((String) lkVar.getKey(), (String) lkVar.getValue());
        }
        bundle2.putAll(bundle);
        bundle.remove("from");
        Context context = firebaseMessagingD.b;
        if (TextUtils.isEmpty(bundle2.getString("google.to"))) {
            p70.s("Missing 'to'");
            return null;
        }
        Intent intent = new Intent("com.google.android.gcm.intent.SEND");
        Intent intent2 = new Intent();
        intent2.setPackage("com.google.example.invalidpackage");
        intent.putExtra("app", PendingIntent.getBroadcast(context, 0, intent2, 67108864));
        intent.setPackage("com.google.android.gms");
        intent.putExtras(bundle2);
        context.sendOrderedBroadcast(intent, "com.google.android.gtalkservice.permission.GTALK_SERVICE");
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$sendMessage$13(Promise promise, p77 p77Var) {
        if (p77Var.g()) {
            promise.resolve(p77Var.e());
        } else {
            ReactNativeFirebaseModule.rejectPromiseWithExceptionMap(promise, p77Var.d());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Object lambda$setAutoInitEnabled$0(Boolean bool) {
        FirebaseMessaging firebaseMessagingD = FirebaseMessaging.d();
        boolean zBooleanValue = bool.booleanValue();
        hb hbVar = firebaseMessagingD.e;
        synchronized (hbVar) {
            try {
                hbVar.s();
                x92 x92Var = (x92) hbVar.z;
                if (x92Var != null) {
                    ((lu1) ((i27) hbVar.y)).c(x92Var);
                    hbVar.z = null;
                }
                l92 l92Var = ((FirebaseMessaging) hbVar.B).a;
                l92Var.a();
                SharedPreferences.Editor editorEdit = l92Var.a.getSharedPreferences("com.google.firebase.messaging", 0).edit();
                editorEdit.putBoolean("auto_init", zBooleanValue);
                editorEdit.apply();
                if (zBooleanValue) {
                    ((FirebaseMessaging) hbVar.B).k();
                }
                hbVar.A = bool;
            } catch (Throwable th) {
                throw th;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$setAutoInitEnabled$1(Promise promise, p77 p77Var) {
        if (p77Var.g()) {
            promise.resolve(Boolean.valueOf(FirebaseMessaging.d().e.t()));
        } else {
            ReactNativeFirebaseModule.rejectPromiseWithExceptionMap(promise, p77Var.d());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Object lambda$setDeliveryMetricsExportToBigQuery$16(Boolean bool) {
        FirebaseMessaging firebaseMessagingD = FirebaseMessaging.d();
        boolean zBooleanValue = bool.booleanValue();
        firebaseMessagingD.getClass();
        l92 l92VarD = l92.d();
        l92VarD.a();
        l92VarD.a.getSharedPreferences("com.google.firebase.messaging", 0).edit().putBoolean("export_to_big_query", zBooleanValue).apply();
        ve2.D(firebaseMessagingD.b, firebaseMessagingD.c, firebaseMessagingD.j());
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$setDeliveryMetricsExportToBigQuery$17(Promise promise, p77 p77Var) {
        if (!p77Var.g()) {
            ReactNativeFirebaseModule.rejectPromiseWithExceptionMap(promise, p77Var.d());
        } else {
            FirebaseMessaging.d().getClass();
            promise.resolve(Boolean.valueOf(u53.n()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Object lambda$setNotificationDelegationEnabled$4(Boolean bool) {
        or8 or8VarR;
        FirebaseMessaging firebaseMessagingD = FirebaseMessaging.d();
        boolean zBooleanValue = bool.booleanValue();
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = firebaseMessagingD.f;
        Context context = firebaseMessagingD.b;
        if (Build.VERSION.SDK_INT >= 29) {
            t77 t77Var = new t77();
            scheduledThreadPoolExecutor.execute(new xg5(context, zBooleanValue, t77Var));
            or8VarR = t77Var.a;
        } else {
            or8VarR = q23.r(null);
        }
        or8VarR.c(new wj(2), new u92(firebaseMessagingD, 0));
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$setNotificationDelegationEnabled$5(Promise promise, p77 p77Var) {
        if (p77Var.g()) {
            promise.resolve(Boolean.valueOf(ua1.o(FirebaseMessaging.d().b)));
        } else {
            ReactNativeFirebaseModule.rejectPromiseWithExceptionMap(promise, p77Var.d());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$subscribeToTopic$14(Promise promise, p77 p77Var) {
        if (p77Var.g()) {
            promise.resolve(p77Var.e());
        } else {
            ReactNativeFirebaseModule.rejectPromiseWithExceptionMap(promise, p77Var.d());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$unsubscribeFromTopic$15(Promise promise, p77 p77Var) {
        if (p77Var.g()) {
            promise.resolve(p77Var.e());
        } else {
            ReactNativeFirebaseModule.rejectPromiseWithExceptionMap(promise, p77Var.d());
        }
    }

    private WritableMap popRemoteMessageMapFromMessagingStore(String str) {
        if (z98.B == null) {
            z98 z98Var = new z98(28);
            z98Var.y = new bj4(4);
            z98.B = z98Var;
        }
        ((bj4) z98.B.y).getClass();
        WritableMap writableMap = null;
        String string = r21.z.p().getString(str, null);
        if (string != null) {
            try {
                WritableMap writableMapZ = qs5.z(new JSONObject(string));
                writableMapZ.putString("to", str);
                writableMap = writableMapZ;
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
        bj4.d(str);
        return writableMap;
    }

    @ReactMethod
    public void deleteToken(String str, String str2, Promise promise) {
        FirebaseMessaging firebaseMessaging = (FirebaseMessaging) l92.e(str).b(FirebaseMessaging.class);
        q23.g(new pr5(firebaseMessaging, 0), getExecutor()).h(new jr5(promise, 14));
    }

    @Override // io.invertase.firebase.common.ReactNativeFirebaseModule
    public Map<String, Object> getConstants() {
        HashMap map = new HashMap();
        map.put("isAutoInitEnabled", Boolean.valueOf(FirebaseMessaging.d().e.t()));
        FirebaseMessaging.d().getClass();
        map.put("isDeliveryMetricsExportToBigQueryEnabled", Boolean.valueOf(u53.n()));
        map.put("isNotificationDelegationEnabled", Boolean.valueOf(ua1.o(FirebaseMessaging.d().b)));
        return map;
    }

    @ReactMethod
    public void getInitialNotification(Promise promise) {
        ReadableMap readableMap = this.initialNotification;
        if (readableMap != null) {
            promise.resolve(readableMap);
            this.initialNotification = null;
            return;
        }
        Activity currentActivity = getCurrentActivity();
        if (currentActivity != null) {
            Intent intent = currentActivity.getIntent();
            if (intent != null && intent.getExtras() != null) {
                String string = intent.getExtras().getString("google.message_id");
                if (string == null) {
                    string = intent.getExtras().getString("message_id");
                }
                if (string != null && this.initialNotificationMap.get(string) == null) {
                    i16 i16Var = (i16) qr5.a.get(string);
                    WritableMap writableMapPopRemoteMessageMapFromMessagingStore = i16Var == null ? popRemoteMessageMapFromMessagingStore(string) : f66.A(i16Var);
                    if (writableMapPopRemoteMessageMapFromMessagingStore != null) {
                        promise.resolve(writableMapPopRemoteMessageMapFromMessagingStore);
                        this.initialNotificationMap.put(string, Boolean.TRUE);
                        return;
                    }
                }
            }
        } else {
            Log.w(TAG, "Attempt to call getInitialNotification failed. The current activity is not ready, try calling the method later in the React lifecycle.");
        }
        promise.resolve(null);
    }

    @ReactMethod
    public void getToken(String str, String str2, Promise promise) {
        FirebaseMessaging firebaseMessaging = (FirebaseMessaging) l92.e(str).b(FirebaseMessaging.class);
        q23.g(new pr5(firebaseMessaging, 1), getExecutor()).h(new jr5(promise, 18));
    }

    @ReactMethod
    public void hasPermission(Promise promise) {
        q23.g(new l60(3, this), getExecutor()).h(new jr5(promise, 17));
    }

    @ReactMethod
    public void isNotificationDelegationEnabled(Promise promise) {
        q23.g(new nr5(), getExecutor()).h(new jr5(promise, 16));
    }

    public void onNewIntent(Intent intent) {
        if (intent == null || intent.getExtras() == null) {
            return;
        }
        String string = intent.getExtras().getString("google.message_id");
        if (string == null) {
            string = intent.getExtras().getString("message_id");
        }
        if (string != null) {
            HashMap map = qr5.a;
            i16 i16Var = (i16) map.get(string);
            WritableMap writableMapPopRemoteMessageMapFromMessagingStore = i16Var == null ? popRemoteMessageMapFromMessagingStore(string) : f66.A(i16Var);
            if (writableMapPopRemoteMessageMapFromMessagingStore != null) {
                WritableNativeMap writableNativeMap = new WritableNativeMap();
                writableNativeMap.merge(writableMapPopRemoteMessageMapFromMessagingStore);
                this.initialNotification = writableNativeMap;
                map.remove(string);
                lr5.g.b(new kr5("messaging_notification_opened", writableMapPopRemoteMessageMapFromMessagingStore));
            }
        }
    }

    @ReactMethod
    public void sendMessage(ReadableMap readableMap, Promise promise) {
        q23.g(new l60(4, readableMap), getExecutor()).h(new jr5(promise, 19));
    }

    @ReactMethod
    public void setAutoInitEnabled(Boolean bool, Promise promise) {
        q23.g(new or5(bool, 1), getExecutor()).h(new jr5(promise, 15));
    }

    @ReactMethod
    public void setDeliveryMetricsExportToBigQuery(Boolean bool, Promise promise) {
        q23.g(new or5(bool, 2), getExecutor()).h(new jr5(promise, 11));
    }

    @ReactMethod
    public void setNotificationDelegationEnabled(Boolean bool, Promise promise) {
        q23.g(new or5(bool, 0), getExecutor()).h(new jr5(promise, 12));
    }

    @ReactMethod
    public void subscribeToTopic(String str, Promise promise) {
        or8 or8Var = FirebaseMessaging.d().h;
        t92 t92Var = new t92(str, 0);
        or8Var.getClass();
        h30 h30Var = y77.a;
        or8 or8Var2 = new or8();
        or8Var.b.e(new gh8(h30Var, t92Var, or8Var2));
        or8Var.p();
        or8Var2.h(new jr5(promise, 13));
    }

    @ReactMethod
    public void unsubscribeFromTopic(String str, Promise promise) {
        or8 or8Var = FirebaseMessaging.d().h;
        t92 t92Var = new t92(str, 1);
        or8Var.getClass();
        h30 h30Var = y77.a;
        or8 or8Var2 = new or8();
        or8Var.b.e(new gh8(h30Var, t92Var, or8Var2));
        or8Var.p();
        or8Var2.h(new jr5(promise, 20));
    }

    public void onActivityResult(Activity activity, int i, int i2, Intent intent) {
    }
}
