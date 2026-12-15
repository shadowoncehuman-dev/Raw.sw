package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class wc {
    public static final LinkedHashMap c;
    public final dk8 a;
    public final ConcurrentHashMap b = new ConcurrentHashMap();

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (vc vcVar : vc.values()) {
            String str = vcVar.x;
            if (linkedHashMap.get(str) == null) {
                linkedHashMap.put(str, vcVar);
            }
        }
        c = linkedHashMap;
    }

    public wc(dk8 dk8Var) {
        this.a = dk8Var;
    }

    public static ArrayList a(Object obj, boolean z) {
        rc rcVar = (rc) obj;
        rcVar.getClass();
        Map mapG = rcVar.g();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : mapG.entrySet()) {
            ml0.n0(arrayList, (!z || t73.d((vi4) entry.getKey(), gf3.b)) ? j((pq0) entry.getValue()) : dr1.x);
        }
        return arrayList;
    }

    public static Object c(Object obj, nf2 nf2Var) {
        for (Object obj2 : e(obj)) {
            if (t73.d(d(obj2), nf2Var)) {
                return obj2;
            }
        }
        return null;
    }

    public static nf2 d(Object obj) {
        rc rcVar = (rc) obj;
        rcVar.getClass();
        return rcVar.f();
    }

    public static Iterable e(Object obj) {
        cd annotations;
        rc rcVar = (rc) obj;
        rcVar.getClass();
        if4 if4VarD = af1.d(rcVar);
        return (if4VarD == null || (annotations = if4VarD.getAnnotations()) == null) ? dr1.x : annotations;
    }

    public static boolean f(Object obj, nf2 nf2Var) {
        Iterable iterableE = e(obj);
        if ((iterableE instanceof Collection) && ((Collection) iterableE).isEmpty()) {
            return false;
        }
        Iterator it = iterableE.iterator();
        while (it.hasNext()) {
            if (t73.d(d(it.next()), nf2Var)) {
                return true;
            }
        }
        return false;
    }

    public static List j(pq0 pq0Var) {
        if (!(pq0Var instanceof xk)) {
            return pq0Var instanceof zs1 ? hl0.S(((zs1) pq0Var).c.c()) : dr1.x;
        }
        Iterable iterable = (Iterable) ((pq0) ((xk) pq0Var)).a;
        ArrayList arrayList = new ArrayList();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            ml0.n0(arrayList, j((pq0) it.next()));
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:106:0x0194 */
    /* JADX WARN: Code duplicated, block: B:108:0x0198 */
    /* JADX WARN: Code duplicated, block: B:10:0x002a */
    /* JADX WARN: Code duplicated, block: B:36:0x008d */
    /* JADX WARN: Code duplicated, block: B:74:0x0134 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v6, types: [yq4] */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r9v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v8 */
    public final mb3 b(mb3 mb3Var, cd cdVar) {
        ha3 ha3Var;
        d26 d26VarH;
        ha3 ha3Var2;
        Object objC;
        Object next;
        Pair pair;
        boolean z;
        boolean z2;
        boolean z3;
        ?? ha3Var3;
        int i;
        zq4 zq4VarA;
        ?? r9;
        cdVar.getClass();
        dk8 dk8Var = this.a;
        boolean z4 = dk8Var.y;
        if (!z4) {
            ArrayList<ha3> arrayList = new ArrayList();
            for (Object obj : cdVar) {
                d26 d26Var = d26.y;
                d26 d26Var2 = d26.z;
                if (z4 || (ha3Var = (ha3) ia3.d.get(d(obj))) == null) {
                    ha3Var2 = null;
                } else {
                    nf2 nf2VarD = d(obj);
                    if (nf2VarD == null || !ia3.c.containsKey(nf2VarD)) {
                        d26VarH = h(obj);
                        if (d26VarH == null) {
                            d26VarH = ((ef3) dk8Var.z).a;
                        }
                    } else {
                        d26VarH = (d26) ((c1) dk8Var.A).invoke(nf2VarD);
                    }
                    if (d26VarH == d26Var) {
                        d26VarH = null;
                    }
                    if (d26VarH == null) {
                        ha3Var2 = null;
                    } else {
                        zq4 zq4VarA2 = zq4.a(ha3Var.a, null, d26VarH == d26Var2, 1);
                        Collection collection = ha3Var.b;
                        boolean z5 = ha3Var.c;
                        collection.getClass();
                        ha3Var2 = new ha3(zq4VarA2, collection, z5);
                    }
                }
                if (ha3Var2 != null) {
                    z = z4;
                    ha3Var3 = ha3Var2;
                } else {
                    if (((ef3) dk8Var.z).d || (objC = c(obj, hf3.f)) == null) {
                        z = z4;
                        pair = null;
                    } else {
                        Iterator it = e(obj).iterator();
                        do {
                            if (!it.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it.next();
                        } while (i(next) == null);
                        if (next == null) {
                            z = z4;
                            pair = null;
                        } else {
                            ArrayList arrayListA = a(objC, true);
                            LinkedHashSet linkedHashSet = new LinkedHashSet();
                            Iterator it2 = arrayListA.iterator();
                            while (it2.hasNext()) {
                                vc vcVar = (vc) c.get((String) it2.next());
                                if (vcVar != null) {
                                    linkedHashSet.add(vcVar);
                                }
                            }
                            if (linkedHashSet.contains(vc.TYPE_USE)) {
                                Set setZ0 = zk.z0(vc.values());
                                LinkedHashSet linkedHashSet2 = new LinkedHashSet(y14.Q(setZ0.size()));
                                boolean z6 = false;
                                for (Object obj2 : setZ0) {
                                    boolean z7 = z4;
                                    if (z6 || !t73.d(obj2, vc.TYPE_PARAMETER_BOUNDS)) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                        z6 = true;
                                    }
                                    if (z2) {
                                        linkedHashSet2.add(obj2);
                                    }
                                    z4 = z7;
                                }
                                z = z4;
                                linkedHashSet = ml6.G(linkedHashSet2, linkedHashSet);
                            } else {
                                z = z4;
                            }
                            pair = new Pair(next, linkedHashSet);
                        }
                    }
                    if (pair == null) {
                        ha3Var3 = 0;
                    } else {
                        Object obj3 = pair.x;
                        Set set = (Set) pair.y;
                        d26 d26VarH2 = h(obj);
                        if (d26VarH2 == null && (d26VarH2 = h(obj3)) == null) {
                            d26VarH2 = ((ef3) dk8Var.z).a;
                        }
                        if (d26VarH2 == d26Var) {
                            ha3Var3 = 0;
                        } else {
                            obj3.getClass();
                            zq4 zq4VarG = g(obj3, false);
                            if (zq4VarG != null) {
                                zq4VarA = zq4VarG;
                            } else {
                                Object objI = i(obj3);
                                if (objI != null) {
                                    d26 d26VarH3 = h(obj3);
                                    if (d26VarH3 == null) {
                                        d26VarH3 = ((ef3) dk8Var.z).a;
                                    }
                                    if (d26VarH3 != d26Var) {
                                        z3 = false;
                                        z3 = false;
                                        zq4 zq4VarG2 = g(objI, false);
                                        if (zq4VarG2 != null) {
                                            ha3Var3 = 0;
                                            i = 1;
                                            zq4VarA = zq4.a(zq4VarG2, null, d26VarH3 == d26Var2, 1);
                                        } else {
                                            ha3Var3 = 0;
                                            i = 1;
                                            zq4VarA = null;
                                        }
                                    }
                                    if (zq4VarA != null) {
                                        r9 = z3;
                                        if (d26VarH2 == d26Var2) {
                                            r9 = i;
                                        }
                                        ha3Var3 = new ha3(zq4.a(zq4VarA, ha3Var3, r9, i), set);
                                    }
                                }
                                zq4VarA = null;
                            }
                            z3 = false;
                            ha3Var3 = 0;
                            i = 1;
                            if (zq4VarA != null) {
                                r9 = z3;
                                if (d26VarH2 == d26Var2) {
                                    r9 = i;
                                }
                                ha3Var3 = new ha3(zq4.a(zq4VarA, ha3Var3, r9, i), set);
                            }
                        }
                    }
                }
                if (ha3Var3 != 0) {
                    arrayList.add(ha3Var3);
                }
                z4 = z;
            }
            if (!arrayList.isEmpty()) {
                EnumMap enumMap = new EnumMap(vc.class);
                for (ha3 ha3Var4 : arrayList) {
                    for (vc vcVar2 : ha3Var4.b) {
                        enumMap.containsKey(vcVar2);
                        enumMap.put(vcVar2, ha3Var4);
                    }
                }
                EnumMap enumMap2 = mb3Var != null ? new EnumMap(mb3Var.a) : new EnumMap(vc.class);
                boolean z8 = false;
                for (Map.Entry entry : enumMap.entrySet()) {
                    vc vcVar3 = (vc) entry.getKey();
                    ha3 ha3Var5 = (ha3) entry.getValue();
                    if (ha3Var5 != null) {
                        enumMap2.put(vcVar3, ha3Var5);
                        z8 = true;
                    }
                }
                if (z8) {
                    return new mb3(enumMap2);
                }
            }
        }
        return mb3Var;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0063, code lost:
    
        if (r8.equals("ALWAYS") != false) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x006c, code lost:
    
        if (r8.equals("UNKNOWN") == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0075, code lost:
    
        if (r8.equals("NEVER") == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x007e, code lost:
    
        if (r8.equals("MAYBE") == false) goto L43;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final defpackage.zq4 g(java.lang.Object r8, boolean r9) {
        /*
            r7 = this;
            nf2 r0 = d(r8)
            r1 = 0
            if (r0 != 0) goto L9
            goto L8f
        L9:
            dk8 r7 = r7.a
            java.lang.Object r7 = r7.A
            c1 r7 = (c1) r7
            java.lang.Object r7 = r7.invoke(r0)
            d26 r7 = (d26) r7
            r7.getClass()
            d26 r2 = d26.y
            if (r7 != r2) goto L1d
            return r1
        L1d:
            java.util.Set r2 = hf3.k
            boolean r2 = r2.contains(r0)
            yq4 r3 = defpackage.yq4.z
            r4 = 0
            if (r2 == 0) goto L29
            goto L81
        L29:
            java.util.Set r2 = hf3.l
            boolean r2 = r2.contains(r0)
            yq4 r5 = defpackage.yq4.y
            if (r2 == 0) goto L35
        L33:
            r3 = r5
            goto L81
        L35:
            java.util.Set r2 = hf3.m
            boolean r2 = r2.contains(r0)
            yq4 r6 = defpackage.yq4.x
            if (r2 == 0) goto L41
        L3f:
            r3 = r6
            goto L81
        L41:
            nf2 r2 = hf3.g
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L8f
            java.util.ArrayList r8 = a(r8, r4)
            java.lang.Object r8 = gl0.C0(r8)
            java.lang.String r8 = (java.lang.String) r8
            if (r8 == 0) goto L81
            int r0 = r8.hashCode()
            switch(r0) {
                case 73135176: goto L78;
                case 74175084: goto L6f;
                case 433141802: goto L66;
                case 1933739535: goto L5d;
                default: goto L5c;
            }
        L5c:
            goto L8f
        L5d:
            java.lang.String r0 = "ALWAYS"
            boolean r8 = r8.equals(r0)
            if (r8 == 0) goto L8f
            goto L81
        L66:
            java.lang.String r0 = "UNKNOWN"
            boolean r8 = r8.equals(r0)
            if (r8 != 0) goto L3f
            goto L8f
        L6f:
            java.lang.String r0 = "NEVER"
            boolean r8 = r8.equals(r0)
            if (r8 != 0) goto L33
            goto L8f
        L78:
            java.lang.String r0 = "MAYBE"
            boolean r8 = r8.equals(r0)
            if (r8 != 0) goto L33
            goto L8f
        L81:
            zq4 r8 = new zq4
            d26 r0 = d26.z
            if (r7 != r0) goto L88
            goto L8a
        L88:
            if (r9 == 0) goto L8b
        L8a:
            r4 = 1
        L8b:
            r8.<init>(r3, r4)
            return r8
        L8f:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wc.g(java.lang.Object, boolean):zq4");
    }

    public final d26 h(Object obj) {
        String str;
        ef3 ef3Var = (ef3) this.a.z;
        d26 d26Var = (d26) ef3Var.c.get(d(obj));
        if (d26Var != null) {
            return d26Var;
        }
        Object objC = c(obj, hf3.p);
        if (objC == null || (str = (String) gl0.C0(a(objC, false))) == null) {
            return null;
        }
        d26 d26Var2 = ef3Var.b;
        if (d26Var2 != null) {
            return d26Var2;
        }
        int iHashCode = str.hashCode();
        if (iHashCode == -2137067054) {
            if (str.equals("IGNORE")) {
                return d26.y;
            }
            return null;
        }
        if (iHashCode == -1838656823) {
            if (str.equals("STRICT")) {
                return d26.A;
            }
            return null;
        }
        if (iHashCode == 2656902 && str.equals("WARN")) {
            return d26.z;
        }
        return null;
    }

    public final Object i(Object obj) {
        Object objI;
        obj.getClass();
        if (!((ef3) this.a.z).d) {
            if (gl0.w0(hf3.j, d(obj)) || f(obj, hf3.d)) {
                return obj;
            }
            if (f(obj, hf3.e)) {
                if4 if4VarD = af1.d((rc) obj);
                if4VarD.getClass();
                ConcurrentHashMap concurrentHashMap = this.b;
                Object obj2 = concurrentHashMap.get(if4VarD);
                if (obj2 != null) {
                    return obj2;
                }
                Iterator it = e(obj).iterator();
                do {
                    if (!it.hasNext()) {
                        objI = null;
                        break;
                    }
                    objI = i(it.next());
                } while (objI == null);
                if (objI != null) {
                    Object objPutIfAbsent = concurrentHashMap.putIfAbsent(if4VarD, objI);
                    return objPutIfAbsent == null ? objI : objPutIfAbsent;
                }
            }
        }
        return null;
    }
}
