package io.sentry.protocol;

import io.sentry.ILogger;
import io.sentry.l2;
import io.sentry.n3;
import java.util.Arrays;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class g0 implements l2 {
    public String[] x;
    public ConcurrentHashMap y;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || g0.class != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.x, ((g0) obj).x);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.x);
    }

    public final void serialize(n3 n3Var, ILogger iLogger) {
        n3Var.l();
        if (this.x != null) {
            n3Var.y("active_profiles").v(iLogger, this.x);
        }
        ConcurrentHashMap concurrentHashMap = this.y;
        if (concurrentHashMap != null) {
            for (String str : concurrentHashMap.keySet()) {
                io.sentry.e.a(this.y, str, n3Var, str, iLogger);
            }
        }
        n3Var.j();
    }
}
