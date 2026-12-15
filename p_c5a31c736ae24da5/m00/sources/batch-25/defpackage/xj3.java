package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.TreeMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class xj3 implements pj2 {
    public final /* synthetic */ int x;
    public final dk3 y;

    public /* synthetic */ xj3(dk3 dk3Var, int i) {
        this.x = i;
        this.y = dk3Var;
    }

    /* JADX WARN: Code duplicated, block: B:64:0x01a8 */
    /* JADX WARN: Code duplicated, block: B:66:0x01b2 */
    /* JADX WARN: Code duplicated, block: B:68:0x01b8 */
    /* JADX WARN: Code duplicated, block: B:71:0x01c5 */
    /* JADX WARN: Code duplicated, block: B:74:0x01d2 */
    /* JADX WARN: Code duplicated, block: B:76:0x01d8 */
    /* JADX WARN: Code duplicated, block: B:77:0x01e1 */
    /* JADX WARN: Code duplicated, block: B:79:0x01e9 */
    /* JADX WARN: Code duplicated, block: B:80:0x01f0 */
    public final Object invoke() {
        f51 f51VarH;
        Class<?> clsA;
        k32 k32VarY;
        int i = this.x;
        dk3 dk3Var = this.y;
        switch (i) {
            case 0:
                uh0 uh0Var = t76.a;
                rd5 rd5VarX = dk3Var.x();
                hi3 hi3Var = dk3Var.D;
                xq7 xq7VarB = t76.b(rd5VarX);
                if (!(xq7VarB instanceof ng3)) {
                    if (xq7VarB instanceof lg3) {
                        return ((lg3) xq7VarB).i;
                    }
                    if ((xq7VarB instanceof mg3) || (xq7VarB instanceof og3)) {
                        return null;
                    }
                    c82.b();
                    return null;
                }
                ng3 ng3Var = (ng3) xq7VarB;
                if5 if5Var = ng3Var.j;
                rd5 rd5Var = ng3Var.i;
                q02 q02Var = bh3.a;
                dg3 dg3VarB = bh3.b(if5Var, ng3Var.l, ng3Var.m, true);
                if (dg3VarB == null) {
                    return null;
                }
                if (rd5Var.k() != 2) {
                    f51 f51VarH2 = rd5Var.h();
                    if (f51VarH2 == null) {
                        q40.a(1);
                        throw null;
                    }
                    if (ye1.l(f51VarH2)) {
                        f51 f51VarH3 = f51VarH2.h();
                        if (ye1.m(f51VarH3, wh0.x) || ye1.m(f51VarH3, wh0.z)) {
                            if4 if4Var = (if4) f51VarH2;
                            LinkedHashSet linkedHashSet = um0.a;
                            if (ye1.l(if4Var)) {
                                LinkedHashSet linkedHashSet2 = um0.a;
                                uh0 uh0VarF = af1.f(if4Var);
                                if (!gl0.w0(linkedHashSet2, uh0VarF != null ? uh0VarF.e() : null)) {
                                    clsA = hi3Var.a().getEnclosingClass();
                                } else if (ye1.l(rd5Var.h())) {
                                    k32VarY = rd5Var.Y();
                                    if ((k32VarY == null && k32VarY.getAnnotations().p(ff3.a)) ? true : rd5Var.getAnnotations().p(ff3.a)) {
                                        clsA = hi3Var.a().getEnclosingClass();
                                    } else if (bh3.d(if5Var)) {
                                        clsA = hi3Var.a().getEnclosingClass();
                                    } else {
                                        f51VarH = rd5Var.h();
                                        if (f51VarH instanceof if4) {
                                            clsA = uq7.j((if4) f51VarH);
                                        } else {
                                            clsA = hi3Var.a();
                                        }
                                    }
                                } else if (bh3.d(if5Var)) {
                                    clsA = hi3Var.a().getEnclosingClass();
                                } else {
                                    f51VarH = rd5Var.h();
                                    if (f51VarH instanceof if4) {
                                        clsA = uq7.j((if4) f51VarH);
                                    } else {
                                        clsA = hi3Var.a();
                                    }
                                }
                            } else {
                                clsA = hi3Var.a().getEnclosingClass();
                            }
                        } else if (ye1.l(rd5Var.h())) {
                            k32VarY = rd5Var.Y();
                            if ((k32VarY == null && k32VarY.getAnnotations().p(ff3.a)) ? true : rd5Var.getAnnotations().p(ff3.a)) {
                                clsA = hi3Var.a().getEnclosingClass();
                            } else if (bh3.d(if5Var)) {
                                clsA = hi3Var.a().getEnclosingClass();
                            } else {
                                f51VarH = rd5Var.h();
                                if (f51VarH instanceof if4) {
                                    clsA = uq7.j((if4) f51VarH);
                                } else {
                                    clsA = hi3Var.a();
                                }
                            }
                        } else if (bh3.d(if5Var)) {
                            clsA = hi3Var.a().getEnclosingClass();
                        } else {
                            f51VarH = rd5Var.h();
                            if (f51VarH instanceof if4) {
                                clsA = uq7.j((if4) f51VarH);
                            } else {
                                clsA = hi3Var.a();
                            }
                        }
                    } else if (ye1.l(rd5Var.h())) {
                        k32VarY = rd5Var.Y();
                        if ((k32VarY == null && k32VarY.getAnnotations().p(ff3.a)) ? true : rd5Var.getAnnotations().p(ff3.a)) {
                            clsA = hi3Var.a().getEnclosingClass();
                        } else if (bh3.d(if5Var)) {
                            clsA = hi3Var.a().getEnclosingClass();
                        } else {
                            f51VarH = rd5Var.h();
                            if (f51VarH instanceof if4) {
                                clsA = uq7.j((if4) f51VarH);
                            } else {
                                clsA = hi3Var.a();
                            }
                        }
                    } else if (bh3.d(if5Var)) {
                        clsA = hi3Var.a().getEnclosingClass();
                    } else {
                        f51VarH = rd5Var.h();
                        if (f51VarH instanceof if4) {
                            clsA = uq7.j((if4) f51VarH);
                        } else {
                            clsA = hi3Var.a();
                        }
                    }
                } else if (bh3.d(if5Var)) {
                    clsA = hi3Var.a().getEnclosingClass();
                } else {
                    f51VarH = rd5Var.h();
                    if (f51VarH instanceof if4) {
                        clsA = uq7.j((if4) f51VarH);
                    } else {
                        clsA = hi3Var.a();
                    }
                }
                if (clsA == null) {
                    return null;
                }
                try {
                    return clsA.getDeclaredField(dg3VarB.e);
                } catch (NoSuchFieldException unused) {
                    return null;
                }
            default:
                hi3 hi3Var2 = dk3Var.D;
                String str = dk3Var.E;
                String str2 = dk3Var.F;
                hi3Var2.getClass();
                str.getClass();
                str2.getClass();
                n21 n21VarA = hi3.x.a(str2);
                if (n21VarA != null) {
                    String str3 = (String) ((g24) n21VarA.u()).get(1);
                    rd5 rd5VarR = hi3Var2.r(Integer.parseInt(str3));
                    if (rd5VarR != null) {
                        return rd5VarR;
                    }
                    StringBuilder sbN = bv0.n("Local property #", str3, " not found in ");
                    sbN.append(hi3Var2.a());
                    throw new rn3(sbN.toString());
                }
                Collection collectionU = hi3Var2.u(vi4.e(str));
                ArrayList arrayList = new ArrayList();
                for (Object obj : collectionU) {
                    if (t73.d(t76.b((rd5) obj).b(), str2)) {
                        arrayList.add(obj);
                    }
                }
                if (arrayList.isEmpty()) {
                    StringBuilder sbO = dr0.o("Property '", str, "' (JVM signature: ", str2, ") not resolved in ");
                    sbO.append(hi3Var2);
                    throw new rn3(sbO.toString());
                }
                if (arrayList.size() == 1) {
                    return (rd5) gl0.R0(arrayList);
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Object obj2 : arrayList) {
                    bf1 visibility = ((rd5) obj2).getVisibility();
                    Object arrayList2 = linkedHashMap.get(visibility);
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                        linkedHashMap.put(visibility, arrayList2);
                    }
                    ((List) arrayList2).add(obj2);
                }
                TreeMap treeMap = new TreeMap(new y94(10));
                treeMap.putAll(linkedHashMap);
                Collection collectionValues = treeMap.values();
                collectionValues.getClass();
                List list = (List) gl0.I0(collectionValues);
                if (list.size() == 1) {
                    return (rd5) gl0.B0(list);
                }
                String strH0 = gl0.H0(hi3Var2.u(vi4.e(str)), "\n", null, null, di3.y, 30);
                StringBuilder sbO2 = dr0.o("Property '", str, "' (JVM signature: ", str2, ") not resolved in ");
                sbO2.append(hi3Var2);
                sbO2.append(':');
                sbO2.append(strH0.length() == 0 ? " no members found" : "\n".concat(strH0));
                throw new rn3(sbO2.toString());
        }
    }
}
