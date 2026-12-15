package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class of3 implements s8, m45 {
    public static final /* synthetic */ wj3[] E;
    public final gw3 A;
    public final dw3 B;
    public final gw3 C;
    public final dw3 D;
    public final of4 x;
    public final gw3 y;
    public final bq6 z;

    static {
        vd5 vd5Var = new vd5(of3.class, "settings", "getSettings()Lorg/jetbrains/kotlin/builtins/jvm/JvmBuiltIns$Settings;", 0);
        jz5 jz5Var = iz5.a;
        E = new wj3[]{jz5Var.f(vd5Var), dr0.d(of3.class, "cloneableType", "getCloneableType()Lorg/jetbrains/kotlin/types/SimpleType;", 0, jz5Var), dr0.d(of3.class, "notConsideredDeprecation", "getNotConsideredDeprecation()Lorg/jetbrains/kotlin/descriptors/annotations/Annotations;", 0, jz5Var)};
    }

    public of3(of4 of4Var, iw3 iw3Var, o4 o4Var) {
        this.x = of4Var;
        this.y = new gw3(iw3Var, o4Var);
        qh0 qh0Var = new qh0(new fr1(of4Var, new nf2("java.io"), 1), vi4.e("Serializable"), ze4.B, wh0.y, hl0.S(new gq3(iw3Var, new mf3(this, 1))), iw3Var);
        qh0Var.w0(ia4.b, ir1.x, null);
        this.z = qh0Var.Z();
        this.A = new gw3(iw3Var, new t4(this, iw3Var, 13, false));
        this.B = new dw3(iw3Var, new ConcurrentHashMap(3, 1.0f, 2), new c72(13), 0);
        this.C = new gw3(iw3Var, new mf3(this, 0));
        this.D = iw3Var.b(new c1(21, this));
    }

    @Override // defpackage.m45
    public final boolean D(if4 if4Var, ag1 ag1Var) {
        if4Var.getClass();
        bp3 bp3VarA = a(if4Var);
        if (bp3VarA == null || !ag1Var.getAnnotations().p(n45.a)) {
            return true;
        }
        b().getClass();
        String strL = zj4.l(ag1Var, 3);
        fp3 fp3VarW0 = bp3VarA.w0();
        vi4 name = ag1Var.getName();
        name.getClass();
        Collection collectionA = fp3VarW0.a(name, qo4.x);
        if (collectionA.isEmpty()) {
            return false;
        }
        Iterator it = collectionA.iterator();
        while (it.hasNext()) {
            if (zj4.l((wp6) it.next(), 3).equals(strL)) {
                return true;
            }
        }
        return false;
    }

    public final bp3 a(if4 if4Var) {
        nf2 nf2VarA;
        if (if4Var == null) {
            gn3.a(108);
            throw null;
        }
        if (!gn3.b(if4Var, uy6.a) && gn3.J(if4Var)) {
            int i = af1.a;
            of2 of2VarG = ye1.g(if4Var);
            of2VarG.getClass();
            if (of2VarG.d()) {
                String str = gb3.a;
                uh0 uh0VarG = gb3.g(of2VarG);
                if (uh0VarG != null && (nf2VarA = uh0VarG.a()) != null) {
                    if4 if4VarB = x78.B(b().a, nf2VarA);
                    if (if4VarB instanceof bp3) {
                        return (bp3) if4VarB;
                    }
                }
            }
        }
        return null;
    }

    public final kf3 b() {
        return (kf3) qj8.n(this.y, E[0]);
    }

    @Override // defpackage.s8
    public final Collection f(if4 if4Var) {
        of2 of2VarG;
        lp1 lp1Var = lp1.J;
        if (if4Var.q() == wh0.x) {
            b().getClass();
            bp3 bp3VarA = a(if4Var);
            if (bp3VarA != null) {
                nf2 nf2VarG = af1.g(bp3VarA);
                e22 e22Var = e22.f;
                e22Var.getClass();
                String str = gb3.a;
                uh0 uh0VarF = gb3.f(nf2VarG);
                if4 if4VarJ = uh0VarF != null ? e22Var.j(uh0VarF.a()) : null;
                if (if4VarJ != null) {
                    ji7 ji7Var = new ji7(q58.C(if4VarJ, bp3VarA));
                    List list = (List) bp3VarA.N.q.invoke();
                    ArrayList<jh0> arrayList = new ArrayList();
                    for (Object obj : list) {
                        jh0 jh0Var = (jh0) obj;
                        if (jh0Var.getVisibility().a.z) {
                            Collection collectionJ = if4VarJ.j();
                            collectionJ.getClass();
                            if (!collectionJ.isEmpty()) {
                                Iterator it = collectionJ.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        jh0 jh0Var2 = (jh0) it.next();
                                        jh0Var2.getClass();
                                        if (xy4.j(jh0Var2, jh0Var.z1(ji7Var)) == 1) {
                                        }
                                    }
                                }
                            }
                            if (jh0Var.K().size() == 1) {
                                List listK = jh0Var.K();
                                listK.getClass();
                                li0 li0VarA = ((bs7) gl0.R0(listK)).getType().L().a();
                                if (li0VarA != null) {
                                    int i = af1.a;
                                    of2VarG = ye1.g(li0VarA);
                                    of2VarG.getClass();
                                } else {
                                    of2VarG = null;
                                }
                                of2 of2VarG2 = ye1.g(if4Var);
                                of2VarG2.getClass();
                                if (t73.d(of2VarG, of2VarG2)) {
                                }
                            }
                            if (!gn3.D(jh0Var)) {
                                LinkedHashSet linkedHashSet = rf3.f;
                                String strL = zj4.l(jh0Var, 3);
                                String str2 = gb3.a;
                                uh0 uh0VarG = gb3.g(af1.g(bp3VarA).a);
                                if (!linkedHashSet.contains((uh0VarG != null ? tf3.e(uh0VarG) : vl8.d(bp3VarA, lp1Var)) + '.' + strL)) {
                                    arrayList.add(obj);
                                }
                            }
                        }
                    }
                    ArrayList arrayList2 = new ArrayList(il0.j0(arrayList, 10));
                    for (jh0 jh0Var3 : arrayList) {
                        jh0Var3.getClass();
                        uk2 uk2VarP1 = jh0Var3.p1(ji7.b);
                        uk2VarP1.y = if4Var;
                        uk2VarP1.F(if4Var.Z());
                        uk2VarP1.L = true;
                        uk2VarP1.x = ji7Var.a;
                        LinkedHashSet linkedHashSet2 = rf3.g;
                        String strL2 = zj4.l(jh0Var3, 3);
                        String str3 = gb3.a;
                        uh0 uh0VarG2 = gb3.g(af1.g(bp3VarA).a);
                        if (!linkedHashSet2.contains((uh0VarG2 != null ? tf3.e(uh0VarG2) : vl8.d(bp3VarA, lp1Var)) + '.' + strL2)) {
                            uk2VarP1.r((cd) qj8.n(this.C, E[2]));
                        }
                        vk2 vk2VarM1 = uk2VarP1.U.m1(uk2VarP1);
                        vk2VarM1.getClass();
                        arrayList2.add((jh0) vk2VarM1);
                    }
                    return arrayList2;
                }
            }
        }
        return dr1.x;
    }

    @Override // defpackage.s8
    public final Collection g(if4 if4Var) {
        Set setB;
        if4Var.getClass();
        b().getClass();
        bp3 bp3VarA = a(if4Var);
        return (bp3VarA == null || (setB = bp3VarA.w0().b()) == null) ? ir1.x : setB;
    }

    @Override // defpackage.s8
    public final Collection h(if4 if4Var) {
        int i = af1.a;
        of2 of2VarG = ye1.g(if4Var);
        of2VarG.getClass();
        LinkedHashSet linkedHashSet = rf3.a;
        of2 of2Var = uy6.g;
        boolean zEquals = of2VarG.equals(of2Var);
        boolean zIsAssignableFrom = false;
        bq6 bq6Var = this.z;
        if (!zEquals) {
            HashMap map = uy6.g0;
            if (map.get(of2VarG) == null) {
                if (of2VarG.equals(of2Var) || map.get(of2VarG) != null) {
                    zIsAssignableFrom = true;
                } else {
                    String str = gb3.a;
                    uh0 uh0VarG = gb3.g(of2VarG);
                    if (uh0VarG != null) {
                        try {
                            zIsAssignableFrom = Serializable.class.isAssignableFrom(Class.forName(uh0VarG.a().a.a));
                        } catch (ClassNotFoundException unused) {
                        }
                    }
                }
                return zIsAssignableFrom ? hl0.S(bq6Var) : dr1.x;
            }
        }
        return hl0.T(new vn3[]{(bq6) qj8.n(this.A, E[1]), bq6Var});
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00fc */
    @Override // defpackage.s8
    public final Collection n(vi4 vi4Var, if4 if4Var) {
        wp6 wp6Var;
        cd cdVar;
        Iterable iterableO;
        Object obj;
        boolean zBooleanValue;
        vi4Var.getClass();
        if4Var.getClass();
        boolean zEquals = vi4Var.equals(xj0.e);
        qo4 qo4Var = qo4.x;
        wj3[] wj3VarArr = E;
        List<wp6> list = dr1.x;
        if (zEquals && (if4Var instanceof nf1) && (gn3.b(if4Var, uy6.g) || gn3.s(if4Var) != null)) {
            nf1 nf1Var = (nf1) if4Var;
            List list2 = nf1Var.B.N;
            list2.getClass();
            if (!list2.isEmpty()) {
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    if (yh7.u((wi4) nf1Var.I.b, ((af5) it.next()).C).equals(xj0.e)) {
                        return list;
                    }
                }
            }
            sk2 sk2VarL0 = ((wp6) gl0.Q0(((bq6) qj8.n(this.A, wj3VarArr[1])).I().a(vi4Var, qo4Var))).l0();
            sk2VarL0.K(nf1Var);
            sk2VarL0.u(cf1.e);
            sk2VarL0.F(nf1Var.Z());
            sk2VarL0.i(nf1Var.N());
            tk2 tk2VarBuild = sk2VarL0.build();
            tk2VarBuild.getClass();
            return hl0.S((wp6) tk2VarBuild);
        }
        b().getClass();
        bp3 bp3VarA = a(if4Var);
        if (bp3VarA != null) {
            nf2 nf2VarG = af1.g(bp3VarA);
            e22 e22Var = e22.f;
            e22Var.getClass();
            String str = gb3.a;
            uh0 uh0VarF = gb3.f(nf2VarG);
            if4 if4VarJ = uh0VarF != null ? e22Var.j(uh0VarF.a()) : null;
            if (if4VarJ == null) {
                iterableO = ir1.x;
            } else {
                of2 of2VarG = ye1.g(if4VarJ);
                of2VarG.getClass();
                nf2 nf2Var = (nf2) gb3.k.get(of2VarG);
                iterableO = nf2Var == null ? ml6.O(if4VarJ) : hl0.T(new if4[]{if4VarJ, e22Var.j(nf2Var)});
            }
            if (iterableO instanceof List) {
                List list3 = (List) iterableO;
                if (list3.isEmpty()) {
                    obj = null;
                } else {
                    obj = list3.get(list3.size() - 1);
                }
            } else {
                Iterator it2 = iterableO.iterator();
                if (it2.hasNext()) {
                    Object next = it2.next();
                    while (it2.hasNext()) {
                        next = it2.next();
                    }
                    obj = next;
                } else {
                    obj = null;
                }
            }
            if4 if4Var2 = (if4) obj;
            if (if4Var2 != null) {
                int i = as6.z;
                ArrayList arrayList = new ArrayList(il0.j0(iterableO, 10));
                Iterator it3 = iterableO.iterator();
                while (it3.hasNext()) {
                    arrayList.add(af1.g((if4) it3.next()));
                }
                as6 as6Var = new as6(0);
                as6Var.addAll(arrayList);
                String str2 = gb3.a;
                boolean zContainsKey = gb3.j.containsKey(ye1.g(if4Var));
                nf2 nf2VarG2 = af1.g(bp3VarA);
                t4 t4Var = new t4(bp3VarA, if4Var2, 14, false);
                dw3 dw3Var = this.B;
                dw3Var.getClass();
                Object objInvoke = dw3Var.invoke(new ew3(nf2VarG2, t4Var));
                if (objInvoke == null) {
                    dw3.d(3);
                    throw null;
                }
                ja4 ja4VarD0 = ((if4) objInvoke).d0();
                ja4VarD0.getClass();
                Collection collectionA = ja4VarD0.a(vi4Var, qo4Var);
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : collectionA) {
                    wp6 wp6Var2 = (wp6) obj2;
                    if (wp6Var2.k() == 1 && wp6Var2.getVisibility().a.z && !gn3.D(wp6Var2)) {
                        Collection collectionI = wp6Var2.i();
                        if (!collectionI.isEmpty()) {
                            Iterator it4 = collectionI.iterator();
                            while (true) {
                                if (it4.hasNext()) {
                                    f51 f51VarH = ((tk2) it4.next()).h();
                                    f51VarH.getClass();
                                    if (as6Var.contains(af1.g(f51VarH))) {
                                    }
                                }
                            }
                        }
                        f51 f51VarH2 = wp6Var2.h();
                        f51VarH2.getClass();
                        if4 if4Var3 = (if4) f51VarH2;
                        String strL = zj4.l(wp6Var2, 3);
                        LinkedHashSet linkedHashSet = rf3.e;
                        String str3 = gb3.a;
                        uh0 uh0VarG = gb3.g(af1.g(if4Var3).a);
                        if (linkedHashSet.contains((uh0VarG != null ? tf3.e(uh0VarG) : vl8.d(if4Var3, lp1.J)) + '.' + strL) ^ zContainsKey) {
                            zBooleanValue = true;
                        } else {
                            Boolean boolX = hj7.x(hl0.S(wp6Var2), uo4.E, new c72(11, this));
                            boolX.getClass();
                            zBooleanValue = boolX.booleanValue();
                        }
                        if (!zBooleanValue) {
                            arrayList2.add(obj2);
                        }
                    }
                }
                list = arrayList2;
            }
        }
        ArrayList arrayList3 = new ArrayList();
        for (wp6 wp6Var3 : list) {
            f51 f51VarH3 = wp6Var3.h();
            f51VarH3.getClass();
            tk2 tk2VarD = wp6Var3.d(new ji7(q58.C((if4) f51VarH3, if4Var)));
            tk2VarD.getClass();
            sk2 sk2VarL1 = ((wp6) tk2VarD).l0();
            sk2VarL1.K(if4Var);
            sk2VarL1.i(if4Var.N());
            sk2VarL1.m();
            f51 f51VarH4 = wp6Var3.h();
            f51VarH4.getClass();
            Object objL = hj7.l(hl0.S((if4) f51VarH4), new z98(21, this), new d11(zj4.l(wp6Var3, 3), new yx5(), 2));
            objL.getClass();
            int iOrdinal = ((nf3) objL).ordinal();
            if (iOrdinal != 0) {
                if (iOrdinal != 1) {
                    if (iOrdinal == 2) {
                        vi4 name = wp6Var3.getName();
                        boolean zD = t73.d(name, pf3.a);
                        dw3 dw3Var2 = this.D;
                        if (zD) {
                            cdVar = (cd) dw3Var2.invoke(new Pair(wp6Var3.getName().b(), "first"));
                        } else {
                            if (!t73.d(name, pf3.b)) {
                                jf4.q(wp6Var3.getName(), "Unexpected name: ");
                                return null;
                            }
                            cdVar = (cd) dw3Var2.invoke(new Pair(wp6Var3.getName().b(), "last"));
                        }
                        sk2VarL1.r(cdVar);
                    } else if (iOrdinal != 3) {
                        if (iOrdinal != 4) {
                            c82.b();
                            return null;
                        }
                        wp6Var = null;
                    } else {
                        sk2VarL1.r((cd) qj8.n(this.C, wj3VarArr[2]));
                    }
                }
                tk2 tk2VarBuild2 = sk2VarL1.build();
                tk2VarBuild2.getClass();
                wp6Var = (wp6) tk2VarBuild2;
            } else if (if4Var.p() != ze4.y || if4Var.q() == wh0.z) {
                sk2VarL1.q();
                tk2 tk2VarBuild3 = sk2VarL1.build();
                tk2VarBuild3.getClass();
                wp6Var = (wp6) tk2VarBuild3;
            } else {
                wp6Var = null;
            }
            if (wp6Var != null) {
                arrayList3.add(wp6Var);
            }
        }
        return arrayList3;
    }
}
