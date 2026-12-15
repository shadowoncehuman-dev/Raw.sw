package io.sentry.protocol;

import io.sentry.ILogger;
import io.sentry.l2;
import io.sentry.n3;
import java.util.AbstractMap;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class k implements l2 {
    public w A;
    public w B;
    public String C;
    public AbstractMap D;
    public String x;
    public String y;
    public String z;

    public k(String str) {
        if (str.length() > 4096) {
            this.x = str.substring(0, 4096);
        } else {
            this.x = str;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return io.sentry.util.c.i(this.x, kVar.x) && io.sentry.util.c.i(this.y, kVar.y) && io.sentry.util.c.i(this.z, kVar.z) && io.sentry.util.c.i(this.A, kVar.A) && io.sentry.util.c.i(this.B, kVar.B) && io.sentry.util.c.i(this.C, kVar.C) && io.sentry.util.c.i(this.D, kVar.D);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.x, this.y, this.z, this.A, this.B, this.C, this.D});
    }

    public final void serialize(n3 n3Var, ILogger iLogger) {
        n3Var.l();
        n3Var.y("message").d(this.x);
        if (this.y != null) {
            n3Var.y("contact_email").d(this.y);
        }
        if (this.z != null) {
            n3Var.y("name").d(this.z);
        }
        if (this.A != null) {
            n3Var.y("associated_event_id");
            this.A.serialize(n3Var, iLogger);
        }
        if (this.B != null) {
            n3Var.y("replay_id");
            this.B.serialize(n3Var, iLogger);
        }
        if (this.C != null) {
            n3Var.y("url").d(this.C);
        }
        AbstractMap abstractMap = this.D;
        if (abstractMap != null) {
            for (String str : abstractMap.keySet()) {
                n3Var.y(str).v(iLogger, this.D.get(str));
            }
        }
        n3Var.j();
    }

    public final String toString() {
        return "Feedback{message='" + this.x + "', contactEmail='" + this.y + "', name='" + this.z + "', associatedEventId=" + this.A + ", replayId=" + this.B + ", url='" + this.C + "', unknown=" + this.D + '}';
    }
}
