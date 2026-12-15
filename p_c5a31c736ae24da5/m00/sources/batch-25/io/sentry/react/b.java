package io.sentry.react;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import defpackage.pa3;
import io.sentry.ILogger;
import io.sentry.android.core.t0;
import io.sentry.r5;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class b implements ILogger {
    public final t0 x = new t0(NativeRNSentrySpec.NAME);
    public WeakReference y;

    public final void a(r5 r5Var, String str) {
        WeakReference weakReference = this.y;
        ReactApplicationContext reactApplicationContext = weakReference != null ? (ReactApplicationContext) weakReference.get() : null;
        if (reactApplicationContext == null || !reactApplicationContext.hasActiveReactInstance()) {
            return;
        }
        try {
            WritableMap writableMapCreateMap = Arguments.createMap();
            writableMapCreateMap.putString("level", r5Var.name().toLowerCase());
            writableMapCreateMap.putString("component", "Sentry");
            writableMapCreateMap.putString("message", str);
            ((DeviceEventManagerModule.RCTDeviceEventEmitter) reactApplicationContext.getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class)).emit("SentryNativeLog", writableMapCreateMap);
        } catch (Exception e) {
            this.x.t(r5.DEBUG, "Failed to forward log to JS: " + e.getMessage(), new Object[0]);
        }
    }

    public final void k(r5 r5Var, Throwable th, String str, Object... objArr) {
        this.x.k(r5Var, th, str, objArr);
        if (objArr.length != 0) {
            str = String.format(str, objArr);
        }
        StringBuilder sbO = pa3.o(str, ": ");
        sbO.append(th.getMessage());
        a(r5Var, sbO.toString());
    }

    public final void m(r5 r5Var, String str, Throwable th) {
        this.x.m(r5Var, str, th);
        if (th != null) {
            StringBuilder sbO = pa3.o(str, ": ");
            sbO.append(th.getMessage());
            str = sbO.toString();
        }
        a(r5Var, str);
    }

    public final void t(r5 r5Var, String str, Object... objArr) {
        this.x.t(r5Var, str, objArr);
        if (objArr.length != 0) {
            str = String.format(str, objArr);
        }
        a(r5Var, str);
    }

    public final boolean x(r5 r5Var) {
        return true;
    }
}
