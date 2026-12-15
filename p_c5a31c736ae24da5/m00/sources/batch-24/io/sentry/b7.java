package io.sentry;

import java.net.URLEncoder;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class b7 implements q1 {
    public final e7 b;
    public final k4 d;
    public final String e;
    public volatile Future g;
    public volatile Future h;
    public volatile boolean i;
    public final io.sentry.util.a j;
    public final io.sentry.util.a k;
    public final AtomicBoolean l;
    public final AtomicBoolean m;
    public final io.sentry.protocol.h0 n;
    public final v1 o;
    public final io.sentry.protocol.e p;
    public final o q;
    public final o7 r;
    public final io.sentry.protocol.w a = new io.sentry.protocol.w();
    public final CopyOnWriteArrayList c = new CopyOnWriteArrayList();
    public a7 f = a7.c;

    public b7(n7 n7Var, k4 k4Var, o7 o7Var, o oVar) {
        this.i = false;
        io.sentry.util.a aVar = new io.sentry.util.a();
        this.j = aVar;
        this.k = new io.sentry.util.a();
        this.l = new AtomicBoolean(false);
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        this.m = atomicBoolean;
        io.sentry.protocol.e eVar = new io.sentry.protocol.e();
        this.p = eVar;
        e7 e7Var = new e7(n7Var, this, k4Var, o7Var);
        this.b = e7Var;
        this.e = n7Var.M;
        this.o = ((f7) n7Var).I;
        this.d = k4Var;
        Boolean bool = Boolean.TRUE;
        oVar = bool.equals(B()) ? oVar : null;
        this.q = oVar;
        this.n = n7Var.N;
        this.r = o7Var;
        C(e7Var);
        io.sentry.protocol.w wVarZ = z();
        if (!wVarZ.equals(io.sentry.protocol.w.y) && bool.equals(B())) {
            eVar.l(new t3(wVarZ), "profile");
        }
        if (oVar != null) {
            oVar.e(this);
        }
        if (o7Var.g == null && o7Var.h == null) {
            return;
        }
        boolean z = true;
        this.i = true;
        Long l = o7Var.h;
        if (l != null) {
            aVar.e();
            try {
                if (this.i) {
                    w();
                    atomicBoolean.set(true);
                    try {
                        this.h = k4Var.l().getTimerExecutorService().b(new y6(this, 1), l.longValue());
                    } catch (Throwable th) {
                        this.d.l().getLogger().m(r5.WARNING, "Failed to schedule finish timer", th);
                        j7 j7VarA = a();
                        if (j7VarA == null) {
                            j7VarA = j7.DEADLINE_EXCEEDED;
                        }
                        if (this.r.g == null) {
                            z = false;
                        }
                        g(j7VarA, z, null);
                        this.m.set(false);
                    }
                }
                aVar.close();
            } catch (Throwable th2) {
                try {
                    aVar.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        }
        q();
    }

    public static boolean A(v0 v0Var, e7 e7Var, y4 y4Var) {
        Object obj = e7Var.j.get("profiler_id");
        if (!(obj instanceof String)) {
            return false;
        }
        try {
            io.sentry.protocol.w wVar = new io.sentry.protocol.w((String) obj);
            y4 y4Var2 = e7Var.b;
            y4 y4Var3 = e7Var.a;
            if (y4Var2 != null) {
                y4Var = y4Var2;
            }
            return v0Var.b(wVar, y4Var3, y4Var) == io.sentry.profiling.c.NOT_RECORDED;
        } catch (IllegalArgumentException unused) {
            return false;
        }
    }

    public final Boolean B() {
        x3 x3Var = this.b.c.A;
        if (x3Var == null) {
            return null;
        }
        return (Boolean) x3Var.a;
    }

    public final void C(e7 e7Var) {
        io.sentry.util.thread.a threadChecker = this.d.l().getThreadChecker();
        io.sentry.protocol.w wVarZ = z();
        if (!wVarZ.equals(io.sentry.protocol.w.y)) {
            Boolean bool = Boolean.TRUE;
            x3 x3Var = e7Var.c.A;
            if (bool.equals(x3Var == null ? null : (Boolean) x3Var.a)) {
                e7Var.j(wVarZ.a(), "profiler_id");
            }
        }
        e7Var.j(String.valueOf(threadChecker.b()), "thread.id");
        e7Var.j(threadChecker.a(), "thread.name");
    }

    public final void D(c cVar) {
        e7 e7Var = this.b;
        k4 k4Var = this.d;
        io.sentry.util.a aVar = this.k;
        aVar.e();
        try {
            if (cVar.f) {
                AtomicReference atomicReference = new AtomicReference();
                if (k4Var.isEnabled()) {
                    try {
                        atomicReference.set(k4Var.f.b(null).i());
                    } catch (Throwable th) {
                        k4Var.l().getLogger().m(r5.ERROR, "Error in the 'configureScope' callback.", th);
                    }
                } else {
                    k4Var.l().getLogger().t(r5.WARNING, "Instance is disabled and this 'configureScope' call is a no-op.", new Object[0]);
                }
                cVar.e(e7Var.c.x, (io.sentry.protocol.w) atomicReference.get(), k4Var.l(), e7Var.c.A, this.e, this.n);
                cVar.f = false;
            }
            aVar.close();
        } catch (Throwable th2) {
            try {
                aVar.close();
                throw th2;
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
                throw th2;
            }
        }
    }

    @Override // io.sentry.o1
    public final j7 a() {
        return this.b.c.D;
    }

    @Override // io.sentry.o1
    public final l7 b() {
        c cVar;
        if (!this.d.l().isTraceSampling() || (cVar = this.b.c.J) == null) {
            return null;
        }
        D(cVar);
        return cVar.f();
    }

    @Override // io.sentry.o1
    public final x6 c() {
        return this.b.c();
    }

    @Override // io.sentry.o1
    public final o1 d(String str, y4 y4Var, v1 v1Var) {
        return n("activity.load", str, y4Var, v1Var, new i7());
    }

    @Override // io.sentry.o1
    public final void e(String str, Boolean bool) {
        this.b.e(str, bool);
    }

    @Override // io.sentry.o1
    public final boolean f() {
        return this.b.f;
    }

    @Override // io.sentry.o1
    public final void finish() {
        u(a(), null);
    }

    @Override // io.sentry.q1
    public final void g(j7 j7Var, boolean z, l0 l0Var) {
        if (this.b.f) {
            return;
        }
        y4 y4VarNow = this.d.l().getDateProvider().now();
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList(this.c);
        ListIterator listIterator = copyOnWriteArrayList.listIterator(copyOnWriteArrayList.size());
        while (listIterator.hasPrevious()) {
            e7 e7Var = (e7) listIterator.previous();
            e7Var.i = null;
            e7Var.u(j7Var, y4VarNow);
        }
        y(j7Var, y4VarNow, z, l0Var);
    }

    @Override // io.sentry.o1
    public final String getDescription() {
        return this.b.c.C;
    }

    @Override // io.sentry.q1
    public final String getName() {
        return this.e;
    }

    @Override // io.sentry.o1
    public final void h(Number number, String str) {
        this.b.h(number, str);
    }

    @Override // io.sentry.o1
    public final void i(j7 j7Var) {
        u(j7Var, null);
    }

    @Override // io.sentry.o1
    public final void j(Object obj, String str) {
        e7 e7Var = this.b;
        if (e7Var.f) {
            this.d.l().getLogger().t(r5.DEBUG, "The transaction is already finished. Data %s cannot be set", str);
        } else {
            e7Var.j(obj, str);
        }
    }

    @Override // io.sentry.o1
    public final d k() {
        c cVar;
        String str;
        String str2;
        c cVar2;
        Throwable th;
        String str3 = "%20";
        d dVar = null;
        if (!this.d.l().isTraceSampling() || (cVar = this.b.c.J) == null) {
            return null;
        }
        ILogger iLogger = cVar.h;
        D(cVar);
        String str4 = c.a(iLogger, null, true).e;
        ConcurrentHashMap concurrentHashMap = cVar.a;
        StringBuilder sb = new StringBuilder();
        int i = 0;
        if (str4 == null || str4.isEmpty()) {
            str = "";
        } else {
            sb.append(str4);
            Charset charset = io.sentry.util.q.a;
            int i2 = 0;
            while (i < str4.length()) {
                if (str4.charAt(i) == ',') {
                    i2++;
                }
                i++;
            }
            i = i2 + 1;
            str = ",";
        }
        io.sentry.util.a aVar = cVar.b;
        aVar.e();
        try {
            TreeSet<String> treeSet = new TreeSet(Collections.list(concurrentHashMap.keys()));
            aVar.close();
            treeSet.add("sentry-sample_rate");
            treeSet.add("sentry-sample_rand");
            int i3 = i;
            String str5 = str;
            for (String str6 : treeSet) {
                d dVar2 = dVar;
                String strC = "sentry-sample_rate".equals(str6) ? c.c(cVar.c) : "sentry-sample_rand".equals(str6) ? c.c(cVar.d) : (String) concurrentHashMap.get(str6);
                if (strC == null) {
                    str2 = str3;
                    cVar2 = cVar;
                } else if (i3 >= 64) {
                    iLogger.t(r5.ERROR, "Not adding baggage value %s as the total number of list members would exceed the maximum of %s.", str6, 64);
                    str2 = str3;
                    cVar2 = cVar;
                } else {
                    try {
                        cVar2 = cVar;
                        try {
                            str2 = str3;
                            try {
                                String str7 = str5 + URLEncoder.encode(str6, "UTF-8").replaceAll("\\+", str3) + "=" + URLEncoder.encode(strC, "UTF-8").replaceAll("\\+", str3);
                                if (sb.length() + str7.length() > 8192) {
                                    iLogger.t(r5.ERROR, "Not adding baggage value %s as the total header value length would exceed the maximum of %s.", str6, 8192);
                                } else {
                                    i3++;
                                    sb.append(str7);
                                    str5 = ",";
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                iLogger.k(r5.ERROR, th, "Unable to encode baggage key value pair (key=%s,value=%s).", str6, strC);
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            str2 = str3;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        str2 = str3;
                        cVar2 = cVar;
                    }
                }
                dVar = dVar2;
                cVar = cVar2;
                str3 = str2;
            }
            d dVar3 = dVar;
            String string = sb.toString();
            return string.isEmpty() ? dVar3 : new d(string);
        } catch (Throwable th5) {
            try {
                aVar.close();
                throw th5;
            } catch (Throwable th6) {
                th5.addSuppressed(th6);
                throw th5;
            }
        }
    }

    @Override // io.sentry.o1
    public final void l() {
        k4 k4Var = this.d;
        if (!k4Var.isEnabled()) {
            k4Var.l().getLogger().t(r5.WARNING, "Instance is disabled and this 'configureScope' call is a no-op.", new Object[0]);
            return;
        }
        try {
            k4Var.f.b(null).R(this);
        } catch (Throwable th) {
            k4Var.l().getLogger().m(r5.ERROR, "Error in the 'configureScope' callback.", th);
        }
    }

    @Override // io.sentry.q1
    public final o1 m() {
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList(this.c);
        ListIterator listIterator = copyOnWriteArrayList.listIterator(copyOnWriteArrayList.size());
        while (listIterator.hasPrevious()) {
            e7 e7Var = (e7) listIterator.previous();
            if (!e7Var.f) {
                return e7Var;
            }
        }
        return null;
    }

    @Override // io.sentry.o1
    public final o1 n(String str, String str2, y4 y4Var, v1 v1Var, i7 i7Var) {
        boolean z = this.b.f;
        h3 h3Var = h3.a;
        if (z || !this.o.equals(v1Var)) {
            return h3Var;
        }
        int size = this.c.size();
        k4 k4Var = this.d;
        if (size < k4Var.l().getMaxSpans()) {
            return this.b.n(str, str2, y4Var, v1Var, i7Var);
        }
        k4Var.l().getLogger().t(r5.WARNING, "Span operation: %s, description: %s dropped due to limit reached. Returning NoOpSpan.", str, str2);
        return h3Var;
    }

    @Override // io.sentry.o1
    public final void o(String str) {
        e7 e7Var = this.b;
        if (e7Var.f) {
            this.d.l().getLogger().t(r5.DEBUG, "The transaction is already finished. Description %s cannot be set", str);
        } else {
            e7Var.c.C = str;
        }
    }

    @Override // io.sentry.q1
    public final io.sentry.protocol.w p() {
        return this.a;
    }

    @Override // io.sentry.q1
    public final void q() {
        Long l;
        io.sentry.util.a aVar = this.j;
        aVar.e();
        try {
            if (this.i && (l = this.r.g) != null) {
                x();
                this.l.set(true);
                try {
                    this.g = this.d.l().getTimerExecutorService().b(new y6(this, 0), l.longValue());
                } catch (Throwable th) {
                    this.d.l().getLogger().m(r5.WARNING, "Failed to schedule finish timer", th);
                    j7 j7VarA = a();
                    if (j7VarA == null) {
                        j7VarA = j7.OK;
                    }
                    u(j7VarA, null);
                    this.l.set(false);
                }
            }
            aVar.close();
        } catch (Throwable th2) {
            try {
                aVar.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    @Override // io.sentry.o1
    public final void r(String str, Long l, o2 o2Var) {
        this.b.r(str, l, o2Var);
    }

    @Override // io.sentry.o1
    public final f7 s() {
        return this.b.c;
    }

    @Override // io.sentry.o1
    public final y4 t() {
        return this.b.b;
    }

    @Override // io.sentry.o1
    public final void u(j7 j7Var, y4 y4Var) {
        y(j7Var, y4Var, true, null);
    }

    @Override // io.sentry.o1
    public final y4 v() {
        return this.b.a;
    }

    public final void w() {
        io.sentry.util.a aVar = this.j;
        aVar.e();
        try {
            if (this.h != null) {
                this.h.cancel(false);
                this.m.set(false);
                this.h = null;
            }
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

    public final void x() {
        io.sentry.util.a aVar = this.j;
        aVar.e();
        try {
            if (this.g != null) {
                this.g.cancel(false);
                this.l.set(false);
                this.g = null;
            }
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

    /* JADX WARN: Code duplicated, block: B:33:0x00b4 */
    public final void y(j7 j7Var, y4 y4Var, boolean z, l0 l0Var) {
        v3 v3VarB;
        y4 y4Var2 = this.b.b;
        if (y4Var == null) {
            y4Var = y4Var2;
        }
        if (y4Var == null) {
            y4Var = this.d.l().getDateProvider().now();
        }
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            ((e7) it.next()).h.getClass();
        }
        this.f = new a7(true, j7Var);
        if (this.b.f) {
            return;
        }
        if (this.r.f) {
            ListIterator listIterator = this.c.listIterator();
            while (listIterator.hasNext()) {
                e7 e7Var = (e7) listIterator.next();
                if (!e7Var.f && e7Var.b == null) {
                    return;
                }
            }
        }
        AtomicReference atomicReference = new AtomicReference();
        e7 e7Var2 = this.b;
        e7Var2.i = new fm(this, e7Var2.i, atomicReference, 17);
        e7Var2.u(this.f.b, y4Var);
        Boolean bool = Boolean.TRUE;
        if (bool.equals(B())) {
            x3 x3Var = this.b.c.A;
            if (bool.equals(x3Var == null ? null : (Boolean) x3Var.d)) {
                v3VarB = this.d.l().getTransactionProfiler().b(this, (List) atomicReference.get(), this.d.l());
            } else {
                v3VarB = null;
            }
        } else {
            v3VarB = null;
        }
        if (this.d.l().isContinuousProfilingEnabled()) {
            u3 profileLifecycle = this.d.l().getProfileLifecycle();
            u3 u3Var = u3.TRACE;
            if (profileLifecycle == u3Var && this.b.c.L.equals(io.sentry.protocol.w.y)) {
                this.d.l().getContinuousProfiler().c(u3Var);
            }
        }
        if (atomicReference.get() != null) {
            ((List) atomicReference.get()).clear();
        }
        k4 k4Var = this.d;
        if (k4Var.isEnabled()) {
            try {
                e1 e1VarB = k4Var.f.b(null);
                e1VarB.P(new m60(this, 25, e1VarB));
            } catch (Throwable th) {
                k4Var.l().getLogger().m(r5.ERROR, "Error in the 'configureScope' callback.", th);
            }
        } else {
            k4Var.l().getLogger().t(r5.WARNING, "Instance is disabled and this 'configureScope' call is a no-op.", new Object[0]);
        }
        e7 e7Var3 = this.b;
        k4 k4Var2 = this.d;
        v0 continuousProfiler = k4Var2.l().getContinuousProfiler();
        if (!(continuousProfiler instanceof t2)) {
            if (A(continuousProfiler, e7Var3, y4Var)) {
                e7Var3.j(null, "profiler_id");
                this.p.n("profile");
                k4Var2.l().getLogger().t(r5.DEBUG, "No profile was recorded for transaction, dropping its profiler id.", new Object[0]);
            }
            for (e7 e7Var4 : this.c) {
                if (A(continuousProfiler, e7Var4, y4Var)) {
                    e7Var4.j(null, "profiler_id");
                }
            }
        }
        io.sentry.protocol.f0 f0Var = new io.sentry.protocol.f0(this);
        if (this.i) {
            io.sentry.util.a aVar = this.j;
            aVar.e();
            try {
                if (this.i) {
                    x();
                    w();
                    this.i = false;
                }
                aVar.close();
            } catch (Throwable th2) {
                try {
                    aVar.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        }
        if (z && this.c.isEmpty() && this.r.g != null) {
            this.d.l().getLogger().t(r5.DEBUG, "Dropping idle transaction %s because it has no child spans", this.e);
        } else {
            f0Var.Q.putAll(this.b.k);
            this.d.v(f0Var, b(), l0Var, v3VarB);
        }
    }

    public final io.sentry.protocol.w z() {
        e7 e7Var = this.b;
        return !e7Var.c.L.equals(io.sentry.protocol.w.y) ? e7Var.c.L : this.d.l().getContinuousProfiler().f();
    }
}
