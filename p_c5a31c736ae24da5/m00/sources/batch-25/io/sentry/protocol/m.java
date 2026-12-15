package io.sentry.protocol;

import io.sentry.ILogger;
import io.sentry.l2;
import io.sentry.n3;
import java.util.Arrays;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class m implements l2 {
    public String A;
    public Integer B;
    public String C;
    public Boolean D;
    public String E;
    public String F;
    public ConcurrentHashMap G;
    public String x;
    public Integer y;
    public String z;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && m.class == obj.getClass()) {
            m mVar = (m) obj;
            if (io.sentry.util.c.i(this.x, mVar.x) && io.sentry.util.c.i(this.y, mVar.y) && io.sentry.util.c.i(this.z, mVar.z) && io.sentry.util.c.i(this.A, mVar.A) && io.sentry.util.c.i(this.B, mVar.B) && io.sentry.util.c.i(this.C, mVar.C) && io.sentry.util.c.i(this.D, mVar.D) && io.sentry.util.c.i(this.E, mVar.E) && io.sentry.util.c.i(this.F, mVar.F)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.x, this.y, this.z, this.A, this.B, this.C, this.D, this.E, this.F});
    }

    public final void serialize(n3 n3Var, ILogger iLogger) {
        n3Var.l();
        if (this.x != null) {
            n3Var.y("name").d(this.x);
        }
        if (this.y != null) {
            n3Var.y("id").q(this.y);
        }
        if (this.z != null) {
            n3Var.y("vendor_id").d(this.z);
        }
        if (this.A != null) {
            n3Var.y("vendor_name").d(this.A);
        }
        if (this.B != null) {
            n3Var.y("memory_size").q(this.B);
        }
        if (this.C != null) {
            n3Var.y("api_type").d(this.C);
        }
        if (this.D != null) {
            n3Var.y("multi_threaded_rendering").w(this.D);
        }
        if (this.E != null) {
            n3Var.y("version").d(this.E);
        }
        if (this.F != null) {
            n3Var.y("npot_support").d(this.F);
        }
        ConcurrentHashMap concurrentHashMap = this.G;
        if (concurrentHashMap != null) {
            for (String str : concurrentHashMap.keySet()) {
                io.sentry.e.a(this.G, str, n3Var, str, iLogger);
            }
        }
        n3Var.j();
    }
}
