package io.sentry.protocol;

import io.sentry.ILogger;
import io.sentry.l2;
import io.sentry.n3;
import java.util.Arrays;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class i0 implements l2 {
    public String A;
    public String B;
    public l C;
    public ConcurrentHashMap D;
    public ConcurrentHashMap E;
    public String x;
    public String y;
    public String z;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && i0.class == obj.getClass()) {
            i0 i0Var = (i0) obj;
            if (io.sentry.util.c.i(this.x, i0Var.x) && io.sentry.util.c.i(this.y, i0Var.y) && io.sentry.util.c.i(this.z, i0Var.z) && io.sentry.util.c.i(this.A, i0Var.A)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.x, this.y, this.z, this.A});
    }

    public final void serialize(n3 n3Var, ILogger iLogger) {
        n3Var.l();
        if (this.x != null) {
            n3Var.y("email").d(this.x);
        }
        if (this.y != null) {
            n3Var.y("id").d(this.y);
        }
        if (this.z != null) {
            n3Var.y("username").d(this.z);
        }
        if (this.A != null) {
            n3Var.y("ip_address").d(this.A);
        }
        if (this.B != null) {
            n3Var.y("name").d(this.B);
        }
        if (this.C != null) {
            n3Var.y("geo");
            this.C.serialize(n3Var, iLogger);
        }
        if (this.D != null) {
            n3Var.y("data").v(iLogger, this.D);
        }
        ConcurrentHashMap concurrentHashMap = this.E;
        if (concurrentHashMap != null) {
            for (String str : concurrentHashMap.keySet()) {
                io.sentry.e.a(this.E, str, n3Var, str, iLogger);
            }
        }
        n3Var.j();
    }
}
