package defpackage;

import com.facebook.react.bridge.JavaScriptModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import com.swmansion.reanimated.NodesManager;
import com.swmansion.reanimated.ReanimatedModule;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class oj5 implements jx4 {
    public final ReactApplicationContext a;
    public final jm4 b = new jm4((char) 0, 28);

    public oj5(ReactApplicationContext reactApplicationContext) {
        this.a = reactApplicationContext;
    }

    public final void a(String str, WritableMap writableMap) {
        JavaScriptModule jSModule = this.a.getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class);
        jSModule.getClass();
        ((DeviceEventManagerModule.RCTDeviceEventEmitter) jSModule).emit(str, writableMap);
    }

    public final void b(ku1 ku1Var) {
        NodesManager nodesManager;
        jm4 jm4Var = this.b;
        if (((ReanimatedModule) jm4Var.y) == null) {
            jm4Var.y = (ReanimatedModule) this.a.getNativeModule(ReanimatedModule.class);
        }
        ReanimatedModule reanimatedModule = (ReanimatedModule) jm4Var.y;
        if (reanimatedModule == null || (nodesManager = reanimatedModule.getNodesManager()) == null) {
            return;
        }
        nodesManager.onEventDispatch(ku1Var);
    }
}
