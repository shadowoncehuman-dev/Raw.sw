package defpackage;

import expo.modules.kotlin.jni.ExpectedType;
import expo.modules.kotlin.types.Either;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class pp1 extends jp4 {
    public final lh7 a;
    public final lh7 b;
    public final hh7 c;
    public final hh7 d;
    public final ExpectedType e;
    public final ExpectedType f;

    /* JADX WARN: Code duplicated, block: B:21:0x006f */
    /* JADX WARN: Code duplicated, block: B:24:0x0076 */
    /* JADX WARN: Code duplicated, block: B:26:0x007a */
    /* JADX WARN: Code duplicated, block: B:29:0x0093 */
    /* JADX WARN: Code duplicated, block: B:31:0x009b */
    /* JADX WARN: Code duplicated, block: B:34:0x00b0 */
    /* JADX WARN: Code duplicated, block: B:38:0x00bd */
    /* JADX WARN: Code duplicated, block: B:40:0x00dc */
    /* JADX WARN: Code duplicated, block: B:42:0x00e0 */
    /* JADX WARN: Code duplicated, block: B:44:0x00e4 */
    /* JADX WARN: Code duplicated, block: B:49:0x00ac */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [dr1] */
    /* JADX WARN: Type inference failed for: r10v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r10v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r12v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v5 */
    public pp1(kh7 kh7Var, lh7 lh7Var) throws Throwable {
        Throwable th;
        ?? r12;
        ?? arrayList;
        Object objE0;
        Object objE1;
        int i;
        lh7Var.getClass();
        em5 em5Var = lh7Var.a;
        boolean z = em5Var instanceof cm5;
        dm5 dm5Var = dm5.a;
        int i2 = 0;
        ?? arrayList2 = dr1.x;
        if (!z) {
            if (em5Var instanceof bm5) {
                ArrayList arrayList3 = ((bm5) em5Var).d;
                arrayList = new ArrayList(il0.j0(arrayList3, 10));
                int i3 = 0;
                for (Object obj : arrayList3) {
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        hl0.c0();
                        throw null;
                    }
                    arrayList.add(new lh7((em5) obj, new kp(i3, 2, lh7Var)));
                    i3 = i4;
                }
            } else {
                th = null;
                if (!t73.d(em5Var, dm5Var)) {
                    c82.b();
                    throw null;
                }
                r12 = arrayList2;
            }
            objE0 = gl0.E0(0, r12);
            if (objE0 != null) {
                p70.s("Required value was null.");
                throw th;
            }
            this.a = (lh7) objE0;
            if (!z) {
                if (em5Var instanceof bm5) {
                    ArrayList arrayList4 = ((bm5) em5Var).d;
                    arrayList2 = new ArrayList(il0.j0(arrayList4, 10));
                    for (Object obj2 : arrayList4) {
                        i = i2 + 1;
                        if (i2 >= 0) {
                            hl0.c0();
                            throw th;
                        }
                        arrayList2.add(new lh7((em5) obj2, new kp(i2, 2, lh7Var)));
                        i2 = i;
                    }
                } else if (!t73.d(em5Var, dm5Var)) {
                    c82.b();
                    throw th;
                }
            }
            objE1 = gl0.E0(1, arrayList2);
            if (objE1 != null) {
                p70.s("Required value was null.");
                throw th;
            }
            lh7 lh7Var2 = (lh7) objE1;
            this.b = lh7Var2;
            hh7 hh7VarA = kh7Var.a(this.a);
            this.c = hh7VarA;
            hh7 hh7VarA2 = kh7Var.a(lh7Var2);
            this.d = hh7VarA2;
            this.e = hh7VarA.c();
            this.f = hh7VarA2.c();
        }
        arrayList = arrayList2;
        th = null;
        r12 = arrayList;
        objE0 = gl0.E0(0, r12);
        if (objE0 != null) {
            p70.s("Required value was null.");
            throw th;
        }
        this.a = (lh7) objE0;
        if (!z) {
            if (em5Var instanceof bm5) {
                ArrayList arrayList5 = ((bm5) em5Var).d;
                arrayList2 = new ArrayList(il0.j0(arrayList5, 10));
                while (r3.hasNext()) {
                    i = i2 + 1;
                    if (i2 >= 0) {
                        hl0.c0();
                        throw th;
                    }
                    arrayList2.add(new lh7((em5) obj2, new kp(i2, 2, lh7Var)));
                    i2 = i;
                }
            } else if (!t73.d(em5Var, dm5Var)) {
                c82.b();
                throw th;
            }
        }
        objE1 = gl0.E0(1, arrayList2);
        if (objE1 != null) {
            p70.s("Required value was null.");
            throw th;
        }
        lh7 lh7Var3 = (lh7) objE1;
        this.b = lh7Var3;
        hh7 hh7VarA3 = kh7Var.a(this.a);
        this.c = hh7VarA3;
        hh7 hh7VarA4 = kh7Var.a(lh7Var3);
        this.d = hh7VarA4;
        this.e = hh7VarA3.c();
        this.f = hh7VarA4.c();
    }

    public final boolean a() {
        return false;
    }

    public final ExpectedType c() {
        return q40.x(this.e, this.f);
    }

    public final Object d(Object obj, mh mhVar, boolean z) {
        List listT = hl0.T(new lh7[]{this.a, this.b});
        return new Either(obj, new ArrayList(qs5.b(obj, mhVar, hl0.T(new Pair[]{new Pair(this.e, this.c), new Pair(this.f, this.d)}), listT)), listT);
    }
}
