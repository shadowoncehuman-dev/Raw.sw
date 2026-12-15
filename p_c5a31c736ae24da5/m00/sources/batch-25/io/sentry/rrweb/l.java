package io.sentry.rrweb;

import io.sentry.ILogger;
import io.sentry.l2;
import io.sentry.n3;
import java.math.BigDecimal;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class l extends b implements l2 {
    public String A;
    public String B;
    public double C;
    public double D;
    public ConcurrentHashMap E;
    public HashMap F;
    public ConcurrentHashMap G;
    public ConcurrentHashMap H;
    public String z;

    public l() {
        super(c.Custom);
        this.z = "performanceSpan";
    }

    public final void serialize(n3 n3Var, ILogger iLogger) {
        n3Var.l();
        n3Var.y("type").v(iLogger, this.x);
        n3Var.y("timestamp").b(this.y);
        n3Var.y("data");
        n3Var.l();
        n3Var.y("tag").d(this.z);
        n3Var.y("payload");
        n3Var.l();
        if (this.A != null) {
            n3Var.y("op").d(this.A);
        }
        if (this.B != null) {
            n3Var.y("description").d(this.B);
        }
        n3Var.y("startTimestamp").v(iLogger, BigDecimal.valueOf(this.C));
        n3Var.y("endTimestamp").v(iLogger, BigDecimal.valueOf(this.D));
        if (this.E != null) {
            n3Var.y("data").v(iLogger, this.E);
        }
        ConcurrentHashMap concurrentHashMap = this.G;
        if (concurrentHashMap != null) {
            for (String str : concurrentHashMap.keySet()) {
                io.sentry.e.a(this.G, str, n3Var, str, iLogger);
            }
        }
        n3Var.j();
        ConcurrentHashMap concurrentHashMap2 = this.H;
        if (concurrentHashMap2 != null) {
            for (String str2 : concurrentHashMap2.keySet()) {
                io.sentry.e.a(this.H, str2, n3Var, str2, iLogger);
            }
        }
        n3Var.j();
        HashMap map = this.F;
        if (map != null) {
            for (String str3 : map.keySet()) {
                Object obj = this.F.get(str3);
                n3Var.y(str3);
                n3Var.v(iLogger, obj);
            }
        }
        n3Var.j();
    }
}
