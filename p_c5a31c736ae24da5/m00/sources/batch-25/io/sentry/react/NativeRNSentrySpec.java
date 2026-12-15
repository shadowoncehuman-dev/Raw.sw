package io.sentry.react;

import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.turbomodule.core.interfaces.TurboModule;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class NativeRNSentrySpec extends ReactContextBaseJavaModule implements TurboModule {
    public static final String NAME = "RNSentry";

    public NativeRNSentrySpec(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    @ReactMethod
    public abstract void addBreadcrumb(ReadableMap readableMap);

    @ReactMethod
    public abstract void addFeatureFlag(String str, boolean z);

    @ReactMethod
    public abstract void addListener(String str);

    @ReactMethod
    public abstract void captureEnvelope(String str, ReadableMap readableMap, Promise promise);

    @ReactMethod
    public abstract void captureReplay(boolean z, Promise promise);

    @ReactMethod
    public abstract void captureScreenshot(Promise promise);

    @ReactMethod
    public abstract void clearBreadcrumbs();

    @ReactMethod
    public abstract void closeNativeSdk(Promise promise);

    @ReactMethod
    public abstract void crash();

    @ReactMethod
    public abstract void crashedLastRun(Promise promise);

    @ReactMethod
    public abstract void disableNativeFramesTracking();

    @ReactMethod
    public abstract void disableShakeDetection();

    @ReactMethod
    public abstract void enableNativeFramesTracking();

    @ReactMethod
    public abstract void enableShakeDetection();

    @ReactMethod
    public abstract void encodeToBase64(ReadableArray readableArray, Promise promise);

    @ReactMethod
    public abstract void fetchModules(Promise promise);

    @ReactMethod
    public abstract void fetchNativeAppStart(Promise promise);

    @ReactMethod
    public abstract void fetchNativeDeviceContexts(Promise promise);

    @ReactMethod
    public abstract void fetchNativeFrames(Promise promise);

    @ReactMethod
    public abstract void fetchNativeFramesDelay(double d, double d2, Promise promise);

    @ReactMethod
    public abstract void fetchNativeLogAttributes(Promise promise);

    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract String fetchNativePackageName();

    @ReactMethod
    public abstract void fetchNativeRelease(Promise promise);

    @ReactMethod
    public abstract void fetchNativeSdkInfo(Promise promise);

    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract WritableMap fetchNativeStackFramesBy(ReadableArray readableArray);

    @ReactMethod
    public abstract void fetchViewHierarchy(Promise promise);

    @ReactMethod
    public abstract void flushReplay(Promise promise);

    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract String getCurrentReplayId();

    @ReactMethod
    public abstract void getDataFromUri(String str, Promise promise);

    public String getName() {
        return NAME;
    }

    @ReactMethod
    public abstract void getNewScreenTimeToDisplay(Promise promise);

    @ReactMethod
    public abstract void initNativeReactNavigationNewFrameTracking(Promise promise);

    @ReactMethod
    public abstract void initNativeSdk(ReadableMap readableMap, Promise promise);

    @ReactMethod
    public abstract void pauseAppHangTracking();

    @ReactMethod
    public abstract void pauseReplay(Promise promise);

    @ReactMethod
    public abstract void popTimeToDisplayFor(String str, Promise promise);

    @ReactMethod
    public abstract void removeAttribute(String str);

    @ReactMethod
    public abstract void removeContext(String str);

    @ReactMethod
    public abstract void removeListeners(double d);

    @ReactMethod
    public abstract void resumeAppHangTracking();

    @ReactMethod
    public abstract void resumeReplay(Promise promise);

    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract boolean setActiveSpanId(String str);

    @ReactMethod
    public abstract void setAttribute(String str, String str2);

    @ReactMethod
    public abstract void setAttributes(ReadableMap readableMap);

    @ReactMethod
    public abstract void setContext(String str, ReadableMap readableMap);

    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract boolean setCurrentScopePropagationContext(ReadableMap readableMap);

    @ReactMethod
    public abstract void setExtra(String str, String str2);

    @ReactMethod
    public abstract void setTag(String str, String str2);

    @ReactMethod
    public abstract void setUser(ReadableMap readableMap, ReadableMap readableMap2);

    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract WritableMap startProfiling(boolean z);

    @ReactMethod
    public abstract void startReplay(Promise promise);

    @ReactMethod
    public abstract void startReplayBuffering(Promise promise);

    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract WritableMap stopProfiling();

    @ReactMethod
    public abstract void stopReplay(Promise promise);
}
