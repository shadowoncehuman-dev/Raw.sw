package io.sentry.rrweb;

import io.sentry.ILogger;
import io.sentry.l2;
import io.sentry.n3;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class i extends e implements l2 {
    public int A;
    public List B;
    public HashMap C;
    public HashMap D;

    public i() {
        super(d.TouchMove);
    }

    public final void serialize(n3 n3Var, ILogger iLogger) {
        n3Var.l();
        n3Var.y("type").v(iLogger, this.x);
        n3Var.y("timestamp").b(this.y);
        n3Var.y("data");
        n3Var.l();
        n3Var.y("source").v(iLogger, this.z);
        List list = this.B;
        if (list != null && !list.isEmpty()) {
            n3Var.y("positions").v(iLogger, this.B);
        }
        n3Var.y("pointerId").b(this.A);
        HashMap map = this.D;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.D.get(str);
                n3Var.y(str);
                n3Var.v(iLogger, obj);
            }
        }
        n3Var.j();
        HashMap map2 = this.C;
        if (map2 != null) {
            for (String str2 : map2.keySet()) {
                Object obj2 = this.C.get(str2);
                n3Var.y(str2);
                n3Var.v(iLogger, obj2);
            }
        }
        n3Var.j();
    }
}
