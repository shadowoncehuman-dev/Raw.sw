package io.invertase.firebase.common;

import android.app.Activity;
import android.content.Context;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableMap;
import defpackage.co6;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class ReactNativeFirebaseModule extends ReactContextBaseJavaModule {
    private final x77 executorService;
    private String moduleName;

    public ReactNativeFirebaseModule(ReactApplicationContext reactApplicationContext, String str) {
        super(reactApplicationContext);
        this.moduleName = str;
        this.executorService = new x77(getName());
    }

    public static void rejectPromiseWithCodeAndMessage(Promise promise, String str, String str2, ReadableMap readableMap) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString("code", str);
        writableMapCreateMap.putString("message", str2);
        if (readableMap != null) {
            writableMapCreateMap.putMap("resolver", readableMap);
        }
        promise.reject(str, str2, writableMapCreateMap);
    }

    public static void rejectPromiseWithExceptionMap(Promise promise, Exception exc) {
        promise.reject(exc, co6.a(exc));
    }

    public Activity getActivity() {
        return getCurrentActivity();
    }

    public Context getApplicationContext() {
        return getReactApplicationContext().getApplicationContext();
    }

    public Map<String, Object> getConstants() {
        return new HashMap();
    }

    public ReactContext getContext() {
        return getReactApplicationContext();
    }

    public final ExecutorService getExecutor() {
        x77 x77Var = this.executorService;
        return x77Var.a("", x77Var.b <= 1);
    }

    public String getName() {
        return bv0.j(new StringBuilder("RNFB"), this.moduleName, "Module");
    }

    public final ExecutorService getTransactionalExecutor(String str) {
        x77 x77Var = this.executorService;
        if (x77Var.b == 0) {
            str = "";
        }
        return x77Var.a(str, true);
    }

    public void initialize() {
        super.initialize();
    }

    public void invalidate() {
        x77 x77Var = this.executorService;
        x77Var.getClass();
        HashMap map = x77.e;
        synchronized (map) {
            try {
                for (String str : new ArrayList(map.keySet())) {
                    if (str.startsWith(x77Var.a)) {
                        x77.c(str);
                    } else {
                        x77.e.remove(str);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Deprecated
    public void onCatalystInstanceDestroy() {
        invalidate();
    }

    public final void removeEventListeningExecutor(String str) {
        String strB = this.executorService.b(str, true);
        this.executorService.getClass();
        x77.c(strB);
    }

    public final ExecutorService getTransactionalExecutor() {
        return this.executorService.a("", true);
    }

    public static void rejectPromiseWithCodeAndMessage(Promise promise, String str, String str2) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString("code", str);
        writableMapCreateMap.putString("message", str2);
        promise.reject(str, str2, writableMapCreateMap);
    }

    public static void rejectPromiseWithCodeAndMessage(Promise promise, String str, String str2, String str3) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString("code", str);
        writableMapCreateMap.putString("message", str2);
        writableMapCreateMap.putString("nativeErrorMessage", str3);
        promise.reject(str, str2, writableMapCreateMap);
    }
}
