package io.sentry;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class t5 implements l2 {
    public String A;
    public v5 B;
    public Integer C;
    public Map D;
    public HashMap E;
    public io.sentry.protocol.w x;
    public h7 y;
    public Double z;

    public final void serialize(n3 n3Var, ILogger iLogger) {
        n3Var.l();
        n3Var.y("timestamp").v(iLogger, io.sentry.config.a.f(this.z.doubleValue()));
        n3Var.y("trace_id").v(iLogger, this.x);
        if (this.y != null) {
            n3Var.y("span_id").v(iLogger, this.y);
        }
        n3Var.y("body").d(this.A);
        n3Var.y("level").v(iLogger, this.B);
        if (this.C != null) {
            n3Var.y("severity_number").v(iLogger, this.C);
        }
        if (this.D != null) {
            n3Var.y("attributes").v(iLogger, this.D);
        }
        HashMap map = this.E;
        if (map != null) {
            for (String str : map.keySet()) {
                n3Var.y(str).v(iLogger, this.E.get(str));
            }
        }
        n3Var.j();
    }
}
