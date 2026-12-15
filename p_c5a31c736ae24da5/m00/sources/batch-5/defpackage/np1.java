package defpackage;

import expo.modules.kotlin.jni.ExpectedType;
import expo.modules.kotlin.types.EitherOfFour;
import java.util.ArrayList;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class np1 extends jp4 {
    public final lh7 a;
    public final lh7 b;
    public final lh7 c;
    public final lh7 d;
    public final hh7 e;
    public final hh7 f;
    public final hh7 g;
    public final hh7 h;
    public final ExpectedType i;
    public final ExpectedType j;
    public final ExpectedType k;
    public final ExpectedType l;

    /* JADX WARN: Code duplicated, block: B:21:0x006f */
    /* JADX WARN: Code duplicated, block: B:23:0x0075 */
    /* JADX WARN: Code duplicated, block: B:24:0x0077 */
    /* JADX WARN: Code duplicated, block: B:26:0x007b */
    /* JADX WARN: Code duplicated, block: B:29:0x0096 */
    /* JADX WARN: Code duplicated, block: B:31:0x009e */
    /* JADX WARN: Code duplicated, block: B:34:0x00b4 */
    /* JADX WARN: Code duplicated, block: B:39:0x00c2 */
    /* JADX WARN: Code duplicated, block: B:41:0x00c8 */
    /* JADX WARN: Code duplicated, block: B:42:0x00ca */
    /* JADX WARN: Code duplicated, block: B:44:0x00ce */
    /* JADX WARN: Code duplicated, block: B:47:0x00e9 */
    /* JADX WARN: Code duplicated, block: B:49:0x00f1 */
    /* JADX WARN: Code duplicated, block: B:52:0x0106 */
    /* JADX WARN: Code duplicated, block: B:57:0x0113 */
    /* JADX WARN: Code duplicated, block: B:60:0x011a */
    /* JADX WARN: Code duplicated, block: B:62:0x011e */
    /* JADX WARN: Code duplicated, block: B:65:0x0138 */
    /* JADX WARN: Code duplicated, block: B:67:0x0140 */
    /* JADX WARN: Code duplicated, block: B:70:0x0155 */
    /* JADX WARN: Code duplicated, block: B:74:0x0162 */
    /* JADX WARN: Code duplicated, block: B:76:0x019d */
    /* JADX WARN: Code duplicated, block: B:78:0x01a1 */
    /* JADX WARN: Code duplicated, block: B:80:0x01a5 */
    /* JADX WARN: Code duplicated, block: B:82:0x01a9 */
    /* JADX WARN: Code duplicated, block: B:84:0x01ad */
    /* JADX WARN: Code duplicated, block: B:86:0x01b1 */
    /* JADX WARN: Code duplicated, block: B:88:0x01b5 */
    /* JADX WARN: Code duplicated, block: B:93:0x0151 */
    /* JADX WARN: Code duplicated, block: B:94:0x0102 */
    /* JADX WARN: Code duplicated, block: B:97:0x00b0 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [dr1] */
    /* JADX WARN: Type inference failed for: r10v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r10v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v5, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r11v6, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r12v12 */
    /* JADX WARN: Type inference failed for: r12v13 */
    /* JADX WARN: Type inference failed for: r12v14 */
    /* JADX WARN: Type inference failed for: r12v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v3, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r9v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v8 */
    public np1(kh7 kh7Var, lh7 lh7Var) throws Throwable {
        Throwable th;
        ?? r12;
        ?? arrayList;
        Object objE0;
        ?? arrayList2;
        int i;
        int i2;
        Object objE1;
        ?? arrayList3;
        int i3;
        int i4;
        Object objE2;
        Object objE3;
        int i5;
        int i6;
        lh7Var.getClass();
        em5 em5Var = lh7Var.a;
        boolean z = em5Var instanceof cm5;
        dm5 dm5Var = dm5.a;
        ?? arrayList4 = dr1.x;
        if (!z) {
            if (em5Var instanceof bm5) {
                ArrayList arrayList5 = ((bm5) em5Var).d;
                arrayList = new ArrayList(il0.j0(arrayList5, 10));
                int i7 = 0;
                for (Object obj : arrayList5) {
                    int i8 = i7 + 1;
                    if (i7 < 0) {
                        hl0.c0();
                        throw null;
                    }
                    arrayList.add(new lh7((em5) obj, new kp(i7, 2, lh7Var)));
                    i7 = i8;
                }
            } else {
                th = null;
                if (!t73.d(em5Var, dm5Var)) {
                    c82.b();
                    throw null;
                }
                r12 = arrayList4;
            }
            objE0 = gl0.E0(0, r12);
            if (objE0 != null) {
                p70.s("Required value was null.");
                throw th;
            }
            this.a = (lh7) objE0;
            if (!z) {
                arrayList2 = arrayList4;
            } else if (em5Var instanceof bm5) {
                ArrayList arrayList6 = ((bm5) em5Var).d;
                arrayList2 = new ArrayList(il0.j0(arrayList6, 10));
                i = 0;
                for (Object obj2 : arrayList6) {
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
                arrayList2 = arrayList4;
            }
            objE1 = gl0.E0(1, arrayList2);
            if (objE1 != null) {
                p70.s("Required value was null.");
                throw th;
            }
            this.b = (lh7) objE1;
            if (!z) {
                arrayList3 = arrayList4;
            } else if (em5Var instanceof bm5) {
                ArrayList arrayList7 = ((bm5) em5Var).d;
                arrayList3 = new ArrayList(il0.j0(arrayList7, 10));
                i3 = 0;
                for (Object obj3 : arrayList7) {
                    i4 = i3 + 1;
                    if (i3 >= 0) {
                        hl0.c0();
                        throw th;
                    }
                    arrayList3.add(new lh7((em5) obj3, new kp(i3, 2, lh7Var)));
                    i3 = i4;
                }
            } else {
                if (!t73.d(em5Var, dm5Var)) {
                    c82.b();
                    throw th;
                }
                arrayList3 = arrayList4;
            }
            objE2 = gl0.E0(2, arrayList3);
            if (objE2 != null) {
                p70.s("Required value was null.");
                throw th;
            }
            this.c = (lh7) objE2;
            if (!z) {
                if (em5Var instanceof bm5) {
                    ArrayList arrayList8 = ((bm5) em5Var).d;
                    arrayList4 = new ArrayList(il0.j0(arrayList8, 10));
                    i5 = 0;
                    for (Object obj4 : arrayList8) {
                        i6 = i5 + 1;
                        if (i5 >= 0) {
                            hl0.c0();
                            throw th;
                        }
                        arrayList4.add(new lh7((em5) obj4, new kp(i5, 2, lh7Var)));
                        i5 = i6;
                    }
                } else if (!t73.d(em5Var, dm5Var)) {
                    c82.b();
                    throw th;
                }
            }
            objE3 = gl0.E0(3, arrayList4);
            if (objE3 != null) {
                p70.s("Required value was null.");
                throw th;
            }
            lh7 lh7Var2 = (lh7) objE3;
            this.d = lh7Var2;
            hh7 hh7VarA = kh7Var.a(this.a);
            this.e = hh7VarA;
            hh7 hh7VarA2 = kh7Var.a(this.b);
            this.f = hh7VarA2;
            hh7 hh7VarA3 = kh7Var.a(this.c);
            this.g = hh7VarA3;
            hh7 hh7VarA4 = kh7Var.a(lh7Var2);
            this.h = hh7VarA4;
            this.i = hh7VarA.c();
            this.j = hh7VarA2.c();
            this.k = hh7VarA3.c();
            this.l = hh7VarA4.c();
        }
        arrayList = arrayList4;
        th = null;
        r12 = arrayList;
        objE0 = gl0.E0(0, r12);
        if (objE0 != null) {
            p70.s("Required value was null.");
            throw th;
        }
        this.a = (lh7) objE0;
        if (!z) {
            arrayList2 = arrayList4;
        } else if (em5Var instanceof bm5) {
            ArrayList arrayList9 = ((bm5) em5Var).d;
            arrayList2 = new ArrayList(il0.j0(arrayList9, 10));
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
            arrayList2 = arrayList4;
        }
        objE1 = gl0.E0(1, arrayList2);
        if (objE1 != null) {
            p70.s("Required value was null.");
            throw th;
        }
        this.b = (lh7) objE1;
        if (!z) {
            arrayList3 = arrayList4;
        } else if (em5Var instanceof bm5) {
            ArrayList arrayList10 = ((bm5) em5Var).d;
            arrayList3 = new ArrayList(il0.j0(arrayList10, 10));
            i3 = 0;
            while (r6.hasNext()) {
                i4 = i3 + 1;
                if (i3 >= 0) {
                    hl0.c0();
                    throw th;
                }
                arrayList3.add(new lh7((em5) obj3, new kp(i3, 2, lh7Var)));
                i3 = i4;
            }
        } else {
            if (!t73.d(em5Var, dm5Var)) {
                c82.b();
                throw th;
            }
            arrayList3 = arrayList4;
        }
        objE2 = gl0.E0(2, arrayList3);
        if (objE2 != null) {
            p70.s("Required value was null.");
            throw th;
        }
        this.c = (lh7) objE2;
        if (!z) {
            if (em5Var instanceof bm5) {
                ArrayList arrayList11 = ((bm5) em5Var).d;
                arrayList4 = new ArrayList(il0.j0(arrayList11, 10));
                i5 = 0;
                while (r3.hasNext()) {
                    i6 = i5 + 1;
                    if (i5 >= 0) {
                        hl0.c0();
                        throw th;
                    }
                    arrayList4.add(new lh7((em5) obj4, new kp(i5, 2, lh7Var)));
                    i5 = i6;
                }
            } else if (!t73.d(em5Var, dm5Var)) {
                c82.b();
                throw th;
            }
        }
        objE3 = gl0.E0(3, arrayList4);
        if (objE3 != null) {
            p70.s("Required value was null.");
            throw th;
        }
        lh7 lh7Var3 = (lh7) objE3;
        this.d = lh7Var3;
        hh7 hh7VarA5 = kh7Var.a(this.a);
        this.e = hh7VarA5;
        hh7 hh7VarA6 = kh7Var.a(this.b);
        this.f = hh7VarA6;
        hh7 hh7VarA7 = kh7Var.a(this.c);
        this.g = hh7VarA7;
        hh7 hh7VarA8 = kh7Var.a(lh7Var3);
        this.h = hh7VarA8;
        this.i = hh7VarA5.c();
        this.j = hh7VarA6.c();
        this.k = hh7VarA7.c();
        this.l = hh7VarA8.c();
    }

    public final boolean a() {
        return false;
    }

    public final ExpectedType c() {
        return q40.x(this.i, this.j, this.k, this.l);
    }

    public final Object d(Object obj, mh mhVar, boolean z) {
        lh7 lh7Var = this.a;
        lh7 lh7Var2 = this.b;
        lh7 lh7Var3 = this.c;
        lh7 lh7Var4 = this.d;
        return new EitherOfFour(obj, new ArrayList(qs5.b(obj, mhVar, hl0.T(new Pair[]{new Pair(this.i, this.e), new Pair(this.j, this.f), new Pair(this.k, this.g), new Pair(this.l, this.h)}), hl0.T(new lh7[]{lh7Var, lh7Var2, lh7Var3, lh7Var4}))), hl0.T(new lh7[]{lh7Var, lh7Var2, lh7Var3, lh7Var4}));
    }
}
