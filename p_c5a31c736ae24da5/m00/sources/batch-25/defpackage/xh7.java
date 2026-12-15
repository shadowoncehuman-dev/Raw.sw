package defpackage;

import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class xh7 {
    public static final xh7 a = new xh7();

    public static ArrayList a(AbstractCollection abstractCollection, Function2 function2) {
        ArrayList<bq6> arrayList = new ArrayList(abstractCollection);
        Iterator it = arrayList.iterator();
        it.getClass();
        while (it.hasNext()) {
            bq6 bq6Var = (bq6) it.next();
            if (!arrayList.isEmpty()) {
                for (bq6 bq6Var2 : arrayList) {
                    if (bq6Var2 != bq6Var) {
                        bq6Var2.getClass();
                        bq6Var.getClass();
                        if (((Boolean) function2.invoke(bq6Var2, bq6Var)).booleanValue()) {
                            it.remove();
                            break;
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11, types: [zg7] */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v9, types: [java.lang.Object, zg7] */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v16, types: [bq6] */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [bq6, java.lang.Object, vn3] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r7v8, types: [java.util.Set] */
    public final bq6 b(ArrayList arrayList) {
        bq6 bq6VarE;
        arrayList.size();
        ArrayList<bq6> arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            bq6 bq6Var = (bq6) it.next();
            if (bq6Var.L() instanceof o73) {
                Collection<vn3> collectionB = bq6Var.L().b();
                collectionB.getClass();
                ArrayList arrayList3 = new ArrayList(il0.j0(collectionB, 10));
                for (vn3 vn3Var : collectionB) {
                    vn3Var.getClass();
                    bq6 bq6VarE2 = f66.E(vn3Var);
                    if (bq6Var.N()) {
                        bq6VarE2 = bq6VarE2.o0(true);
                    }
                    arrayList3.add(bq6VarE2);
                }
                arrayList2.addAll(arrayList3);
            } else {
                arrayList2.add(bq6Var);
            }
        }
        Iterator it2 = arrayList2.iterator();
        wh7 wh7VarA = wh7.x;
        while (it2.hasNext()) {
            wh7VarA = wh7VarA.a((ln7) it2.next());
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (bq6 bq6VarO0 : arrayList2) {
            if (wh7VarA == wh7.A) {
                if (bq6VarO0 instanceof eo4) {
                    eo4 eo4Var = (eo4) bq6VarO0;
                    bq6VarO0 = new eo4(eo4Var.y, eo4Var.z, eo4Var.A, eo4Var.B, eo4Var.C, true);
                }
                bq6VarO0.getClass();
                bq6 bq6VarQ = pr2.q(bq6VarO0, false);
                bq6VarO0 = (bq6VarQ == null && (bq6VarQ = pb6.J(bq6VarO0)) == null) ? bq6VarO0.o0(false) : bq6VarQ;
            }
            linkedHashSet.add(bq6VarO0);
        }
        ArrayList arrayList4 = new ArrayList(il0.j0(arrayList, 10));
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            arrayList4.add(((bq6) it3.next()).J());
        }
        Iterator it4 = arrayList4.iterator();
        bq6 bq6Var2 = null;
        if (!it4.hasNext()) {
            c82.r("Empty collection can't be reduced.");
            return null;
        }
        ?? next = it4.next();
        while (it4.hasNext()) {
            zg7 zg7Var = (zg7) it4.next();
            next = (zg7) next;
            next.getClass();
            b57 b57Var = zg7.y;
            zg7Var.getClass();
            if (!next.isEmpty() || !zg7Var.isEmpty()) {
                ArrayList arrayList5 = new ArrayList();
                Collection collectionValues = ((ConcurrentHashMap) b57Var.x).values();
                collectionValues.getClass();
                Iterator it5 = collectionValues.iterator();
                while (it5.hasNext()) {
                    int iIntValue = ((Number) it5.next()).intValue();
                    fd fdVar = (fd) next.x.get(iIntValue);
                    fd fdVar2 = (fd) zg7Var.x.get(iIntValue);
                    if (fdVar != null) {
                        if (!t73.d(fdVar2, fdVar)) {
                            fdVar = null;
                        }
                        fdVar2 = fdVar;
                    } else if (fdVar2 == null || !t73.d(fdVar, fdVar2)) {
                        fdVar2 = null;
                    }
                    if (fdVar2 != null) {
                        arrayList5.add(fdVar2);
                    }
                }
                next = b57.v(arrayList5);
            }
        }
        zg7 zg7Var2 = (zg7) next;
        if (linkedHashSet.size() == 1) {
            bq6VarE = (bq6) gl0.Q0(linkedHashSet);
        } else {
            ArrayList arrayListA = a(linkedHashSet, new x73(2, this, xh7.class, "isStrictSupertype", "isStrictSupertype(Lorg/jetbrains/kotlin/types/KotlinType;Lorg/jetbrains/kotlin/types/KotlinType;)Z", 0, 4));
            arrayListA.isEmpty();
            if (!arrayListA.isEmpty()) {
                Iterator it6 = arrayListA.iterator();
                if (!it6.hasNext()) {
                    c82.r("Empty collection can't be reduced.");
                    return null;
                }
                ?? next2 = it6.next();
                while (it6.hasNext()) {
                    bq6 bq6Var3 = (bq6) it6.next();
                    next2 = (bq6) next2;
                    if (next2 != 0 && bq6Var3 != null) {
                        eh7 eh7VarL = next2.L();
                        eh7 eh7VarL2 = bq6Var3.L();
                        boolean z = eh7VarL instanceof q63;
                        if (z && (eh7VarL2 instanceof q63)) {
                            Set set = ((q63) eh7VarL).a;
                            Set set2 = ((q63) eh7VarL2).a;
                            set.getClass();
                            set2.getClass();
                            Set setE1 = gl0.e1(set);
                            ml0.n0(setE1, set2);
                            q63 q63Var = new q63(setE1);
                            zg7.y.getClass();
                            zg7 zg7Var3 = zg7.z;
                            zg7Var3.getClass();
                            next2 = l70.H(au1.a(vt1.INTEGER_LITERAL_TYPE_SCOPE, true, new String[]{"unknown integer literal type"}), zg7Var3, q63Var, dr1.x, false);
                        } else if (z) {
                            if (((q63) eh7VarL).a.contains(bq6Var3)) {
                                next2 = bq6Var3;
                            }
                        } else if (!(eh7VarL2 instanceof q63) || !((q63) eh7VarL2).a.contains(next2)) {
                        }
                    }
                    next2 = 0;
                }
                bq6Var2 = (bq6) next2;
            }
            if (bq6Var2 != null) {
                bq6VarE = bq6Var2;
            } else {
                jo4.b.getClass();
                ArrayList arrayListA2 = a(arrayListA, new x73(2, io4.b, ko4.class, "equalTypes", "equalTypes(Lorg/jetbrains/kotlin/types/KotlinType;Lorg/jetbrains/kotlin/types/KotlinType;)Z", 0, 5));
                arrayListA2.isEmpty();
                bq6VarE = arrayListA2.size() < 2 ? (bq6) gl0.Q0(arrayListA2) : new o73(linkedHashSet).e();
            }
        }
        return bq6VarE.q0(zg7Var2);
    }
}
