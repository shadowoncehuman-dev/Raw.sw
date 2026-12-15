package io.sentry.android.core;

import io.sentry.f7;
import io.sentry.h5;
import io.sentry.h7;
import io.sentry.j7;
import io.sentry.v4;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class y1 implements io.sentry.g0 {
    public final d a;
    public final SentryAndroidOptions b;
    public final io.sentry.util.a c = new io.sentry.util.a();

    public y1(SentryAndroidOptions sentryAndroidOptions, d dVar) {
        this.b = sentryAndroidOptions;
        this.a = dVar;
    }

    public static void d(io.sentry.android.core.performance.f fVar, io.sentry.android.core.performance.e eVar, io.sentry.protocol.f0 f0Var) {
        h7 h7Var;
        if (eVar != io.sentry.android.core.performance.e.COLD) {
            return;
        }
        io.sentry.protocol.e eVar2 = ((v4) f0Var).y;
        ArrayList arrayList = f0Var.P;
        f7 f7VarJ = eVar2.j();
        if (f7VarJ == null) {
            return;
        }
        io.sentry.protocol.w wVar = f7VarJ.x;
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                h7Var = null;
                break;
            }
            io.sentry.protocol.z zVar = (io.sentry.protocol.z) it.next();
            if (zVar.C.contentEquals("app.start.cold")) {
                h7Var = zVar.A;
                break;
            }
        }
        if (h7Var == null && "app.start".equals(f7VarJ.B)) {
            h7Var = f7VarJ.y;
        }
        boolean zEquals = "app.start".equals(f7VarJ.B);
        io.sentry.android.core.performance.g gVar = new io.sentry.android.core.performance.g();
        io.sentry.android.core.performance.g gVar2 = fVar.A;
        long j = gVar2.y;
        long j2 = gVar2.z;
        long j3 = io.sentry.android.core.performance.f.V;
        gVar.x = "Process Initialization";
        gVar.y = j;
        gVar.z = j2;
        gVar.A = j3;
        if (gVar.d() && Math.abs(gVar.a()) <= 10000) {
            arrayList.add(h(gVar, h7Var, wVar, "process.load", zEquals));
        }
        ArrayList arrayList2 = new ArrayList(fVar.D.values());
        Collections.sort(arrayList2);
        if (!arrayList2.isEmpty()) {
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                arrayList.add(h((io.sentry.android.core.performance.g) it2.next(), h7Var, wVar, "contentprovider.load", zEquals));
            }
        }
        io.sentry.android.core.performance.g gVar3 = fVar.C;
        if (gVar3.e()) {
            arrayList.add(h(gVar3, h7Var, wVar, "application.load", zEquals));
        }
    }

    public static boolean e(io.sentry.protocol.f0 f0Var) {
        for (io.sentry.protocol.z zVar : f0Var.P) {
            if (zVar.C.contentEquals("app.start.cold") || zVar.C.contentEquals("app.start.warm")) {
                return true;
            }
        }
        f7 f7VarJ = ((v4) f0Var).y.j();
        return f7VarJ != null && f7VarJ.B.equals("app.start");
    }

    public static void f(io.sentry.protocol.f0 f0Var, String str) {
        f7 f7VarJ = ((v4) f0Var).y.j();
        if (f7VarJ == null) {
            return;
        }
        f7VarJ.G.put("app.vitals.start.type", str);
        Object obj = f7VarJ.G.get("app.vitals.start.screen");
        for (io.sentry.protocol.z zVar : f0Var.P) {
            Map concurrentHashMap = zVar.H;
            if (concurrentHashMap == null) {
                concurrentHashMap = new ConcurrentHashMap();
                zVar.H = concurrentHashMap;
            }
            concurrentHashMap.put("app.vitals.start.type", str);
            if (obj != null) {
                concurrentHashMap.put("app.vitals.start.screen", obj);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0086 */
    public static void g(io.sentry.protocol.f0 f0Var) {
        boolean z;
        Double d;
        Double d2;
        Object obj;
        ArrayList<io.sentry.protocol.z> arrayList = f0Var.P;
        io.sentry.protocol.z zVar = null;
        io.sentry.protocol.z zVar2 = null;
        for (io.sentry.protocol.z zVar3 : arrayList) {
            if ("ui.load.initial_display".equals(zVar3.C)) {
                zVar = zVar3;
            } else if ("ui.load.full_display".equals(zVar3.C)) {
                zVar2 = zVar3;
            }
            if (zVar != null && zVar2 != null) {
                break;
            }
        }
        if (zVar == null && zVar2 == null) {
            return;
        }
        for (io.sentry.protocol.z zVar4 : arrayList) {
            if (zVar4 != zVar && zVar4 != zVar2) {
                Map map = zVar4.H;
                Double d3 = zVar4.x;
                boolean z2 = false;
                boolean z3 = map == null || (obj = map.get("thread.name")) == null || "main".equals(obj);
                if (zVar != null) {
                    double dDoubleValue = d3.doubleValue();
                    if (dDoubleValue < zVar.x.doubleValue() || (((d2 = zVar.y) != null && dDoubleValue > d2.doubleValue()) || !z3)) {
                        z = false;
                    } else {
                        z = true;
                    }
                } else {
                    z = false;
                }
                if (zVar2 != null) {
                    double dDoubleValue2 = d3.doubleValue();
                    if (dDoubleValue2 >= zVar2.x.doubleValue() && ((d = zVar2.y) == null || dDoubleValue2 <= d.doubleValue())) {
                        z2 = true;
                    }
                }
                if (z || z2) {
                    Map concurrentHashMap = zVar4.H;
                    if (concurrentHashMap == null) {
                        concurrentHashMap = new ConcurrentHashMap();
                        zVar4.H = concurrentHashMap;
                    }
                    if (z) {
                        concurrentHashMap.put("ui.contributes_to_ttid", Boolean.TRUE);
                    }
                    if (z2) {
                        concurrentHashMap.put("ui.contributes_to_ttfd", Boolean.TRUE);
                    }
                }
            }
        }
    }

    public static io.sentry.protocol.z h(io.sentry.android.core.performance.g gVar, h7 h7Var, io.sentry.protocol.w wVar, String str, boolean z) {
        long jA;
        HashMap map = new HashMap(2);
        map.put("thread.id", Long.valueOf(io.sentry.android.core.internal.util.f.b));
        map.put("thread.name", "main");
        if (!z) {
            Boolean bool = Boolean.TRUE;
            map.put("ui.contributes_to_ttid", bool);
            map.put("ui.contributes_to_ttfd", bool);
        }
        Double dValueOf = Double.valueOf(gVar.y / 1000.0d);
        if (gVar.d()) {
            jA = gVar.a() + gVar.y;
        } else {
            jA = 0;
        }
        return new io.sentry.protocol.z(dValueOf, Double.valueOf(jA / 1000.0d), wVar, new h7(), h7Var, str, gVar.x, j7.OK, "auto.ui", new ConcurrentHashMap(), new ConcurrentHashMap(), map);
    }

    @Override // io.sentry.g0
    public final io.sentry.protocol.f0 c(io.sentry.protocol.f0 f0Var, io.sentry.l0 l0Var) {
        Map map;
        io.sentry.android.core.performance.g gVarB;
        io.sentry.util.a aVar = this.c;
        aVar.e();
        try {
            if (!this.b.isTracingEnabled()) {
                aVar.close();
                return f0Var;
            }
            io.sentry.android.core.performance.f fVarC = io.sentry.android.core.performance.f.c();
            io.sentry.android.core.performance.e eVar = fVarC.x;
            if (e(f0Var)) {
                f7 f7VarJ = ((v4) f0Var).y.j();
                boolean z = f7VarJ != null && "app.start".equals(f7VarJ.B);
                boolean z2 = (f7VarJ == null || !z || f7VarJ.G.containsKey("app.vitals.start.screen")) ? false : true;
                if (fVarC.J && (z2 || Boolean.TRUE.equals(fVarC.y))) {
                    if (z2) {
                        gVarB = fVarC.A;
                        if (!gVarB.d() || !gVarB.e()) {
                            gVarB = fVarC.B;
                        }
                    } else {
                        gVarB = fVarC.b(this.b);
                    }
                    long jA = gVarB.a();
                    io.sentry.util.a aVar2 = (io.sentry.util.a) fVarC.U.y;
                    aVar2.e();
                    aVar2.close();
                    boolean z3 = jA != 0;
                    if (z3) {
                        if (z3) {
                            f0Var.Q.put(eVar == io.sentry.android.core.performance.e.COLD ? "app_start_cold" : "app_start_warm", new io.sentry.protocol.n(Float.valueOf(jA), io.sentry.o2.MILLISECOND.apiName()));
                        }
                        d(fVarC, eVar, f0Var);
                        fVarC.d();
                    }
                }
                io.sentry.protocol.a aVarE = ((v4) f0Var).y.e();
                if (aVarE == null) {
                    aVarE = new io.sentry.protocol.a();
                    ((v4) f0Var).y.o(aVarE);
                }
                String str = eVar == io.sentry.android.core.performance.e.COLD ? "cold" : "warm";
                aVarE.G = str;
                if (z) {
                    f(f0Var, str);
                }
            }
            g(f0Var);
            io.sentry.protocol.w wVar = ((v4) f0Var).x;
            f7 f7VarJ2 = ((v4) f0Var).y.j();
            if (wVar != null && f7VarJ2 != null && f7VarJ2.B.contentEquals("ui.load")) {
                d dVar = this.a;
                ConcurrentHashMap concurrentHashMap = dVar.c;
                io.sentry.util.a aVar3 = dVar.f;
                aVar3.e();
                try {
                    if (dVar.c()) {
                        map = (Map) concurrentHashMap.get(wVar);
                        concurrentHashMap.remove(wVar);
                        aVar3.close();
                    } else {
                        aVar3.close();
                        map = null;
                    }
                    if (map != null) {
                        f0Var.Q.putAll(map);
                    }
                } catch (Throwable th) {
                    try {
                        aVar3.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            }
            aVar.close();
            return f0Var;
        } catch (Throwable th3) {
            try {
                aVar.close();
            } catch (Throwable th4) {
                th3.addSuppressed(th4);
            }
            throw th3;
        }
    }

    @Override // io.sentry.g0
    public final h5 b(h5 h5Var, io.sentry.l0 l0Var) {
        return h5Var;
    }
}
