package defpackage;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class hg7 implements a12 {
    public final int a;
    public final int b;
    public final List c;
    public final y05 d;
    public final SparseIntArray e;
    public final dc1 f;
    public final t27 g;
    public final SparseArray h;
    public final SparseBooleanArray i;
    public final SparseBooleanArray j;
    public final yg5 k;
    public ia2 l;
    public c12 m;
    public int n;
    public boolean o;
    public boolean p;
    public boolean q;
    public jg7 r;
    public int s;
    public int t;

    public hg7(int i, int i2, t27 t27Var, qb7 qb7Var, dc1 dc1Var) {
        this.f = dc1Var;
        this.a = i;
        this.b = i2;
        this.g = t27Var;
        if (i == 1 || i == 2) {
            this.c = Collections.singletonList(qb7Var);
        } else {
            ArrayList arrayList = new ArrayList();
            this.c = arrayList;
            arrayList.add(qb7Var);
        }
        this.d = new y05(new byte[9400], 0);
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        this.i = sparseBooleanArray;
        this.j = new SparseBooleanArray();
        SparseArray sparseArray = new SparseArray();
        this.h = sparseArray;
        this.e = new SparseIntArray();
        this.k = new yg5(1);
        this.m = c12.h;
        this.t = -1;
        sparseBooleanArray.clear();
        sparseArray.clear();
        SparseArray sparseArray2 = new SparseArray();
        int size = sparseArray2.size();
        for (int i3 = 0; i3 < size; i3++) {
            sparseArray.put(sparseArray2.keyAt(i3), (jg7) sparseArray2.valueAt(i3));
        }
        sparseArray.put(0, new qh6(new s58(this)));
        this.r = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6, types: [int] */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9, types: [int] */
    /* JADX WARN: Type inference failed for: r7v1, types: [android.util.SparseArray] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v2, types: [jg7] */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r9v2, types: [android.util.SparseBooleanArray] */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8 */
    public final int b(b12 b12Var, ka2 ka2Var) throws b15 {
        ?? r1;
        int i;
        int i2;
        boolean z;
        long j;
        long j2;
        long length = b12Var.getLength();
        int i3 = 1;
        int i4 = this.a;
        boolean z2 = i4 == 2;
        if (this.o) {
            yg5 yg5Var = this.k;
            if (length != -1 && !z2 && !yg5Var.d) {
                int i5 = this.t;
                qb7 qb7Var = yg5Var.b;
                y05 y05Var = yg5Var.c;
                if (i5 <= 0) {
                    yg5Var.a(b12Var);
                    return 0;
                }
                if (yg5Var.f) {
                    if (yg5Var.h == -9223372036854775807L) {
                        yg5Var.a(b12Var);
                        return 0;
                    }
                    if (yg5Var.e) {
                        long j3 = yg5Var.g;
                        if (j3 == -9223372036854775807L) {
                            yg5Var.a(b12Var);
                            return 0;
                        }
                        yg5Var.i = qb7Var.c(yg5Var.h) - qb7Var.b(j3);
                        yg5Var.a(b12Var);
                        return 0;
                    }
                    int iMin = (int) Math.min(112800L, b12Var.getLength());
                    if (b12Var.getPosition() != 0) {
                        ka2Var.b = 0L;
                        return 1;
                    }
                    y05Var.K(iMin);
                    b12Var.r();
                    b12Var.x(y05Var.a, 0, iMin);
                    int i6 = y05Var.c;
                    for (int i7 = y05Var.b; i7 < i6; i7++) {
                        if (y05Var.a[i7] == 71) {
                            long jX = vj8.x(y05Var, i7, i5);
                            if (jX != -9223372036854775807L) {
                                j = jX;
                                yg5Var.g = j;
                                yg5Var.e = true;
                                return 0;
                            }
                        }
                    }
                    j = -9223372036854775807L;
                    yg5Var.g = j;
                    yg5Var.e = true;
                    return 0;
                }
                long length2 = b12Var.getLength();
                int iMin2 = (int) Math.min(112800L, length2);
                long j4 = length2 - ((long) iMin2);
                if (b12Var.getPosition() != j4) {
                    ka2Var.b = j4;
                    return 1;
                }
                y05Var.K(iMin2);
                b12Var.r();
                b12Var.x(y05Var.a, 0, iMin2);
                int i8 = y05Var.b;
                int i9 = y05Var.c;
                for (int i10 = i9 - 188; i10 >= i8; i10--) {
                    byte[] bArr = y05Var.a;
                    int i11 = 0;
                    for (int i12 = -4; i12 <= 4; i12++) {
                        int i13 = (i12 * 188) + i10;
                        if (i13 < i8 || i13 >= i9 || bArr[i13] != 71) {
                            i11 = 0;
                        } else {
                            i11++;
                            if (i11 == 5) {
                                long jX2 = vj8.x(y05Var, i10, i5);
                                if (jX2 == -9223372036854775807L) {
                                    break;
                                }
                                j2 = jX2;
                                yg5Var.h = j2;
                                yg5Var.f = true;
                                return 0;
                            }
                        }
                    }
                }
                j2 = -9223372036854775807L;
                yg5Var.h = j2;
                yg5Var.f = true;
                return 0;
            }
            if (this.p) {
                z = false;
            } else {
                this.p = true;
                long j5 = yg5Var.i;
                if (j5 != -9223372036854775807L) {
                    z = false;
                    ia2 ia2Var = new ia2(new o71(15), new qi2(this.t, yg5Var.b), j5, j5 + 1, 0L, length, 188L, 940);
                    this.l = ia2Var;
                    this.m.v(ia2Var.a);
                } else {
                    z = false;
                    this.m.v(new tu(j5));
                }
            }
            if (this.q) {
                this.q = z;
                d(0L, 0L);
                if (b12Var.getPosition() != 0) {
                    ka2Var.b = 0L;
                    return 1;
                }
            }
            ia2 ia2Var2 = this.l;
            if (ia2Var2 != null && ia2Var2.c != null) {
                return ia2Var2.b(b12Var, ka2Var);
            }
            r1 = z;
        } else {
            r1 = 0;
            i3 = 1;
            i4 = i4;
        }
        y05 y05Var2 = this.d;
        byte[] bArr2 = y05Var2.a;
        if (9400 - y05Var2.b < 188) {
            int iA = y05Var2.a();
            if (iA > 0) {
                System.arraycopy(bArr2, y05Var2.b, bArr2, r1, iA);
            }
            y05Var2.L(bArr2, iA);
        }
        while (true) {
            int iA2 = y05Var2.a();
            ?? r7 = this.h;
            if (iA2 >= 188) {
                int i14 = y05Var2.b;
                int i15 = y05Var2.c;
                byte[] bArr3 = y05Var2.a;
                int i16 = i14;
                while (i16 < i15 && bArr3[i16] != 71) {
                    i16++;
                }
                y05Var2.N(i16);
                int i17 = i16 + 188;
                if (i17 > i15) {
                    int i18 = (i16 - i14) + this.s;
                    this.s = i18;
                    i = i4;
                    i2 = 2;
                    if (i == 2 && i18 > 376) {
                        throw b15.a(null, "Cannot find sync byte. Most likely not a Transport Stream.");
                    }
                } else {
                    i = i4;
                    i2 = 2;
                    this.s = r1;
                }
                int i19 = y05Var2.c;
                if (i17 > i19) {
                    return r1;
                }
                int iM = y05Var2.m();
                if ((8388608 & iM) != 0) {
                    y05Var2.N(i17);
                    return r1;
                }
                ?? r10 = (4194304 & iM) != 0 ? 1 : r1;
                int i20 = (2096896 & iM) >> 8;
                ?? r14 = (iM & 32) != 0 ? 1 : r1;
                ?? r8 = (iM & 16) != 0 ? (jg7) r7.get(i20) : 0;
                if (r8 == 0) {
                    y05Var2.N(i17);
                    return r1;
                }
                if (i != i2) {
                    int i21 = iM & 15;
                    SparseIntArray sparseIntArray = this.e;
                    int i22 = sparseIntArray.get(i20, i21 - 1);
                    sparseIntArray.put(i20, i21);
                    if (i22 == i21) {
                        y05Var2.N(i17);
                        return r1;
                    }
                    if (i21 != ((i22 + 1) & 15)) {
                        r8.b();
                    }
                }
                if (r14 != 0) {
                    int iA3 = y05Var2.A();
                    r10 = (r10 == true ? 1 : 0) | ((y05Var2.A() & 64) != 0 ? i2 : r1);
                    y05Var2.O(iA3 - 1);
                }
                boolean z3 = this.o;
                if (i == i2 || z3 || !this.j.get(i20, r1)) {
                    y05Var2.M(i17);
                    r8.a(r10, y05Var2);
                    y05Var2.M(i19);
                }
                if (i != i2 && !z3 && this.o && length != -1) {
                    this.q = true;
                }
                y05Var2.N(i17);
                return r1;
            }
            int i23 = y05Var2.c;
            int i24 = b12Var.read(bArr2, i23, 9400 - i23);
            if (i24 == -1) {
                for (?? r4 = r1; r4 < r7.size(); r4++) {
                    jg7 jg7Var = (jg7) r7.valueAt(r4);
                    if (jg7Var instanceof j35) {
                        j35 j35Var = (j35) jg7Var;
                        ?? r3 = (!z2 || j35Var.e()) ? i3 : r1;
                        if (j35Var.c == 3 && j35Var.j == -1 && ((!z2 || !(j35Var.a instanceof dq2)) && r3 != 0)) {
                            j35Var.a(i3, new y05());
                        }
                    }
                    i3 = 1;
                }
                return -1;
            }
            y05Var2.M(i23 + i24);
            i3 = 1;
        }
    }

    public final boolean c(b12 b12Var) {
        byte[] bArr = this.d.a;
        q81 q81Var = (q81) b12Var;
        q81Var.h(bArr, 0, 940, false);
        for (int i = 0; i < 188; i++) {
            int i2 = 0;
            while (true) {
                if (i2 >= 5) {
                    q81Var.f(i, false);
                    return true;
                }
                if (bArr[(i2 * 188) + i] != 71) {
                    break;
                }
                i2++;
            }
        }
        return false;
    }

    public final void d(long j, long j2) {
        ia2 ia2Var;
        long j3;
        SparseArray sparseArray = this.h;
        List list = this.c;
        t78.s(this.a != 2);
        int size = list.size();
        for (int i = 0; i < size; i++) {
            qb7 qb7Var = (qb7) list.get(i);
            synchronized (qb7Var) {
                j3 = qb7Var.b;
            }
            boolean z = j3 == -9223372036854775807L;
            if (!z) {
                long jD = qb7Var.d();
                z = (jD == -9223372036854775807L || jD == 0 || jD == j2) ? false : true;
            }
            if (z) {
                qb7Var.f(j2);
            }
        }
        if (j2 != 0 && (ia2Var = this.l) != null) {
            ia2Var.d(j2);
        }
        this.d.K(0);
        this.e.clear();
        for (int i2 = 0; i2 < sparseArray.size(); i2++) {
            ((jg7) sparseArray.valueAt(i2)).b();
        }
        this.s = 0;
    }

    public final void f(c12 c12Var) {
        if ((this.b & 1) == 0) {
            c12Var = new cj2(c12Var, this.g);
        }
        this.m = c12Var;
    }

    public final void a() {
    }
}
