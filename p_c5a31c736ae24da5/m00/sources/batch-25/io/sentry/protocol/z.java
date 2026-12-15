package io.sentry.protocol;

import io.sentry.ILogger;
import io.sentry.e7;
import io.sentry.f7;
import io.sentry.h7;
import io.sentry.j7;
import io.sentry.l2;
import io.sentry.n3;
import io.sentry.y4;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class z implements l2 {
    public final h7 A;
    public final h7 B;
    public final String C;
    public final String D;
    public final j7 E;
    public final String F;
    public final Map G;
    public Map H;
    public final Map I;
    public ConcurrentHashMap J;
    public final Double x;
    public final Double y;
    public final w z;

    public z(e7 e7Var) {
        ConcurrentHashMap concurrentHashMap = e7Var.j;
        f7 f7Var = e7Var.c;
        this.D = f7Var.C;
        this.C = f7Var.B;
        this.A = f7Var.y;
        this.B = f7Var.z;
        this.z = f7Var.x;
        this.E = f7Var.D;
        this.F = f7Var.F;
        ConcurrentHashMap concurrentHashMapP = io.sentry.util.c.p(f7Var.E);
        this.G = concurrentHashMapP == null ? new ConcurrentHashMap() : concurrentHashMapP;
        ConcurrentHashMap concurrentHashMapP2 = io.sentry.util.c.p(e7Var.k);
        this.I = concurrentHashMapP2 == null ? new ConcurrentHashMap() : concurrentHashMapP2;
        y4 y4Var = e7Var.b;
        this.y = y4Var == null ? null : Double.valueOf(e7Var.a.c(y4Var) / 1.0E9d);
        this.x = Double.valueOf(e7Var.a.d() / 1.0E9d);
        this.H = concurrentHashMap;
        j jVarH = f7Var.K.h();
        if (jVarH != null) {
            if (this.H == null) {
                this.H = new HashMap();
            }
            for (i iVar : jVarH.x) {
                this.H.put("flag.evaluation." + iVar.x, Boolean.valueOf(iVar.y));
            }
        }
    }

    public final void serialize(n3 n3Var, ILogger iLogger) {
        n3Var.l();
        n3Var.y("start_timestamp").v(iLogger, io.sentry.config.a.f(this.x.doubleValue()));
        Double d = this.y;
        if (d != null) {
            n3Var.y("timestamp").v(iLogger, io.sentry.config.a.f(d.doubleValue()));
        }
        n3Var.y("trace_id").v(iLogger, this.z);
        n3Var.y("span_id").v(iLogger, this.A);
        h7 h7Var = this.B;
        if (h7Var != null) {
            n3Var.y("parent_span_id").v(iLogger, h7Var);
        }
        n3Var.y("op").d(this.C);
        String str = this.D;
        if (str != null) {
            n3Var.y("description").d(str);
        }
        j7 j7Var = this.E;
        if (j7Var != null) {
            n3Var.y("status").v(iLogger, j7Var);
        }
        String str2 = this.F;
        if (str2 != null) {
            n3Var.y("origin").v(iLogger, str2);
        }
        Map map = this.G;
        if (!map.isEmpty()) {
            n3Var.y("tags").v(iLogger, map);
        }
        if (this.H != null) {
            n3Var.y("data").v(iLogger, this.H);
        }
        Map map2 = this.I;
        if (!map2.isEmpty()) {
            n3Var.y("measurements").v(iLogger, map2);
        }
        ConcurrentHashMap concurrentHashMap = this.J;
        if (concurrentHashMap != null) {
            for (String str3 : concurrentHashMap.keySet()) {
                io.sentry.e.a(this.J, str3, n3Var, str3, iLogger);
            }
        }
        n3Var.j();
    }

    public z(Double d, Double d2, w wVar, h7 h7Var, h7 h7Var2, String str, String str2, j7 j7Var, String str3, Map map, Map map2, Map map3) {
        this.x = d;
        this.y = d2;
        this.z = wVar;
        this.A = h7Var;
        this.B = h7Var2;
        this.C = str;
        this.D = str2;
        this.E = j7Var;
        this.F = str3;
        this.G = map;
        this.I = map2;
        this.H = map3;
    }
}
