package io.sentry;

import java.util.Arrays;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class w3 implements l2 {
    public Long A;
    public Long B;
    public Long C;
    public Long D;
    public ConcurrentHashMap E;
    public String x;
    public String y;
    public String z;

    public w3(q1 q1Var, Long l, Long l2) {
        this.x = q1Var.p().a();
        this.y = q1Var.s().x.a();
        this.z = q1Var.getName().isEmpty() ? "unknown" : q1Var.getName();
        this.A = l;
        this.C = l2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || w3.class != obj.getClass()) {
            return false;
        }
        w3 w3Var = (w3) obj;
        return this.x.equals(w3Var.x) && this.y.equals(w3Var.y) && this.z.equals(w3Var.z) && this.A.equals(w3Var.A) && this.C.equals(w3Var.C) && io.sentry.util.c.i(this.D, w3Var.D) && io.sentry.util.c.i(this.B, w3Var.B) && io.sentry.util.c.i(this.E, w3Var.E);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.x, this.y, this.z, this.A, this.B, this.C, this.D, this.E});
    }

    public final void serialize(n3 n3Var, ILogger iLogger) {
        n3Var.l();
        n3Var.y("id").v(iLogger, this.x);
        n3Var.y("trace_id").v(iLogger, this.y);
        n3Var.y("name").v(iLogger, this.z);
        n3Var.y("relative_start_ns").v(iLogger, this.A);
        n3Var.y("relative_end_ns").v(iLogger, this.B);
        n3Var.y("relative_cpu_start_ms").v(iLogger, this.C);
        n3Var.y("relative_cpu_end_ms").v(iLogger, this.D);
        ConcurrentHashMap concurrentHashMap = this.E;
        if (concurrentHashMap != null) {
            for (String str : concurrentHashMap.keySet()) {
                e.a(this.E, str, n3Var, str, iLogger);
            }
        }
        n3Var.j();
    }
}
