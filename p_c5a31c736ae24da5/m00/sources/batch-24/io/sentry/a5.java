package io.sentry;

import java.util.Date;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class a5 implements l2 {
    public Date A;
    public HashMap B;
    public final io.sentry.protocol.w x;
    public final io.sentry.protocol.u y;
    public final l7 z;

    public a5(io.sentry.protocol.w wVar, io.sentry.protocol.u uVar, l7 l7Var) {
        this.x = wVar;
        this.y = uVar;
        this.z = l7Var;
    }

    @Override // io.sentry.l2
    public final void serialize(n3 n3Var, ILogger iLogger) {
        n3Var.l();
        io.sentry.protocol.w wVar = this.x;
        if (wVar != null) {
            n3Var.y("event_id").v(iLogger, wVar);
        }
        io.sentry.protocol.u uVar = this.y;
        if (uVar != null) {
            n3Var.y("sdk").v(iLogger, uVar);
        }
        l7 l7Var = this.z;
        if (l7Var != null) {
            n3Var.y("trace").v(iLogger, l7Var);
        }
        if (this.A != null) {
            n3Var.y("sent_at").v(iLogger, io.sentry.config.a.u(this.A));
        }
        HashMap map = this.B;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.B.get(str);
                n3Var.y(str);
                n3Var.v(iLogger, obj);
            }
        }
        n3Var.j();
    }
}
