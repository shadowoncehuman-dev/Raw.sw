package defpackage;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class o4 implements pj2 {
    public final /* synthetic */ int x;
    public final Object y;

    public /* synthetic */ o4(int i, Object obj) {
        this.x = i;
        this.y = obj;
    }

    /* JADX WARN: Code duplicated, block: B:242:0x0675 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v0, types: [ji7] */
    /* JADX WARN: Type inference failed for: r21v0, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r21v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r21v3, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.lang.Object, jh0, ko8, vk2] */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v3, types: [ji7] */
    /* JADX WARN: Type inference failed for: r8v39 */
    public final Object invoke() throws IllegalAccessException {
        jh0 jh0VarZ1;
        List list;
        Iterator it;
        vk2 vk2Var;
        vk2 vk2Var2;
        int iHashCode;
        Collection collection;
        zs1 zs1Var;
        tn3 tn3Var;
        xk xkVarA;
        int i = this.x;
        dr1 dr1Var = dr1.x;
        er1 er1Var = er1.x;
        int i2 = 10;
        int iHashCode2 = 0;
        vk2 vk2Var3 = null;
        Object obj = this.y;
        switch (i) {
            case 0:
                bg1 bg1Var = (bg1) obj;
                if4 if4VarJ1 = bg1Var.j1();
                if (if4VarJ1 == null) {
                    return dr1Var;
                }
                Collection collectionJ = if4VarJ1.j();
                collectionJ.getClass();
                ArrayList arrayList = new ArrayList();
                Iterator it2 = collectionJ.iterator();
                while (it2.hasNext()) {
                    ?? r3 = (jh0) it2.next();
                    kl4 kl4Var = wg7.e0;
                    iw3 iw3Var = bg1Var.C;
                    r3.getClass();
                    kl4Var.getClass();
                    bd bdVar = pr2.y;
                    iw3Var.getClass();
                    ?? D = bg1Var.j1() == null ? vk2Var3 : ji7.d(bg1Var.k1());
                    if (D == 0 || (jh0VarZ1 = r3.z1(D)) == null) {
                        it = it2;
                        vk2Var2 = vk2Var3;
                        vk2Var = vk2Var2;
                    } else {
                        cd annotations = r3.getAnnotations();
                        int iK = r3.k();
                        if (iK == 0) {
                            throw vk2Var3;
                        }
                        dt6 dt6VarE = bg1Var.e();
                        dt6VarE.getClass();
                        ?? r16 = D;
                        wg7 wg7Var = new wg7(iw3Var, bg1Var, jh0VarZ1, null, annotations, iK, dt6VarE);
                        List listK = r3.K();
                        if (listK == null) {
                            ?? r21 = vk2Var3;
                            vk2.u0(28);
                            throw r21;
                        }
                        ArrayList arrayListN1 = vk2.n1(wg7Var, listK, r16, false, false, null);
                        if (arrayListN1 == null) {
                            it = it2;
                            vk2Var2 = vk2Var3;
                            vk2Var = vk2Var2;
                        } else {
                            bq6 bq6VarW = pb6.W(f66.v(((vk2) jh0VarZ1).E.d0()), bg1Var.Z());
                            so3 so3Var = ((vk2) r3).H;
                            fs7 fs7Var = fs7.z;
                            so3 so3VarZ = so3Var != null ? hl0.z(wg7Var, r16.f(so3Var.getType(), fs7Var), bdVar) : vk2Var3;
                            if4 if4VarJ2 = bg1Var.j1();
                            if (if4VarJ2 != null) {
                                List listA0 = r3.a0();
                                listA0.getClass();
                                ArrayList arrayList2 = new ArrayList(il0.j0(listA0, i2));
                                int i3 = iHashCode2;
                                for (Object obj2 : listA0) {
                                    int i4 = i3 + 1;
                                    if (i3 < 0) {
                                        ?? r22 = vk2Var3;
                                        hl0.c0();
                                        throw r22;
                                    }
                                    so3 so3Var2 = (so3) obj2;
                                    vn3 vn3VarF = r16.f(so3Var2.getType(), fs7Var);
                                    dw5 dw5VarJ1 = so3Var2.j1();
                                    dw5VarJ1.getClass();
                                    Iterator it3 = it2;
                                    kt0 kt0Var = new kt0(if4VarJ2, vn3VarF, ((kt0) dw5VarJ1).h1());
                                    wz5 wz5Var = xi4.a;
                                    arrayList2.add(new so3(if4VarJ2, kt0Var, bdVar, vi4.e(xi4.b + '_' + i3)));
                                    it2 = it3;
                                    i3 = i4;
                                    vk2Var3 = vk2Var3;
                                }
                                list = arrayList2;
                            } else {
                                list = dr1Var;
                            }
                            it = it2;
                            vk2Var = vk2Var3;
                            vk2Var2 = wg7Var;
                            vk2Var2.o1(so3VarZ, null, list, bg1Var.p0(), arrayListN1, bq6VarW, ze4.y, bg1Var.D);
                        }
                    }
                    if (vk2Var2 != null) {
                        arrayList.add(vk2Var2);
                    }
                    it2 = it;
                    vk2Var3 = vk2Var;
                    i2 = 10;
                    iHashCode2 = 0;
                }
                return arrayList;
            case 1:
                return new q4(((r4) obj).e());
            case 2:
                StringBuilder sb = new StringBuilder("Scope for type parameter ");
                t4 t4Var = (t4) obj;
                sb.append(((vi4) t4Var.y).b());
                return a51.e(sb.toString(), ((v4) t4Var.z).getUpperBounds());
            case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                for (Map.Entry entry : ((Map) obj).entrySet()) {
                    String str = (String) entry.getKey();
                    Object value = entry.getValue();
                    if (value instanceof boolean[]) {
                        iHashCode = Arrays.hashCode((boolean[]) value);
                    } else if (value instanceof char[]) {
                        iHashCode = Arrays.hashCode((char[]) value);
                    } else if (value instanceof byte[]) {
                        iHashCode = Arrays.hashCode((byte[]) value);
                    } else if (value instanceof short[]) {
                        iHashCode = Arrays.hashCode((short[]) value);
                    } else if (value instanceof int[]) {
                        iHashCode = Arrays.hashCode((int[]) value);
                    } else if (value instanceof float[]) {
                        iHashCode = Arrays.hashCode((float[]) value);
                    } else if (value instanceof long[]) {
                        iHashCode = Arrays.hashCode((long[]) value);
                    } else if (value instanceof double[]) {
                        iHashCode = Arrays.hashCode((double[]) value);
                    } else {
                        iHashCode = value instanceof Object[] ? Arrays.hashCode((Object[]) value) : value.hashCode();
                    }
                    iHashCode2 += iHashCode ^ (str.hashCode() * 127);
                }
                return Integer.valueOf(iHashCode2);
            case 4:
                u60 u60Var = (u60) obj;
                return u60Var.a.j(u60Var.b).Z();
            case 5:
                vn3 vn3VarB = ((ei7) obj).b();
                vn3VarB.getClass();
                return vn3VarB;
            case 6:
                return ((Map.Entry) obj).getValue();
            case 7:
                ve1 ve1Var = ((se1) obj).a;
                ve1 ve1Var2 = new ve1();
                a3 a3VarP = ua1.p(ve1.class.getDeclaredFields());
                while (a3VarP.hasNext()) {
                    Field field = (Field) a3VarP.next();
                    if ((field.getModifiers() & 8) == 0) {
                        field.setAccessible(true);
                        Object obj3 = field.get(ve1Var);
                        bv4 bv4Var = obj3 instanceof bv4 ? (bv4) obj3 : null;
                        if (bv4Var != null) {
                            String name = field.getName();
                            name.getClass();
                            u17.h0(name, "is", false);
                            nh3 nh3VarB = iz5.a.b(ve1.class);
                            field.getName();
                            String name2 = field.getName();
                            name2.getClass();
                            if (name2.length() > 0) {
                                Character.toUpperCase(name2.charAt(0));
                                name2.substring(1);
                            }
                            Object obj4 = hb0.NO_RECEIVER;
                            ((fh0) nh3VarB).a();
                            field.set(ve1Var2, new p30(bv4Var.a, ve1Var2));
                        }
                    }
                }
                se1 se1Var = se1.c;
                ve1Var2.e(ml6.G(ve1Var2.k(), hl0.T(new nf2[]{uy6.p, uy6.q})));
                ve1Var2.a = true;
                return new se1(ve1Var2);
            case 8:
                HashSet hashSet = new HashSet();
                nf1 nf1Var = (nf1) ((fk6) obj).A;
                mf1 mf1Var = nf1Var.K;
                yh yhVar = nf1Var.I;
                ke5 ke5Var = nf1Var.B;
                Iterator it4 = mf1Var.i().iterator();
                while (it4.hasNext()) {
                    for (f51 f51Var : l70.n(((vn3) it4.next()).I(), null, 3)) {
                        if ((f51Var instanceof wp6) || (f51Var instanceof rd5)) {
                            hashSet.add(((fb0) f51Var).getName());
                        }
                    }
                }
                List list2 = ke5Var.N;
                list2.getClass();
                Iterator it5 = list2.iterator();
                while (it5.hasNext()) {
                    hashSet.add(yh7.u((wi4) yhVar.b, ((af5) it5.next()).C));
                }
                List list3 = ke5Var.O;
                list3.getClass();
                Iterator it6 = list3.iterator();
                while (it6.hasNext()) {
                    hashSet.add(yh7.u((wi4) yhVar.b, ((if5) it6.next()).C));
                }
                return ml6.G(hashSet, hashSet);
            case 9:
                xf1 xf1Var = (xf1) obj;
                Set setN = xf1Var.n();
                if (setN == null) {
                    return null;
                }
                return ml6.G(ml6.G(xf1Var.m(), xf1Var.c.c.keySet()), setN);
            case 10:
                Set setKeySet = ((LinkedHashMap) ((f70) obj).G.A).keySet();
                ArrayList arrayList3 = new ArrayList();
                for (Object obj5 : setKeySet) {
                    uh0 uh0Var = (uh0) obj5;
                    if (!uh0Var.g() && !sh0.c.contains(uh0Var)) {
                        arrayList3.add(obj5);
                    }
                }
                ArrayList arrayList4 = new ArrayList(il0.j0(arrayList3, 10));
                Iterator it7 = arrayList3.iterator();
                while (it7.hasNext()) {
                    arrayList4.add(((uh0) it7.next()).f());
                }
                return arrayList4;
            case 11:
                cg1 cg1Var = (cg1) obj;
                yh yhVar2 = cg1Var.I;
                return gl0.b1(((kc) ((df1) yhVar2.a).e).i(cg1Var.J, (wi4) yhVar2.b));
            case 12:
                vs1 vs1Var = (vs1) obj;
                HashSet hashSet2 = new HashSet();
                for (vi4 vi4Var : (Set) vs1Var.e.F.invoke()) {
                    qo4 qo4Var = qo4.C;
                    hashSet2.addAll(vs1Var.a(vi4Var, qo4Var));
                    hashSet2.addAll(vs1Var.f(vi4Var, qo4Var));
                }
                return hashSet2;
            case 13:
                return (List) obj;
            case 14:
                pn2 pn2Var = (pn2) obj;
                List listH = pn2Var.h();
                ArrayList arrayList5 = new ArrayList(3);
                g1 g1Var = pn2Var.b;
                Collection collectionB = g1Var.o().b();
                collectionB.getClass();
                ArrayList arrayList6 = new ArrayList();
                Iterator it8 = collectionB.iterator();
                while (it8.hasNext()) {
                    ml0.n0(arrayList6, l70.n(((vn3) it8.next()).I(), null, 3));
                }
                ArrayList arrayList7 = new ArrayList();
                for (Object obj6 : arrayList6) {
                    if (obj6 instanceof fb0) {
                        arrayList7.add(obj6);
                    }
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Object obj7 : arrayList7) {
                    vi4 name3 = ((fb0) obj7).getName();
                    Object arrayList8 = linkedHashMap.get(name3);
                    if (arrayList8 == null) {
                        arrayList8 = new ArrayList();
                        linkedHashMap.put(name3, arrayList8);
                    }
                    ((List) arrayList8).add(obj7);
                }
                for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                    Object key = entry2.getKey();
                    key.getClass();
                    vi4 vi4Var2 = (vi4) key;
                    List list4 = (List) entry2.getValue();
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    for (Object obj8 : list4) {
                        Boolean boolValueOf = Boolean.valueOf(((fb0) obj8) instanceof tk2);
                        Object arrayList9 = linkedHashMap2.get(boolValueOf);
                        if (arrayList9 == null) {
                            arrayList9 = new ArrayList();
                            linkedHashMap2.put(boolValueOf, arrayList9);
                        }
                        ((List) arrayList9).add(obj8);
                    }
                    for (Map.Entry entry3 : linkedHashMap2.entrySet()) {
                        boolean zBooleanValue = ((Boolean) entry3.getKey()).booleanValue();
                        List list5 = (List) entry3.getValue();
                        xy4 xy4Var = xy4.c;
                        if (zBooleanValue) {
                            ArrayList arrayList10 = new ArrayList();
                            for (Object obj9 : listH) {
                                if (t73.d(((g51) ((tk2) obj9)).getName(), vi4Var2)) {
                                    arrayList10.add(obj9);
                                }
                            }
                            collection = arrayList10;
                        } else {
                            collection = dr1Var;
                        }
                        xy4Var.h(vi4Var2, list5, collection, g1Var, new on2(arrayList5, pn2Var));
                    }
                }
                return gl0.N0(listH, vl8.c(arrayList5));
            case 15:
                l93 l93Var = (l93) obj;
                l93Var.a = new lx3(hl0.S(new k93(l93Var)));
                return Unit.INSTANCE;
            case 16:
                Map map = ba3.a;
                dy5 dy5Var = ((y93) ((va3) obj)).d;
                ry5 ry5Var = dy5Var instanceof ry5 ? (ry5) dy5Var : null;
                if (ry5Var == null || (tn3Var = (tn3) ba3.b.get(vi4.e(ry5Var.b.name()).b())) == null) {
                    zs1Var = null;
                } else {
                    nf2 nf2Var = uy6.v;
                    nf2Var.getClass();
                    zs1Var = new zs1(new uh0(nf2Var.b(), nf2Var.a.f()), vi4.e(tn3Var.name()));
                }
                Map mapR = zs1Var != null ? y14.R(new Pair(z93.c, zs1Var)) : null;
                return mapR == null ? er1Var : mapR;
            case 17:
                dy5 dy5Var2 = ((y93) ((ab3) obj)).d;
                if (dy5Var2 instanceof fy5) {
                    Map map2 = ba3.a;
                    xkVarA = ba3.a(((fy5) dy5Var2).a());
                } else if (dy5Var2 instanceof ry5) {
                    Map map3 = ba3.a;
                    xkVarA = ba3.a(hl0.S(dy5Var2));
                } else {
                    xkVarA = null;
                }
                Map mapR2 = xkVarA != null ? y14.R(new Pair(z93.b, xkVarA)) : null;
                return mapR2 == null ? er1Var : mapR2;
            case 18:
                ef3 ef3Var = (ef3) obj;
                ms3 ms3VarB = hl0.B();
                ms3VarB.add(ef3Var.a.x);
                d26 d26Var = ef3Var.b;
                if (d26Var != null) {
                    ms3VarB.add("under-migration:".concat(d26Var.x));
                }
                for (Map.Entry entry4 : ef3Var.c.entrySet()) {
                    ms3VarB.add("@" + entry4.getKey() + ':' + ((d26) entry4.getValue()).x);
                }
                return (String[]) hl0.i(ms3VarB).toArray(new String[0]);
            case 19:
                lf3 lf3Var = (lf3) obj;
                jf3 jf3Var = lf3Var.f;
                if (jf3Var == null) {
                    p70.g("JvmBuiltins instance has not been initialized properly");
                    return null;
                }
                kf3 kf3Var = (kf3) jf3Var.invoke();
                lf3Var.f = null;
                return kf3Var;
            case 20:
                ig3 ig3Var = (ig3) obj;
                hp3 hp3Var = ig3Var.c;
                Collection collectionValues = ((Map) qj8.n(hp3Var.G, hp3.K[0])).values();
                ArrayList arrayList11 = new ArrayList();
                Iterator it9 = collectionValues.iterator();
                while (it9.hasNext()) {
                    yf1 yf1VarA = ((ua3) ig3Var.b.x).d.a(hp3Var, (dz5) it9.next());
                    if (yf1VarA != null) {
                        arrayList11.add(yf1VarA);
                    }
                }
                return (ja4[]) vj8.u(arrayList11).toArray(new ja4[0]);
            case 21:
                return kf4.a(((hi3) obj).a());
            case 22:
                return new qi3((ri3) obj);
            case 23:
                return new ti3((ui3) obj);
            case 24:
                return new vi3((wi3) obj);
            case 25:
                List upperBounds = ((ik3) obj).x.getUpperBounds();
                upperBounds.getClass();
                ArrayList arrayList12 = new ArrayList(il0.j0(upperBounds, 10));
                Iterator it10 = upperBounds.iterator();
                while (it10.hasNext()) {
                    arrayList12.add(new hk3((vn3) it10.next(), null));
                }
                return arrayList12;
            case 26:
                return zj4.c(xj1.a.plus(a51.a()).plus(new jv0(((qf4) obj).c())));
            case 27:
                pj2 pj2Var = ((fo4) obj).b;
                if (pj2Var != null) {
                    return (List) pj2Var.invoke();
                }
                return null;
            case 28:
                ((fq4) obj).a.shutdownNow();
                return Unit.INSTANCE;
            default:
                return (ja4) ((zd6) obj).b.invoke(bo3.a);
        }
    }
}
