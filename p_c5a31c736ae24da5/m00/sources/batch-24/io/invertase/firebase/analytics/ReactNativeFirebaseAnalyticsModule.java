package io.invertase.firebase.analytics;

import android.os.Bundle;
import android.os.Parcelable;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableMap;
import com.google.firebase.analytics.FirebaseAnalytics;
import io.invertase.firebase.common.ReactNativeFirebaseModule;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class ReactNativeFirebaseAnalyticsModule extends ReactNativeFirebaseModule {
    private static final String SERVICE_NAME = "Analytics";
    private final yl7 module;

    public ReactNativeFirebaseAnalyticsModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext, SERVICE_NAME);
        this.module = new yl7(reactApplicationContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getAppInstanceId$3(Promise promise, p77 p77Var) {
        if (p77Var.g()) {
            promise.resolve(p77Var.e());
        } else {
            ReactNativeFirebaseModule.rejectPromiseWithExceptionMap(promise, p77Var.d());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getSessionId$4(Promise promise, p77 p77Var) {
        if (!p77Var.g()) {
            ReactNativeFirebaseModule.rejectPromiseWithExceptionMap(promise, p77Var.d());
        } else {
            Long l = (Long) p77Var.e();
            promise.resolve(l != null ? Double.valueOf(l.doubleValue()) : null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$logEvent$0(Promise promise, p77 p77Var) {
        if (p77Var.g()) {
            promise.resolve(p77Var.e());
        } else {
            ReactNativeFirebaseModule.rejectPromiseWithExceptionMap(promise, p77Var.d());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$resetAnalyticsData$8(Promise promise, p77 p77Var) {
        if (p77Var.g()) {
            promise.resolve(p77Var.e());
        } else {
            ReactNativeFirebaseModule.rejectPromiseWithExceptionMap(promise, p77Var.d());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$setAnalyticsCollectionEnabled$1(Promise promise, p77 p77Var) {
        if (p77Var.g()) {
            promise.resolve(p77Var.e());
        } else {
            ReactNativeFirebaseModule.rejectPromiseWithExceptionMap(promise, p77Var.d());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$setConsent$10(Promise promise, p77 p77Var) {
        if (p77Var.g()) {
            promise.resolve(p77Var.e());
        } else {
            ReactNativeFirebaseModule.rejectPromiseWithExceptionMap(promise, p77Var.d());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$setDefaultEventParameters$9(Promise promise, p77 p77Var) {
        if (p77Var.g()) {
            promise.resolve(p77Var.e());
        } else {
            ReactNativeFirebaseModule.rejectPromiseWithExceptionMap(promise, p77Var.d());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$setSessionTimeoutDuration$2(Promise promise, p77 p77Var) {
        if (p77Var.g()) {
            promise.resolve(p77Var.e());
        } else {
            ReactNativeFirebaseModule.rejectPromiseWithExceptionMap(promise, p77Var.d());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$setUserId$5(Promise promise, p77 p77Var) {
        if (p77Var.g()) {
            promise.resolve(p77Var.e());
        } else {
            ReactNativeFirebaseModule.rejectPromiseWithExceptionMap(promise, p77Var.d());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$setUserProperties$7(Promise promise, p77 p77Var) {
        if (p77Var.g()) {
            promise.resolve(p77Var.e());
        } else {
            ReactNativeFirebaseModule.rejectPromiseWithExceptionMap(promise, p77Var.d());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$setUserProperty$6(Promise promise, p77 p77Var) {
        if (p77Var.g()) {
            promise.resolve(p77Var.e());
        } else {
            ReactNativeFirebaseModule.rejectPromiseWithExceptionMap(promise, p77Var.d());
        }
    }

    private Bundle toBundle(ReadableMap readableMap) {
        Bundle bundle = Arguments.toBundle(readableMap);
        if (bundle == null) {
            return null;
        }
        ArrayList arrayList = (ArrayList) bundle.getSerializable("items");
        if (arrayList != null) {
            if (arrayList.isEmpty()) {
                bundle.putParcelableArray("items", new Bundle[0]);
            } else {
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : arrayList) {
                    if (obj instanceof Bundle) {
                        Bundle bundle2 = (Bundle) obj;
                        if (bundle2.containsKey("quantity")) {
                            bundle2.putInt("quantity", (int) bundle2.getDouble("quantity"));
                        }
                        arrayList2.add(bundle2);
                    }
                }
                bundle.putParcelableArray("items", (Parcelable[]) arrayList2.toArray(new Bundle[0]));
            }
        }
        if (bundle.containsKey("extend_session")) {
            bundle.putLong("extend_session", (long) bundle.getDouble("extend_session"));
        }
        return bundle;
    }

    @ReactMethod
    public void getAppInstanceId(Promise promise) {
        or8 or8VarQ;
        FirebaseAnalytics firebaseAnalytics = FirebaseAnalytics.getInstance(this.module.a);
        firebaseAnalytics.getClass();
        try {
            or8VarQ = q23.g(new kc8(firebaseAnalytics, 0), firebaseAnalytics.a());
        } catch (RuntimeException e) {
            hf8 hf8Var = firebaseAnalytics.a;
            hf8Var.getClass();
            hf8Var.a(new ue8(hf8Var, "Failed to schedule task for getAppInstanceId", null));
            or8VarQ = q23.q(e);
        }
        or8VarQ.h(new jr5(promise, 0));
    }

    @ReactMethod
    public void getSessionId(Promise promise) {
        or8 or8VarQ;
        FirebaseAnalytics firebaseAnalytics = FirebaseAnalytics.getInstance(this.module.a);
        firebaseAnalytics.getClass();
        try {
            or8VarQ = q23.g(new kc8(firebaseAnalytics, 1), firebaseAnalytics.a());
        } catch (RuntimeException e) {
            hf8 hf8Var = firebaseAnalytics.a;
            hf8Var.getClass();
            hf8Var.a(new ue8(hf8Var, "Failed to schedule task for getSessionId", null));
            or8VarQ = q23.q(e);
        }
        or8VarQ.h(new jr5(promise, 5));
    }

    @ReactMethod
    public void logEvent(String str, ReadableMap readableMap, Promise promise) {
        yl7 yl7Var = this.module;
        Bundle bundle = toBundle(readableMap);
        yl7Var.getClass();
        q23.g(new j60(yl7Var, str, bundle, 4), y77.a).h(new jr5(promise, 4));
    }

    @ReactMethod
    public void resetAnalyticsData(Promise promise) {
        yl7 yl7Var = this.module;
        yl7Var.getClass();
        q23.g(new l60(5, yl7Var), y77.a).h(new jr5(promise, 6));
    }

    @ReactMethod
    public void setAnalyticsCollectionEnabled(Boolean bool, Promise promise) {
        yl7 yl7Var = this.module;
        yl7Var.getClass();
        q23.g(new k60(yl7Var, 8, bool), y77.a).h(new jr5(promise, 3));
    }

    @ReactMethod
    public void setConsent(ReadableMap readableMap, Promise promise) {
        yl7 yl7Var = this.module;
        Bundle bundle = Arguments.toBundle(readableMap);
        yl7Var.getClass();
        q23.g(new wl7(yl7Var, bundle, 1), y77.a).h(new jr5(promise, 2));
    }

    @ReactMethod
    public void setDefaultEventParameters(ReadableMap readableMap, Promise promise) {
        yl7 yl7Var = this.module;
        Bundle bundle = toBundle(readableMap);
        yl7Var.getClass();
        q23.g(new wl7(yl7Var, bundle, 2), y77.a).h(new jr5(promise, 7));
    }

    @ReactMethod
    public void setSessionTimeoutDuration(double d, Promise promise) {
        yl7 yl7Var = this.module;
        yl7Var.getClass();
        q23.g(new xl7(yl7Var, (long) d), y77.a).h(new jr5(promise, 9));
    }

    @ReactMethod
    public void setUserId(String str, Promise promise) {
        yl7 yl7Var = this.module;
        yl7Var.getClass();
        q23.g(new k60(yl7Var, 9, str), y77.a).h(new jr5(promise, 10));
    }

    @ReactMethod
    public void setUserProperties(ReadableMap readableMap, Promise promise) {
        yl7 yl7Var = this.module;
        Bundle bundle = Arguments.toBundle(readableMap);
        yl7Var.getClass();
        q23.g(new wl7(yl7Var, bundle, 0), y77.a).h(new jr5(promise, 8));
    }

    @ReactMethod
    public void setUserProperty(String str, String str2, Promise promise) {
        yl7 yl7Var = this.module;
        yl7Var.getClass();
        q23.g(new j60(yl7Var, str, str2, 5), y77.a).h(new jr5(promise, 1));
    }
}
