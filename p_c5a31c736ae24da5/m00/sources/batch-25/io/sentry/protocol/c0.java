package io.sentry.protocol;

import io.sentry.ILogger;
import io.sentry.l2;
import io.sentry.n3;
import java.util.AbstractMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class c0 implements l2 {
    public b0 A;
    public ConcurrentHashMap B;
    public List x;
    public AbstractMap y;
    public Boolean z;

    public c0(List list) {
        this.x = list;
    }

    public final void serialize(n3 n3Var, ILogger iLogger) {
        n3Var.l();
        if (this.x != null) {
            n3Var.y("frames").v(iLogger, this.x);
        }
        if (this.y != null) {
            n3Var.y("registers").v(iLogger, this.y);
        }
        if (this.z != null) {
            n3Var.y("snapshot").w(this.z);
        }
        if (this.A != null) {
            n3Var.y("instruction_addr_adjustment").v(iLogger, this.A);
        }
        ConcurrentHashMap concurrentHashMap = this.B;
        if (concurrentHashMap != null) {
            for (String str : concurrentHashMap.keySet()) {
                io.sentry.e.a(this.B, str, n3Var, str, iLogger);
            }
        }
        n3Var.j();
    }
}
