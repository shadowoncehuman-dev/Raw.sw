package com.facebook.fbreact.specs;

import com.facebook.react.bridge.ArrayBuffer;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.CxxCallbackImpl;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.turbomodule.core.interfaces.TurboModule;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class NativeSampleTurboModuleSpec extends ReactContextBaseJavaModule implements TurboModule {
    public static final String NAME = "SampleTurboModule";

    public NativeSampleTurboModuleSpec(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract ArrayBuffer createNativeBuffer(double d);

    public final void emitOnChange(ReadableMap readableMap) {
        CxxCallbackImpl cxxCallbackImpl = this.mEventEmitterCallback;
        if (cxxCallbackImpl != null) {
            cxxCallbackImpl.invoke("onChange", readableMap);
        }
    }

    public final void emitOnClick(String str) {
        CxxCallbackImpl cxxCallbackImpl = this.mEventEmitterCallback;
        if (cxxCallbackImpl != null) {
            cxxCallbackImpl.invoke("onClick", str);
        }
    }

    public final void emitOnPress() {
        CxxCallbackImpl cxxCallbackImpl = this.mEventEmitterCallback;
        if (cxxCallbackImpl != null) {
            cxxCallbackImpl.invoke("onPress");
        }
    }

    public final void emitOnSubmit(ReadableArray readableArray) {
        CxxCallbackImpl cxxCallbackImpl = this.mEventEmitterCallback;
        if (cxxCallbackImpl != null) {
            cxxCallbackImpl.invoke("onSubmit", readableArray);
        }
    }

    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract WritableArray getArray(ReadableArray readableArray);

    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract ArrayBuffer getArrayBuffer(ArrayBuffer arrayBuffer);

    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract boolean getBool(boolean z);

    @Override // com.facebook.react.bridge.BaseJavaModule
    public final Map<String, Object> getConstants() {
        return getTypedExportedConstants();
    }

    @ReactMethod(isBlockingSynchronousMethod = true)
    public double getEnum(double d) {
        return 0.0d;
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return NAME;
    }

    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract double getNumber(double d);

    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract WritableMap getObject(ReadableMap readableMap);

    @ReactMethod(isBlockingSynchronousMethod = true)
    public WritableMap getObjectAssert(ReadableMap readableMap) {
        return null;
    }

    @ReactMethod(isBlockingSynchronousMethod = true)
    public WritableMap getObjectThrows(ReadableMap readableMap) {
        return null;
    }

    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract double getRootTag(double d);

    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract String getString(String str);

    public abstract Map<String, Object> getTypedExportedConstants();

    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract WritableMap getUnsafeObject(ReadableMap readableMap);

    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract WritableMap getValue(double d, String str, ReadableMap readableMap);

    @ReactMethod
    public abstract void getValueWithCallback(Callback callback);

    @ReactMethod
    public abstract void getValueWithPromise(boolean z, Promise promise);

    @ReactMethod
    public abstract void processAsyncBuffer(ArrayBuffer arrayBuffer, Promise promise);

    @ReactMethod
    public abstract void voidFunc();

    @ReactMethod
    public void voidFuncAssert() {
    }

    @ReactMethod
    public void voidFuncThrows() {
    }

    @ReactMethod
    public void getImageUrl(Promise promise) {
    }

    @ReactMethod
    public void promiseAssert(Promise promise) {
    }

    @ReactMethod
    public void promiseThrows(Promise promise) {
    }
}
