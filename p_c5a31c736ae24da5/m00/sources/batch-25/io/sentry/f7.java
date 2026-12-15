package io.sentry;

import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class f7 implements l2 {
    public transient x3 A;
    public String B;
    public String C;
    public j7 D;
    public ConcurrentHashMap E;
    public String F;
    public Map G;
    public ConcurrentHashMap H;
    public v1 I;
    public c J;
    public final io.sentry.internal.debugmeta.c K;
    public final io.sentry.protocol.w L;
    public final io.sentry.protocol.w x;
    public final h7 y;
    public final h7 z;

    public f7(io.sentry.protocol.w wVar, h7 h7Var, h7 h7Var2, String str, String str2, x3 x3Var, j7 j7Var, String str3) {
        this.E = new ConcurrentHashMap();
        this.F = "manual";
        this.G = new ConcurrentHashMap();
        this.I = v1.SENTRY;
        this.K = new io.sentry.internal.debugmeta.c(12);
        this.L = io.sentry.protocol.w.y;
        io.sentry.util.c.s(wVar, "traceId is required");
        this.x = wVar;
        io.sentry.util.c.s(h7Var, "spanId is required");
        this.y = h7Var;
        io.sentry.util.c.s(str, "operation is required");
        this.B = str;
        this.z = h7Var2;
        this.C = str2;
        this.D = j7Var;
        this.F = str3;
        a(x3Var);
        io.sentry.util.thread.a threadChecker = r4.c().l().getThreadChecker();
        this.G.put("thread.id", String.valueOf(threadChecker.b()));
        this.G.put("thread.name", threadChecker.a());
    }

    public final void a(x3 x3Var) {
        this.A = x3Var;
        c cVar = this.J;
        if (cVar == null || x3Var == null) {
            return;
        }
        Boolean bool = (Boolean) x3Var.a;
        Charset charset = io.sentry.util.q.a;
        cVar.d("sentry-sampled", bool == null ? null : bool.toString());
        Double d = (Double) x3Var.c;
        if (d != null && cVar.f) {
            cVar.d = d;
        }
        Double d2 = (Double) x3Var.b;
        if (d2 != null) {
            cVar.c = d2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f7)) {
            return false;
        }
        f7 f7Var = (f7) obj;
        return this.x.equals(f7Var.x) && this.y.equals(f7Var.y) && io.sentry.util.c.i(this.z, f7Var.z) && this.B.equals(f7Var.B) && io.sentry.util.c.i(this.C, f7Var.C) && this.D == f7Var.D;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.x, this.y, this.z, this.B, this.C, this.D});
    }

    public final void serialize(n3 n3Var, ILogger iLogger) {
        n3Var.l();
        n3Var.y("trace_id");
        this.x.serialize(n3Var, iLogger);
        n3Var.y("span_id");
        this.y.serialize(n3Var, iLogger);
        h7 h7Var = this.z;
        if (h7Var != null) {
            n3Var.y("parent_span_id");
            h7Var.serialize(n3Var, iLogger);
        }
        n3Var.y("op").d(this.B);
        if (this.C != null) {
            n3Var.y("description").d(this.C);
        }
        if (this.D != null) {
            n3Var.y("status").v(iLogger, this.D);
        }
        if (this.F != null) {
            n3Var.y("origin").v(iLogger, this.F);
        }
        if (!this.E.isEmpty()) {
            n3Var.y("tags").v(iLogger, this.E);
        }
        if (!this.G.isEmpty()) {
            n3Var.y("data").v(iLogger, this.G);
        }
        ConcurrentHashMap concurrentHashMap = this.H;
        if (concurrentHashMap != null) {
            for (String str : concurrentHashMap.keySet()) {
                n3Var.y(str).v(iLogger, this.H.get(str));
            }
        }
        n3Var.j();
    }

    public f7(io.sentry.protocol.w wVar, h7 h7Var, String str, h7 h7Var2) {
        this(wVar, h7Var, h7Var2, str, null, null, null, "manual");
    }

    public f7(f7 f7Var) {
        this.E = new ConcurrentHashMap();
        this.F = "manual";
        this.G = new ConcurrentHashMap();
        this.I = v1.SENTRY;
        this.K = new io.sentry.internal.debugmeta.c(12);
        this.L = io.sentry.protocol.w.y;
        this.x = f7Var.x;
        this.y = f7Var.y;
        this.z = f7Var.z;
        a(f7Var.A);
        this.B = f7Var.B;
        this.C = f7Var.C;
        this.D = f7Var.D;
        ConcurrentHashMap concurrentHashMapP = io.sentry.util.c.p(f7Var.E);
        if (concurrentHashMapP != null) {
            this.E = concurrentHashMapP;
        }
        ConcurrentHashMap concurrentHashMapP2 = io.sentry.util.c.p(f7Var.H);
        if (concurrentHashMapP2 != null) {
            this.H = concurrentHashMapP2;
        }
        this.J = f7Var.J;
        ConcurrentHashMap concurrentHashMapP3 = io.sentry.util.c.p(f7Var.G);
        if (concurrentHashMapP3 != null) {
            this.G = concurrentHashMapP3;
        }
    }
}
