package io.sentry;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class n implements e1 {
    public final e1 a;
    public final e1 b;
    public final e1 c;

    public n(e1 e1Var, e1 e1Var2, e1 e1Var3) {
        this.a = e1Var;
        this.b = e1Var2;
        this.c = e1Var3;
    }

    @Override // io.sentry.e1
    public final r5 A() {
        r5 r5VarA = this.c.A();
        if (r5VarA != null) {
            return r5VarA;
        }
        r5 r5VarA2 = this.b.A();
        return r5VarA2 != null ? r5VarA2 : this.a.A();
    }

    @Override // io.sentry.e1
    public final x3 B() {
        return b(null).B();
    }

    @Override // io.sentry.e1
    public final d7 C(d4 d4Var) {
        return b(null).C(d4Var);
    }

    @Override // io.sentry.e1
    public final void D(d dVar) {
        b(null).D(dVar);
    }

    @Override // io.sentry.e1
    public final void E(String str) {
        b(null).E(str);
    }

    @Override // io.sentry.e1
    public final j1 F() {
        j1 j1VarF = this.c.F();
        if (!(j1VarF instanceof d3)) {
            return j1VarF;
        }
        j1 j1VarF2 = this.b.F();
        return !(j1VarF2 instanceof d3) ? j1VarF2 : this.a.F();
    }

    @Override // io.sentry.e1
    public final Map G() {
        Map mapG = this.a.G();
        Map mapG2 = this.b.G();
        Map mapG3 = this.c.G();
        boolean zIsEmpty = mapG.isEmpty();
        boolean zIsEmpty2 = mapG2.isEmpty();
        boolean zIsEmpty3 = mapG3.isEmpty();
        if (zIsEmpty && zIsEmpty2 && zIsEmpty3) {
            return (Map) a(mapG, mapG2, mapG3);
        }
        if (zIsEmpty2 && zIsEmpty3) {
            return mapG;
        }
        if (zIsEmpty && zIsEmpty3) {
            return mapG2;
        }
        if (zIsEmpty && zIsEmpty2) {
            return mapG3;
        }
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        concurrentHashMap.putAll(mapG);
        concurrentHashMap.putAll(mapG2);
        concurrentHashMap.putAll(mapG3);
        return concurrentHashMap;
    }

    @Override // io.sentry.e1
    public final void H() {
        b(null).H();
    }

    @Override // io.sentry.e1
    public final List I() {
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        copyOnWriteArrayList.addAll(this.a.I());
        copyOnWriteArrayList.addAll(this.b.I());
        copyOnWriteArrayList.addAll(this.c.I());
        Collections.sort(copyOnWriteArrayList);
        return copyOnWriteArrayList;
    }

    @Override // io.sentry.e1
    public final void J(Object obj, String str) {
        b(null).J(obj, str);
    }

    @Override // io.sentry.e1
    public final List K() {
        List listK = this.a.K();
        List listK2 = this.b.K();
        List listK3 = this.c.K();
        boolean zIsEmpty = listK.isEmpty();
        boolean zIsEmpty2 = listK2.isEmpty();
        boolean zIsEmpty3 = listK3.isEmpty();
        if (zIsEmpty && zIsEmpty2 && zIsEmpty3) {
            return (List) a(listK, listK2, listK3);
        }
        if (zIsEmpty2 && zIsEmpty3) {
            return listK;
        }
        if (zIsEmpty && zIsEmpty3) {
            return listK2;
        }
        if (zIsEmpty && zIsEmpty2) {
            return listK3;
        }
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        copyOnWriteArrayList.addAll(listK);
        copyOnWriteArrayList.addAll(listK2);
        copyOnWriteArrayList.addAll(listK3);
        return copyOnWriteArrayList;
    }

    @Override // io.sentry.e1
    public final void L(h5 h5Var) {
        this.a.L(h5Var);
    }

    @Override // io.sentry.e1
    public final io.sentry.protocol.e M() {
        e1 e1Var = this.a;
        return new l(e1Var.M(), this.b.M(), this.c.M(), e1Var.l().getDefaultScopeType());
    }

    @Override // io.sentry.e1
    public final x3 N(c4 c4Var) {
        return b(null).N(c4Var);
    }

    @Override // io.sentry.e1
    public final String O() {
        String strO = this.c.O();
        if (strO != null) {
            return strO;
        }
        String strO2 = this.b.O();
        return strO2 != null ? strO2 : this.a.O();
    }

    @Override // io.sentry.e1
    public final void P(e4 e4Var) {
        b(null).P(e4Var);
    }

    @Override // io.sentry.e1
    public final void Q(io.sentry.protocol.w wVar) {
        this.a.Q(wVar);
        this.b.Q(wVar);
        this.c.Q(wVar);
    }

    @Override // io.sentry.e1
    public final void R(q1 q1Var) {
        b(null).R(q1Var);
    }

    @Override // io.sentry.e1
    public final List S() {
        List listS = this.c.S();
        if (!listS.isEmpty()) {
            return listS;
        }
        List listS2 = this.b.S();
        return !listS2.isEmpty() ? listS2 : this.a.S();
    }

    @Override // io.sentry.e1
    public final io.sentry.protocol.i0 T() {
        io.sentry.protocol.i0 i0VarT = this.c.T();
        if (i0VarT != null) {
            return i0VarT;
        }
        io.sentry.protocol.i0 i0VarT2 = this.b.T();
        return i0VarT2 != null ? i0VarT2 : this.a.T();
    }

    @Override // io.sentry.e1
    public final List U() {
        return io.sentry.util.c.y((CopyOnWriteArrayList) I());
    }

    @Override // io.sentry.e1
    public final String V() {
        String strV = this.c.V();
        if (strV != null) {
            return strV;
        }
        String strV2 = this.b.V();
        return strV2 != null ? strV2 : this.a.V();
    }

    @Override // io.sentry.e1
    public final void W(x3 x3Var) {
        b(null).W(x3Var);
    }

    public final Object a(Object obj, Object obj2, Object obj3) {
        int i = m.a[this.a.l().getDefaultScopeType().ordinal()];
        if (i != 2) {
            return i != 3 ? obj3 : obj;
        }
        return obj2;
    }

    public final e1 b(j4 j4Var) {
        e1 e1Var = this.b;
        e1 e1Var2 = this.c;
        e1 e1Var3 = this.a;
        if (j4Var != null) {
            int i = m.a[j4Var.ordinal()];
            if (i == 1) {
                return e1Var2;
            }
            if (i == 2) {
                return e1Var;
            }
            if (i == 3) {
                return e1Var3;
            }
            if (i == 4) {
                return this;
            }
        }
        int i2 = m.a[e1Var3.l().getDefaultScopeType().ordinal()];
        if (i2 == 1) {
            return e1Var2;
        }
        if (i2 != 2) {
            return i2 != 3 ? e1Var2 : e1Var3;
        }
        return e1Var;
    }

    @Override // io.sentry.e1
    public final io.sentry.protocol.r c() {
        io.sentry.protocol.r rVarC = this.c.c();
        if (rVarC != null) {
            return rVarC;
        }
        io.sentry.protocol.r rVarC2 = this.b.c();
        return rVarC2 != null ? rVarC2 : this.a.c();
    }

    @Override // io.sentry.e1
    public final void clear() {
        b(null).clear();
    }

    @Override // io.sentry.e1
    public final void clearSession() {
        b(null).clearSession();
    }

    @Override // io.sentry.e1
    /* JADX INFO: renamed from: clone, reason: from bridge method before code generation */
    public final e1 m6clone() {
        return new n(this.a, this.b.m6clone(), this.c.m6clone());
    }

    @Override // io.sentry.e1
    public final void e(String str, Boolean bool) {
        b(null).e(str, bool);
        o1 o1VarV = v();
        if (o1VarV != null) {
            o1VarV.e(str, bool);
        }
    }

    @Override // io.sentry.e1
    public final void f(g gVar, l0 l0Var) {
        b(null).f(gVar, l0Var);
    }

    @Override // io.sentry.e1
    public final Map getExtras() {
        Map extras = this.a.getExtras();
        Map extras2 = this.b.getExtras();
        Map extras3 = this.c.getExtras();
        boolean zIsEmpty = extras.isEmpty();
        boolean zIsEmpty2 = extras2.isEmpty();
        boolean zIsEmpty3 = extras3.isEmpty();
        if (zIsEmpty && zIsEmpty2 && zIsEmpty3) {
            return (Map) a(extras, extras2, extras3);
        }
        if (zIsEmpty2 && zIsEmpty3) {
            return extras;
        }
        if (zIsEmpty && zIsEmpty3) {
            return extras2;
        }
        if (zIsEmpty && zIsEmpty2) {
            return extras3;
        }
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        concurrentHashMap.putAll(extras);
        concurrentHashMap.putAll(extras2);
        concurrentHashMap.putAll(extras3);
        return concurrentHashMap;
    }

    @Override // io.sentry.e1
    public final io.sentry.protocol.j h() {
        return u().h();
    }

    @Override // io.sentry.e1
    public final io.sentry.protocol.w i() {
        io.sentry.protocol.w wVarI = this.c.i();
        io.sentry.protocol.w wVar = io.sentry.protocol.w.y;
        if (!wVar.equals(wVarI)) {
            return wVarI;
        }
        io.sentry.protocol.w wVarI2 = this.b.i();
        return !wVar.equals(wVarI2) ? wVarI2 : this.a.i();
    }

    @Override // io.sentry.e1
    public final void j(String str, String str2) {
        b(null).j(str, str2);
    }

    @Override // io.sentry.e1
    public final void k(io.sentry.protocol.w wVar) {
        b(null).k(wVar);
    }

    @Override // io.sentry.e1
    public final r6 l() {
        return this.a.l();
    }

    @Override // io.sentry.e1
    public final void m(io.sentry.protocol.i0 i0Var) {
        b(null).m(i0Var);
    }

    @Override // io.sentry.e1
    public final q1 n() {
        q1 q1VarN = this.c.n();
        if (q1VarN != null) {
            return q1VarN;
        }
        q1 q1VarN2 = this.b.n();
        return q1VarN2 != null ? q1VarN2 : this.a.n();
    }

    @Override // io.sentry.e1
    public final void o(g gVar) {
        b(null).o(gVar);
    }

    @Override // io.sentry.e1
    public final void p(String str, String str2) {
        b(null).p(str, str2);
    }

    @Override // io.sentry.e1
    public final d7 q() {
        return b(null).q();
    }

    @Override // io.sentry.e1
    public final io.sentry.internal.debugmeta.c r() {
        return b(null).r();
    }

    @Override // io.sentry.e1
    public final void s() {
        b(null).s();
    }

    @Override // io.sentry.e1
    public final void t(String str) {
        b(null).t(str);
    }

    @Override // io.sentry.e1
    public final io.sentry.featureflags.c u() {
        j4 j4Var;
        io.sentry.featureflags.a aVar;
        int i;
        r6 r6VarL = this.a.l();
        io.sentry.featureflags.c cVarU = this.a.u();
        io.sentry.featureflags.c cVarU2 = this.b.u();
        io.sentry.featureflags.c cVarU3 = this.c.u();
        io.sentry.featureflags.d dVar = io.sentry.featureflags.d.x;
        int maxFeatureFlags = r6VarL.getMaxFeatureFlags();
        if (maxFeatureFlags > 0) {
            io.sentry.featureflags.b bVar = cVarU instanceof io.sentry.featureflags.b ? (io.sentry.featureflags.b) cVarU : null;
            io.sentry.featureflags.b bVar2 = cVarU2 instanceof io.sentry.featureflags.b ? (io.sentry.featureflags.b) cVarU2 : null;
            io.sentry.featureflags.b bVar3 = cVarU3 instanceof io.sentry.featureflags.b ? (io.sentry.featureflags.b) cVarU3 : null;
            List list = bVar == null ? null : bVar.x;
            List list2 = bVar2 == null ? null : bVar2.x;
            List list3 = bVar3 == null ? null : bVar3.x;
            int size = list == null ? 0 : list.size();
            int size2 = list2 == null ? 0 : list2.size();
            int size3 = list3 != null ? list3.size() : 0;
            if (size != 0 || size2 != 0 || size3 != 0) {
                int i2 = size - 1;
                int i3 = size2 - 1;
                int i4 = size3 - 1;
                io.sentry.featureflags.a aVar2 = (list == null || i2 < 0) ? null : (io.sentry.featureflags.a) list.get(i2);
                io.sentry.featureflags.a aVar3 = (list2 == null || i3 < 0) ? null : (io.sentry.featureflags.a) list2.get(i3);
                io.sentry.featureflags.a aVar4 = (list3 == null || i4 < 0) ? null : (io.sentry.featureflags.a) list3.get(i4);
                LinkedHashMap linkedHashMap = new LinkedHashMap(maxFeatureFlags);
                while (linkedHashMap.size() < maxFeatureFlags && (aVar2 != null || aVar3 != null || aVar4 != null)) {
                    if (aVar2 != null) {
                        j4Var = j4.GLOBAL;
                        aVar = aVar2;
                    } else {
                        j4Var = null;
                        aVar = null;
                    }
                    if (aVar3 != null) {
                        if (aVar != null) {
                            i = i2;
                            if (aVar3.c >= aVar.c) {
                            }
                        } else {
                            i = i2;
                        }
                        j4Var = j4.ISOLATION;
                        aVar = aVar3;
                    } else {
                        i = i2;
                    }
                    if (aVar4 != null && (aVar == null || aVar4.c >= aVar.c)) {
                        j4Var = j4.CURRENT;
                        aVar = aVar4;
                    }
                    if (aVar == null) {
                        break;
                    }
                    if (!linkedHashMap.containsKey(aVar.a)) {
                        linkedHashMap.put(aVar.a, aVar);
                    }
                    if (j4Var == j4.CURRENT) {
                        i4--;
                        aVar4 = (list3 == null || i4 < 0) ? null : (io.sentry.featureflags.a) list3.get(i4);
                    } else if (j4Var == j4.ISOLATION) {
                        i3--;
                        aVar3 = (list2 == null || i3 < 0) ? null : (io.sentry.featureflags.a) list2.get(i3);
                    } else if (j4Var == j4.GLOBAL) {
                        i2 = i - 1;
                        aVar2 = (list == null || i2 < 0) ? null : (io.sentry.featureflags.a) list.get(i2);
                    }
                    i2 = i;
                }
                ArrayList arrayList = new ArrayList(linkedHashMap.values());
                Collections.reverse(arrayList);
                return new io.sentry.featureflags.b(maxFeatureFlags, Collections.unmodifiableList(arrayList));
            }
        }
        return dVar;
    }

    @Override // io.sentry.e1
    public final o1 v() {
        o1 o1VarV = this.c.v();
        if (o1VarV != null) {
            return o1VarV;
        }
        o1 o1VarV2 = this.b.v();
        return o1VarV2 != null ? o1VarV2 : this.a.v();
    }

    @Override // io.sentry.e1
    public final void w(String str) {
        b(null).w(str);
    }

    @Override // io.sentry.e1
    public final d7 x() {
        d7 d7VarX = this.c.x();
        if (d7VarX != null) {
            return d7VarX;
        }
        d7 d7VarX2 = this.b.x();
        return d7VarX2 != null ? d7VarX2 : this.a.x();
    }

    @Override // io.sentry.e1
    public final Queue y() {
        Queue queueY = this.a.y();
        Queue queueY2 = this.b.y();
        e1 e1Var = this.c;
        Queue queueY3 = e1Var.y();
        boolean zIsEmpty = queueY.isEmpty();
        boolean zIsEmpty2 = queueY2.isEmpty();
        boolean zIsEmpty3 = queueY3.isEmpty();
        if (zIsEmpty && zIsEmpty2 && zIsEmpty3) {
            return (Queue) a(queueY, queueY2, queueY3);
        }
        if (zIsEmpty2 && zIsEmpty3) {
            return queueY;
        }
        if (zIsEmpty && zIsEmpty3) {
            return queueY2;
        }
        if (zIsEmpty && zIsEmpty2) {
            return queueY3;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(queueY);
        arrayList.addAll(queueY2);
        arrayList.addAll(queueY3);
        Collections.sort(arrayList);
        Queue queueA = f4.a(e1Var.l().getMaxBreadcrumbs());
        queueA.addAll(arrayList);
        return queueA;
    }

    @Override // io.sentry.e1
    public final void z(Object obj, String str) {
        b(null).z(obj, str);
    }
}
