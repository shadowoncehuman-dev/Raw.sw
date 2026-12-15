package io.sentry.rrweb;

import io.sentry.ILogger;
import io.sentry.l2;
import io.sentry.n3;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class k extends b implements l2 {
    public HashMap A;
    public String z;

    public final void serialize(n3 n3Var, ILogger iLogger) {
        n3Var.l();
        n3Var.y("type").v(iLogger, this.x);
        n3Var.y("timestamp").b(this.y);
        n3Var.y("data");
        n3Var.l();
        n3Var.y("tag").d(this.z);
        n3Var.y("payload");
        n3Var.l();
        HashMap map = this.A;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = map.get(str);
                n3Var.y(str);
                n3Var.v(iLogger, obj);
            }
        }
        n3Var.j();
        n3Var.j();
        n3Var.j();
    }
}
