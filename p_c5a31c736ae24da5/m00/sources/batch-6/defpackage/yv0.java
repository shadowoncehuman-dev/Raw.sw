package defpackage;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class yv0 extends if2 {
    public final wv0 x;
    public final i62 y;
    public long z;

    public yv0(p60 p60Var, wv0 wv0Var, i62 i62Var) {
        super(p60Var);
        this.x = wv0Var;
        this.y = i62Var;
    }

    public final void write(v50 v50Var, long j) {
        v50Var.getClass();
        super.write(v50Var, j);
        long j2 = this.z + j;
        this.z = j2;
        long jContentLength = this.x.contentLength();
        i62 i62Var = this.y;
        i62Var.getClass();
        Bundle bundle = new Bundle();
        Bundle bundle2 = new Bundle();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis > i62Var.a + 100 || j2 == jContentLength) {
            i62Var.a = jCurrentTimeMillis;
            bundle2.putDouble("totalBytesSent", j2);
            bundle2.putDouble("totalBytesExpectedToSend", jContentLength);
            bundle.putString("uuid", (String) i62Var.b);
            bundle.putBundle("data", bundle2);
            ((n62) i62Var.c).sendEvent("expo-file-system.uploadProgress", bundle);
        }
    }
}
