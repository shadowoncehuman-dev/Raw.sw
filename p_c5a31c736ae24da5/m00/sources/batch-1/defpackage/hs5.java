package defpackage;

import com.facebook.jni.HybridData;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.internal.turbomodule.core.TurboModuleManagerDelegate;
import com.facebook.react.module.model.ReactModuleInfo;
import com.facebook.react.turbomodule.core.interfaces.TurboModule;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class hs5 extends TurboModuleManagerDelegate {
    private final List<gs5> moduleProviders;
    private final Map<gs5, Map<String, ReactModuleInfo>> packageModuleInfos;
    private final boolean shouldEnableLegacyModuleInterop;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hs5(ReactApplicationContext reactApplicationContext, List list, HybridData hybridData) {
        String name;
        super(hybridData);
        reactApplicationContext.getClass();
        list.getClass();
        hybridData.getClass();
        this.moduleProviders = new ArrayList();
        this.packageModuleInfos = new LinkedHashMap();
        gr5 gr5Var = ak4.c;
        this.shouldEnableLegacyModuleInterop = gr5Var.enableBridgelessArchitecture() && gr5Var.useTurboModuleInterop();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            cs5 cs5Var = (cs5) it.next();
            if (cs5Var instanceof oy) {
                oy oyVar = (oy) cs5Var;
                ds5 ds5Var = new ds5(oyVar, reactApplicationContext);
                this.moduleProviders.add(ds5Var);
                this.packageModuleInfos.put(ds5Var, oyVar.getReactModuleInfoProvider().a());
            } else if (this.shouldEnableLegacyModuleInterop) {
                List<NativeModule> listCreateNativeModules = cs5Var.createNativeModules(reactApplicationContext);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                for (NativeModule nativeModule : listCreateNativeModules) {
                    Class<?> cls = nativeModule.getClass();
                    iq5 iq5Var = (iq5) cls.getAnnotation(iq5.class);
                    if (iq5Var == null || (name = iq5Var.name()) == null) {
                        name = nativeModule.getName();
                        name.getClass();
                    }
                    String str = name;
                    linkedHashMap2.put(str, iq5Var != null ? new ReactModuleInfo(str, cls.getName(), iq5Var.canOverrideExistingModule(), true, TurboModule.class.isAssignableFrom(cls)) : new ReactModuleInfo(str, cls.getName(), nativeModule.canOverrideExistingModule(), true, TurboModule.class.isAssignableFrom(cls)));
                    linkedHashMap.put(str, nativeModule);
                }
                es5 es5Var = new es5(linkedHashMap);
                this.moduleProviders.add(es5Var);
                this.packageModuleInfos.put(es5Var, linkedHashMap2);
            }
        }
    }

    @Override // com.facebook.react.internal.turbomodule.core.TurboModuleManagerDelegate
    public List<String> getEagerInitModuleNames() {
        Collection<ReactModuleInfo> collectionValues;
        ms3 ms3VarB = hl0.B();
        Iterator<gs5> it = this.moduleProviders.iterator();
        while (it.hasNext()) {
            Map<String, ReactModuleInfo> map = this.packageModuleInfos.get(it.next());
            if (map == null || (collectionValues = map.values()) == null) {
                collectionValues = dr1.x;
            }
            for (ReactModuleInfo reactModuleInfo : collectionValues) {
                if (reactModuleInfo.e && reactModuleInfo.d) {
                    ms3VarB.add(reactModuleInfo.a);
                }
            }
        }
        return hl0.i(ms3VarB);
    }

    @Override // com.facebook.react.internal.turbomodule.core.TurboModuleManagerDelegate
    public NativeModule getLegacyModule(String str) {
        str.getClass();
        if (this.shouldEnableLegacyModuleInterop) {
            NativeModule nativeModule = null;
            for (gs5 gs5Var : this.moduleProviders) {
                Map<String, ReactModuleInfo> map = this.packageModuleInfos.get(gs5Var);
                ReactModuleInfo reactModuleInfo = map != null ? map.get(str) : null;
                if (reactModuleInfo != null && !reactModuleInfo.e && (nativeModule == null || reactModuleInfo.c)) {
                    NativeModule module = gs5Var.getModule(str);
                    if (module != null) {
                        nativeModule = module;
                    }
                }
            }
            if (!(nativeModule instanceof TurboModule)) {
                return nativeModule;
            }
        }
        return null;
    }

    @Override // com.facebook.react.internal.turbomodule.core.TurboModuleManagerDelegate
    public TurboModule getModule(String str) {
        str.getClass();
        NativeModule nativeModule = null;
        for (gs5 gs5Var : this.moduleProviders) {
            Map<String, ReactModuleInfo> map = this.packageModuleInfos.get(gs5Var);
            ReactModuleInfo reactModuleInfo = map != null ? map.get(str) : null;
            if (reactModuleInfo != null && reactModuleInfo.e && (nativeModule == null || reactModuleInfo.c)) {
                NativeModule module = gs5Var.getModule(str);
                if (module != null) {
                    nativeModule = module;
                }
            }
        }
        if (!(nativeModule instanceof TurboModule)) {
            return null;
        }
        nativeModule.getClass();
        return (TurboModule) nativeModule;
    }

    @Override // com.facebook.react.internal.turbomodule.core.TurboModuleManagerDelegate
    public boolean unstable_isLegacyModuleRegistered(String str) {
        str.getClass();
        Iterator<gs5> it = this.moduleProviders.iterator();
        while (it.hasNext()) {
            Map<String, ReactModuleInfo> map = this.packageModuleInfos.get(it.next());
            ReactModuleInfo reactModuleInfo = map != null ? map.get(str) : null;
            if (reactModuleInfo != null && !reactModuleInfo.e) {
                return true;
            }
        }
        return false;
    }

    @Override // com.facebook.react.internal.turbomodule.core.TurboModuleManagerDelegate
    public boolean unstable_isModuleRegistered(String str) {
        str.getClass();
        Iterator<gs5> it = this.moduleProviders.iterator();
        while (it.hasNext()) {
            Map<String, ReactModuleInfo> map = this.packageModuleInfos.get(it.next());
            ReactModuleInfo reactModuleInfo = map != null ? map.get(str) : null;
            if (reactModuleInfo != null && reactModuleInfo.e) {
                return true;
            }
        }
        return false;
    }
}
