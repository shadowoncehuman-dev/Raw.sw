package io.sentry.clientreport;

import io.sentry.ILogger;
import io.sentry.l2;
import io.sentry.n3;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class e implements l2 {
    public HashMap A;
    public final String x;
    public final String y;
    public final Long z;

    public e(String str, String str2, Long l) {
        this.x = str;
        this.y = str2;
        this.z = l;
    }

    public final void serialize(n3 n3Var, ILogger iLogger) {
        n3Var.l();
        n3Var.y("reason").d(this.x);
        n3Var.y("category").d(this.y);
        n3Var.y("quantity").q(this.z);
        HashMap map = this.A;
        if (map != null) {
            for (String str : map.keySet()) {
                n3Var.y(str).v(iLogger, this.A.get(str));
            }
        }
        n3Var.j();
    }

    public final String toString() {
        return "DiscardedEvent{reason='" + this.x + "', category='" + this.y + "', quantity=" + this.z + '}';
    }
}
