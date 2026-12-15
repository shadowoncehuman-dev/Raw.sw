package io.sentry;

import java.util.Arrays;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class t3 implements l2 {
    public io.sentry.protocol.w x;
    public ConcurrentHashMap y;

    public t3(io.sentry.protocol.w wVar) {
        this.x = wVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof t3) {
            return this.x.equals(((t3) obj).x);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.x});
    }

    public final void serialize(n3 n3Var, ILogger iLogger) {
        n3Var.l();
        n3Var.y("profiler_id").v(iLogger, this.x);
        ConcurrentHashMap concurrentHashMap = this.y;
        if (concurrentHashMap != null) {
            for (String str : concurrentHashMap.keySet()) {
                n3Var.y(str).v(iLogger, this.y.get(str));
            }
        }
        n3Var.j();
    }
}
