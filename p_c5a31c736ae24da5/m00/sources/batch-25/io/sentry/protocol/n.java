package io.sentry.protocol;

import io.sentry.ILogger;
import io.sentry.l2;
import io.sentry.n3;
import java.util.AbstractMap;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class n implements l2 {
    public AbstractMap A;
    public final /* synthetic */ int x = 1;
    public String y;
    public Object z;

    public n(Number number, String str) {
        this.z = number;
        this.y = str;
    }

    public final void serialize(n3 n3Var, ILogger iLogger) {
        switch (this.x) {
            case 0:
                n3Var.l();
                n3Var.y("value").q((Number) this.z);
                String str = this.y;
                if (str != null) {
                    n3Var.y("unit").d(str);
                }
                ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.A;
                if (concurrentHashMap != null) {
                    for (String str2 : concurrentHashMap.keySet()) {
                        io.sentry.e.a((ConcurrentHashMap) this.A, str2, n3Var, str2, iLogger);
                    }
                }
                n3Var.j();
                break;
            default:
                n3Var.l();
                n3Var.y("type").v(iLogger, this.y);
                n3Var.y("value").v(iLogger, this.z);
                HashMap map = (HashMap) this.A;
                if (map != null) {
                    for (String str3 : map.keySet()) {
                        n3Var.y(str3).v(iLogger, ((HashMap) this.A).get(str3));
                    }
                }
                n3Var.j();
                break;
        }
    }

    public /* synthetic */ n() {
    }
}
