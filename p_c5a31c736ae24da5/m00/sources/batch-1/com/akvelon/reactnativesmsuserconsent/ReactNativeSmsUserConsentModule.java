package com.akvelon.reactnativesmsuserconsent;

import android.app.Activity;
import android.content.IntentFilter;
import android.os.Build;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import defpackage.bs6;
import defpackage.bv0;
import defpackage.td;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class ReactNativeSmsUserConsentModule extends ReactContextBaseJavaModule {
    private static final String AKV_SMS_RETRIEVED = "AKV_SMS_RETRIEVED";
    private static final String AKV_SMS_RETRIEVE_ERROR = "AKV_SMS_RETRIEVE_ERROR";
    private bs6 broadcastReceiver;
    private cs6 listener;
    public ReactApplicationContext reactContext;

    public ReactNativeSmsUserConsentModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        this.reactContext = reactApplicationContext;
        cs6 cs6Var = new cs6();
        cs6Var.x = this;
        this.listener = cs6Var;
    }

    private void resubscribe() {
        try {
            unsubscribe();
            try {
                subscribe();
            } catch (hl5 e) {
                sendErrorEventToJs(e);
            }
        } catch (hl5 e2) {
            sendErrorEventToJs(e2);
        }
    }

    private void sendErrorEventToJs(hl5 hl5Var) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString(hl5Var.x, hl5Var.getMessage());
        ((DeviceEventManagerModule.RCTDeviceEventEmitter) this.reactContext.getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class)).emit(AKV_SMS_RETRIEVE_ERROR, writableMapCreateMap);
    }

    private void sendSmsEventToJs(String str) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString("sms", str);
        ((DeviceEventManagerModule.RCTDeviceEventEmitter) this.reactContext.getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class)).emit(AKV_SMS_RETRIEVED, writableMapCreateMap);
    }

    private void subscribe() {
        if (getCurrentActivity() == null) {
            throw new hl5(1, "Could not subscribe, activity is null");
        }
        Activity currentActivity = getCurrentActivity();
        new d98(currentActivity, currentActivity, d98.l, td.a, to2.c).e();
        Activity currentActivity2 = getCurrentActivity();
        bs6 bs6Var = new bs6();
        bs6Var.a = currentActivity2;
        bs6Var.b = this;
        this.broadcastReceiver = bs6Var;
        if (Build.VERSION.SDK_INT >= 34) {
            lo4.q(getCurrentActivity(), this.broadcastReceiver, new IntentFilter("com.google.android.gms.auth.api.phone.SMS_RETRIEVED"));
        } else {
            getCurrentActivity().registerReceiver(this.broadcastReceiver, new IntentFilter("com.google.android.gms.auth.api.phone.SMS_RETRIEVED"), "com.google.android.gms.auth.api.phone.permission.SEND", null);
        }
        this.reactContext.addActivityEventListener(this.listener);
    }

    private void unsubscribe() {
        Activity currentActivity = getCurrentActivity();
        if (currentActivity == null) {
            throw new hl5(1, "Could not unsubscribe, activity is null");
        }
        bs6 bs6Var = this.broadcastReceiver;
        if (bs6Var == null) {
            throw new hl5(2, "Could not unsubscribe, broadcastReceiver is null");
        }
        try {
            currentActivity.unregisterReceiver(bs6Var);
            this.broadcastReceiver = null;
            this.reactContext.removeActivityEventListener(this.listener);
        } catch (IllegalArgumentException unused) {
            throw new hl5(2, "Could not unsubscribe, broadcastReceiver is null");
        }
    }

    @Override // com.facebook.react.bridge.BaseJavaModule
    public Map<String, Object> getConstants() {
        HashMap map = new HashMap();
        for (int i : bv0.A(5)) {
            map.put(dr0.u(i), dr0.u(i));
        }
        return map;
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return "ReactNativeSmsUserConsent";
    }

    public void handleError(hl5 hl5Var) {
        sendErrorEventToJs(hl5Var);
        resubscribe();
    }

    public void handleSms(String str) {
        sendSmsEventToJs(str);
        resubscribe();
    }

    @ReactMethod
    public void startNativeSmsListener(Promise promise) {
        try {
            subscribe();
            promise.resolve(null);
        } catch (hl5 e) {
            promise.reject(e.x, e.getMessage());
        }
    }

    @ReactMethod
    public void stopNativeSmsListener(Promise promise) {
        try {
            unsubscribe();
            promise.resolve(null);
        } catch (hl5 e) {
            promise.reject(e.x, e.getMessage());
        }
    }

    @ReactMethod
    public void addListener(String str) {
    }

    @ReactMethod
    public void removeListeners(Integer num) {
    }
}
