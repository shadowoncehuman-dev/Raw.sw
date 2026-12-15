package defpackage;

import expo.modules.kotlin.jni.ExpectedType;
import expo.modules.kotlin.types.EitherOfThree;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class op1 extends jp4 {
    public final lh7 a;
    public final lh7 b;
    public final lh7 c;
    public final hh7 d;
    public final hh7 e;
    public final hh7 f;
    public final ExpectedType g;
    public final ExpectedType h;
    public final ExpectedType i;

    /* JADX WARN: Code duplicated, block: B:21:0x006f */
    /* JADX WARN: Code duplicated, block: B:23:0x0075 */
    /* JADX WARN: Code duplicated, block: B:24:0x0077 */
    /* JADX WARN: Code duplicated, block: B:26:0x007b */
    /* JADX WARN: Code duplicated, block: B:29:0x0096 */
    /* JADX WARN: Code duplicated, block: B:31:0x009e */
    /* JADX WARN: Code duplicated, block: B:34:0x00b4 */
    /* JADX WARN: Code duplicated, block: B:39:0x00c2 */
    /* JADX WARN: Code duplicated, block: B:42:0x00c9 */
    /* JADX WARN: Code duplicated, block: B:44:0x00cd */
    /* JADX WARN: Code duplicated, block: B:47:0x00e7 */
    /* JADX WARN: Code duplicated, block: B:49:0x00ef */
    /* JADX WARN: Code duplicated, block: B:52:0x0104 */
    /* JADX WARN: Code duplicated, block: B:56:0x0110 */
    /* JADX WARN: Code duplicated, block: B:58:0x013d */
    /* JADX WARN: Code duplicated, block: B:60:0x0141 */
    /* JADX WARN: Code duplicated, block: B:62:0x0145 */
    /* JADX WARN: Code duplicated, block: B:64:0x0149 */
    /* JADX WARN: Code duplicated, block: B:66:0x014d */
    /* JADX WARN: Code duplicated, block: B:70:0x0100 */
    /* JADX WARN: Code duplicated, block: B:73:0x00b0 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [dr1] */
    /* JADX WARN: Type inference failed for: r10v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r10v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r11v5, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r11v6, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARN: Type inference failed for: r12v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r12v9 */
    public op1(kh7 kh7Var, lh7 lh7Var) throws Throwable {
        Throwable th;
        ?? r12;
        ?? arrayList;
        Object objE0;
        ?? arrayList2;
        int i;
        int i2;
        Object objE1;
        Object objE2;
        int i3;
        int i4;
        lh7Var.getClass();
        em5 em5Var = lh7Var.a;
        boolean z = em5Var instanceof cm5;
        dm5 dm5Var = dm5.a;
        ?? arrayList3 = dr1.x;
        if (!z) {
            if (em5Var instanceof bm5) {
                ArrayList arrayList4 = ((bm5) em5Var).d;
                arrayList = new ArrayList(il0.j0(arrayList4, 10));
                int i5 = 0;
                for (Object obj : arrayList4) {
                    int i6 = i5 + 1;
                    if (i5 < 0) {
                        hl0.c0();
                        throw null;
                    }
                    arrayList.add(new lh7((em5) obj, new kp(i5, 2, lh7Var)));
                    i5 = i6;
                }
            } else {
                th = null;
                if (!t73.d(em5Var, dm5Var)) {
                    c82.b();
                    throw null;
                }
                r12 = arrayList3;
            }
            objE0 = gl0.E0(0, r12);
            if (objE0 != null) {
                p70.s("Required value was null.");
                throw th;
            }
            this.a = (lh7) objE0;
            if (!z) {
                arrayList2 = arrayList3;
            } else if (em5Var instanceof bm5) {
                ArrayList arrayList5 = ((bm5) em5Var).d;
                arrayList2 = new ArrayList(il0.j0(arrayList5, 10));
                i = 0;
                for (Object obj2 : arrayList5) {
                    i2 = i + 1;
                    if (i >= 0) {
                        hl0.c0();
                        throw th;
                    }
                    arrayList2.add(new lh7((em5) obj2, new kp(i, 2, lh7Var)));
                    i = i2;
                }
            } else {
                if (!t73.d(em5Var, dm5Var)) {
                    c82.b();
                    throw th;
                }
                arrayList2 = arrayList3;
            }
            objE1 = gl0.E0(1, arrayList2);
            if (objE1 != null) {
                p70.s("Required value was null.");
                throw th;
            }
            this.b = (lh7) objE1;
            if (!z) {
                if (em5Var instanceof bm5) {
                    ArrayList arrayList6 = ((bm5) em5Var).d;
                    arrayList3 = new ArrayList(il0.j0(arrayList6, 10));
                    i3 = 0;
                    for (Object obj3 : arrayList6) {
                        i4 = i3 + 1;
                        if (i3 >= 0) {
                            hl0.c0();
                            throw th;
                        }
                        arrayList3.add(new lh7((em5) obj3, new kp(i3, 2, lh7Var)));
                        i3 = i4;
                    }
                } else if (!t73.d(em5Var, dm5Var)) {
                    c82.b();
                    throw th;
                }
            }
            objE2 = gl0.E0(2, arrayList3);
            if (objE2 != null) {
                p70.s("Required value was null.");
                throw th;
            }
            lh7 lh7Var2 = (lh7) objE2;
            this.c = lh7Var2;
            hh7 hh7VarA = kh7Var.a(this.a);
            this.d = hh7VarA;
            hh7 hh7VarA2 = kh7Var.a(this.b);
            this.e = hh7VarA2;
            hh7 hh7VarA3 = kh7Var.a(lh7Var2);
            this.f = hh7VarA3;
            this.g = hh7VarA.c();
            this.h = hh7VarA2.c();
            this.i = hh7VarA3.c();
        }
        arrayList = arrayList3;
        th = null;
        r12 = arrayList;
        objE0 = gl0.E0(0, r12);
        if (objE0 != null) {
            p70.s("Required value was null.");
            throw th;
        }
        this.a = (lh7) objE0;
        if (!z) {
            arrayList2 = arrayList3;
        } else if (em5Var instanceof bm5) {
            ArrayList arrayList7 = ((bm5) em5Var).d;
            arrayList2 = new ArrayList(il0.j0(arrayList7, 10));
            i = 0;
            while (r6.hasNext()) {
                i2 = i + 1;
                if (i >= 0) {
                    hl0.c0();
                    throw th;
                }
                arrayList2.add(new lh7((em5) obj2, new kp(i, 2, lh7Var)));
                i = i2;
            }
        } else {
            if (!t73.d(em5Var, dm5Var)) {
                c82.b();
                throw th;
            }
            arrayList2 = arrayList3;
        }
        objE1 = gl0.E0(1, arrayList2);
        if (objE1 != null) {
            p70.s("Required value was null.");
            throw th;
        }
        this.b = (lh7) objE1;
        if (!z) {
            if (em5Var instanceof bm5) {
                ArrayList arrayList8 = ((bm5) em5Var).d;
                arrayList3 = new ArrayList(il0.j0(arrayList8, 10));
                i3 = 0;
                while (r3.hasNext()) {
                    i4 = i3 + 1;
                    if (i3 >= 0) {
                        hl0.c0();
                        throw th;
                    }
                    arrayList3.add(new lh7((em5) obj3, new kp(i3, 2, lh7Var)));
                    i3 = i4;
                }
            } else if (!t73.d(em5Var, dm5Var)) {
                c82.b();
                throw th;
            }
        }
        objE2 = gl0.E0(2, arrayList3);
        if (objE2 != null) {
            p70.s("Required value was null.");
            throw th;
        }
        lh7 lh7Var3 = (lh7) objE2;
        this.c = lh7Var3;
        hh7 hh7VarA4 = kh7Var.a(this.a);
        this.d = hh7VarA4;
        hh7 hh7VarA5 = kh7Var.a(this.b);
        this.e = hh7VarA5;
        hh7 hh7VarA6 = kh7Var.a(lh7Var3);
        this.f = hh7VarA6;
        this.g = hh7VarA4.c();
        this.h = hh7VarA5.c();
        this.i = hh7VarA6.c();
    }

    public final boolean a() {
        return false;
    }

    public final ExpectedType c() {
        return q40.x(this.g, this.h, this.i);
    }

    public final Object d(Object obj, mh mhVar, boolean z) {
        List listT = hl0.T(new lh7[]{this.a, this.b, this.c});
        return new EitherOfThree(obj, new ArrayList(qs5.b(obj, mhVar, hl0.T(new Pair[]{new Pair(this.g, this.d), new Pair(this.h, this.e), new Pair(this.i, this.f)}), listT)), listT);
    }
}
