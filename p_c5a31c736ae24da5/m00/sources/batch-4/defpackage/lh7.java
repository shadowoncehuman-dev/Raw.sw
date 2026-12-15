package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class lh7 {
    public final em5 a;
    public final pj2 b;
    public fk3 c;

    public lh7(em5 em5Var, pj2 pj2Var) {
        em5Var.getClass();
        pj2Var.getClass();
        this.a = em5Var;
        this.b = pj2Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r10v1, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r11v5, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r8v0, types: [dr1] */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v2 */
    public final String toString() {
        ?? arrayList;
        String strH0;
        em5 em5Var = this.a;
        boolean z = em5Var instanceof cm5;
        dm5 dm5Var = dm5.a;
        int i = 0;
        ?? arrayList2 = dr1.x;
        if (z) {
            arrayList = arrayList2;
        } else if (em5Var instanceof bm5) {
            ArrayList arrayList3 = ((bm5) em5Var).d;
            arrayList = new ArrayList(il0.j0(arrayList3, 10));
            int i2 = 0;
            for (Object obj : arrayList3) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    hl0.c0();
                    throw null;
                }
                arrayList.add(new lh7((em5) obj, new kp(i2, 2, this)));
                i2 = i3;
            }
        } else {
            if (!t73.d(em5Var, dm5Var)) {
                c82.b();
                return null;
            }
            arrayList = arrayList2;
        }
        if (arrayList.isEmpty()) {
            strH0 = "";
        } else {
            if (!z) {
                if (em5Var instanceof bm5) {
                    ArrayList arrayList4 = ((bm5) em5Var).d;
                    arrayList2 = new ArrayList(il0.j0(arrayList4, 10));
                    for (Object obj2 : arrayList4) {
                        int i4 = i + 1;
                        if (i < 0) {
                            hl0.c0();
                            throw null;
                        }
                        arrayList2.add(new lh7((em5) obj2, new kp(i, 2, this)));
                        i = i4;
                    }
                } else if (!t73.d(em5Var, dm5Var)) {
                    c82.b();
                    return null;
                }
            }
            strH0 = gl0.H0(arrayList2, ", ", "<", ">", new kj6(11), 24);
        }
        return em5Var.a() + strH0 + (em5Var.isNullable() ? "?" : "");
    }
}
