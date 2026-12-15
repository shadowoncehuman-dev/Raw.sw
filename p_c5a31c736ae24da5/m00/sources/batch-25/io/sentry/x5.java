package io.sentry;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class x5 implements l2 {
    public String A;
    public String B;
    public String C;
    public Double D;
    public Map E;
    public HashMap F;
    public io.sentry.protocol.w x;
    public h7 y;
    public Double z;

    public final void serialize(n3 n3Var, ILogger iLogger) {
        n3Var.l();
        n3Var.y("timestamp").v(iLogger, io.sentry.config.a.f(this.z.doubleValue()));
        n3Var.y("type").d(this.C);
        n3Var.y("name").d(this.A);
        n3Var.y("value").q(this.D);
        n3Var.y("trace_id").v(iLogger, this.x);
        if (this.y != null) {
            n3Var.y("span_id").v(iLogger, this.y);
        }
        if (this.B != null) {
            n3Var.y("unit").v(iLogger, this.B);
        }
        if (this.E != null) {
            n3Var.y("attributes").v(iLogger, this.E);
        }
        HashMap map = this.F;
        if (map != null) {
            for (String str : map.keySet()) {
                n3Var.y(str).v(iLogger, this.F.get(str));
            }
        }
        n3Var.j();
    }
}
