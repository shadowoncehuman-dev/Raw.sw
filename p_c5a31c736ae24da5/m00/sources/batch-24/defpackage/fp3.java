package defpackage;

import io.github.expo.kolibri.binary.BinaryTag;
import java.lang.annotation.Annotation;
import java.util.AbstractCollection;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class fp3 extends rp3 {
    public static final /* synthetic */ int v = 0;
    public final if4 n;
    public final my5 o;
    public final boolean p;
    public final gw3 q;
    public final gw3 r;
    public final gw3 s;
    public final gw3 t;
    public final t52 u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fp3(fk6 fk6Var, if4 if4Var, my5 my5Var, boolean z, fp3 fp3Var) {
        super(fk6Var, fp3Var);
        fk6Var.getClass();
        my5Var.getClass();
        this.n = if4Var;
        this.o = my5Var;
        this.p = z;
        iw3 iw3Var = ((ua3) fk6Var.x).a;
        cp3 cp3Var = new cp3(this, fk6Var);
        iw3Var.getClass();
        this.q = new gw3(iw3Var, cp3Var);
        dp3 dp3Var = new dp3(this, 0);
        iw3Var.getClass();
        this.r = new gw3(iw3Var, dp3Var);
        cp3 cp3Var2 = new cp3(fk6Var, this);
        iw3Var.getClass();
        this.s = new gw3(iw3Var, cp3Var2);
        dp3 dp3Var2 = new dp3(this, 1);
        iw3Var.getClass();
        this.t = new gw3(iw3Var, dp3Var2);
        this.u = iw3Var.c(new l4(this, 7, fk6Var));
    }

    public static wp6 A(wp6 wp6Var, tk2 tk2Var, AbstractCollection abstractCollection) {
        if (abstractCollection.isEmpty()) {
            return wp6Var;
        }
        Iterator it = abstractCollection.iterator();
        while (it.hasNext()) {
            wp6 wp6Var2 = (wp6) it.next();
            if (!wp6Var.equals(wp6Var2) && wp6Var2.Z == null && D(wp6Var2, tk2Var)) {
                tk2 tk2VarBuild = wp6Var.l0().J().build();
                tk2VarBuild.getClass();
                return (wp6) tk2VarBuild;
            }
        }
        return wp6Var;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0036 */
    public static wp6 B(wp6 wp6Var) {
        nf2 nf2VarG;
        List listK = wp6Var.K();
        listK.getClass();
        bs7 bs7Var = (bs7) gl0.K0(listK);
        if (bs7Var != null) {
            li0 li0VarA = bs7Var.getType().L().a();
            if (li0VarA != null) {
                int i = af1.a;
                of2 of2VarG = ye1.g(li0VarA);
                of2VarG.getClass();
                if (!of2VarG.d()) {
                    of2VarG = null;
                }
                if (of2VarG != null) {
                    nf2VarG = of2VarG.g();
                } else {
                    nf2VarG = null;
                }
            } else {
                nf2VarG = null;
            }
            if (!t73.d(nf2VarG, vy6.g)) {
                bs7Var = null;
            }
            if (bs7Var != null) {
                sk2 sk2VarL0 = wp6Var.l0();
                List listK2 = wp6Var.K();
                listK2.getClass();
                wp6 wp6Var2 = (wp6) sk2VarL0.a(gl0.y0(listK2)).F(((ei7) bs7Var.getType().z().get(0)).b()).build();
                if (wp6Var2 != null) {
                    wp6Var2.S = true;
                }
                return wp6Var2;
            }
        }
        return null;
    }

    public static boolean D(tk2 tk2Var, tk2 tk2Var2) {
        int iB = xy4.c.n(tk2Var2, tk2Var, true).b();
        if (iB != 0) {
            return iB == 1 && !e74.k(tk2Var2, tk2Var);
        }
        throw null;
    }

    public static boolean E(wp6 wp6Var, wp6 wp6Var2) {
        int i = i70.l;
        wp6Var.getClass();
        if (t73.d(wp6Var.getName().b(), "removeAt") && t73.d(zj4.m(wp6Var), au6.g.e)) {
            wp6Var2 = wp6Var2.a();
        }
        wp6Var2.getClass();
        return D(wp6Var2, wp6Var);
    }

    public static wp6 F(rd5 rd5Var, String str, Function1 function1) {
        wp6 wp6Var;
        Iterator it = ((Iterable) function1.invoke(vi4.e(str))).iterator();
        do {
            wp6Var = null;
            if (!it.hasNext()) {
                break;
            }
            wp6 wp6Var2 = (wp6) it.next();
            if (wp6Var2.K().size() == 0) {
                ko4 ko4Var = xn3.a;
                vn3 vn3Var = wp6Var2.E;
                if (vn3Var == null ? false : ko4Var.b(vn3Var, rd5Var.getType())) {
                    wp6Var = wp6Var2;
                }
            }
        } while (wp6Var == null);
        return wp6Var;
    }

    public static wp6 H(rd5 rd5Var, Function1 function1) {
        wp6 wp6Var;
        vn3 vn3Var;
        String strB = rd5Var.getName().b();
        strB.getClass();
        Iterator it = ((Iterable) function1.invoke(vi4.e("set".concat(ff3.b(strB) ? strB.substring(2) : u53.f(strB))))).iterator();
        do {
            wp6Var = null;
            if (!it.hasNext()) {
                break;
            }
            wp6 wp6Var2 = (wp6) it.next();
            if (wp6Var2.K().size() == 1 && (vn3Var = wp6Var2.E) != null) {
                vi4 vi4Var = gn3.e;
                if (gn3.E(vn3Var, uy6.d)) {
                    ko4 ko4Var = xn3.a;
                    List listK = wp6Var2.K();
                    listK.getClass();
                    if (ko4Var.a(((bs7) gl0.R0(listK)).getType(), rd5Var.getType())) {
                        wp6Var = wp6Var2;
                    }
                }
            }
        } while (wp6Var == null);
        return wp6Var;
    }

    public static boolean K(wp6 wp6Var, tk2 tk2Var) {
        String strL = zj4.l(wp6Var, 2);
        tk2 tk2VarA = tk2Var.a();
        tk2VarA.getClass();
        return strL.equals(zj4.l(tk2VarA, 2)) && !D(wp6Var, tk2Var);
    }

    public final boolean C(rd5 rd5Var, Function1 function1) {
        if (j93.A(rd5Var)) {
            return false;
        }
        wp6 wp6VarG = G(rd5Var, function1);
        wp6 wp6VarH = H(rd5Var, function1);
        if (wp6VarG == null) {
            return false;
        }
        if (rd5Var.T()) {
            return wp6VarH != null && wp6VarH.p() == wp6VarG.p();
        }
        return true;
    }

    public final wp6 G(rd5 rd5Var, Function1 function1) {
        vi4 vi4Var;
        ud5 ud5VarB = rd5Var.b();
        String strB = null;
        ud5 ud5Var = ud5VarB != null ? (ud5) f66.p(ud5VarB) : null;
        if (ud5Var != null) {
            gn3.A(ud5Var);
            fb0 fb0VarB = af1.b(af1.i(ud5Var), qc.L);
            if (fb0VarB != null && (vi4Var = (vi4) k70.a.get(af1.g(fb0VarB))) != null) {
                strB = vi4Var.b();
            }
        }
        if (strB != null && !f66.s(this.n, ud5Var)) {
            return F(rd5Var, strB, function1);
        }
        String strB2 = rd5Var.getName().b();
        strB2.getClass();
        return F(rd5Var, ff3.a(strB2), function1);
    }

    public final LinkedHashSet I(vi4 vi4Var) {
        Collection collectionZ = z();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = collectionZ.iterator();
        while (it.hasNext()) {
            ml0.n0(linkedHashSet, ((vn3) it.next()).I().a(vi4Var, qo4.B));
        }
        return linkedHashSet;
    }

    public final Set J(vi4 vi4Var) {
        Collection collectionZ = z();
        ArrayList arrayList = new ArrayList();
        Iterator it = collectionZ.iterator();
        while (it.hasNext()) {
            Collection collectionF = ((vn3) it.next()).I().f(vi4Var, qo4.B);
            ArrayList arrayList2 = new ArrayList(il0.j0(collectionF, 10));
            Iterator it2 = collectionF.iterator();
            while (it2.hasNext()) {
                arrayList2.add((rd5) it2.next());
            }
            ml0.n0(arrayList, arrayList2);
        }
        return gl0.f1(arrayList);
    }

    /* JADX WARN: Code duplicated, block: B:103:0x00e9 */
    /* JADX WARN: Code duplicated, block: B:105:0x00d3 */
    /* JADX WARN: Code duplicated, block: B:108:0x01b8 */
    /* JADX WARN: Code duplicated, block: B:109:? */
    /* JADX WARN: Code duplicated, block: B:110:0x0161 */
    /* JADX WARN: Code duplicated, block: B:113:0x014f */
    /* JADX WARN: Code duplicated, block: B:116:0x01b8 */
    /* JADX WARN: Code duplicated, block: B:117:? */
    /* JADX WARN: Code duplicated, block: B:119:0x01b2 */
    /* JADX WARN: Code duplicated, block: B:122:0x01a0 */
    /* JADX WARN: Code duplicated, block: B:124:? */
    /* JADX WARN: Code duplicated, block: B:39:0x00c6 */
    /* JADX WARN: Code duplicated, block: B:42:0x00d9 */
    /* JADX WARN: Code duplicated, block: B:48:0x00f4 */
    /* JADX WARN: Code duplicated, block: B:51:0x0111 */
    /* JADX WARN: Code duplicated, block: B:54:0x011b */
    /* JADX WARN: Code duplicated, block: B:57:0x0129 */
    /* JADX WARN: Code duplicated, block: B:60:0x013b */
    /* JADX WARN: Code duplicated, block: B:63:0x0155 */
    /* JADX WARN: Code duplicated, block: B:69:0x016c */
    /* JADX WARN: Code duplicated, block: B:72:0x0176 */
    /* JADX WARN: Code duplicated, block: B:75:0x0183 */
    /* JADX WARN: Code duplicated, block: B:78:0x018a */
    /* JADX WARN: Code duplicated, block: B:81:0x019c */
    /* JADX WARN: Code duplicated, block: B:84:0x01a6 */
    /* JADX WARN: Code duplicated, block: B:89:0x01b9 */
    public final boolean L(wp6 wp6Var) {
        Collection collectionU;
        vi4 vi4Var;
        vi4 name;
        wp6 wp6VarB;
        LinkedHashSet<wp6> linkedHashSetI;
        ArrayList arrayList;
        Iterator it;
        Iterator it2;
        tk2 tk2VarA;
        ArrayList arrayList2;
        wp6 wp6Var2;
        Iterator it3;
        wp6 wp6Var3;
        vi4 name2 = wp6Var.getName();
        name2.getClass();
        String strB = name2.b();
        strB.getClass();
        nf2 nf2Var = ff3.a;
        if (u17.h0(strB, "get", false) || u17.h0(strB, "is", false)) {
            vi4 vi4VarB = vv.B(name2, "get", null, 12);
            if (vi4VarB == null) {
                vi4VarB = vv.B(name2, "is", null, 8);
            }
            collectionU = hl0.U(vi4VarB);
        } else if (u17.h0(strB, "set", false)) {
            collectionU = zk.c0(new vi4[]{vv.B(name2, "set", null, 4), vv.B(name2, "set", "is", 4)});
        } else {
            collectionU = (List) k70.b.get(name2);
            if (collectionU == null) {
                collectionU = dr1.x;
            }
        }
        if (collectionU.isEmpty()) {
            ArrayList arrayList3 = au6.a;
            vi4 name3 = wp6Var.getName();
            name3.getClass();
            vi4Var = (vi4) au6.k.get(name3);
            if (vi4Var == null) {
                int i = j70.l;
                name = wp6Var.getName();
                name.getClass();
                if (!au6.e.contains(name)) {
                    wp6VarB = B(wp6Var);
                    if (wp6VarB == null) {
                        return true;
                    }
                    vi4 name4 = wp6Var.getName();
                    name4.getClass();
                    linkedHashSetI = I(name4);
                    if (linkedHashSetI.isEmpty()) {
                        return true;
                    }
                    for (wp6 wp6Var4 : linkedHashSetI) {
                        if (wp6Var4.isSuspend() || !D(wp6VarB, wp6Var4)) {
                        }
                    }
                    return true;
                }
                vi4 name5 = wp6Var.getName();
                name5.getClass();
                LinkedHashSet linkedHashSetI2 = I(name5);
                arrayList = new ArrayList();
                it = linkedHashSetI2.iterator();
                while (it.hasNext()) {
                    tk2VarA = j70.a((wp6) it.next());
                    if (tk2VarA != null) {
                        arrayList.add(tk2VarA);
                    }
                }
                if (arrayList.isEmpty()) {
                    wp6VarB = B(wp6Var);
                    if (wp6VarB == null) {
                        return true;
                    }
                    vi4 name6 = wp6Var.getName();
                    name6.getClass();
                    linkedHashSetI = I(name6);
                    if (linkedHashSetI.isEmpty()) {
                        return true;
                    }
                    while (r9.hasNext()) {
                        if (wp6Var4.isSuspend()) {
                        }
                    }
                    return true;
                }
                it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    if (K(wp6Var, (tk2) it2.next())) {
                    }
                }
                wp6VarB = B(wp6Var);
                if (wp6VarB == null) {
                    return true;
                }
                vi4 name7 = wp6Var.getName();
                name7.getClass();
                linkedHashSetI = I(name7);
                if (linkedHashSetI.isEmpty()) {
                    return true;
                }
                while (r9.hasNext()) {
                    if (wp6Var4.isSuspend()) {
                    }
                }
                return true;
            }
            LinkedHashSet linkedHashSetI3 = I(vi4Var);
            arrayList2 = new ArrayList();
            for (Object obj : linkedHashSetI3) {
                wp6Var3 = (wp6) obj;
                wp6Var3.getClass();
                if (f66.p(wp6Var3) != null) {
                    arrayList2.add(obj);
                }
            }
            if (arrayList2.isEmpty()) {
                int i2 = j70.l;
                name = wp6Var.getName();
                name.getClass();
                if (!au6.e.contains(name)) {
                    wp6VarB = B(wp6Var);
                    if (wp6VarB == null) {
                        return true;
                    }
                    vi4 name8 = wp6Var.getName();
                    name8.getClass();
                    linkedHashSetI = I(name8);
                    if (linkedHashSetI.isEmpty()) {
                        return true;
                    }
                    while (r9.hasNext()) {
                        if (wp6Var4.isSuspend()) {
                        }
                    }
                    return true;
                }
                vi4 name9 = wp6Var.getName();
                name9.getClass();
                LinkedHashSet linkedHashSetI4 = I(name9);
                arrayList = new ArrayList();
                it = linkedHashSetI4.iterator();
                while (it.hasNext()) {
                    tk2VarA = j70.a((wp6) it.next());
                    if (tk2VarA != null) {
                        arrayList.add(tk2VarA);
                    }
                }
                if (arrayList.isEmpty()) {
                    wp6VarB = B(wp6Var);
                    if (wp6VarB == null) {
                        return true;
                    }
                    vi4 name10 = wp6Var.getName();
                    name10.getClass();
                    linkedHashSetI = I(name10);
                    if (linkedHashSetI.isEmpty()) {
                        return true;
                    }
                    while (r9.hasNext()) {
                        if (wp6Var4.isSuspend()) {
                        }
                    }
                    return true;
                }
                it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    if (K(wp6Var, (tk2) it2.next())) {
                    }
                }
                wp6VarB = B(wp6Var);
                if (wp6VarB == null) {
                    return true;
                }
                vi4 name11 = wp6Var.getName();
                name11.getClass();
                linkedHashSetI = I(name11);
                if (linkedHashSetI.isEmpty()) {
                    return true;
                }
                while (r9.hasNext()) {
                    if (wp6Var4.isSuspend()) {
                    }
                }
                return true;
            }
            sk2 sk2VarL0 = wp6Var.l0();
            sk2VarL0.N(vi4Var);
            sk2VarL0.P();
            sk2VarL0.m();
            tk2 tk2VarBuild = sk2VarL0.build();
            tk2VarBuild.getClass();
            wp6Var2 = (wp6) tk2VarBuild;
            if (arrayList2.isEmpty()) {
                int i3 = j70.l;
                name = wp6Var.getName();
                name.getClass();
                if (!au6.e.contains(name)) {
                    wp6VarB = B(wp6Var);
                    if (wp6VarB == null) {
                        return true;
                    }
                    vi4 name12 = wp6Var.getName();
                    name12.getClass();
                    linkedHashSetI = I(name12);
                    if (linkedHashSetI.isEmpty()) {
                        return true;
                    }
                    while (r9.hasNext()) {
                        if (wp6Var4.isSuspend()) {
                        }
                    }
                    return true;
                }
                vi4 name13 = wp6Var.getName();
                name13.getClass();
                LinkedHashSet linkedHashSetI5 = I(name13);
                arrayList = new ArrayList();
                it = linkedHashSetI5.iterator();
                while (it.hasNext()) {
                    tk2VarA = j70.a((wp6) it.next());
                    if (tk2VarA != null) {
                        arrayList.add(tk2VarA);
                    }
                }
                if (arrayList.isEmpty()) {
                    wp6VarB = B(wp6Var);
                    if (wp6VarB == null) {
                        return true;
                    }
                    vi4 name14 = wp6Var.getName();
                    name14.getClass();
                    linkedHashSetI = I(name14);
                    if (linkedHashSetI.isEmpty()) {
                        return true;
                    }
                    while (r9.hasNext()) {
                        if (wp6Var4.isSuspend()) {
                        }
                    }
                    return true;
                }
                it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    if (K(wp6Var, (tk2) it2.next())) {
                    }
                }
                wp6VarB = B(wp6Var);
                if (wp6VarB == null) {
                    return true;
                }
                vi4 name15 = wp6Var.getName();
                name15.getClass();
                linkedHashSetI = I(name15);
                if (linkedHashSetI.isEmpty()) {
                    return true;
                }
                while (r9.hasNext()) {
                    if (wp6Var4.isSuspend()) {
                    }
                }
                return true;
            }
            it3 = arrayList2.iterator();
            while (it3.hasNext()) {
                if (E((wp6) it3.next(), wp6Var2)) {
                }
            }
            int i4 = j70.l;
            name = wp6Var.getName();
            name.getClass();
            if (!au6.e.contains(name)) {
                wp6VarB = B(wp6Var);
                if (wp6VarB == null) {
                    return true;
                }
                vi4 name16 = wp6Var.getName();
                name16.getClass();
                linkedHashSetI = I(name16);
                if (linkedHashSetI.isEmpty()) {
                    return true;
                }
                while (r9.hasNext()) {
                    if (wp6Var4.isSuspend()) {
                    }
                }
                return true;
            }
            vi4 name17 = wp6Var.getName();
            name17.getClass();
            LinkedHashSet linkedHashSetI6 = I(name17);
            arrayList = new ArrayList();
            it = linkedHashSetI6.iterator();
            while (it.hasNext()) {
                tk2VarA = j70.a((wp6) it.next());
                if (tk2VarA != null) {
                    arrayList.add(tk2VarA);
                }
            }
            if (arrayList.isEmpty()) {
                wp6VarB = B(wp6Var);
                if (wp6VarB == null) {
                    return true;
                }
                vi4 name18 = wp6Var.getName();
                name18.getClass();
                linkedHashSetI = I(name18);
                if (linkedHashSetI.isEmpty()) {
                    return true;
                }
                while (r9.hasNext()) {
                    if (wp6Var4.isSuspend()) {
                    }
                }
                return true;
            }
            it2 = arrayList.iterator();
            while (it2.hasNext()) {
                if (K(wp6Var, (tk2) it2.next())) {
                }
            }
            wp6VarB = B(wp6Var);
            if (wp6VarB == null) {
                return true;
            }
            vi4 name19 = wp6Var.getName();
            name19.getClass();
            linkedHashSetI = I(name19);
            if (linkedHashSetI.isEmpty()) {
                return true;
            }
            while (r9.hasNext()) {
                if (wp6Var4.isSuspend()) {
                }
            }
            return true;
        }
        Iterator it4 = collectionU.iterator();
        while (it4.hasNext()) {
            Set<rd5> setJ = J((vi4) it4.next());
            if (!setJ.isEmpty()) {
                for (rd5 rd5Var : setJ) {
                    if (C(rd5Var, new l4(wp6Var, 8, this))) {
                        if (!rd5Var.T()) {
                            String strB2 = wp6Var.getName().b();
                            strB2.getClass();
                            if (!u17.h0(strB2, "set", false)) {
                            }
                        }
                    }
                }
            }
        }
        ArrayList arrayList4 = au6.a;
        vi4 name20 = wp6Var.getName();
        name20.getClass();
        vi4Var = (vi4) au6.k.get(name20);
        if (vi4Var == null) {
            int i5 = j70.l;
            name = wp6Var.getName();
            name.getClass();
            if (!au6.e.contains(name)) {
                wp6VarB = B(wp6Var);
                if (wp6VarB == null) {
                    return true;
                }
                vi4 name110 = wp6Var.getName();
                name110.getClass();
                linkedHashSetI = I(name110);
                if (linkedHashSetI.isEmpty()) {
                    return true;
                }
                while (r9.hasNext()) {
                    if (wp6Var4.isSuspend()) {
                    }
                }
                return true;
            }
            vi4 name111 = wp6Var.getName();
            name111.getClass();
            LinkedHashSet linkedHashSetI7 = I(name111);
            arrayList = new ArrayList();
            it = linkedHashSetI7.iterator();
            while (it.hasNext()) {
                tk2VarA = j70.a((wp6) it.next());
                if (tk2VarA != null) {
                    arrayList.add(tk2VarA);
                }
            }
            if (arrayList.isEmpty()) {
                wp6VarB = B(wp6Var);
                if (wp6VarB == null) {
                    return true;
                }
                vi4 name112 = wp6Var.getName();
                name112.getClass();
                linkedHashSetI = I(name112);
                if (linkedHashSetI.isEmpty()) {
                    return true;
                }
                while (r9.hasNext()) {
                    if (wp6Var4.isSuspend()) {
                    }
                }
                return true;
            }
            it2 = arrayList.iterator();
            while (it2.hasNext()) {
                if (K(wp6Var, (tk2) it2.next())) {
                }
            }
            wp6VarB = B(wp6Var);
            if (wp6VarB == null) {
                return true;
            }
            vi4 name113 = wp6Var.getName();
            name113.getClass();
            linkedHashSetI = I(name113);
            if (linkedHashSetI.isEmpty()) {
                return true;
            }
            while (r9.hasNext()) {
                if (wp6Var4.isSuspend()) {
                }
            }
            return true;
        }
        LinkedHashSet linkedHashSetI8 = I(vi4Var);
        arrayList2 = new ArrayList();
        while (r1.hasNext()) {
            wp6Var3 = (wp6) obj;
            wp6Var3.getClass();
            if (f66.p(wp6Var3) != null) {
                arrayList2.add(obj);
            }
        }
        if (arrayList2.isEmpty()) {
            int i6 = j70.l;
            name = wp6Var.getName();
            name.getClass();
            if (!au6.e.contains(name)) {
                wp6VarB = B(wp6Var);
                if (wp6VarB == null) {
                    return true;
                }
                vi4 name114 = wp6Var.getName();
                name114.getClass();
                linkedHashSetI = I(name114);
                if (linkedHashSetI.isEmpty()) {
                    return true;
                }
                while (r9.hasNext()) {
                    if (wp6Var4.isSuspend()) {
                    }
                }
                return true;
            }
            vi4 name115 = wp6Var.getName();
            name115.getClass();
            LinkedHashSet linkedHashSetI9 = I(name115);
            arrayList = new ArrayList();
            it = linkedHashSetI9.iterator();
            while (it.hasNext()) {
                tk2VarA = j70.a((wp6) it.next());
                if (tk2VarA != null) {
                    arrayList.add(tk2VarA);
                }
            }
            if (arrayList.isEmpty()) {
                wp6VarB = B(wp6Var);
                if (wp6VarB == null) {
                    return true;
                }
                vi4 name116 = wp6Var.getName();
                name116.getClass();
                linkedHashSetI = I(name116);
                if (linkedHashSetI.isEmpty()) {
                    return true;
                }
                while (r9.hasNext()) {
                    if (wp6Var4.isSuspend()) {
                    }
                }
                return true;
            }
            it2 = arrayList.iterator();
            while (it2.hasNext()) {
                if (K(wp6Var, (tk2) it2.next())) {
                }
            }
            wp6VarB = B(wp6Var);
            if (wp6VarB == null) {
                return true;
            }
            vi4 name117 = wp6Var.getName();
            name117.getClass();
            linkedHashSetI = I(name117);
            if (linkedHashSetI.isEmpty()) {
                return true;
            }
            while (r9.hasNext()) {
                if (wp6Var4.isSuspend()) {
                }
            }
            return true;
        }
        sk2 sk2VarL1 = wp6Var.l0();
        sk2VarL1.N(vi4Var);
        sk2VarL1.P();
        sk2VarL1.m();
        tk2 tk2VarBuild2 = sk2VarL1.build();
        tk2VarBuild2.getClass();
        wp6Var2 = (wp6) tk2VarBuild2;
        if (arrayList2.isEmpty()) {
            int i7 = j70.l;
            name = wp6Var.getName();
            name.getClass();
            if (!au6.e.contains(name)) {
                wp6VarB = B(wp6Var);
                if (wp6VarB == null) {
                    return true;
                }
                vi4 name118 = wp6Var.getName();
                name118.getClass();
                linkedHashSetI = I(name118);
                if (linkedHashSetI.isEmpty()) {
                    return true;
                }
                while (r9.hasNext()) {
                    if (wp6Var4.isSuspend()) {
                    }
                }
                return true;
            }
            vi4 name119 = wp6Var.getName();
            name119.getClass();
            LinkedHashSet linkedHashSetI10 = I(name119);
            arrayList = new ArrayList();
            it = linkedHashSetI10.iterator();
            while (it.hasNext()) {
                tk2VarA = j70.a((wp6) it.next());
                if (tk2VarA != null) {
                    arrayList.add(tk2VarA);
                }
            }
            if (arrayList.isEmpty()) {
                wp6VarB = B(wp6Var);
                if (wp6VarB == null) {
                    return true;
                }
                vi4 name1110 = wp6Var.getName();
                name1110.getClass();
                linkedHashSetI = I(name1110);
                if (linkedHashSetI.isEmpty()) {
                    return true;
                }
                while (r9.hasNext()) {
                    if (wp6Var4.isSuspend()) {
                    }
                }
                return true;
            }
            it2 = arrayList.iterator();
            while (it2.hasNext()) {
                if (K(wp6Var, (tk2) it2.next())) {
                }
            }
            wp6VarB = B(wp6Var);
            if (wp6VarB == null) {
                return true;
            }
            vi4 name1111 = wp6Var.getName();
            name1111.getClass();
            linkedHashSetI = I(name1111);
            if (linkedHashSetI.isEmpty()) {
                return true;
            }
            while (r9.hasNext()) {
                if (wp6Var4.isSuspend()) {
                }
            }
            return true;
        }
        it3 = arrayList2.iterator();
        while (it3.hasNext()) {
            if (E((wp6) it3.next(), wp6Var2)) {
            }
        }
        int i8 = j70.l;
        name = wp6Var.getName();
        name.getClass();
        if (!au6.e.contains(name)) {
            wp6VarB = B(wp6Var);
            if (wp6VarB == null) {
                return true;
            }
            vi4 name1112 = wp6Var.getName();
            name1112.getClass();
            linkedHashSetI = I(name1112);
            if (linkedHashSetI.isEmpty()) {
                return true;
            }
            while (r9.hasNext()) {
                if (wp6Var4.isSuspend()) {
                }
            }
            return true;
        }
        vi4 name1113 = wp6Var.getName();
        name1113.getClass();
        LinkedHashSet linkedHashSetI11 = I(name1113);
        arrayList = new ArrayList();
        it = linkedHashSetI11.iterator();
        while (it.hasNext()) {
            tk2VarA = j70.a((wp6) it.next());
            if (tk2VarA != null) {
                arrayList.add(tk2VarA);
            }
        }
        if (arrayList.isEmpty()) {
            wp6VarB = B(wp6Var);
            if (wp6VarB == null) {
                return true;
            }
            vi4 name1114 = wp6Var.getName();
            name1114.getClass();
            linkedHashSetI = I(name1114);
            if (linkedHashSetI.isEmpty()) {
                return true;
            }
            while (r9.hasNext()) {
                if (wp6Var4.isSuspend()) {
                }
            }
            return true;
        }
        it2 = arrayList.iterator();
        while (it2.hasNext()) {
            if (K(wp6Var, (tk2) it2.next())) {
            }
        }
        wp6VarB = B(wp6Var);
        if (wp6VarB == null) {
            return true;
        }
        vi4 name1115 = wp6Var.getName();
        name1115.getClass();
        linkedHashSetI = I(name1115);
        if (linkedHashSetI.isEmpty()) {
            return true;
        }
        while (r9.hasNext()) {
            if (wp6Var4.isSuspend()) {
            }
        }
        return true;
        return false;
    }

    public final void M(vi4 vi4Var, qo4 qo4Var) {
        vi4Var.getClass();
        qo4Var.getClass();
        ((ua3) this.b.x).n.getClass();
        this.n.getClass();
    }

    public final ArrayList N(vi4 vi4Var) {
        Collection collectionC = ((m51) this.e.invoke()).c(vi4Var);
        ArrayList arrayList = new ArrayList(il0.j0(collectionC, 10));
        Iterator it = collectionC.iterator();
        while (it.hasNext()) {
            arrayList.add(t((vy5) it.next()));
        }
        return arrayList;
    }

    public final ArrayList O(vi4 vi4Var) {
        LinkedHashSet linkedHashSetI = I(vi4Var);
        ArrayList arrayList = new ArrayList();
        for (Object obj : linkedHashSetI) {
            wp6 wp6Var = (wp6) obj;
            wp6Var.getClass();
            if (f66.p(wp6Var) == null && j70.a(wp6Var) == null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @Override // defpackage.rp3, defpackage.ka4, defpackage.ja4
    public final Collection a(vi4 vi4Var, qo4 qo4Var) {
        vi4Var.getClass();
        M(vi4Var, qo4Var);
        return super.a(vi4Var, qo4Var);
    }

    @Override // defpackage.ka4, defpackage.ja4
    public final li0 e(vi4 vi4Var, qo4 qo4Var) {
        t52 t52Var;
        if4 if4Var;
        vi4Var.getClass();
        qo4Var.getClass();
        M(vi4Var, qo4Var);
        fp3 fp3Var = (fp3) this.c;
        return (fp3Var == null || (t52Var = fp3Var.u) == null || (if4Var = (if4) t52Var.invoke(vi4Var)) == null) ? (li0) this.u.invoke(vi4Var) : if4Var;
    }

    @Override // defpackage.rp3, defpackage.ka4, defpackage.ja4
    public final Collection f(vi4 vi4Var, qo4 qo4Var) {
        vi4Var.getClass();
        M(vi4Var, qo4Var);
        return super.f(vi4Var, qo4Var);
    }

    @Override // defpackage.rp3
    public final Set h(pe1 pe1Var, Function1 function1) {
        pe1Var.getClass();
        return ml6.G((Set) this.r.invoke(), ((Map) this.t.invoke()).keySet());
    }

    @Override // defpackage.rp3
    public final Set i(pe1 pe1Var, di3 di3Var) {
        pe1Var.getClass();
        if4 if4Var = this.n;
        Collection collectionB = if4Var.o().b();
        collectionB.getClass();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = collectionB.iterator();
        while (it.hasNext()) {
            ml0.n0(linkedHashSet, ((vn3) it.next()).I().b());
        }
        gw3 gw3Var = this.e;
        linkedHashSet.addAll(((m51) gw3Var.invoke()).a());
        linkedHashSet.addAll(((m51) gw3Var.invoke()).e());
        linkedHashSet.addAll(h(pe1Var, di3Var));
        fk6 fk6Var = this.b;
        ((uo4) ((ua3) fk6Var.x).x).getClass();
        if4Var.getClass();
        fk6Var.getClass();
        linkedHashSet.addAll(new ArrayList());
        return linkedHashSet;
    }

    @Override // defpackage.rp3
    public final void j(vi4 vi4Var, ArrayList arrayList) {
        vi4Var.getClass();
        boolean zG = this.o.g();
        if4 if4Var = this.n;
        fk6 fk6Var = this.b;
        if (zG) {
            gw3 gw3Var = this.e;
            if (((m51) gw3Var.invoke()).b(vi4Var) != null) {
                if (arrayList.isEmpty()) {
                    yy5 yy5VarB = ((m51) gw3Var.invoke()).b(vi4Var);
                    yy5VarB.getClass();
                    zo3 zo3VarY = ve2.y(fk6Var, yy5VarB);
                    ua3 ua3Var = (ua3) fk6Var.x;
                    vi4 vi4VarC = yy5VarB.c();
                    ua3Var.j.getClass();
                    qa3 qa3VarY1 = qa3.y1(if4Var, zo3VarY, vi4VarC, v60.r(yy5VarB), true);
                    vn3 vn3VarU = ((t58) fk6Var.A).U(yy5VarB.f(), ak4.x(mi7.y, false, null, 6));
                    so3 so3VarP = p();
                    ze4.x.getClass();
                    bf1 bf1Var = cf1.e;
                    dr1 dr1Var = dr1.x;
                    qa3VarY1.x1(null, so3VarP, dr1Var, dr1Var, dr1Var, vn3VarU, ze4.A, bf1Var, null);
                    qa3VarY1.b0 = 1;
                    ua3Var.g.getClass();
                    arrayList.add(qa3VarY1);
                } else {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        if (((wp6) it.next()).K().isEmpty()) {
                        }
                    }
                    yy5 yy5VarB2 = ((m51) gw3Var.invoke()).b(vi4Var);
                    yy5VarB2.getClass();
                    zo3 zo3VarY2 = ve2.y(fk6Var, yy5VarB2);
                    ua3 ua3Var2 = (ua3) fk6Var.x;
                    vi4 vi4VarC2 = yy5VarB2.c();
                    ua3Var2.j.getClass();
                    qa3 qa3VarY2 = qa3.y1(if4Var, zo3VarY2, vi4VarC2, v60.r(yy5VarB2), true);
                    vn3 vn3VarU2 = ((t58) fk6Var.A).U(yy5VarB2.f(), ak4.x(mi7.y, false, null, 6));
                    so3 so3VarP2 = p();
                    ze4.x.getClass();
                    bf1 bf1Var2 = cf1.e;
                    dr1 dr1Var2 = dr1.x;
                    qa3VarY2.x1(null, so3VarP2, dr1Var2, dr1Var2, dr1Var2, vn3VarU2, ze4.A, bf1Var2, null);
                    qa3VarY2.b0 = 1;
                    ua3Var2.g.getClass();
                    arrayList.add(qa3VarY2);
                }
            }
        }
        ((uo4) ((ua3) fk6Var.x).x).getClass();
        if4Var.getClass();
        vi4Var.getClass();
        fk6Var.getClass();
    }

    @Override // defpackage.rp3
    public final m51 k() {
        return new mh0(this.o, di3.B);
    }

    @Override // defpackage.rp3
    public final void m(LinkedHashSet linkedHashSet, vi4 vi4Var) {
        vi4Var.getClass();
        LinkedHashSet linkedHashSetI = I(vi4Var);
        ArrayList arrayList = au6.a;
        if (!au6.j.contains(vi4Var)) {
            int i = j70.l;
            if (!au6.e.contains(vi4Var)) {
                if (!linkedHashSetI.isEmpty()) {
                    Iterator it = linkedHashSetI.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (((tk2) it.next()).isSuspend()) {
                            }
                        }
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : linkedHashSetI) {
                    if (L((wp6) obj)) {
                        arrayList2.add(obj);
                    }
                }
                w(linkedHashSet, vi4Var, arrayList2, false);
                return;
            }
        }
        int i2 = as6.z;
        as6 as6VarG = qx4.g();
        LinkedHashSet linkedHashSetB = to.B(st1.g, this.n, vi4Var, ((ko4) ((ua3) this.b.x).u).d, linkedHashSetI, dr1.x);
        x(vi4Var, linkedHashSet, linkedHashSetB, linkedHashSet, new d70(1, this, fp3.class, "searchMethodsByNameWithoutBuiltinMagic", "searchMethodsByNameWithoutBuiltinMagic(Lorg/jetbrains/kotlin/name/Name;)Ljava/util/Collection;", 0, 9));
        x(vi4Var, linkedHashSet, linkedHashSetB, as6VarG, new d70(1, this, fp3.class, "searchMethodsInSupertypesWithoutBuiltinMagic", "searchMethodsInSupertypesWithoutBuiltinMagic(Lorg/jetbrains/kotlin/name/Name;)Ljava/util/Collection;", 0, 10));
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : linkedHashSetI) {
            if (L((wp6) obj2)) {
                arrayList3.add(obj2);
            }
        }
        w(linkedHashSet, vi4Var, gl0.N0(arrayList3, as6VarG), true);
    }

    @Override // defpackage.rp3
    public final void n(vi4 vi4Var, ArrayList arrayList) {
        vi4 vi4Var2;
        vi4Var.getClass();
        boolean zIsAnnotation = this.o.a.isAnnotation();
        fk6 fk6Var = this.b;
        if (zIsAnnotation) {
            vi4Var2 = vi4Var;
            vy5 vy5Var = (vy5) gl0.S0(((m51) this.e.invoke()).c(vi4Var2));
            if (vy5Var != null) {
                zo3 zo3VarY = ve2.y(fk6Var, vy5Var);
                bf1 bf1VarL = ek8.L(vy5Var.e());
                vi4 vi4VarC = vy5Var.c();
                ((ua3) fk6Var.x).j.getClass();
                ta3 ta3VarR1 = ta3.r1(this.n, zo3VarY, bf1VarL, false, vi4VarC, v60.r(vy5Var), false);
                ud5 ud5VarU = hl0.u(ta3VarR1, pr2.y);
                ta3VarR1.n1(ud5VarU, null, null, null);
                fk6Var.getClass();
                vn3 vn3VarL = rp3.l(vy5Var, new fk6((ua3) fk6Var.x, new wd7(fk6Var, ta3VarR1, vy5Var, 0), (Lazy) fk6Var.z));
                so3 so3VarP = p();
                dr1 dr1Var = dr1.x;
                ta3VarR1.q1(vn3VarL, dr1Var, so3VarP, null, dr1Var);
                ud5VarU.K = vn3VarL;
                arrayList.add(ta3VarR1);
            }
        } else {
            vi4Var2 = vi4Var;
        }
        Set setJ = J(vi4Var);
        if (setJ.isEmpty()) {
            return;
        }
        int i = as6.z;
        as6 as6VarG = qx4.g();
        as6 as6VarG2 = qx4.g();
        y(setJ, arrayList, as6VarG, new ep3(this, 0));
        y(ml6.E(setJ, as6VarG), as6VarG2, null, new ep3(this, 1));
        LinkedHashSet linkedHashSetG = ml6.G(setJ, as6VarG2);
        ua3 ua3Var = (ua3) fk6Var.x;
        arrayList.addAll(to.B(ua3Var.f, this.n, vi4Var2, ((ko4) ua3Var.u).d, linkedHashSetG, arrayList));
    }

    @Override // defpackage.rp3
    public final Set o(pe1 pe1Var) {
        pe1Var.getClass();
        if (this.o.a.isAnnotation()) {
            return b();
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(((m51) this.e.invoke()).f());
        Collection collectionB = this.n.o().b();
        collectionB.getClass();
        Iterator it = collectionB.iterator();
        while (it.hasNext()) {
            ml0.n0(linkedHashSet, ((vn3) it.next()).I().g());
        }
        return linkedHashSet;
    }

    @Override // defpackage.rp3
    public final so3 p() {
        if4 if4Var = this.n;
        if (if4Var != null) {
            int i = ye1.a;
            return if4Var.N();
        }
        ye1.a(0);
        throw null;
    }

    @Override // defpackage.rp3
    public final f51 q() {
        return this.n;
    }

    @Override // defpackage.rp3
    public final boolean r(qa3 qa3Var) {
        if (this.o.a.isAnnotation()) {
            return false;
        }
        return L(qa3Var);
    }

    @Override // defpackage.rp3
    public final qp3 s(vy5 vy5Var, ArrayList arrayList, vn3 vn3Var, List list) {
        vy5Var.getClass();
        ((ua3) this.b.x).e.getClass();
        if (this.n != null) {
            List list2 = Collections.EMPTY_LIST;
            if (list2 != null) {
                return new qp3(vn3Var, list, arrayList, list2);
            }
            jf4.m("Argument for @NotNull parameter '%s' of %s.%s must not be null", new Object[]{"signatureErrors", "kotlin/reflect/jvm/internal/impl/load/java/components/SignaturePropagator$PropagatedSignature", "<init>"});
            return null;
        }
        Object[] objArr = new Object[3];
        switch (1) {
            case 1:
                objArr[0] = "owner";
                break;
            case BinaryTag.INT /* 2 */:
                objArr[0] = "returnType";
                break;
            case BinaryTag.LONG /* 3 */:
                objArr[0] = "valueParameters";
                break;
            case BinaryTag.FLOAT /* 4 */:
                objArr[0] = "typeParameters";
                break;
            case BinaryTag.DOUBLE /* 5 */:
                objArr[0] = "descriptor";
                break;
            case BinaryTag.LIST /* 6 */:
                objArr[0] = "signatureErrors";
                break;
            default:
                objArr[0] = "method";
                break;
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/components/SignaturePropagator$1";
        objArr[2] = "resolvePropagatedSignature";
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    @Override // defpackage.rp3
    public final String toString() {
        return "Lazy Java member scope for " + this.o.c();
    }

    public final void v(ArrayList arrayList, da3 da3Var, int i, vy5 vy5Var, vn3 vn3Var, vn3 vn3Var2) {
        dy5 ny5Var;
        bd bdVar = pr2.y;
        vi4 vi4VarC = vy5Var.c();
        if (vn3Var == null) {
            oi7.a(2);
            throw null;
        }
        ln7 ln7VarH = oi7.h(vn3Var, false);
        Object defaultValue = vy5Var.a.getDefaultValue();
        if (defaultValue != null) {
            Class<?> cls = defaultValue.getClass();
            List list = by5.a;
            if (Enum.class.isAssignableFrom(cls)) {
                ny5Var = new ry5(null, (Enum) defaultValue);
            } else if (defaultValue instanceof Annotation) {
                ny5Var = new ey5(null, (Annotation) defaultValue);
            } else if (defaultValue instanceof Object[]) {
                ny5Var = new fy5(null, (Object[]) defaultValue);
            } else {
                ny5Var = defaultValue instanceof Class ? new ny5(null, (Class) defaultValue) : new ty5(null, defaultValue);
            }
        } else {
            ny5Var = null;
        }
        boolean z = ny5Var != null;
        ln7 ln7VarH2 = vn3Var2 != null ? oi7.h(vn3Var2, false) : null;
        ((ua3) this.b.x).j.getClass();
        arrayList.add(new bs7(da3Var, null, i, bdVar, vi4VarC, ln7VarH, z, false, false, ln7VarH2, v60.r(vy5Var)));
    }

    public final void w(LinkedHashSet linkedHashSet, vi4 vi4Var, ArrayList arrayList, boolean z) {
        ua3 ua3Var = (ua3) this.b.x;
        LinkedHashSet<wp6> linkedHashSetB = to.B(ua3Var.f, this.n, vi4Var, ((ko4) ua3Var.u).d, arrayList, linkedHashSet);
        if (!z) {
            linkedHashSet.addAll(linkedHashSetB);
            return;
        }
        ArrayList arrayListN0 = gl0.N0(linkedHashSet, linkedHashSetB);
        ArrayList arrayList2 = new ArrayList(il0.j0(linkedHashSetB, 10));
        for (wp6 wp6VarA : linkedHashSetB) {
            wp6 wp6Var = (wp6) f66.q(wp6VarA);
            if (wp6Var != null) {
                wp6VarA = A(wp6VarA, wp6Var, arrayListN0);
            }
            arrayList2.add(wp6VarA);
        }
        linkedHashSet.addAll(arrayList2);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0067 */
    /* JADX WARN: Multi-variable type inference failed */
    public final void x(vi4 vi4Var, LinkedHashSet linkedHashSet, LinkedHashSet linkedHashSet2, AbstractSet abstractSet, Function1 function1) {
        wp6 wp6VarA;
        Object next;
        wp6 wp6Var;
        wp6 wp6VarA2;
        Iterator it = linkedHashSet2.iterator();
        while (it.hasNext()) {
            wp6 wp6Var2 = (wp6) it.next();
            wp6 wp6Var3 = (wp6) f66.p(wp6Var2);
            wp6 wp6Var4 = null;
            if (wp6Var3 != null) {
                String strO = f66.o(wp6Var3);
                strO.getClass();
                Iterator it2 = ((Collection) function1.invoke(vi4.e(strO))).iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        wp6VarA = null;
                        break;
                    }
                    sk2 sk2VarL0 = ((wp6) it2.next()).l0();
                    sk2VarL0.N(vi4Var);
                    sk2VarL0.P();
                    sk2VarL0.m();
                    tk2 tk2VarBuild = sk2VarL0.build();
                    tk2VarBuild.getClass();
                    wp6 wp6Var5 = (wp6) tk2VarBuild;
                    if (E(wp6Var3, wp6Var5)) {
                        wp6VarA = A(wp6Var5, wp6Var3, linkedHashSet);
                        break;
                    }
                }
            } else {
                wp6VarA = null;
                break;
            }
            if (wp6VarA != null) {
                abstractSet.add(wp6VarA);
            }
            tk2 tk2VarA = j70.a(wp6Var2);
            if (tk2VarA == 0) {
                wp6VarA2 = null;
            } else {
                vi4 name = ((g51) tk2VarA).getName();
                name.getClass();
                Iterator it3 = ((Iterable) function1.invoke(name)).iterator();
                do {
                    if (!it3.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it3.next();
                } while (!K((wp6) next, tk2VarA));
                wp6 wp6Var6 = (wp6) next;
                if (wp6Var6 != null) {
                    sk2 sk2VarL1 = wp6Var6.l0();
                    List listK = tk2VarA.K();
                    listK.getClass();
                    ArrayList arrayList = new ArrayList(il0.j0(listK, 10));
                    Iterator it4 = listK.iterator();
                    while (it4.hasNext()) {
                        arrayList.add(((bs7) it4.next()).getType());
                    }
                    List listK2 = wp6Var6.K();
                    listK2.getClass();
                    sk2VarL1.a(oc8.j(arrayList, listK2, tk2VarA));
                    sk2VarL1.P();
                    sk2VarL1.m();
                    sk2VarL1.p();
                    wp6Var = (wp6) sk2VarL1.build();
                } else {
                    wp6Var = null;
                }
                if (wp6Var == null) {
                    wp6VarA2 = null;
                } else {
                    if (!L(wp6Var)) {
                        wp6Var = null;
                    }
                    if (wp6Var != null) {
                        wp6VarA2 = A(wp6Var, tk2VarA, linkedHashSet);
                    } else {
                        wp6VarA2 = null;
                    }
                }
            }
            if (wp6VarA2 != null) {
                abstractSet.add(wp6VarA2);
            }
            if (wp6Var2.isSuspend()) {
                vi4 name2 = wp6Var2.getName();
                name2.getClass();
                Iterator it5 = ((Iterable) function1.invoke(name2)).iterator();
                while (it5.hasNext()) {
                    wp6 wp6VarB = B((wp6) it5.next());
                    if (wp6VarB == null || !D(wp6VarB, wp6Var2)) {
                        wp6VarB = null;
                    }
                    if (wp6VarB != null) {
                        wp6Var4 = wp6VarB;
                        break;
                    }
                }
            }
            if (wp6Var4 != null) {
                abstractSet.add(wp6Var4);
            }
        }
    }

    public final void y(Set set, AbstractCollection abstractCollection, as6 as6Var, Function1 function1) {
        wp6 wp6VarH;
        yd5 yd5VarC;
        na3 na3Var;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            rd5 rd5Var = (rd5) it.next();
            if (C(rd5Var, function1)) {
                wp6 wp6VarG = G(rd5Var, function1);
                wp6VarG.getClass();
                if (rd5Var.T()) {
                    wp6VarH = H(rd5Var, function1);
                    wp6VarH.getClass();
                } else {
                    wp6VarH = null;
                }
                if (wp6VarH != null) {
                    wp6VarH.p();
                    wp6VarG.p();
                }
                if4 if4Var = this.n;
                if4Var.getClass();
                na3 na3Var2 = new na3(if4Var, pr2.y, wp6VarG.p(), wp6VarG.getVisibility(), wp6VarH != null, rd5Var.getName(), wp6VarG.e(), null, 1, false, null);
                vn3 vn3Var = wp6VarG.E;
                vn3Var.getClass();
                so3 so3VarP = p();
                dr1 dr1Var = dr1.x;
                na3Var2.q1(vn3Var, dr1Var, so3VarP, null, dr1Var);
                ud5 ud5VarA = hl0.A(na3Var2, wp6VarG.getAnnotations(), false, wp6VarG.e());
                ((ld5) ud5VarA).J = wp6VarG;
                ud5VarA.m1(na3Var2.getType());
                if (wp6VarH != null) {
                    List listK = wp6VarH.K();
                    listK.getClass();
                    bs7 bs7Var = (bs7) gl0.D0(listK);
                    if (bs7Var == null) {
                        q80.h(wp6VarH, "No parameter found for ");
                        return;
                    } else {
                        yd5VarC = hl0.C(na3Var2, wp6VarH.getAnnotations(), bs7Var.getAnnotations(), false, wp6VarH.getVisibility(), wp6VarH.e());
                        ((ld5) yd5VarC).J = wp6VarH;
                    }
                } else {
                    yd5VarC = null;
                }
                na3Var2.n1(ud5VarA, yd5VarC, null, null);
                na3Var = na3Var2;
            } else {
                na3Var = null;
            }
            if (na3Var != null) {
                abstractCollection.add(na3Var);
                if (as6Var != null) {
                    as6Var.add(rd5Var);
                    return;
                }
                return;
            }
        }
    }

    public final Collection z() {
        boolean z = this.p;
        if4 if4Var = this.n;
        if (z) {
            Collection collectionB = if4Var.o().b();
            collectionB.getClass();
            return collectionB;
        }
        ((ko4) ((ua3) this.b.x).u).getClass();
        if4Var.getClass();
        Collection collectionB2 = if4Var.o().b();
        collectionB2.getClass();
        return collectionB2;
    }
}
