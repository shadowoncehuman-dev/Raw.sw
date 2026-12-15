package com.swmansion.gesturehandler;

import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.turbomodule.core.interfaces.TurboModule;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class NativeRNGestureHandlerModuleSpec extends ReactContextBaseJavaModule implements TurboModule {
    public static final String NAME = "RNGestureHandlerModule";

    public NativeRNGestureHandlerModuleSpec(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    @ReactMethod
    public abstract void attachGestureHandler(double d, double d2, double d3);

    @ReactMethod
    public abstract void configureRelations(double d, ReadableMap readableMap);

    @ReactMethod
    public abstract void createGestureHandler(String str, double d, ReadableMap readableMap);

    @ReactMethod
    public abstract void dropGestureHandler(double d);

    @ReactMethod
    public abstract void flushOperations();

    public String getName() {
        return "RNGestureHandlerModule";
    }

    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract boolean installUIRuntimeBindings();

    @ReactMethod
    public abstract void setGestureHandlerConfig(double d, ReadableMap readableMap);

    @ReactMethod
    public abstract void updateGestureHandlerConfig(double d, ReadableMap readableMap);
}
