package io.sentry.protocol;

import io.sentry.ILogger;
import io.sentry.l2;
import io.sentry.n3;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class v implements l2 {
    public Long A;
    public c0 B;
    public o C;
    public HashMap D;
    public String x;
    public String y;
    public String z;

    public final void serialize(n3 n3Var, ILogger iLogger) {
        n3Var.l();
        if (this.x != null) {
            n3Var.y("type").d(this.x);
        }
        if (this.y != null) {
            n3Var.y("value").d(this.y);
        }
        if (this.z != null) {
            n3Var.y("module").d(this.z);
        }
        if (this.A != null) {
            n3Var.y("thread_id").q(this.A);
        }
        if (this.B != null) {
            n3Var.y("stacktrace").v(iLogger, this.B);
        }
        if (this.C != null) {
            n3Var.y("mechanism").v(iLogger, this.C);
        }
        HashMap map = this.D;
        if (map != null) {
            for (String str : map.keySet()) {
                n3Var.y(str).v(iLogger, this.D.get(str));
            }
        }
        n3Var.j();
    }
}
