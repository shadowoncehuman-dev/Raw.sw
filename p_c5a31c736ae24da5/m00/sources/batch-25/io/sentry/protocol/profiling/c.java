package io.sentry.protocol.profiling;

import io.sentry.ILogger;
import io.sentry.l2;
import io.sentry.n3;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class c implements l2 {
    public String x;
    public int y;
    public HashMap z;

    public final void serialize(n3 n3Var, ILogger iLogger) {
        n3Var.l();
        if (this.x != null) {
            n3Var.y("name").v(iLogger, this.x);
        }
        n3Var.y("priority").v(iLogger, Integer.valueOf(this.y));
        HashMap map = this.z;
        if (map != null) {
            for (String str : map.keySet()) {
                n3Var.y(str).v(iLogger, this.z.get(str));
            }
        }
        n3Var.j();
    }
}
