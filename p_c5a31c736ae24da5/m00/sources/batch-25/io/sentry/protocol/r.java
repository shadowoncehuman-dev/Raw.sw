package io.sentry.protocol;

import io.sentry.ILogger;
import io.sentry.l2;
import io.sentry.n3;
import java.util.Arrays;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class r implements l2 {
    public Object A;
    public String B;
    public ConcurrentHashMap C;
    public ConcurrentHashMap D;
    public Long E;
    public ConcurrentHashMap F;
    public String G;
    public String H;
    public ConcurrentHashMap I;
    public String x;
    public String y;
    public String z;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || r.class != obj.getClass()) {
            return false;
        }
        r rVar = (r) obj;
        return io.sentry.util.c.i(this.x, rVar.x) && io.sentry.util.c.i(this.y, rVar.y) && io.sentry.util.c.i(this.z, rVar.z) && io.sentry.util.c.i(this.B, rVar.B) && io.sentry.util.c.i(this.C, rVar.C) && io.sentry.util.c.i(this.D, rVar.D) && io.sentry.util.c.i(this.E, rVar.E) && io.sentry.util.c.i(this.G, rVar.G) && io.sentry.util.c.i(this.H, rVar.H);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.x, this.y, this.z, this.B, this.C, this.D, this.E, this.G, this.H});
    }

    public final void serialize(n3 n3Var, ILogger iLogger) {
        n3Var.l();
        if (this.x != null) {
            n3Var.y("url").d(this.x);
        }
        if (this.y != null) {
            n3Var.y("method").d(this.y);
        }
        if (this.z != null) {
            n3Var.y("query_string").d(this.z);
        }
        if (this.A != null) {
            n3Var.y("data").v(iLogger, this.A);
        }
        if (this.B != null) {
            n3Var.y("cookies").d(this.B);
        }
        if (this.C != null) {
            n3Var.y("headers").v(iLogger, this.C);
        }
        if (this.D != null) {
            n3Var.y("env").v(iLogger, this.D);
        }
        if (this.F != null) {
            n3Var.y("other").v(iLogger, this.F);
        }
        if (this.G != null) {
            n3Var.y("fragment").v(iLogger, this.G);
        }
        if (this.E != null) {
            n3Var.y("body_size").v(iLogger, this.E);
        }
        if (this.H != null) {
            n3Var.y("api_target").v(iLogger, this.H);
        }
        ConcurrentHashMap concurrentHashMap = this.I;
        if (concurrentHashMap != null) {
            for (String str : concurrentHashMap.keySet()) {
                io.sentry.e.a(this.I, str, n3Var, str, iLogger);
            }
        }
        n3Var.j();
    }
}
