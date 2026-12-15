package io.sentry;

import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract /* synthetic */ class e {
    public static void a(ConcurrentHashMap concurrentHashMap, String str, n3 n3Var, String str2, ILogger iLogger) {
        Object obj = concurrentHashMap.get(str);
        n3Var.y(str2);
        n3Var.v(iLogger, obj);
    }
}
