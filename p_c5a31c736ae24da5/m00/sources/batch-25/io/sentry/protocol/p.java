package io.sentry.protocol;

import io.sentry.ILogger;
import io.sentry.l2;
import io.sentry.n3;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class p implements l2 {
    public ConcurrentHashMap A;
    public String x;
    public String y;
    public List z;

    public final void serialize(n3 n3Var, ILogger iLogger) {
        n3Var.l();
        if (this.x != null) {
            n3Var.y("formatted").d(this.x);
        }
        if (this.y != null) {
            n3Var.y("message").d(this.y);
        }
        List list = this.z;
        if (list != null && !list.isEmpty()) {
            n3Var.y("params").v(iLogger, this.z);
        }
        ConcurrentHashMap concurrentHashMap = this.A;
        if (concurrentHashMap != null) {
            for (String str : concurrentHashMap.keySet()) {
                io.sentry.e.a(this.A, str, n3Var, str, iLogger);
            }
        }
        n3Var.j();
    }
}
