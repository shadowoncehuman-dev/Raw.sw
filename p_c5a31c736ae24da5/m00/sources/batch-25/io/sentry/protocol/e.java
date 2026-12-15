package io.sentry.protocol;

import io.sentry.ILogger;
import io.sentry.f7;
import io.sentry.l2;
import io.sentry.n3;
import io.sentry.t3;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class e implements l2 {
    public final ConcurrentHashMap x = new ConcurrentHashMap();
    public final io.sentry.util.a y = new io.sentry.util.a();

    public e(e eVar) {
        for (Map.Entry entry : eVar.c()) {
            if (entry != null) {
                Object value = entry.getValue();
                if ("app".equals(entry.getKey()) && (value instanceof a)) {
                    a aVar = (a) value;
                    a aVar2 = new a();
                    aVar2.D = aVar.D;
                    aVar2.x = aVar.x;
                    aVar2.B = aVar.B;
                    aVar2.y = aVar.y;
                    aVar2.C = aVar.C;
                    aVar2.A = aVar.A;
                    aVar2.z = aVar.z;
                    aVar2.E = io.sentry.util.c.p(aVar.E);
                    aVar2.H = aVar.H;
                    List list = aVar.F;
                    aVar2.F = list != null ? new ArrayList(list) : null;
                    aVar2.G = aVar.G;
                    aVar2.I = aVar.I;
                    aVar2.J = aVar.J;
                    aVar2.K = io.sentry.util.c.p(aVar.K);
                    o(aVar2);
                } else if ("browser".equals(entry.getKey()) && (value instanceof d)) {
                    d dVar = (d) value;
                    d dVar2 = new d();
                    dVar2.x = dVar.x;
                    dVar2.y = dVar.y;
                    dVar2.z = io.sentry.util.c.p(dVar.z);
                    p(dVar2);
                } else if ("device".equals(entry.getKey()) && (value instanceof h)) {
                    h hVar = (h) value;
                    h hVar2 = new h();
                    hVar2.x = hVar.x;
                    hVar2.y = hVar.y;
                    hVar2.z = hVar.z;
                    hVar2.A = hVar.A;
                    hVar2.B = hVar.B;
                    hVar2.C = hVar.C;
                    hVar2.F = hVar.F;
                    hVar2.G = hVar.G;
                    hVar2.H = hVar.H;
                    hVar2.I = hVar.I;
                    hVar2.J = hVar.J;
                    hVar2.K = hVar.K;
                    hVar2.L = hVar.L;
                    hVar2.M = hVar.M;
                    hVar2.N = hVar.N;
                    hVar2.O = hVar.O;
                    hVar2.P = hVar.P;
                    hVar2.Q = hVar.Q;
                    hVar2.R = hVar.R;
                    hVar2.S = hVar.S;
                    hVar2.T = hVar.T;
                    hVar2.U = hVar.U;
                    hVar2.V = hVar.V;
                    hVar2.X = hVar.X;
                    hVar2.Z = hVar.Z;
                    hVar2.a0 = hVar.a0;
                    hVar2.E = hVar.E;
                    String[] strArr = hVar.D;
                    hVar2.D = strArr != null ? (String[]) strArr.clone() : null;
                    hVar2.Y = hVar.Y;
                    TimeZone timeZone = hVar.W;
                    hVar2.W = timeZone != null ? (TimeZone) timeZone.clone() : null;
                    hVar2.b0 = hVar.b0;
                    hVar2.c0 = hVar.c0;
                    hVar2.d0 = hVar.d0;
                    hVar2.e0 = hVar.e0;
                    hVar2.f0 = io.sentry.util.c.p(hVar.f0);
                    q(hVar2);
                } else if ("os".equals(entry.getKey()) && (value instanceof q)) {
                    q qVar = (q) value;
                    q qVar2 = new q();
                    qVar2.x = qVar.x;
                    qVar2.y = qVar.y;
                    qVar2.z = qVar.z;
                    qVar2.A = qVar.A;
                    qVar2.B = qVar.B;
                    qVar2.C = qVar.C;
                    qVar2.D = io.sentry.util.c.p(qVar.D);
                    t(qVar2);
                } else if ("runtime".equals(entry.getKey()) && (value instanceof y)) {
                    y yVar = (y) value;
                    y yVar2 = new y();
                    yVar2.x = yVar.x;
                    yVar2.y = yVar.y;
                    yVar2.z = yVar.z;
                    yVar2.A = io.sentry.util.c.p(yVar.A);
                    v(yVar2);
                } else if ("feedback".equals(entry.getKey()) && (value instanceof k)) {
                    k kVar = (k) value;
                    k kVar2 = new k();
                    kVar2.x = kVar.x;
                    kVar2.y = kVar.y;
                    kVar2.z = kVar.z;
                    kVar2.A = kVar.A;
                    kVar2.B = kVar.B;
                    kVar2.C = kVar.C;
                    kVar2.D = io.sentry.util.c.p(kVar.D);
                    l(kVar2, "feedback");
                } else if ("gpu".equals(entry.getKey()) && (value instanceof m)) {
                    m mVar = (m) value;
                    m mVar2 = new m();
                    mVar2.x = mVar.x;
                    mVar2.y = mVar.y;
                    mVar2.z = mVar.z;
                    mVar2.A = mVar.A;
                    mVar2.B = mVar.B;
                    mVar2.C = mVar.C;
                    mVar2.D = mVar.D;
                    mVar2.E = mVar.E;
                    mVar2.F = mVar.F;
                    mVar2.G = io.sentry.util.c.p(mVar.G);
                    s(mVar2);
                } else if ("trace".equals(entry.getKey()) && (value instanceof f7)) {
                    x(new f7((f7) value));
                } else if ("profile".equals(entry.getKey()) && (value instanceof t3)) {
                    t3 t3Var = (t3) value;
                    t3 t3Var2 = new t3();
                    t3Var2.x = t3Var.x;
                    ConcurrentHashMap concurrentHashMapP = io.sentry.util.c.p(t3Var.y);
                    if (concurrentHashMapP != null) {
                        t3Var2.y = concurrentHashMapP;
                    }
                    l(t3Var2, "profile");
                } else if ("response".equals(entry.getKey()) && (value instanceof s)) {
                    s sVar = (s) value;
                    s sVar2 = new s();
                    sVar2.x = sVar.x;
                    sVar2.y = io.sentry.util.c.p(sVar.y);
                    sVar2.C = io.sentry.util.c.p(sVar.C);
                    sVar2.z = sVar.z;
                    sVar2.A = sVar.A;
                    sVar2.B = sVar.B;
                    u(sVar2);
                } else if ("spring".equals(entry.getKey()) && (value instanceof g0)) {
                    g0 g0Var = (g0) value;
                    g0 g0Var2 = new g0();
                    g0Var2.x = g0Var.x;
                    g0Var2.y = io.sentry.util.c.p(g0Var.y);
                    w(g0Var2);
                } else if ("art".equals(entry.getKey()) && (value instanceof c)) {
                    c cVar = (c) value;
                    c cVar2 = new c();
                    cVar2.x = cVar.x;
                    cVar2.y = cVar.y;
                    cVar2.z = cVar.z;
                    cVar2.A = cVar.A;
                    cVar2.B = cVar.B;
                    cVar2.C = cVar.C;
                    cVar2.D = cVar.D;
                    cVar2.E = cVar.E;
                    cVar2.F = cVar.F;
                    cVar2.G = cVar.G;
                    cVar2.H = cVar.H;
                    cVar2.I = io.sentry.util.c.p(cVar.I);
                    l(cVar2, "art");
                } else {
                    l(value, (String) entry.getKey());
                }
            }
        }
    }

    public void a() {
        this.x.clear();
    }

    public boolean b(Object obj) {
        if (obj == null) {
            return false;
        }
        return this.x.containsKey(obj);
    }

    public Set c() {
        return this.x.entrySet();
    }

    public Object d(Object obj) {
        if (obj == null) {
            return null;
        }
        return this.x.get(obj);
    }

    public a e() {
        return (a) y("app", a.class);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof e) {
            return this.x.equals(((e) obj).x);
        }
        return false;
    }

    public h f() {
        return (h) y("device", h.class);
    }

    public j g() {
        return (j) y("flags", j.class);
    }

    public q h() {
        return (q) y("os", q.class);
    }

    public final int hashCode() {
        return this.x.hashCode();
    }

    public y i() {
        return (y) y("runtime", y.class);
    }

    public f7 j() {
        return (f7) y("trace", f7.class);
    }

    public Enumeration k() {
        return this.x.keys();
    }

    public Object l(Object obj, String str) {
        if (str == null) {
            return null;
        }
        ConcurrentHashMap concurrentHashMap = this.x;
        return obj == null ? concurrentHashMap.remove(str) : concurrentHashMap.put(str, obj);
    }

    public void m(e eVar) {
        if (eVar == null) {
            return;
        }
        this.x.putAll(eVar.x);
    }

    public Object n(String str) {
        return this.x.remove(str);
    }

    public void o(a aVar) {
        l(aVar, "app");
    }

    public void p(d dVar) {
        l(dVar, "browser");
    }

    public void q(h hVar) {
        l(hVar, "device");
    }

    public void r(j jVar) {
        l(jVar, "flags");
    }

    public void s(m mVar) {
        l(mVar, "gpu");
    }

    public void serialize(n3 n3Var, ILogger iLogger) {
        n3Var.l();
        Enumeration enumerationK = k();
        int size = this.x.size();
        String[] strArr = size == 0 ? io.sentry.util.c.a : new String[size];
        int i = 0;
        while (enumerationK.hasMoreElements()) {
            if (i == strArr.length) {
                strArr = (String[]) Arrays.copyOf(strArr, strArr.length + 1);
            }
            strArr[i] = (String) enumerationK.nextElement();
            i++;
        }
        if (i != strArr.length) {
            strArr = (String[]) Arrays.copyOf(strArr, i);
        }
        Arrays.sort(strArr);
        for (String str : strArr) {
            Object objD = d(str);
            if (objD != null) {
                n3Var.y(str).v(iLogger, objD);
            }
        }
        n3Var.j();
    }

    public void t(q qVar) {
        l(qVar, "os");
    }

    public void u(s sVar) {
        io.sentry.util.a aVar = this.y;
        aVar.e();
        try {
            l(sVar, "response");
            aVar.close();
        } catch (Throwable th) {
            try {
                aVar.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public void v(y yVar) {
        l(yVar, "runtime");
    }

    public void w(g0 g0Var) {
        l(g0Var, "spring");
    }

    public void x(f7 f7Var) {
        io.sentry.util.c.s(f7Var, "traceContext is required");
        l(f7Var, "trace");
    }

    public final Object y(String str, Class cls) {
        Object objD = d(str);
        if (cls.isInstance(objD)) {
            return cls.cast(objD);
        }
        return null;
    }

    public e() {
    }
}
