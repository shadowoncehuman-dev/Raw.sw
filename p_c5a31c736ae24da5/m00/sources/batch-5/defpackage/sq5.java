package defpackage;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import java.io.IOException;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class sq5 implements at6 {
    public final /* synthetic */ tq5 x;

    public sq5(tq5 tq5Var) {
        this.x = tq5Var;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.x.C.close();
    }

    public final void e(long j, String str, long j2) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString("taskId", str);
        writableMapCreateMap.putString("written", String.valueOf(j));
        writableMapCreateMap.putString("total", String.valueOf(j2));
        ((DeviceEventManagerModule.RCTDeviceEventEmitter) this.x.B.getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class)).emit("ReactNativeBlobUtilProgress", writableMapCreateMap);
    }

    public final long read(v50 v50Var, long j) throws IOException {
        tq5 tq5Var = this.x;
        o46 o46Var = tq5Var.z;
        int i = (int) j;
        try {
            byte[] bArr = new byte[i];
            long j2 = o46Var.e().read(bArr, 0, i);
            tq5Var.A += j2 > 0 ? j2 : 0L;
            if (j2 > 0) {
                int i2 = (int) j2;
                tq5Var.C.write(bArr, 0, i2);
                v50Var.write(bArr, 0, i2);
            } else if (o46Var.q() == -1 && j2 == -1) {
                tq5Var.D = true;
            }
            String str = tq5Var.y;
            HashMap map = dr5.W;
            zq5 zq5Var = !map.containsKey(str) ? null : (zq5) map.get(str);
            if (o46Var.q() != 0) {
                float fQ = o46Var.q() != -1 ? tq5Var.A / o46Var.q() : tq5Var.D ? 1.0f : 0.0f;
                if (zq5Var != null && zq5Var.a(fQ)) {
                    if (o46Var.q() != -1) {
                        e(tq5Var.A, tq5Var.y, o46Var.q());
                        return j2;
                    }
                    boolean z = tq5Var.D;
                    String str2 = tq5Var.y;
                    if (!z) {
                        e(0L, str2, o46Var.q());
                        return j2;
                    }
                    long j3 = tq5Var.A;
                    e(j3, str2, j3);
                }
            }
            return j2;
        } catch (IOException e) {
            throw e;
        } catch (Exception e2) {
            throw new IOException(e2);
        }
    }

    public final nb7 timeout() {
        return null;
    }
}
