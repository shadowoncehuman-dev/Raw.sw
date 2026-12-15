package io.sentry;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class f4 implements e1 {
    public q1 a;
    public final WeakReference b;
    public io.sentry.protocol.i0 c;
    public String d;
    public io.sentry.protocol.r e;
    public final ArrayList f;
    public volatile Queue g;
    public final ConcurrentHashMap h;
    public final ConcurrentHashMap i;
    public final ConcurrentHashMap j;
    public final CopyOnWriteArrayList k;
    public volatile r6 l;
    public volatile d7 m;
    public final io.sentry.util.a n;
    public final io.sentry.util.a o;
    public final io.sentry.util.a p;
    public final io.sentry.protocol.e q;
    public final CopyOnWriteArrayList r;
    public x3 s;
    public io.sentry.protocol.w t;
    public j1 u;
    public final Map v;
    public final io.sentry.featureflags.c w;

    public f4(f4 f4Var) {
        io.sentry.protocol.i0 i0Var;
        io.sentry.protocol.r rVar = null;
        this.b = new WeakReference(null);
        this.f = new ArrayList();
        this.h = new ConcurrentHashMap();
        this.i = new ConcurrentHashMap();
        this.j = new ConcurrentHashMap();
        this.k = new CopyOnWriteArrayList();
        this.n = new io.sentry.util.a();
        this.o = new io.sentry.util.a();
        this.p = new io.sentry.util.a();
        this.q = new io.sentry.protocol.e();
        this.r = new CopyOnWriteArrayList();
        this.t = io.sentry.protocol.w.y;
        this.u = d3.a;
        this.v = Collections.synchronizedMap(new WeakHashMap());
        this.a = f4Var.a;
        this.b = f4Var.b;
        this.m = f4Var.m;
        this.l = f4Var.l;
        this.u = f4Var.u;
        io.sentry.protocol.i0 i0Var2 = f4Var.c;
        if (i0Var2 != null) {
            i0Var = new io.sentry.protocol.i0();
            i0Var.x = i0Var2.x;
            i0Var.z = i0Var2.z;
            i0Var.y = i0Var2.y;
            i0Var.A = i0Var2.A;
            i0Var.B = i0Var2.B;
            i0Var.C = i0Var2.C;
            i0Var.D = io.sentry.util.c.p(i0Var2.D);
            i0Var.E = io.sentry.util.c.p(i0Var2.E);
        } else {
            i0Var = null;
        }
        this.c = i0Var;
        this.d = f4Var.d;
        this.t = f4Var.t;
        io.sentry.protocol.r rVar2 = f4Var.e;
        if (rVar2 != null) {
            rVar = new io.sentry.protocol.r();
            rVar.x = rVar2.x;
            rVar.B = rVar2.B;
            rVar.y = rVar2.y;
            rVar.z = rVar2.z;
            rVar.C = io.sentry.util.c.p(rVar2.C);
            rVar.D = io.sentry.util.c.p(rVar2.D);
            rVar.F = io.sentry.util.c.p(rVar2.F);
            rVar.I = io.sentry.util.c.p(rVar2.I);
            rVar.A = rVar2.A;
            rVar.G = rVar2.G;
            rVar.E = rVar2.E;
            rVar.H = rVar2.H;
        }
        this.e = rVar;
        this.f = new ArrayList(f4Var.f);
        this.k = new CopyOnWriteArrayList(f4Var.k);
        g[] gVarArr = (g[]) f4Var.g.toArray(new g[0]);
        Queue queueA = a(f4Var.l.getMaxBreadcrumbs());
        for (g gVar : gVarArr) {
            queueA.add(new g(gVar));
        }
        this.g = queueA;
        ConcurrentHashMap concurrentHashMap = f4Var.h;
        ConcurrentHashMap concurrentHashMap2 = new ConcurrentHashMap();
        for (Map.Entry entry : concurrentHashMap.entrySet()) {
            if (entry != null) {
                concurrentHashMap2.put((String) entry.getKey(), (String) entry.getValue());
            }
        }
        this.h = concurrentHashMap2;
        ConcurrentHashMap concurrentHashMap3 = f4Var.i;
        ConcurrentHashMap concurrentHashMap4 = new ConcurrentHashMap();
        for (Map.Entry entry2 : concurrentHashMap3.entrySet()) {
            if (entry2 != null) {
                concurrentHashMap4.put((String) entry2.getKey(), (t4) entry2.getValue());
            }
        }
        this.i = concurrentHashMap4;
        ConcurrentHashMap concurrentHashMap5 = f4Var.j;
        ConcurrentHashMap concurrentHashMap6 = new ConcurrentHashMap();
        for (Map.Entry entry3 : concurrentHashMap5.entrySet()) {
            if (entry3 != null) {
                concurrentHashMap6.put((String) entry3.getKey(), entry3.getValue());
            }
        }
        this.j = concurrentHashMap6;
        this.q = new io.sentry.protocol.e(f4Var.q);
        this.r = new CopyOnWriteArrayList(f4Var.r);
        this.w = f4Var.w.m1clone();
        this.s = new x3(f4Var.s);
    }

    public static Queue a(int i) {
        return i > 0 ? new k7(new j(i)) : new c0();
    }

    @Override // io.sentry.e1
    public final r5 A() {
        return null;
    }

    @Override // io.sentry.e1
    public final x3 B() {
        return this.s;
    }

    @Override // io.sentry.e1
    public final d7 C(d4 d4Var) {
        io.sentry.util.a aVar = this.n;
        aVar.e();
        try {
            d4Var.b(this.m);
            d7 d7VarClone = this.m != null ? this.m.clone() : null;
            aVar.close();
            return d7VarClone;
        } catch (Throwable th) {
            try {
                aVar.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // io.sentry.e1
    public final void D(d dVar) {
        for (t4 t4Var : ((ConcurrentHashMap) dVar.x).values()) {
            this.i.put(t4Var.a, t4Var);
        }
    }

    @Override // io.sentry.e1
    public final void E(String str) {
        this.d = str;
        io.sentry.protocol.e eVar = this.q;
        io.sentry.protocol.a aVarE = eVar.e();
        if (aVarE == null) {
            aVarE = new io.sentry.protocol.a();
            eVar.o(aVarE);
        }
        if (str == null) {
            aVarE.F = null;
        } else {
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(str);
            aVarE.F = arrayList;
        }
        Iterator it = this.l.getScopeObservers().iterator();
        while (it.hasNext()) {
            ((f1) it.next()).e(eVar);
        }
    }

    @Override // io.sentry.e1
    public final j1 F() {
        return this.u;
    }

    @Override // io.sentry.e1
    public final Map G() {
        return io.sentry.util.c.p(this.h);
    }

    @Override // io.sentry.e1
    public final void H() {
        this.g.clear();
        Iterator it = this.l.getScopeObservers().iterator();
        while (it.hasNext()) {
            ((f1) it.next()).a(this.g);
        }
    }

    @Override // io.sentry.e1
    public final List I() {
        return this.k;
    }

    @Override // io.sentry.e1
    public final void J(Object obj, String str) {
        this.q.l(obj, str);
        Iterator it = this.l.getScopeObservers().iterator();
        while (it.hasNext()) {
            ((f1) it.next()).e(this.q);
        }
    }

    @Override // io.sentry.e1
    public final List K() {
        return new CopyOnWriteArrayList(this.r);
    }

    @Override // io.sentry.e1
    public final void L(h5 h5Var) {
        if (!this.l.isTracingEnabled() || h5Var.a() == null) {
            return;
        }
        Map map = this.v;
        Throwable thA = h5Var.a();
        io.sentry.util.c.s(thA, "throwable cannot be null");
        while (thA.getCause() != null && thA.getCause() != thA) {
            thA = thA.getCause();
        }
    }

    @Override // io.sentry.e1
    public final io.sentry.protocol.e M() {
        return this.q;
    }

    @Override // io.sentry.e1
    public final x3 N(c4 c4Var) {
        io.sentry.util.a aVar = this.p;
        aVar.e();
        try {
            c4Var.a(this.s);
            x3 x3Var = new x3(this.s);
            aVar.close();
            return x3Var;
        } catch (Throwable th) {
            try {
                aVar.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // io.sentry.e1
    public final String O() {
        return this.d;
    }

    @Override // io.sentry.e1
    public final void P(e4 e4Var) {
        io.sentry.util.a aVar = this.o;
        aVar.e();
        try {
            e4Var.g(this.a);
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

    @Override // io.sentry.e1
    public final void R(q1 q1Var) {
        io.sentry.util.a aVar = this.o;
        aVar.e();
        try {
            this.a = q1Var;
            for (f1 f1Var : this.l.getScopeObservers()) {
                if (q1Var != null) {
                    f1Var.g(q1Var.getName());
                    f1Var.d(q1Var.s(), this);
                } else {
                    f1Var.g(null);
                    f1Var.d(null, this);
                }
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

    @Override // io.sentry.e1
    public final List S() {
        return this.f;
    }

    @Override // io.sentry.e1
    public final io.sentry.protocol.i0 T() {
        return this.c;
    }

    @Override // io.sentry.e1
    public final List U() {
        return io.sentry.util.c.y(this.k);
    }

    @Override // io.sentry.e1
    public final String V() {
        q1 q1Var = this.a;
        if (q1Var != null) {
            return q1Var.getName();
        }
        return null;
    }

    @Override // io.sentry.e1
    public final void W(x3 x3Var) {
        this.s = x3Var;
        f7 f7Var = new f7((io.sentry.protocol.w) x3Var.b, (h7) x3Var.c, "default", null);
        f7Var.F = "auto";
        Iterator it = this.l.getScopeObservers().iterator();
        while (it.hasNext()) {
            ((f1) it.next()).d(f7Var, this);
        }
    }

    @Override // io.sentry.e1
    public final io.sentry.protocol.r c() {
        return this.e;
    }

    @Override // io.sentry.e1
    public final void clear() {
        this.c = null;
        this.e = null;
        this.d = null;
        this.f.clear();
        H();
        this.h.clear();
        this.i.clear();
        this.j.clear();
        this.q.a();
        this.k.clear();
        s();
        this.r.clear();
        Iterator it = this.l.getScopeObservers().iterator();
        while (it.hasNext()) {
            ((f1) it.next()).b();
        }
        this.w.clear();
        Iterator it2 = this.l.getScopeObservers().iterator();
        while (it2.hasNext()) {
            ((f1) it2.next()).e(this.q);
        }
    }

    @Override // io.sentry.e1
    public final void clearSession() {
        io.sentry.util.a aVar = this.n;
        aVar.e();
        try {
            this.m = null;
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

    @Override // io.sentry.e1
    /* JADX INFO: renamed from: clone */
    public final e1 m6clone() {
        return new f4(this);
    }

    @Override // io.sentry.e1
    public final void e(String str, Boolean bool) {
        this.w.e(str, bool);
    }

    @Override // io.sentry.e1
    public final void f(g gVar, l0 l0Var) {
        if (gVar == null || (this.g instanceof c0) || io.sentry.util.n.b()) {
            return;
        }
        c6 beforeBreadcrumb = this.l.getBeforeBreadcrumb();
        if (beforeBreadcrumb != null) {
            if (l0Var == null) {
                l0Var = new l0();
            }
            try {
                io.sentry.util.m mVarA = io.sentry.util.n.a();
                try {
                    gVar = beforeBreadcrumb.e(gVar, l0Var);
                    if (mVarA != null) {
                        mVarA.close();
                    }
                } catch (Throwable th) {
                    if (mVarA != null) {
                        try {
                            mVarA.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                this.l.getLogger().m(r5.ERROR, "The BeforeBreadcrumbCallback callback threw an exception. Exception details will be added to the breadcrumb.", th3);
                if (th3.getMessage() != null) {
                    gVar.d(th3.getMessage(), "sentry:message");
                }
            }
        }
        if (gVar == null) {
            this.l.getLogger().t(r5.INFO, "Breadcrumb was dropped by beforeBreadcrumb", new Object[0]);
            return;
        }
        this.g.add(gVar);
        for (f1 f1Var : this.l.getScopeObservers()) {
            f1Var.o(gVar);
            f1Var.a(this.g);
        }
    }

    @Override // io.sentry.e1
    public final Map getExtras() {
        return this.j;
    }

    @Override // io.sentry.e1
    public final io.sentry.protocol.j h() {
        return this.w.h();
    }

    @Override // io.sentry.e1
    public final io.sentry.protocol.w i() {
        return this.t;
    }

    @Override // io.sentry.e1
    public final void j(String str, String str2) {
        this.j.put(str, str2);
        for (f1 f1Var : this.l.getScopeObservers()) {
            f1Var.j(str, str2);
            f1Var.f(this.j);
        }
    }

    @Override // io.sentry.e1
    public final void k(io.sentry.protocol.w wVar) {
        this.t = wVar;
        Iterator it = this.l.getScopeObservers().iterator();
        while (it.hasNext()) {
            ((f1) it.next()).k(wVar);
        }
    }

    @Override // io.sentry.e1
    public final r6 l() {
        return this.l;
    }

    @Override // io.sentry.e1
    public final void m(io.sentry.protocol.i0 i0Var) {
        this.c = i0Var;
        Iterator it = this.l.getScopeObservers().iterator();
        while (it.hasNext()) {
            ((f1) it.next()).m(i0Var);
        }
    }

    @Override // io.sentry.e1
    public final q1 n() {
        return this.a;
    }

    @Override // io.sentry.e1
    public final void o(g gVar) {
        f(gVar, null);
    }

    @Override // io.sentry.e1
    public final void p(String str, String str2) {
        if (str == null) {
            return;
        }
        ConcurrentHashMap concurrentHashMap = this.h;
        if (str2 == null) {
            concurrentHashMap.remove(str);
            for (f1 f1Var : this.l.getScopeObservers()) {
                f1Var.h(str);
                f1Var.c(this.h);
            }
            return;
        }
        concurrentHashMap.put(str, str2);
        for (f1 f1Var2 : this.l.getScopeObservers()) {
            f1Var2.p(str, str2);
            f1Var2.c(this.h);
        }
    }

    @Override // io.sentry.e1
    public final d7 q() {
        io.sentry.util.a aVar = this.n;
        aVar.e();
        try {
            d7 d7Var = null;
            if (this.m != null) {
                this.m.b();
                this.l.getContinuousProfiler().e();
                d7 d7VarClone = this.m.clone();
                this.m = null;
                d7Var = d7VarClone;
            }
            aVar.close();
            return d7Var;
        } catch (Throwable th) {
            try {
                aVar.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // io.sentry.e1
    public final io.sentry.internal.debugmeta.c r() {
        io.sentry.util.a aVar = this.n;
        aVar.e();
        try {
            if (this.m != null) {
                this.m.b();
                this.l.getContinuousProfiler().e();
            }
            d7 d7Var = this.m;
            io.sentry.internal.debugmeta.c cVar = null;
            if (this.l.getRelease() != null) {
                String distinctId = this.l.getDistinctId();
                io.sentry.protocol.i0 i0Var = this.c;
                this.m = new d7(c7.Ok, new Date(), new Date(), 0, distinctId, io.sentry.config.a.n(), Boolean.TRUE, null, null, i0Var != null ? i0Var.A : null, null, this.l.getEnvironment(), this.l.getRelease(), null);
                cVar = new io.sentry.internal.debugmeta.c(this.m.clone(), 5, d7Var != null ? d7Var.clone() : null);
            } else {
                this.l.getLogger().t(r5.WARNING, "Release is not set on SentryOptions. Session could not be started", new Object[0]);
            }
            aVar.close();
            return cVar;
        } catch (Throwable th) {
            try {
                aVar.close();
                throw th;
            } catch (Throwable th2) {
                th.addSuppressed(th2);
                throw th;
            }
        }
    }

    @Override // io.sentry.e1
    public final void s() {
        io.sentry.util.a aVar = this.o;
        aVar.e();
        try {
            this.a = null;
            aVar.close();
            for (f1 f1Var : this.l.getScopeObservers()) {
                f1Var.g(null);
                f1Var.d(null, this);
            }
        } catch (Throwable th) {
            try {
                aVar.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // io.sentry.e1
    public final void t(String str) {
        if (str == null) {
            return;
        }
        this.i.remove(str);
    }

    @Override // io.sentry.e1
    public final io.sentry.featureflags.c u() {
        return this.w;
    }

    @Override // io.sentry.e1
    public final o1 v() {
        o1 o1VarM;
        o1 o1Var = (o1) this.b.get();
        if (o1Var != null) {
            return o1Var;
        }
        q1 q1Var = this.a;
        return (q1Var == null || (o1VarM = q1Var.m()) == null) ? q1Var : o1VarM;
    }

    @Override // io.sentry.e1
    public final void w(String str) {
        this.q.n(str);
    }

    @Override // io.sentry.e1
    public final d7 x() {
        return this.m;
    }

    @Override // io.sentry.e1
    public final Queue y() {
        return this.g;
    }

    @Override // io.sentry.e1
    public final void z(Object obj, String str) {
        if (str == null) {
            return;
        }
        if (obj == null) {
            t(str);
        } else {
            this.i.put(str, new t4(obj, str));
        }
    }

    /* JADX INFO: renamed from: clone, reason: collision with other method in class */
    public final Object m0clone() {
        return new f4(this);
    }

    @Override // io.sentry.e1
    public final void Q(io.sentry.protocol.w wVar) {
    }

    public f4(r6 r6Var) {
        io.sentry.featureflags.c bVar;
        this.b = new WeakReference(null);
        this.f = new ArrayList();
        this.h = new ConcurrentHashMap();
        this.i = new ConcurrentHashMap();
        this.j = new ConcurrentHashMap();
        this.k = new CopyOnWriteArrayList();
        this.n = new io.sentry.util.a();
        this.o = new io.sentry.util.a();
        this.p = new io.sentry.util.a();
        this.q = new io.sentry.protocol.e();
        this.r = new CopyOnWriteArrayList();
        this.t = io.sentry.protocol.w.y;
        this.u = d3.a;
        this.v = Collections.synchronizedMap(new WeakHashMap());
        io.sentry.util.c.s(r6Var, "SentryOptions is required.");
        this.l = r6Var;
        this.g = a(this.l.getMaxBreadcrumbs());
        int maxFeatureFlags = r6Var.getMaxFeatureFlags();
        if (maxFeatureFlags > 0) {
            bVar = new io.sentry.featureflags.b(maxFeatureFlags, Collections.EMPTY_LIST);
        } else {
            bVar = io.sentry.featureflags.d.x;
        }
        this.w = bVar;
        this.s = new x3();
    }
}
