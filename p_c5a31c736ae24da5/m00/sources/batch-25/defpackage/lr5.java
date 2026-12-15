package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class lr5 {
    public static final lr5 g = new lr5();
    public ReactContext d;
    public int f;
    public final ArrayList a = new ArrayList();
    public final Handler b = new Handler(Looper.getMainLooper());
    public final HashMap c = new HashMap();
    public Boolean e = Boolean.FALSE;

    public final boolean a(kr5 kr5Var) {
        ReactContext reactContext;
        String str = kr5Var.a;
        if (this.e.booleanValue() && (reactContext = this.d) != null && reactContext.hasActiveCatalystInstance()) {
            try {
                ((DeviceEventManagerModule.RCTDeviceEventEmitter) this.d.getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class)).emit("rnfb_" + str, kr5Var.b);
                return true;
            } catch (Exception e) {
                Log.wtf("RNFB_EMITTER", "Error sending Event " + str, e);
            }
        }
        return false;
    }

    public final void b(kr5 kr5Var) {
        this.b.post(new wp5(this, 4, kr5Var));
    }

    public final void c() {
        synchronized (this.c) {
            try {
                for (kr5 kr5Var : new ArrayList(this.a)) {
                    if (this.c.containsKey(kr5Var.a)) {
                        this.a.remove(kr5Var);
                        b(kr5Var);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
