package io.sentry.react;

import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import io.sentry.android.core.i2;
import io.sentry.r5;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class f implements io.sentry.util.f, i2 {
    public final /* synthetic */ h x;

    public /* synthetic */ f(h hVar) {
        this.x = hVar;
    }

    public void b() {
        h hVar = this.x;
        hVar.getClass();
        try {
            ReactApplicationContext reactApplicationContext = hVar.a;
            if (reactApplicationContext.hasActiveReactInstance()) {
                ((DeviceEventManagerModule.RCTDeviceEventEmitter) reactApplicationContext.getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class)).emit("rn_sentry_on_shake", null);
            }
        } catch (Throwable th) {
            h.r.m(r5.WARNING, "Failed to emit shake event.", th);
        }
    }

    public Object c() {
        return this.x.l;
    }
}
