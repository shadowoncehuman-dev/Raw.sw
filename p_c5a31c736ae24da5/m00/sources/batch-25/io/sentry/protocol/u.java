package io.sentry.protocol;

import io.sentry.ILogger;
import io.sentry.l2;
import io.sentry.n3;
import io.sentry.p5;
import java.util.Arrays;
import java.util.HashMap;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class u implements l2 {
    public CopyOnWriteArraySet A;
    public HashMap B;
    public String x;
    public String y;
    public CopyOnWriteArraySet z;

    public u(String str, String str2) {
        this.x = str;
        this.y = str2;
    }

    public final String a() {
        return this.x;
    }

    public final String b() {
        return this.y;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && u.class == obj.getClass()) {
            u uVar = (u) obj;
            if (this.x.equals(uVar.x) && this.y.equals(uVar.y)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.x, this.y});
    }

    public final void serialize(n3 n3Var, ILogger iLogger) {
        n3Var.l();
        n3Var.y("name").d(this.x);
        n3Var.y("version").d(this.y);
        CopyOnWriteArraySet copyOnWriteArraySet = this.z;
        if (copyOnWriteArraySet == null) {
            copyOnWriteArraySet = p5.d().b;
        }
        CopyOnWriteArraySet copyOnWriteArraySet2 = this.A;
        if (copyOnWriteArraySet2 == null) {
            copyOnWriteArraySet2 = p5.d().a;
        }
        if (!copyOnWriteArraySet.isEmpty()) {
            n3Var.y("packages").v(iLogger, copyOnWriteArraySet);
        }
        if (!copyOnWriteArraySet2.isEmpty()) {
            n3Var.y("integrations").v(iLogger, copyOnWriteArraySet2);
        }
        HashMap map = this.B;
        if (map != null) {
            for (String str : map.keySet()) {
                n3Var.y(str).v(iLogger, this.B.get(str));
            }
        }
        n3Var.j();
    }
}
