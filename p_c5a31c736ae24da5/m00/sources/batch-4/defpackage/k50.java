package defpackage;

import android.content.Context;
import android.util.Log;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.CatalystInstance;
import com.facebook.react.bridge.JavaScriptContextHolder;
import com.facebook.react.bridge.JavaScriptModule;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.RuntimeExecutor;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.bridge.interop.InteropModuleRegistry;
import com.facebook.react.runtime.ReactHostImpl;
import com.facebook.react.runtime.ReactInstance;
import com.facebook.react.turbomodule.core.interfaces.CallInvokerHolder;
import com.facebook.react.uimanager.events.RCTEventEmitter;
import java.lang.reflect.Proxy;
import java.util.Collection;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class k50 extends ReactApplicationContext {
    public final ReactHostImpl a;
    public final AtomicReference b;
    public final String c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k50(Context context, ReactHostImpl reactHostImpl) {
        super(context);
        context.getClass();
        this.a = reactHostImpl;
        this.b = new AtomicReference();
        this.c = k50.class.getSimpleName();
        if (ak4.c.useFabricInterop()) {
            initializeInteropModules();
        }
    }

    public final void emitDeviceEvent(String str, Object obj) {
        str.getClass();
        this.a.a("RCTDeviceEventEmitter", "emit", Arguments.fromJavaArgs(new Object[]{str, obj}));
    }

    public final CatalystInstance getCatalystInstance() {
        Log.w(this.c, "[WARNING] Bridgeless doesn't support CatalystInstance. Accessing an API that's not part of the new architecture is not encouraged usage.");
        return new h50(this.a);
    }

    public final UIManager getFabricUIManager() {
        ReactInstance reactInstance = this.a.j;
        if (reactInstance != null) {
            return reactInstance.f;
        }
        return null;
    }

    public final CallInvokerHolder getJSCallInvokerHolder() {
        ReactHostImpl reactHostImpl = this.a;
        ReactInstance reactInstance = reactHostImpl.j;
        if (reactInstance != null) {
            return reactInstance.getJSCallInvokerHolder();
        }
        reactHostImpl.i("getJSCallInvokerHolder()", "Tried to get JSCallInvokerHolder while instance is not ready", null);
        return null;
    }

    public final JavaScriptModule getJSModule(Class cls) {
        JavaScriptModule interopModule;
        cls.getClass();
        InteropModuleRegistry interopModuleRegistry = ((ReactContext) this).mInteropModuleRegistry;
        if (interopModuleRegistry == null || (interopModule = interopModuleRegistry.getInteropModule(cls)) == null) {
            Object objNewProxyInstance = Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new j50(this.a, cls));
            objNewProxyInstance.getClass();
            return (JavaScriptModule) objNewProxyInstance;
        }
        if (cls.equals(RCTEventEmitter.class)) {
            ReactSoftExceptionLogger.logSoftException(this.c, new IllegalArgumentException("getJSModule(RCTEventEmitter) is not recommended in the new architecture and will stop working with interop disabled. Please use UIManagerHelper.getEventDispatcher instead"));
        }
        return interopModule;
    }

    public final JavaScriptContextHolder getJavaScriptContextHolder() {
        ReactInstance reactInstance = this.a.j;
        if (reactInstance != null) {
            return reactInstance.g;
        }
        return null;
    }

    public final NativeModule getNativeModule(String str) {
        str.getClass();
        ReactInstance reactInstance = this.a.j;
        if (reactInstance != null) {
            return reactInstance.d(str);
        }
        return null;
    }

    public final Collection getNativeModules() {
        Collection modules;
        ReactInstance reactInstance = this.a.j;
        return (reactInstance == null || (modules = reactInstance.b.getModules()) == null) ? dr1.x : modules;
    }

    public final RuntimeExecutor getRuntimeExecutor() {
        ReactHostImpl reactHostImpl = this.a;
        ReactInstance reactInstance = reactHostImpl.j;
        if (reactInstance != null) {
            return reactInstance.getBufferedRuntimeExecutor();
        }
        reactHostImpl.i("getRuntimeExecutor()", "Tried to get runtime executor while instance is not ready", null);
        return null;
    }

    public final String getSourceURL() {
        return (String) this.b.get();
    }

    public final void handleException(Exception exc) {
        exc.getClass();
        this.a.g(exc);
    }

    public final boolean hasActiveCatalystInstance() {
        return this.a.j != null;
    }

    public final boolean hasActiveReactInstance() {
        return this.a.j != null;
    }

    public final boolean hasCatalystInstance() {
        return false;
    }

    public final boolean hasNativeModule(Class cls) {
        iq5 iq5Var;
        cls.getClass();
        ReactInstance reactInstance = this.a.j;
        if (reactInstance == null || (iq5Var = (iq5) cls.getAnnotation(iq5.class)) == null) {
            return false;
        }
        return reactInstance.b.hasModule(iq5Var.name());
    }

    public final boolean hasReactInstance() {
        return this.a.j != null;
    }

    public final boolean isBridgeless() {
        return true;
    }

    public final void registerSegment(int i, String str, Callback callback) {
        str.getClass();
        callback.getClass();
        ReactHostImpl reactHostImpl = this.a;
        reactHostImpl.getClass();
        String str2 = "registerSegment(segmentId = \"" + i + "\", path = \"" + str + "\")";
        reactHostImpl.n.i(str2, "Schedule");
        cp5 cp5Var = new cp5(reactHostImpl, str2, i, str, callback);
        o77 o77Var = o77.g;
        ((o77) reactHostImpl.i.a()).g(new uo5(reactHostImpl, str2, cp5Var, 0), xq7.b);
    }

    public final NativeModule getNativeModule(Class cls) {
        cls.getClass();
        return this.a.d(cls);
    }

    public final void destroy() {
    }
}
