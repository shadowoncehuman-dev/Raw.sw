package io.sentry;

import java.util.Arrays;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class s5 implements l2 {
    public String A;
    public Long B;
    public ConcurrentHashMap C;
    public int x;
    public String y;
    public String z;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || s5.class != obj.getClass()) {
            return false;
        }
        return io.sentry.util.c.i(this.y, ((s5) obj).y);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.y});
    }

    public final void serialize(n3 n3Var, ILogger iLogger) {
        n3Var.l();
        n3Var.y("type").b(this.x);
        if (this.y != null) {
            n3Var.y("address").d(this.y);
        }
        if (this.z != null) {
            n3Var.y("package_name").d(this.z);
        }
        if (this.A != null) {
            n3Var.y("class_name").d(this.A);
        }
        if (this.B != null) {
            n3Var.y("thread_id").q(this.B);
        }
        ConcurrentHashMap concurrentHashMap = this.C;
        if (concurrentHashMap != null) {
            for (String str : concurrentHashMap.keySet()) {
                e.a(this.C, str, n3Var, str, iLogger);
            }
        }
        n3Var.j();
    }
}
