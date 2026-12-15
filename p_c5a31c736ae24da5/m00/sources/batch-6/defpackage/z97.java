package defpackage;

import android.app.Activity;
import android.content.Context;
import android.view.Window;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.CatalystInstance;
import com.facebook.react.bridge.JavaScriptContextHolder;
import com.facebook.react.bridge.JavaScriptModule;
import com.facebook.react.bridge.LifecycleEventListener;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.RuntimeExecutor;
import com.facebook.react.bridge.ScrollEndedListeners;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.interfaces.ExtraWindowEventListener;
import com.facebook.react.turbomodule.core.interfaces.CallInvokerHolder;
import java.util.Collection;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class z97 extends ReactContext {
    public final ReactApplicationContext a;
    public final int b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z97(ReactApplicationContext reactApplicationContext, Context context, String str, int i) {
        super(context);
        reactApplicationContext.getClass();
        context.getClass();
        this.a = reactApplicationContext;
        this.b = i;
        initializeFromOther(reactApplicationContext);
    }

    public final void addExtraWindowEventListener(ExtraWindowEventListener extraWindowEventListener) {
        extraWindowEventListener.getClass();
        this.a.addExtraWindowEventListener(extraWindowEventListener);
    }

    public final void addLifecycleEventListener(LifecycleEventListener lifecycleEventListener) {
        lifecycleEventListener.getClass();
        this.a.addLifecycleEventListener(lifecycleEventListener);
    }

    public final void destroy() {
        this.a.destroy();
    }

    public final CatalystInstance getCatalystInstance() {
        return this.a.getCatalystInstance();
    }

    public final Activity getCurrentActivity() {
        return this.a.getCurrentActivity();
    }

    public final UIManager getFabricUIManager() {
        return this.a.getFabricUIManager();
    }

    public final CallInvokerHolder getJSCallInvokerHolder() {
        return this.a.getJSCallInvokerHolder();
    }

    public final JavaScriptModule getJSModule(Class cls) {
        cls.getClass();
        JavaScriptModule jSModule = this.a.getJSModule(cls);
        jSModule.getClass();
        return jSModule;
    }

    public final JavaScriptContextHolder getJavaScriptContextHolder() {
        return this.a.getJavaScriptContextHolder();
    }

    public final NativeModule getNativeModule(Class cls) {
        cls.getClass();
        return this.a.getNativeModule(cls);
    }

    public final Collection getNativeModules() {
        return this.a.getNativeModules();
    }

    public final RuntimeExecutor getRuntimeExecutor() {
        return this.a.getRuntimeExecutor();
    }

    public final ScrollEndedListeners getScrollEndedListeners() {
        ScrollEndedListeners scrollEndedListeners = this.a.getScrollEndedListeners();
        scrollEndedListeners.getClass();
        return scrollEndedListeners;
    }

    public final String getSourceURL() {
        return this.a.getSourceURL();
    }

    public final void handleException(Exception exc) {
        this.a.handleException(exc);
    }

    public final boolean hasActiveCatalystInstance() {
        return this.a.hasActiveCatalystInstance();
    }

    public final boolean hasActiveReactInstance() {
        return this.a.hasActiveCatalystInstance();
    }

    public final boolean hasCatalystInstance() {
        return this.a.hasCatalystInstance();
    }

    public final boolean hasCurrentActivity() {
        return this.a.hasCurrentActivity();
    }

    public final boolean hasNativeModule(Class cls) {
        cls.getClass();
        return this.a.hasNativeModule(cls);
    }

    public final boolean hasReactInstance() {
        return this.a.hasReactInstance();
    }

    public final boolean isBridgeless() {
        return this.a.isBridgeless();
    }

    public final void onExtraWindowCreate(Window window) {
        window.getClass();
        this.a.onExtraWindowCreate(window);
    }

    public final void onExtraWindowDestroy(Window window) {
        window.getClass();
        this.a.onExtraWindowDestroy(window);
    }

    public final void registerSegment(int i, String str, Callback callback) {
        this.a.registerSegment(i, str, callback);
    }

    public final void removeExtraWindowEventListener(ExtraWindowEventListener extraWindowEventListener) {
        extraWindowEventListener.getClass();
        this.a.removeExtraWindowEventListener(extraWindowEventListener);
    }

    public final void removeLifecycleEventListener(LifecycleEventListener lifecycleEventListener) {
        lifecycleEventListener.getClass();
        this.a.removeLifecycleEventListener(lifecycleEventListener);
    }

    public final NativeModule getNativeModule(String str) {
        str.getClass();
        return this.a.getNativeModule(str);
    }
}
