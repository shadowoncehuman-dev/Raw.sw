package io.sentry.clientreport;

import io.sentry.ILogger;
import io.sentry.l2;
import io.sentry.n3;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class b implements l2 {
    public final Date x;
    public final ArrayList y;
    public HashMap z;

    public b(Date date, ArrayList arrayList) {
        this.x = date;
        this.y = arrayList;
    }

    public final void serialize(n3 n3Var, ILogger iLogger) {
        n3Var.l();
        n3Var.y("timestamp").d(io.sentry.config.a.v(this.x.getTime()));
        n3Var.y("discarded_events").v(iLogger, this.y);
        HashMap map = this.z;
        if (map != null) {
            for (String str : map.keySet()) {
                n3Var.y(str).v(iLogger, this.z.get(str));
            }
        }
        n3Var.j();
    }
}
