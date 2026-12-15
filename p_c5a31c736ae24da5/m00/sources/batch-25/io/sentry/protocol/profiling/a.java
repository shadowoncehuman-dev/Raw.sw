package io.sentry.protocol.profiling;

import io.sentry.ILogger;
import io.sentry.l2;
import io.sentry.n3;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class a implements l2 {
    public ConcurrentHashMap B;
    public List x = new ArrayList();
    public List y = new ArrayList();
    public List z = new ArrayList();
    public Map A = new HashMap();

    public final void serialize(n3 n3Var, ILogger iLogger) {
        n3Var.l();
        n3Var.y("samples").v(iLogger, this.x);
        n3Var.y("stacks").v(iLogger, this.y);
        n3Var.y("frames").v(iLogger, this.z);
        n3Var.y("thread_metadata").v(iLogger, this.A);
        ConcurrentHashMap concurrentHashMap = this.B;
        if (concurrentHashMap != null) {
            for (String str : concurrentHashMap.keySet()) {
                n3Var.y(str).v(iLogger, this.B.get(str));
            }
        }
        n3Var.j();
    }
}
