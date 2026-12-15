package com.zoontek.rnedgetoedge;

import android.app.Activity;
import android.os.Build;
import com.facebook.react.bridge.LifecycleEventListener;
import com.facebook.react.bridge.ReactApplicationContext;
import com.testranker.android.R;
import defpackage.e7;
import java.util.LinkedHashMap;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@iq5(name = NativeEdgeToEdgeModuleSpec.NAME)
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000b\u001a\u00020\bH\u0016J\b\u0010\f\u001a\u00020\bH\u0016J\b\u0010\r\u001a\u00020\bH\u0016J\b\u0010\u000e\u001a\u00020\bH\u0016J\u0010\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\nH\u0016J\u0010\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\nH\u0016J\u0010\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\u0010\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0014H\u0016¨\u0006\u0016"}, d2 = {"Lcom/zoontek/rnedgetoedge/EdgeToEdgeModule;", "Lcom/zoontek/rnedgetoedge/NativeEdgeToEdgeModuleSpec;", "Lcom/facebook/react/bridge/LifecycleEventListener;", "reactContext", "Lcom/facebook/react/bridge/ReactApplicationContext;", "<init>", "(Lcom/facebook/react/bridge/ReactApplicationContext;)V", "invalidate", "", "getName", "", "onHostResume", "onHostPause", "onHostDestroy", "onColorSchemeChange", "setStatusBarStyle", "style", "setNavigationBarStyle", "setStatusBarHidden", "hidden", "", "setNavigationBarHidden", "react-native-edge-to-edge_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class EdgeToEdgeModule extends NativeEdgeToEdgeModuleSpec implements LifecycleEventListener {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EdgeToEdgeModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        reactApplicationContext.getClass();
        getReactApplicationContext().addLifecycleEventListener(this);
    }

    @Override // com.zoontek.rnedgetoedge.NativeEdgeToEdgeModuleSpec
    public String getName() {
        return NativeEdgeToEdgeModuleSpec.NAME;
    }

    public void invalidate() {
        getReactApplicationContext().removeLifecycleEventListener(this);
    }

    @Override // com.zoontek.rnedgetoedge.NativeEdgeToEdgeModuleSpec
    public void onColorSchemeChange() {
        Activity currentActivity;
        LinkedHashMap linkedHashMap = hp1.a;
        ReactApplicationContext reactApplicationContext = getReactApplicationContext();
        if (reactApplicationContext == null || (currentActivity = reactApplicationContext.getCurrentActivity()) == null) {
            g12.s("ReactNative", "RNEdgeToEdge: Ignored, current activity is null.");
        } else {
            currentActivity.runOnUiThread(new e7(currentActivity, 3));
        }
    }

    public void onHostResume() {
        Activity currentActivity;
        LinkedHashMap linkedHashMap = hp1.a;
        ReactApplicationContext reactApplicationContext = getReactApplicationContext();
        if (reactApplicationContext == null || (currentActivity = reactApplicationContext.getCurrentActivity()) == null) {
            g12.s("ReactNative", "RNEdgeToEdge: Ignored, current activity is null.");
        } else {
            currentActivity.runOnUiThread(new e7(currentActivity, 3));
        }
    }

    @Override // com.zoontek.rnedgetoedge.NativeEdgeToEdgeModuleSpec
    public void setNavigationBarHidden(boolean hidden) {
        Activity currentActivity;
        LinkedHashMap linkedHashMap = hp1.a;
        ReactApplicationContext reactApplicationContext = getReactApplicationContext();
        if (reactApplicationContext == null || (currentActivity = reactApplicationContext.getCurrentActivity()) == null) {
            g12.s("ReactNative", "RNEdgeToEdge: Ignored system bars change, current activity is null.");
        } else {
            hp1.c = hidden;
            currentActivity.runOnUiThread(new e7(currentActivity, 1));
        }
    }

    @Override // com.zoontek.rnedgetoedge.NativeEdgeToEdgeModuleSpec
    public void setNavigationBarStyle(String style) {
        Activity currentActivity;
        style.getClass();
        LinkedHashMap linkedHashMap = hp1.a;
        ReactApplicationContext reactApplicationContext = getReactApplicationContext();
        if (reactApplicationContext == null || (currentActivity = reactApplicationContext.getCurrentActivity()) == null) {
            g12.s("ReactNative", "RNEdgeToEdge: Ignored system bars change, current activity is null.");
        } else {
            if (Build.VERSION.SDK_INT < 27 || hp1.c(currentActivity, R.attr.enforceNavigationBarContrast)) {
                return;
            }
            currentActivity.runOnUiThread(new fp1(currentActivity, style, 1));
        }
    }

    @Override // com.zoontek.rnedgetoedge.NativeEdgeToEdgeModuleSpec
    public void setStatusBarHidden(boolean hidden) {
        Activity currentActivity;
        LinkedHashMap linkedHashMap = hp1.a;
        ReactApplicationContext reactApplicationContext = getReactApplicationContext();
        if (reactApplicationContext == null || (currentActivity = reactApplicationContext.getCurrentActivity()) == null) {
            g12.s("ReactNative", "RNEdgeToEdge: Ignored system bars change, current activity is null.");
        } else {
            hp1.b = hidden;
            currentActivity.runOnUiThread(new e7(currentActivity, 2));
        }
    }

    @Override // com.zoontek.rnedgetoedge.NativeEdgeToEdgeModuleSpec
    public void setStatusBarStyle(String style) {
        Activity currentActivity;
        style.getClass();
        LinkedHashMap linkedHashMap = hp1.a;
        ReactApplicationContext reactApplicationContext = getReactApplicationContext();
        if (reactApplicationContext == null || (currentActivity = reactApplicationContext.getCurrentActivity()) == null) {
            g12.s("ReactNative", "RNEdgeToEdge: Ignored system bars change, current activity is null.");
        } else {
            currentActivity.runOnUiThread(new fp1(currentActivity, style, 0));
        }
    }

    public void onHostDestroy() {
    }

    public void onHostPause() {
    }
}
