package io.sentry;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class b4 implements l2 {
    public Integer x;
    public List y;
    public HashMap z;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && b4.class == obj.getClass()) {
            b4 b4Var = (b4) obj;
            if (io.sentry.util.c.i(this.x, b4Var.x) && io.sentry.util.c.i(this.y, b4Var.y)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.x, this.y});
    }

    @Override // io.sentry.l2
    public final void serialize(n3 n3Var, ILogger iLogger) {
        n3Var.l();
        if (this.x != null) {
            n3Var.y("segment_id").q(this.x);
        }
        HashMap map = this.z;
        if (map != null) {
            for (String str : map.keySet()) {
                n3Var.y(str).v(iLogger, this.z.get(str));
            }
        }
        n3Var.j();
        n3Var.g(true);
        if (this.x != null) {
            n3Var.s();
        }
        List list = this.y;
        if (list != null) {
            n3Var.v(iLogger, list);
        }
        n3Var.g(false);
    }
}
