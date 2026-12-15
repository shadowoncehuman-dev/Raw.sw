package io.sentry.protocol;

import io.sentry.ILogger;
import io.sentry.l2;
import io.sentry.n3;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class j0 implements l2 {
    public final String x;
    public final List y;
    public HashMap z;

    public j0(String str, List list) {
        this.x = str;
        this.y = list;
    }

    public final void serialize(n3 n3Var, ILogger iLogger) {
        n3Var.l();
        String str = this.x;
        if (str != null) {
            n3Var.y("rendering_system").d(str);
        }
        List list = this.y;
        if (list != null) {
            n3Var.y("windows").v(iLogger, list);
        }
        HashMap map = this.z;
        if (map != null) {
            for (String str2 : map.keySet()) {
                n3Var.y(str2).v(iLogger, this.z.get(str2));
            }
        }
        n3Var.j();
    }
}
