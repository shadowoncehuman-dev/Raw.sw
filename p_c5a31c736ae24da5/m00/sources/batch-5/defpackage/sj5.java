package defpackage;

import com.facebook.react.bridge.ModuleSpec;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.uimanager.ViewManager;
import com.swmansion.gesturehandler.react.RNGestureHandlerButtonViewManager;
import com.swmansion.gesturehandler.react.RNGestureHandlerDetectorViewManager;
import com.swmansion.gesturehandler.react.RNGestureHandlerModule;
import com.swmansion.gesturehandler.react.RNGestureHandlerRootViewManager;
import java.lang.reflect.InvocationTargetException;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import javax.inject.Provider;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class sj5 extends oy implements zw7 {
    public final z47 a = new z47(new uk3(29));

    public final ViewManager createViewManager(ReactApplicationContext reactApplicationContext, String str) {
        Provider provider;
        str.getClass();
        ModuleSpec moduleSpec = (ModuleSpec) ((Map) this.a.getValue()).get(str);
        NativeModule nativeModule = (moduleSpec == null || (provider = moduleSpec.provider()) == null) ? null : (NativeModule) provider.get();
        if (nativeModule instanceof ViewManager) {
            return (ViewManager) nativeModule;
        }
        return null;
    }

    public final List createViewManagers(ReactApplicationContext reactApplicationContext) {
        reactApplicationContext.getClass();
        return hl0.T(new ViewManager[]{new RNGestureHandlerRootViewManager(), new RNGestureHandlerButtonViewManager(), new RNGestureHandlerDetectorViewManager()});
    }

    public final NativeModule getModule(String str, ReactApplicationContext reactApplicationContext) {
        str.getClass();
        reactApplicationContext.getClass();
        if (str.equals("RNGestureHandlerModule")) {
            return new RNGestureHandlerModule(reactApplicationContext);
        }
        return null;
    }

    public final jq5 getReactModuleInfoProvider() throws InvocationTargetException {
        try {
            Object objNewInstance = Class.forName("com.swmansion.gesturehandler.RNGestureHandlerPackage$$ReactModuleInfoProvider").getDeclaredConstructor(null).newInstance(null);
            objNewInstance.getClass();
            return (jq5) objNewInstance;
        } catch (ClassNotFoundException unused) {
            return new v41(6);
        } catch (IllegalAccessException e) {
            a66.h("No ReactModuleInfoProvider for RNGestureHandlerPackage$$ReactModuleInfoProvider", e);
            return null;
        } catch (InstantiationException e2) {
            a66.h("No ReactModuleInfoProvider for RNGestureHandlerPackage$$ReactModuleInfoProvider", e2);
            return null;
        }
    }

    public final Collection getViewManagerNames(ReactApplicationContext reactApplicationContext) {
        return gl0.b1(((Map) this.a.getValue()).keySet());
    }

    public final List getViewManagers(ReactApplicationContext reactApplicationContext) {
        reactApplicationContext.getClass();
        return gl0.c1(((Map) this.a.getValue()).values());
    }
}
