package defpackage;

import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.devsupport.LogBoxModule;
import com.facebook.react.module.model.ReactModuleInfo;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import com.facebook.react.modules.core.ExceptionsManagerModule;
import com.facebook.react.modules.core.HeadlessJsTaskSupportModule;
import com.facebook.react.modules.debug.DevMenuModule;
import com.facebook.react.modules.debug.DevSettingsModule;
import com.facebook.react.modules.debug.SourceCodeModule;
import com.facebook.react.modules.deviceinfo.DeviceInfoModule;
import com.facebook.react.modules.systeminfo.AndroidInfoModule;
import com.facebook.react.turbomodule.core.interfaces.TurboModule;
import com.swmansion.reanimated.ReanimatedPackage;
import com.swmansion.worklets.WorkletsPackage;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class yu0 extends oy {
    public final rg1 a;
    public final fp5 b;

    public yu0(rg1 rg1Var, fp5 fp5Var) {
        rg1Var.getClass();
        this.a = rg1Var;
        this.b = fp5Var;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final NativeModule getModule(String str, ReactApplicationContext reactApplicationContext) {
        str.getClass();
        reactApplicationContext.getClass();
        int iHashCode = str.hashCode();
        rg1 rg1Var = this.a;
        switch (iHashCode) {
            case -2013505529:
                if (str.equals("LogBox")) {
                    return new LogBoxModule(reactApplicationContext, rg1Var);
                }
                return null;
            case -1633589448:
                if (str.equals("DevSettings")) {
                    return new DevSettingsModule(reactApplicationContext, rg1Var);
                }
                return null;
            case -1520650172:
                if (str.equals("DeviceInfo")) {
                    return new DeviceInfoModule(reactApplicationContext);
                }
                return null;
            case -1071344908:
                if (str.equals("DevMenu")) {
                    return new DevMenuModule(reactApplicationContext, rg1Var);
                }
                return null;
            case -1037217463:
                if (str.equals("DeviceEventManager")) {
                    return new DeviceEventManagerModule(reactApplicationContext, this.b);
                }
                return null;
            case -790603268:
                if (str.equals("PlatformConstants")) {
                    return new AndroidInfoModule(reactApplicationContext);
                }
                return null;
            case 512434409:
                if (str.equals("ExceptionsManager")) {
                    return new ExceptionsManagerModule(rg1Var);
                }
                return null;
            case 881516744:
                if (str.equals("SourceCode")) {
                    return new SourceCodeModule(reactApplicationContext);
                }
                return null;
            case 1256514152:
                if (str.equals("HeadlessJsTaskSupport")) {
                    return new HeadlessJsTaskSupportModule(reactApplicationContext);
                }
                return null;
            default:
                return null;
        }
    }

    public final jq5 getReactModuleInfoProvider() {
        Class[] clsArr = {AndroidInfoModule.class, DeviceInfoModule.class, SourceCodeModule.class, DevMenuModule.class, DevSettingsModule.class, DeviceEventManagerModule.class, LogBoxModule.class, ExceptionsManagerModule.class, HeadlessJsTaskSupportModule.class};
        final HashMap map = new HashMap();
        final int i = 0;
        for (int i2 = 0; i2 < 9; i2++) {
            Class cls = clsArr[i2];
            iq5 iq5Var = (iq5) cls.getAnnotation(iq5.class);
            if (iq5Var != null) {
                String strName = iq5Var.name();
                String strName2 = iq5Var.name();
                String name = cls.getName();
                boolean zCanOverrideExistingModule = iq5Var.canOverrideExistingModule();
                boolean zNeedsEagerInit = iq5Var.needsEagerInit();
                iq5Var.isCxxModule();
                map.put(strName, new ReactModuleInfo(strName2, name, zCanOverrideExistingModule, zNeedsEagerInit, TurboModule.class.isAssignableFrom(cls)));
            }
        }
        return new jq5() { // from class: xu0
            public final Map a() {
                int i3 = i;
                HashMap map2 = map;
                switch (i3) {
                    case 0:
                        return map2;
                    case 1:
                        return ReanimatedPackage.a(map2);
                    case 2:
                        return WorkletsPackage.a(map2);
                    default:
                        return (LinkedHashMap) map2;
                }
            }
        };
    }
}
