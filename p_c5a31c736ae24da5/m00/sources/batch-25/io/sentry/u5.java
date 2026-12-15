package io.sentry;

import java.util.AbstractMap;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class u5 implements l2 {
    public final /* synthetic */ int x;
    public final Object y;
    public AbstractMap z;

    public /* synthetic */ u5(int i, Object obj) {
        this.x = i;
        this.y = obj;
    }

    public final void serialize(n3 n3Var, ILogger iLogger) {
        int i = this.x;
        Object obj = this.y;
        switch (i) {
            case 0:
                n3Var.l();
                n3Var.y("items").v(iLogger, (List) obj);
                HashMap map = (HashMap) this.z;
                if (map != null) {
                    for (String str : map.keySet()) {
                        n3Var.y(str).v(iLogger, ((HashMap) this.z).get(str));
                    }
                }
                n3Var.j();
                break;
            default:
                n3Var.l();
                String str2 = (String) obj;
                if (str2 != null) {
                    n3Var.y("source").v(iLogger, str2);
                }
                ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.z;
                if (concurrentHashMap != null) {
                    for (String str3 : concurrentHashMap.keySet()) {
                        e.a((ConcurrentHashMap) this.z, str3, n3Var, str3, iLogger);
                    }
                }
                n3Var.j();
                break;
        }
    }
}
