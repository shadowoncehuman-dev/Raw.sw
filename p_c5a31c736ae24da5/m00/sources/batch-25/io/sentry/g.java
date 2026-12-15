package io.sentry;

import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class g implements l2, Comparable {
    public static final Map H = Collections.EMPTY_MAP;
    public String A;
    public String B;
    public volatile Map C;
    public String D;
    public String E;
    public r5 F;
    public ConcurrentHashMap G;
    public final Long x;
    public Date y;
    public final Long z;

    public g(g gVar) {
        ConcurrentHashMap concurrentHashMapP;
        this.C = H;
        this.z = gVar.z;
        this.y = gVar.y;
        this.x = gVar.x;
        this.A = gVar.A;
        this.B = gVar.B;
        this.D = gVar.D;
        this.E = gVar.E;
        if (!gVar.C.isEmpty() && (concurrentHashMapP = io.sentry.util.c.p(gVar.C)) != null) {
            this.C = concurrentHashMapP;
        }
        this.G = io.sentry.util.c.p(gVar.G);
        this.F = gVar.F;
    }

    public static boolean a(g gVar, g gVar2) {
        return gVar.c().getTime() == gVar2.c().getTime() && io.sentry.util.c.i(gVar.A, gVar2.A) && io.sentry.util.c.i(gVar.B, gVar2.B) && io.sentry.util.c.i(gVar.D, gVar2.D) && io.sentry.util.c.i(gVar.E, gVar2.E) && gVar.F == gVar2.F;
    }

    public final Map b() {
        Map concurrentHashMap;
        Map map = this.C;
        Map map2 = H;
        if (map != map2) {
            return map;
        }
        synchronized (this) {
            try {
                concurrentHashMap = this.C;
                if (concurrentHashMap == map2) {
                    concurrentHashMap = new ConcurrentHashMap();
                    this.C = concurrentHashMap;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return concurrentHashMap;
    }

    public final Date c() {
        Date date = this.y;
        if (date != null) {
            return date;
        }
        Long l = this.x;
        if (l == null) {
            a66.m("No timestamp set for breadcrumb");
            return null;
        }
        Date date2 = new Date(l.longValue());
        this.y = date2;
        return date2;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        g gVar = (g) obj;
        int iCompareTo = c().compareTo(gVar.c());
        return iCompareTo != 0 ? iCompareTo : this.z.compareTo(gVar.z);
    }

    public final void d(Object obj, String str) {
        if (str == null) {
            return;
        }
        if (obj != null) {
            b().put(str, obj);
            return;
        }
        Map map = this.C;
        if (map != H) {
            map.remove(str);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || g.class != obj.getClass()) {
            return false;
        }
        g gVar = (g) obj;
        if ("http".equals(this.B)) {
            return a(this, gVar) && io.sentry.util.c.i(this.C.get("status_code"), gVar.C.get("status_code")) && io.sentry.util.c.i(this.C.get("url"), gVar.C.get("url")) && io.sentry.util.c.i(this.C.get("method"), gVar.C.get("method")) && io.sentry.util.c.i(this.C.get("http.fragment"), gVar.C.get("http.fragment")) && io.sentry.util.c.i(this.C.get("http.query"), gVar.C.get("http.query"));
        }
        return a(this, gVar);
    }

    public final int hashCode() {
        return "http".equals(this.B) ? Arrays.hashCode(new Object[]{Long.valueOf(c().getTime()), this.A, this.B, this.D, this.E, this.F, this.C.get("status_code"), this.C.get("url"), this.C.get("method"), this.C.get("http.fragment"), this.C.get("http.query")}) : Arrays.hashCode(new Object[]{Long.valueOf(c().getTime()), this.A, this.B, this.D, this.E, this.F});
    }

    public final void serialize(n3 n3Var, ILogger iLogger) {
        n3Var.l();
        n3 n3VarY = n3Var.y("timestamp");
        Long l = this.x;
        n3VarY.d(l != null ? io.sentry.config.a.v(l.longValue()) : io.sentry.config.a.u(c()));
        if (this.A != null) {
            n3Var.y("message").d(this.A);
        }
        if (this.B != null) {
            n3Var.y("type").d(this.B);
        }
        n3Var.y("data").v(iLogger, this.C);
        if (this.D != null) {
            n3Var.y("category").d(this.D);
        }
        if (this.E != null) {
            n3Var.y("origin").d(this.E);
        }
        if (this.F != null) {
            n3Var.y("level").v(iLogger, this.F);
        }
        ConcurrentHashMap concurrentHashMap = this.G;
        if (concurrentHashMap != null) {
            for (String str : concurrentHashMap.keySet()) {
                e.a(this.G, str, n3Var, str, iLogger);
            }
        }
        n3Var.j();
    }

    public g(long j) {
        this.C = H;
        this.z = Long.valueOf(System.nanoTime());
        this.x = Long.valueOf(j);
        this.y = null;
    }

    public g(Date date) {
        this.C = H;
        this.z = Long.valueOf(System.nanoTime());
        this.y = date;
        this.x = null;
    }

    public g() {
        this(System.currentTimeMillis());
    }
}
