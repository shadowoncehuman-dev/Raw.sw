package io.sentry.protocol;

import io.sentry.ILogger;
import io.sentry.l2;
import io.sentry.n3;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class t implements l2 {
    public Integer A;
    public HashMap B;
    public String x;
    public Integer y;
    public Integer z;

    public final void serialize(n3 n3Var, ILogger iLogger) {
        n3Var.l();
        if (this.x != null) {
            n3Var.y("sdk_name").d(this.x);
        }
        if (this.y != null) {
            n3Var.y("version_major").q(this.y);
        }
        if (this.z != null) {
            n3Var.y("version_minor").q(this.z);
        }
        if (this.A != null) {
            n3Var.y("version_patchlevel").q(this.A);
        }
        HashMap map = this.B;
        if (map != null) {
            for (String str : map.keySet()) {
                n3Var.y(str).v(iLogger, this.B.get(str));
            }
        }
        n3Var.j();
    }
}
