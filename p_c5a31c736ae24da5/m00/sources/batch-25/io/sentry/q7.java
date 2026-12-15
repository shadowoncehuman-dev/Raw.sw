package io.sentry;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class q7 implements l2 {
    public final String A;
    public HashMap B;
    public final io.sentry.protocol.w x;
    public final String y;
    public final String z;

    public q7(io.sentry.protocol.w wVar, String str, String str2, String str3) {
        this.x = wVar;
        this.y = str;
        this.z = str2;
        this.A = str3;
    }

    public final void serialize(n3 n3Var, ILogger iLogger) {
        n3Var.l();
        n3Var.y("event_id");
        this.x.serialize(n3Var, iLogger);
        String str = this.y;
        if (str != null) {
            n3Var.y("name").d(str);
        }
        String str2 = this.z;
        if (str2 != null) {
            n3Var.y("email").d(str2);
        }
        String str3 = this.A;
        if (str3 != null) {
            n3Var.y("comments").d(str3);
        }
        HashMap map = this.B;
        if (map != null) {
            for (String str4 : map.keySet()) {
                n3Var.y(str4).v(iLogger, this.B.get(str4));
            }
        }
        n3Var.j();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("UserFeedback{eventId=");
        sb.append(this.x);
        sb.append(", name='");
        sb.append(this.y);
        sb.append("', email='");
        sb.append(this.z);
        sb.append("', comments='");
        return bv0.j(sb, this.A, "'}");
    }
}
