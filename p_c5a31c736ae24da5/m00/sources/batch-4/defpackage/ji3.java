package defpackage;

import android.os.Bundle;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import java.lang.ref.WeakReference;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class ji3 implements nu1, ou1 {
    public final ou1 a;
    public final WeakReference b;

    public ji3(ou1 ou1Var, WeakReference weakReference) {
        this.a = ou1Var;
        this.b = weakReference;
    }

    @Override // defpackage.nu1
    public void b(String str, Map map) {
        str.getClass();
        ReactApplicationContext reactApplicationContext = (ReactApplicationContext) this.b.get();
        DeviceEventManagerModule.RCTDeviceEventEmitter rCTDeviceEventEmitter = reactApplicationContext != null ? (DeviceEventManagerModule.RCTDeviceEventEmitter) reactApplicationContext.getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class) : null;
        if (rCTDeviceEventEmitter != null) {
            rCTDeviceEventEmitter.emit(str, uo4.p(map, to4.E));
        }
    }

    @Override // defpackage.ou1
    public void e(String str, Bundle bundle) {
        this.a.e(str, bundle);
    }
}
