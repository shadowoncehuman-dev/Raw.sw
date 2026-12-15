package io.sentry.protocol.profiling;

import io.sentry.ILogger;
import io.sentry.l2;
import io.sentry.n3;
import java.util.AbstractMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class b implements l2 {
    public AbstractMap A;
    public double x;
    public int y;
    public String z;

    public final void serialize(n3 n3Var, ILogger iLogger) {
        n3Var.l();
        n3Var.y("timestamp").v(iLogger, io.sentry.config.a.f(this.x));
        n3Var.y("stack_id").v(iLogger, Integer.valueOf(this.y));
        if (this.z != null) {
            n3Var.y("thread_id").v(iLogger, this.z);
        }
        AbstractMap abstractMap = this.A;
        if (abstractMap != null) {
            for (String str : abstractMap.keySet()) {
                n3Var.y(str).v(iLogger, this.A.get(str));
            }
        }
        n3Var.j();
    }
}
