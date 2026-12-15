package defpackage;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import java.nio.charset.Charset;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class nq5 implements at6 {
    public final q60 x;
    public long y = 0L;
    public final /* synthetic */ oq5 z;

    public nq5(oq5 oq5Var, q60 q60Var) {
        this.z = oq5Var;
        this.x = q60Var;
    }

    public final long read(v50 v50Var, long j) {
        oq5 oq5Var = this.z;
        o46 o46Var = oq5Var.A;
        String str = oq5Var.y;
        long j2 = this.x.read(v50Var, j);
        this.y += j2 > 0 ? j2 : 0L;
        HashMap map = dr5.W;
        zq5 zq5Var = !map.containsKey(str) ? null : (zq5) map.get(str);
        long jQ = o46Var.q();
        if (zq5Var != null && jQ != 0) {
            if (zq5Var.a(jQ > 0 ? this.y / jQ : 0.0f)) {
                WritableMap writableMapCreateMap = Arguments.createMap();
                writableMapCreateMap.putString("taskId", str);
                writableMapCreateMap.putString("written", String.valueOf(this.y));
                writableMapCreateMap.putString("total", String.valueOf(o46Var.q()));
                if (oq5Var.B) {
                    writableMapCreateMap.putString("chunk", v50Var.W(Charset.defaultCharset()));
                } else {
                    writableMapCreateMap.putString("chunk", "");
                }
                ((DeviceEventManagerModule.RCTDeviceEventEmitter) oq5Var.z.getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class)).emit("ReactNativeBlobUtilProgress", writableMapCreateMap);
            }
        }
        return j2;
    }

    public final nb7 timeout() {
        return null;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
