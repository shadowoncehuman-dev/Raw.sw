package io.sentry;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class e7 implements o1 {
    public final y4 a;
    public y4 b;
    public final f7 c;
    public final b7 d;
    public final g1 e;
    public final i7 h;
    public g7 i;
    public boolean f = false;
    public final AtomicBoolean g = new AtomicBoolean(false);
    public final ConcurrentHashMap j = new ConcurrentHashMap();
    public final ConcurrentHashMap k = new ConcurrentHashMap();

    public e7(b7 b7Var, k4 k4Var, f7 f7Var, i7 i7Var, z6 z6Var) {
        new ConcurrentHashMap();
        this.c = f7Var;
        f7Var.F = i7Var.d;
        io.sentry.util.c.s(b7Var, "transaction is required");
        this.d = b7Var;
        io.sentry.util.c.s(k4Var, "Scopes are required");
        this.e = k4Var;
        this.h = i7Var;
        this.i = z6Var;
        y4 y4Var = i7Var.a;
        if (y4Var != null) {
            this.a = y4Var;
        } else {
            this.a = k4Var.l().getDateProvider().now();
        }
    }

    public final j7 a() {
        return this.c.D;
    }

    public final x6 c() {
        f7 f7Var = this.c;
        io.sentry.protocol.w wVar = f7Var.x;
        h7 h7Var = f7Var.y;
        x3 x3Var = f7Var.A;
        return new x6(wVar, h7Var, x3Var == null ? null : (Boolean) x3Var.a);
    }

    public final o1 d(String str, y4 y4Var, v1 v1Var) {
        return n("activity.load", str, y4Var, v1Var, new i7());
    }

    public final void e(String str, Boolean bool) {
        this.c.K.e(str, bool);
    }

    public final boolean f() {
        return this.f;
    }

    public final void finish() {
        i(this.c.D);
    }

    public final String getDescription() {
        return this.c.C;
    }

    public final void h(Number number, String str) {
        if (this.f) {
            this.e.l().getLogger().t(r5.DEBUG, "The span is already finished. Measurement %s cannot be set", new Object[]{str});
            return;
        }
        this.k.put(str, new io.sentry.protocol.n(number, null));
        b7 b7Var = this.d;
        e7 e7Var = b7Var.b;
        if (e7Var == this || e7Var.k.containsKey(str)) {
            return;
        }
        b7Var.h(number, str);
    }

    public final void i(j7 j7Var) {
        u(j7Var, this.e.l().getDateProvider().now());
    }

    public final void j(Object obj, String str) {
        ConcurrentHashMap concurrentHashMap = this.j;
        if (obj == null) {
            concurrentHashMap.remove(str);
        } else {
            concurrentHashMap.put(str, obj);
        }
    }

    public final o1 n(String str, String str2, y4 y4Var, v1 v1Var, i7 i7Var) {
        boolean z = this.f;
        h3 h3Var = h3.a;
        if (!z) {
            h7 h7Var = this.c.y;
            b7 b7Var = this.d;
            e7 e7Var = b7Var.b;
            f7 f7Var = e7Var.c;
            f7 f7Var2 = new f7(f7Var.x, new h7(), h7Var, str, null, f7Var.A, null, "manual");
            f7Var2.C = str2;
            f7Var2.I = v1Var;
            i7Var.a = y4Var;
            CopyOnWriteArrayList copyOnWriteArrayList = b7Var.c;
            k4 k4Var = b7Var.d;
            if (!e7Var.f && b7Var.o.equals(v1Var)) {
                if (!io.sentry.util.p.a(i7Var.d, k4Var.l().getIgnoredSpanOrigins())) {
                    String str3 = f7Var2.B;
                    String str4 = f7Var2.C;
                    if (copyOnWriteArrayList.size() >= k4Var.l().getMaxSpans()) {
                        k4Var.l().getLogger().t(r5.WARNING, "Span operation: %s, description: %s dropped due to limit reached. Returning NoOpSpan.", new Object[]{str3, str4});
                        return h3Var;
                    }
                    io.sentry.util.c.s(f7Var2.z, "parentSpanId is required");
                    io.sentry.util.c.s(str3, "operation is required");
                    b7Var.x();
                    e7 e7Var2 = new e7(b7Var, b7Var.d, f7Var2, i7Var, new z6(0, b7Var));
                    b7Var.C(e7Var2);
                    copyOnWriteArrayList.add(e7Var2);
                    o oVar = b7Var.q;
                    if (oVar != null) {
                        oVar.d(e7Var2);
                    }
                    return e7Var2;
                }
            }
        }
        return h3Var;
    }

    public final void o(String str) {
        this.c.C = str;
    }

    public final void r(String str, Long l, o2 o2Var) {
        if (this.f) {
            this.e.l().getLogger().t(r5.DEBUG, "The span is already finished. Measurement %s cannot be set", new Object[]{str});
            return;
        }
        this.k.put(str, new io.sentry.protocol.n(l, o2Var.apiName()));
        b7 b7Var = this.d;
        e7 e7Var = b7Var.b;
        if (e7Var == this || e7Var.k.containsKey(str)) {
            return;
        }
        b7Var.r(str, l, o2Var);
    }

    public final f7 s() {
        return this.c;
    }

    public final y4 t() {
        return this.b;
    }

    public final void u(j7 j7Var, y4 y4Var) {
        y4 y4Var2;
        y4 y4Var3;
        if (this.f || !this.g.compareAndSet(false, true)) {
            return;
        }
        f7 f7Var = this.c;
        f7Var.D = j7Var;
        h7 h7Var = f7Var.y;
        if (y4Var == null) {
            y4Var = this.e.l().getDateProvider().now();
        }
        this.b = y4Var;
        i7 i7Var = this.h;
        i7Var.getClass();
        if (i7Var.c) {
            b7 b7Var = this.d;
            e7 e7Var = b7Var.b;
            CopyOnWriteArrayList<e7> copyOnWriteArrayList = b7Var.c;
            List<e7> list = copyOnWriteArrayList;
            if (!e7Var.c.y.equals(h7Var)) {
                ArrayList arrayList = new ArrayList();
                for (e7 e7Var2 : copyOnWriteArrayList) {
                    h7 h7Var2 = e7Var2.c.z;
                    if (h7Var2 != null && h7Var2.equals(h7Var)) {
                        arrayList.add(e7Var2);
                    }
                }
                list = arrayList;
            }
            y4 y4Var4 = null;
            y4 y4Var5 = null;
            for (e7 e7Var3 : list) {
                if (y4Var4 == null || e7Var3.a.b(y4Var4) < 0) {
                    y4Var4 = e7Var3.a;
                }
                if (y4Var5 == null || ((y4Var3 = e7Var3.b) != null && y4Var3.b(y4Var5) > 0)) {
                    y4Var5 = e7Var3.b;
                }
            }
            if (i7Var.c && y4Var5 != null && (((y4Var2 = this.b) == null || y4Var2.b(y4Var5) > 0) && this.b != null)) {
                this.b = y4Var5;
            }
        }
        g7 g7Var = this.i;
        if (g7Var != null) {
            g7Var.d(this);
        }
        this.f = true;
    }

    public final y4 v() {
        return this.a;
    }

    public e7(n7 n7Var, b7 b7Var, k4 k4Var, o7 o7Var) {
        new ConcurrentHashMap();
        this.c = n7Var;
        n7Var.F = o7Var.d;
        this.d = b7Var;
        this.e = k4Var;
        this.i = null;
        y4 y4Var = o7Var.a;
        if (y4Var != null) {
            this.a = y4Var;
        } else {
            this.a = k4Var.l().getDateProvider().now();
        }
        this.h = o7Var;
    }
}
