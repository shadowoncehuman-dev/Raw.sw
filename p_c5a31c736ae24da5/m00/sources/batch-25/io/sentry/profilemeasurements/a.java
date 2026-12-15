package io.sentry.profilemeasurements;

import io.sentry.ILogger;
import io.sentry.e;
import io.sentry.l2;
import io.sentry.n3;
import io.sentry.util.c;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class a implements l2 {
    public ConcurrentHashMap x;
    public String y;
    public Collection z;

    public a(String str, AbstractCollection abstractCollection) {
        this.y = str;
        this.z = abstractCollection;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || a.class != obj.getClass()) {
            return false;
        }
        a aVar = (a) obj;
        return c.i(this.x, aVar.x) && this.y.equals(aVar.y) && new ArrayList(this.z).equals(new ArrayList(aVar.z));
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.x, this.y, this.z});
    }

    public final void serialize(n3 n3Var, ILogger iLogger) {
        n3Var.l();
        n3Var.y("unit").v(iLogger, this.y);
        n3Var.y("values").v(iLogger, this.z);
        ConcurrentHashMap concurrentHashMap = this.x;
        if (concurrentHashMap != null) {
            for (String str : concurrentHashMap.keySet()) {
                e.a(this.x, str, n3Var, str, iLogger);
            }
        }
        n3Var.j();
    }
}
