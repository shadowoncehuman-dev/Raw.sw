package io.sentry;

import java.util.AbstractMap;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class n2 implements g0 {
    public final r6 a;
    public final i5 b;
    public final i5 c;
    public volatile p0 d = null;

    public n2(r6 r6Var) {
        this.a = r6Var;
        d dVar = new d(r6Var);
        this.c = new i5(dVar);
        this.b = new i5(dVar);
    }

    public final t6 a(t6 t6Var, l0 l0Var) {
        if (t6Var.E == null) {
            t6Var.E = "java";
        }
        if (e(t6Var, l0Var)) {
            d(t6Var);
            io.sentry.protocol.u uVar = this.a.getSessionReplay().n;
            if (uVar != null) {
                t6Var.z = uVar;
            }
        }
        return t6Var;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class oO00o0oOoo0.OOoOo000o000o$o00OO0OoO0O00o
    	at oO00o0oOoo0.OOoOo000o000o.OOO0OooOo0O000(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:17)
    	at ooO0OOo0oo00Oo0.O0OO00O0oooo0o.o00O0Oo0o0O(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:3)
    	at OoOOoOO00O0.o00O0Oo0o0O.o00oo0o0o000oOo(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:14)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.OOOO00oOO0O0o(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:102)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.ooO0Oo0O0OOo0(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:74)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.OOoo0o0ooo0O(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:21)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.OOoooOoOo0OO(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:1)
    	at oOoOOOOO000O.O0ooOOOO00OOOOO.apply(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:44)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.O0ooOOOO00OOOOO(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:32)
     */
    public final h5 b(h5 h5Var, l0 l0Var) {
        ArrayList arrayList;
        if (h5Var.E == null) {
            h5Var.E = "java";
        }
        io.sentry.exception.a aVar = h5Var.G;
        if (aVar != null) {
            AtomicInteger atomicInteger = new AtomicInteger(-1);
            HashSet hashSet = new HashSet();
            ArrayDeque arrayDeque = new ArrayDeque();
            this.c.a(aVar, atomicInteger, hashSet, arrayDeque, null);
            h5Var.h(new ArrayList(arrayDeque));
        }
        io.sentry.protocol.f fVar = h5Var.K;
        r6 r6Var = this.a;
        io.sentry.protocol.f fVarA = io.sentry.protocol.f.a(fVar, r6Var);
        if (fVarA != null) {
            h5Var.K = fVarA;
        }
        Map mapA = r6Var.getModulesLoader().a();
        if (mapA != null) {
            AbstractMap abstractMap = h5Var.V;
            if (abstractMap == null) {
                h5Var.V = new HashMap(mapA);
            } else {
                abstractMap.putAll(mapA);
            }
        }
        if (e(h5Var, l0Var)) {
            d(h5Var);
            if (h5Var.e() == null) {
                ArrayList<io.sentry.protocol.v> arrayListD = h5Var.d();
                if (arrayListD == null || arrayListD.isEmpty()) {
                    arrayList = null;
                } else {
                    arrayList = null;
                    for (io.sentry.protocol.v vVar : arrayListD) {
                        if (vVar.C != null && vVar.A != null) {
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                            }
                            arrayList.add(vVar.A);
                        }
                    }
                }
                boolean zIsAttachThreads = r6Var.isAttachThreads();
                boolean zC = false;
                i5 i5Var = this.b;
                if (zIsAttachThreads || io.sentry.hints.a.class.isInstance(l0Var.b("sentry:typeCheckHint"))) {
                    Object objB = l0Var.b("sentry:typeCheckHint");
                    boolean zIsAttachStacktrace = r6Var.isAttachStacktrace();
                    if (objB instanceof io.sentry.hints.a) {
                        zC = ((io.sentry.hints.a) objB).c();
                        zIsAttachStacktrace = true;
                    }
                    h5Var.P = new i2(i5Var.b(Thread.getAllStackTraces(), arrayList, zC, zIsAttachStacktrace));
                } else if (r6Var.isAttachStacktrace() && ((arrayListD == null || arrayListD.isEmpty()) && !io.sentry.hints.d.class.isInstance(l0Var.b("sentry:typeCheckHint")))) {
                    boolean zIsAttachStacktrace2 = r6Var.isAttachStacktrace();
                    HashMap map = new HashMap();
                    Thread threadCurrentThread = Thread.currentThread();
                    map.put(threadCurrentThread, threadCurrentThread.getStackTrace());
                    h5Var.P = new i2(i5Var.b(map, null, false, zIsAttachStacktrace2));
                    return h5Var;
                }
            }
        }
        return h5Var;
    }

    public final io.sentry.protocol.f0 c(io.sentry.protocol.f0 f0Var, l0 l0Var) {
        if (f0Var.E == null) {
            f0Var.E = "java";
        }
        io.sentry.protocol.f fVarA = io.sentry.protocol.f.a(f0Var.K, this.a);
        if (fVarA != null) {
            f0Var.K = fVarA;
        }
        if (e(f0Var, l0Var)) {
            d(f0Var);
        }
        return f0Var;
    }

    public final void d(v4 v4Var) {
        if (v4Var.C == null) {
            v4Var.C = this.a.getRelease();
        }
        if (v4Var.D == null) {
            v4Var.D = this.a.getEnvironment();
        }
        if (v4Var.H == null) {
            v4Var.H = this.a.getServerName();
        }
        if (this.a.isAttachServerName() && v4Var.H == null) {
            if (this.d == null) {
                if (p0.g == null) {
                    io.sentry.util.a aVar = p0.h;
                    aVar.e();
                    try {
                        if (p0.g == null) {
                            p0.g = new p0();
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
                this.d = p0.g;
            }
            if (this.d != null) {
                p0 p0Var = this.d;
                if (p0Var.c < System.currentTimeMillis() && p0Var.d.compareAndSet(false, true)) {
                    p0Var.a();
                }
                v4Var.H = p0Var.b;
            }
        }
        if (v4Var.I == null) {
            v4Var.I = this.a.getDist();
        }
        if (v4Var.z == null) {
            v4Var.z = this.a.getSdkVersion();
        }
        AbstractMap abstractMap = v4Var.B;
        r6 r6Var = this.a;
        if (abstractMap == null) {
            v4Var.c(r6Var.getTags());
        } else {
            for (Map.Entry entry : r6Var.getTags().entrySet()) {
                if (!v4Var.B.containsKey(entry.getKey())) {
                    v4Var.b((String) entry.getKey(), (String) entry.getValue());
                }
            }
        }
        io.sentry.protocol.i0 i0Var = v4Var.F;
        if (i0Var == null) {
            i0Var = new io.sentry.protocol.i0();
            v4Var.F = i0Var;
        }
        if (i0Var.A == null && this.a.isSendDefaultPii()) {
            i0Var.A = "{{auto}}";
        }
    }

    public final boolean e(v4 v4Var, l0 l0Var) {
        if (io.sentry.util.c.u(l0Var)) {
            return true;
        }
        this.a.getLogger().t(r5.DEBUG, "Event was cached so not applying data relevant to the current app execution/version: %s", new Object[]{v4Var.x});
        return false;
    }
}
