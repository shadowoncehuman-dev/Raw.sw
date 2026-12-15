package io.sentry.profilemeasurements;

import io.sentry.ILogger;
import io.sentry.e;
import io.sentry.l2;
import io.sentry.n3;
import io.sentry.util.c;
import java.util.Arrays;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class b implements l2 {
    public double A;
    public ConcurrentHashMap x;
    public double y;
    public String z;

    public b(Long l, Number number, long j) {
        this.z = l.toString();
        this.A = number.doubleValue();
        this.y = j / 1.0E9d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || b.class != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        return c.i(this.x, bVar.x) && this.z.equals(bVar.z) && this.A == bVar.A && this.y == bVar.y;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.x, this.z, Double.valueOf(this.A)});
    }

    public final void serialize(n3 n3Var, ILogger iLogger) {
        n3Var.l();
        n3Var.y("value").v(iLogger, Double.valueOf(this.A));
        n3Var.y("elapsed_since_start_ns").v(iLogger, this.z);
        n3Var.y("timestamp").v(iLogger, io.sentry.config.a.f(this.y));
        ConcurrentHashMap concurrentHashMap = this.x;
        if (concurrentHashMap != null) {
            for (String str : concurrentHashMap.keySet()) {
                e.a(this.x, str, n3Var, str, iLogger);
            }
        }
        n3Var.j();
    }
}
