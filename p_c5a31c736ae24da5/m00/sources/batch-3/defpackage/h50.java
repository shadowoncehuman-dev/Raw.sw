package defpackage;

import android.content.res.AssetManager;
import com.facebook.react.bridge.CatalystInstance;
import com.facebook.react.bridge.JavaScriptContextHolder;
import com.facebook.react.bridge.JavaScriptModule;
import com.facebook.react.bridge.NativeArray;
import com.facebook.react.bridge.NativeArrayInterface;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.NativeModuleRegistry;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.RuntimeExecutor;
import com.facebook.react.bridge.RuntimeScheduler;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.bridge.queue.ReactQueueConfiguration;
import com.facebook.react.bridge.queue.ReactQueueConfigurationImpl;
import com.facebook.react.internal.turbomodule.core.interfaces.TurboModuleRegistry;
import com.facebook.react.runtime.ReactHostImpl;
import com.facebook.react.runtime.ReactInstance;
import com.facebook.react.turbomodule.core.CallInvokerHolderImpl;
import com.facebook.react.turbomodule.core.interfaces.CallInvokerHolder;
import com.facebook.react.turbomodule.core.interfaces.NativeMethodCallInvokerHolder;
import java.util.Collection;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class h50 implements CatalystInstance {
    public final ReactHostImpl x;

    public h50(ReactHostImpl reactHostImpl) {
        reactHostImpl.getClass();
        this.x = reactHostImpl;
    }

    public final void callFunction(String str, String str2, NativeArray nativeArray) {
        str.getClass();
        str2.getClass();
        this.x.a(str, str2, nativeArray);
    }

    public final void destroy() {
        throw new UnsupportedOperationException("Unimplemented method 'destroy'");
    }

    public final void extendNativeModules(NativeModuleRegistry nativeModuleRegistry) {
        nativeModuleRegistry.getClass();
        throw new UnsupportedOperationException("Unimplemented method 'extendNativeModules'");
    }

    public final UIManager getFabricUIManager() {
        throw new UnsupportedOperationException("Unimplemented method 'getFabricUIManager'");
    }

    public final CallInvokerHolder getJSCallInvokerHolder() {
        CallInvokerHolderImpl jSCallInvokerHolder;
        ReactHostImpl reactHostImpl = this.x;
        ReactInstance reactInstance = reactHostImpl.j;
        if (reactInstance != null) {
            jSCallInvokerHolder = reactInstance.getJSCallInvokerHolder();
        } else {
            reactHostImpl.i("getJSCallInvokerHolder()", "Tried to get JSCallInvokerHolder while instance is not ready", null);
            jSCallInvokerHolder = null;
        }
        if (jSCallInvokerHolder != null) {
            return jSCallInvokerHolder;
        }
        p70.s("jsCallInvokerHolder is not available");
        return null;
    }

    public final JavaScriptModule getJSModule(Class cls) {
        cls.getClass();
        ReactContext reactContextC = this.x.c();
        if (reactContextC != null) {
            return reactContextC.getJSModule(cls);
        }
        return null;
    }

    public final JavaScriptContextHolder getJavaScriptContextHolder() {
        ReactInstance reactInstance = this.x.j;
        JavaScriptContextHolder javaScriptContextHolder = reactInstance != null ? reactInstance.g : null;
        if (javaScriptContextHolder != null) {
            return javaScriptContextHolder;
        }
        p70.s("javaScriptContextHolder is not available");
        return null;
    }

    public final NativeMethodCallInvokerHolder getNativeMethodCallInvokerHolder() {
        throw new UnsupportedOperationException("Unimplemented method 'getNativeMethodCallInvokerHolder'");
    }

    public final NativeModule getNativeModule(String str) {
        str.getClass();
        ReactInstance reactInstance = this.x.j;
        if (reactInstance != null) {
            return reactInstance.d(str);
        }
        return null;
    }

    public final Collection getNativeModules() {
        Collection modules;
        ReactInstance reactInstance = this.x.j;
        return (reactInstance == null || (modules = reactInstance.b.getModules()) == null) ? dr1.x : modules;
    }

    public final ReactQueueConfiguration getReactQueueConfiguration() {
        ReactInstance reactInstance = this.x.j;
        ReactQueueConfigurationImpl reactQueueConfigurationImpl = reactInstance != null ? reactInstance.e : null;
        if (reactQueueConfigurationImpl != null) {
            return reactQueueConfigurationImpl;
        }
        p70.s("reactQueueConfiguration is not available");
        return null;
    }

    public final RuntimeExecutor getRuntimeExecutor() {
        ReactHostImpl reactHostImpl = this.x;
        ReactInstance reactInstance = reactHostImpl.j;
        if (reactInstance != null) {
            return reactInstance.getBufferedRuntimeExecutor();
        }
        reactHostImpl.i("getRuntimeExecutor()", "Tried to get runtime executor while instance is not ready", null);
        return null;
    }

    public final RuntimeScheduler getRuntimeScheduler() {
        throw new UnsupportedOperationException("Unimplemented method 'getRuntimeScheduler'");
    }

    public final String getSourceURL() {
        throw new UnsupportedOperationException("Unimplemented method 'getSourceURL'");
    }

    public final void handleMemoryPressure(int i) {
        throw new UnsupportedOperationException("Unimplemented method 'handleMemoryPressure'");
    }

    public final boolean hasNativeModule(Class cls) {
        iq5 iq5Var;
        cls.getClass();
        ReactInstance reactInstance = this.x.j;
        if (reactInstance == null || (iq5Var = (iq5) cls.getAnnotation(iq5.class)) == null) {
            return false;
        }
        return reactInstance.b.hasModule(iq5Var.name());
    }

    public final boolean hasRunJSBundle() {
        throw new UnsupportedOperationException("Unimplemented method 'hasRunJSBundle'");
    }

    public final void initialize() {
        throw new UnsupportedOperationException("Unimplemented method 'initialize'");
    }

    public final void invokeCallback(int i, NativeArrayInterface nativeArrayInterface) {
        nativeArrayInterface.getClass();
        throw new UnsupportedOperationException("Unimplemented method 'invokeCallback'");
    }

    public final boolean isDestroyed() {
        throw new UnsupportedOperationException("Unimplemented method 'isDestroyed'");
    }

    public final void loadScriptFromAssets(AssetManager assetManager, String str, boolean z) {
        assetManager.getClass();
        str.getClass();
        throw new UnsupportedOperationException("Unimplemented method 'loadScriptFromAssets'");
    }

    public final void loadScriptFromFile(String str, String str2, boolean z) {
        str.getClass();
        str2.getClass();
        throw new UnsupportedOperationException("Unimplemented method 'loadScriptFromFile'");
    }

    public final void loadSplitBundleFromFile(String str, String str2) {
        str.getClass();
        str2.getClass();
        throw new UnsupportedOperationException("Unimplemented method 'loadSplitBundleFromFile'");
    }

    public final void registerSegment(int i, String str) {
        str.getClass();
        throw new UnsupportedOperationException("Unimplemented method 'registerSegment'");
    }

    public final void runJSBundle() {
        throw new UnsupportedOperationException("Unimplemented method 'runJSBundle'");
    }

    public final void setFabricUIManager(UIManager uIManager) {
        uIManager.getClass();
        throw new UnsupportedOperationException("Unimplemented method 'setFabricUIManager'");
    }

    public final void setGlobalVariable(String str, String str2) {
        str.getClass();
        str2.getClass();
        throw new UnsupportedOperationException("Unimplemented method 'setGlobalVariable'");
    }

    public final void setSourceURLs(String str, String str2) {
        str.getClass();
        str2.getClass();
        throw new UnsupportedOperationException("Unimplemented method 'setSourceURLs'");
    }

    public final void setTurboModuleRegistry(TurboModuleRegistry turboModuleRegistry) {
        turboModuleRegistry.getClass();
        throw new UnsupportedOperationException("Unimplemented method 'setTurboModuleRegistry'");
    }

    public final NativeModule getNativeModule(Class cls) {
        cls.getClass();
        return this.x.d(cls);
    }
}
