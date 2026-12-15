package com.zoontek.rnedgetoedge;

import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.turbomodule.core.interfaces.TurboModule;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class NativeEdgeToEdgeModuleSpec extends ReactContextBaseJavaModule implements TurboModule {
    public static final String NAME = "RNEdgeToEdge";

    public NativeEdgeToEdgeModuleSpec(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    public String getName() {
        return NAME;
    }

    @ReactMethod
    public abstract void onColorSchemeChange();

    @ReactMethod
    public abstract void setNavigationBarHidden(boolean z);

    @ReactMethod
    public abstract void setNavigationBarStyle(String str);

    @ReactMethod
    public abstract void setStatusBarHidden(boolean z);

    @ReactMethod
    public abstract void setStatusBarStyle(String str);
}
