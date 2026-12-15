package defpackage;

import com.facebook.react.bridge.ModuleSpec;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.module.model.ReactModuleInfo;
import com.facebook.react.uimanager.ViewManager;
import com.swmansion.gesturehandler.react.RNGestureHandlerModule;
import java.lang.annotation.Annotation;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Provider;
import kotlin.Lazy;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class w41 extends oy implements zw7 {
    public final Lazy a = ej2.A(fq3.z, new u7(10));

    public final ViewManager createViewManager(ReactApplicationContext reactApplicationContext, String str) {
        Provider provider;
        str.getClass();
        ModuleSpec moduleSpec = (ModuleSpec) ((Map) this.a.getValue()).getOrDefault(str, null);
        NativeModule nativeModule = (moduleSpec == null || (provider = moduleSpec.provider()) == null) ? null : (NativeModule) provider.get();
        if (nativeModule instanceof ViewManager) {
            return (ViewManager) nativeModule;
        }
        return null;
    }

    public final NativeModule getModule(String str, ReactApplicationContext reactApplicationContext) {
        str.getClass();
        reactApplicationContext.getClass();
        return null;
    }

    public final jq5 getReactModuleInfoProvider() {
        final int i = 0;
        return new jq5() { // from class: v41
            public final Map a() {
                switch (i) {
                    case 0:
                        return er1.x;
                    case 1:
                        return y14.R(new Pair("RNEdgeToEdge", new ReactModuleInfo("RNEdgeToEdge", "RNEdgeToEdge", false, true, true)));
                    case 2:
                        HashMap map = new HashMap();
                        map.put("RNCNetInfo", new ReactModuleInfo("RNCNetInfo", "RNCNetInfo", false, false, true));
                        return map;
                    case 3:
                        return new HashMap();
                    case 4:
                        HashMap map2 = new HashMap();
                        map2.put("NitroModules", new ReactModuleInfo("NitroModules", "NitroModules", false, false, true));
                        return map2;
                    case 5:
                        HashMap map3 = new HashMap();
                        map3.put("RNCWebViewModule", new ReactModuleInfo("RNCWebViewModule", "RNCWebViewModule", false, false, true));
                        return map3;
                    case 6:
                        Annotation annotation = RNGestureHandlerModule.class.getAnnotation(iq5.class);
                        annotation.getClass();
                        iq5 iq5Var = (iq5) annotation;
                        String strName = iq5Var.name();
                        String name = RNGestureHandlerModule.class.getName();
                        boolean zCanOverrideExistingModule = iq5Var.canOverrideExistingModule();
                        boolean zNeedsEagerInit = iq5Var.needsEagerInit();
                        iq5Var.isCxxModule();
                        return x14.V(new Pair[]{new Pair("RNGestureHandlerModule", new ReactModuleInfo(strName, name, zCanOverrideExistingModule, zNeedsEagerInit, true))});
                    case 7:
                        HashMap map4 = new HashMap();
                        map4.put("RNSModule", new ReactModuleInfo("RNSModule", "RNSModule", false, false, true));
                        return map4;
                    case 8:
                        HashMap map5 = new HashMap();
                        map5.put("RNViewShot", new ReactModuleInfo("RNViewShot", "RNViewShot", false, false, true));
                        return map5;
                    default:
                        HashMap map6 = new HashMap();
                        map6.put("ReactNativeBlobUtil", new ReactModuleInfo("ReactNativeBlobUtil", "ReactNativeBlobUtil", false, false, true));
                        return map6;
                }
            }
        };
    }

    public final Collection getViewManagerNames(ReactApplicationContext reactApplicationContext) {
        return ((Map) this.a.getValue()).keySet();
    }

    public final List getViewManagers(ReactApplicationContext reactApplicationContext) {
        reactApplicationContext.getClass();
        return gl0.b1(((Map) this.a.getValue()).values());
    }
}
