package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ao3 {
    public static final ao3 a = new ao3();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [o73] */
    /* JADX WARN: Type inference failed for: r0v2, types: [o73] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r4v0, types: [ai7] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v3 */
    public static bq6 b(bq6 bq6Var) {
        vn3 vn3VarB;
        eh7 eh7VarL = bq6Var.L();
        ?? r4 = 0;
        ln7 ln7VarG = null;
        if (eh7VarL instanceof id0) {
            id0 id0Var = (id0) eh7VarL;
            ei7 ei7Var = id0Var.a;
            ei7 ei7Var2 = ei7Var.a() == fs7.A ? ei7Var : null;
            ln7 ln7VarD0 = (ei7Var2 == null || (vn3VarB = ei7Var2.b()) == null) ? null : vn3VarB.d0();
            if (id0Var.b == null) {
                Collection collectionB = id0Var.b();
                ArrayList arrayList = new ArrayList(il0.j0(collectionB, 10));
                Iterator it = collectionB.iterator();
                while (it.hasNext()) {
                    arrayList.add(((vn3) it.next()).d0());
                }
                id0Var.b = new fo4(ei7Var, new if1(1, arrayList), (ai7) r4, 8);
            }
            fo4 fo4Var = id0Var.b;
            fo4Var.getClass();
            return new eo4(ed0.x, fo4Var, ln7VarD0, bq6Var.J(), bq6Var.N(), 32);
        }
        if (!(eh7VarL instanceof o73) || !bq6Var.N()) {
            return bq6Var;
        }
        ?? r0 = (o73) eh7VarL;
        LinkedHashSet<vn3> linkedHashSet = ((o73) r0).b;
        ArrayList arrayList2 = new ArrayList(il0.j0(linkedHashSet, 10));
        boolean z = false;
        for (vn3 vn3Var : linkedHashSet) {
            vn3Var.getClass();
            ln7 ln7VarG2 = oi7.g(vn3Var);
            ln7VarG2.getClass();
            arrayList2.add(ln7VarG2);
            z = true;
        }
        if (z) {
            vn3 vn3Var2 = ((o73) r0).a;
            if (vn3Var2 != null) {
                ln7VarG = oi7.g(vn3Var2);
                ln7VarG.getClass();
            }
            arrayList2.isEmpty();
            LinkedHashSet linkedHashSet2 = new LinkedHashSet(arrayList2);
            linkedHashSet2.hashCode();
            o73 o73Var = new o73(linkedHashSet2);
            o73Var.a = ln7VarG;
            r4 = o73Var;
        }
        if (r4 != 0) {
            r0 = r4;
        }
        return r0.e();
    }

    public final ln7 a(zn3 zn3Var) {
        ln7 ln7VarK;
        zn3Var.getClass();
        if (!(zn3Var instanceof vn3)) {
            p70.s("Failed requirement.");
            return null;
        }
        ln7 ln7VarD0 = ((vn3) zn3Var).d0();
        if (ln7VarD0 instanceof bq6) {
            ln7VarK = b((bq6) ln7VarD0);
        } else {
            if (!(ln7VarD0 instanceof ab2)) {
                c82.b();
                return null;
            }
            ab2 ab2Var = (ab2) ln7VarD0;
            bq6 bq6Var = ab2Var.z;
            bq6 bq6Var2 = ab2Var.y;
            bq6 bq6VarB = b(bq6Var2);
            bq6 bq6VarB2 = b(bq6Var);
            ln7VarK = (bq6VarB == bq6Var2 && bq6VarB2 == bq6Var) ? ln7VarD0 : l70.k(bq6VarB, bq6VarB2);
        }
        d70 d70Var = new d70(1, this, ao3.class, "prepareType", "prepareType(Lorg/jetbrains/kotlin/types/model/KotlinTypeMarker;)Lorg/jetbrains/kotlin/types/UnwrappedType;", 0, 8);
        vn3 vn3VarK = sn2.k(ln7VarD0);
        return sn2.D(ln7VarK, vn3VarK != null ? (vn3) d70Var.invoke(vn3VarK) : null);
    }
}
