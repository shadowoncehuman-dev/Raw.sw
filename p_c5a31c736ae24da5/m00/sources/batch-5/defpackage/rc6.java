package defpackage;

import android.util.SparseArray;
import java.io.EOFException;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class rc6 implements pd7 {
    public ue2 A;
    public ue2 B;
    public long C;
    public boolean E;
    public long F;
    public boolean G;
    public final oc6 a;
    public final an1 d;
    public final wm1 e;
    public qc6 f;
    public ue2 g;
    public tm1 h;
    public int p;
    public int q;
    public int r;
    public int s;
    public boolean w;
    public boolean z;
    public final ud0 b = new ud0();
    public int i = 1000;
    public long[] j = new long[1000];
    public long[] k = new long[1000];
    public long[] n = new long[1000];
    public int[] m = new int[1000];
    public int[] l = new int[1000];
    public od7[] o = new od7[1000];
    public final qi2 c = new qi2(new a66(6));
    public long t = Long.MIN_VALUE;
    public long u = Long.MIN_VALUE;
    public long v = Long.MIN_VALUE;
    public boolean y = true;
    public boolean x = true;
    public boolean D = true;

    public rc6(r9 r9Var, an1 an1Var, wm1 wm1Var) {
        this.d = an1Var;
        this.e = wm1Var;
        this.a = new oc6(r9Var);
    }

    public final void A(ue2 ue2Var, d68 d68Var) {
        ue2 ue2Var2;
        ue2 ue2Var3 = this.g;
        boolean z = ue2Var3 == null;
        rm1 rm1Var = ue2Var3 == null ? null : ue2Var3.r;
        this.g = ue2Var;
        rm1 rm1Var2 = ue2Var.r;
        an1 an1Var = this.d;
        if (an1Var != null) {
            int iF = an1Var.f(ue2Var);
            te2 te2VarA = ue2Var.a();
            te2VarA.N = iF;
            ue2Var2 = new ue2(te2VarA);
        } else {
            ue2Var2 = ue2Var;
        }
        d68Var.z = ue2Var2;
        d68Var.y = this.h;
        if (an1Var == null) {
            return;
        }
        if (z || !Objects.equals(rm1Var, rm1Var2)) {
            tm1 tm1Var = this.h;
            wm1 wm1Var = this.e;
            tm1 tm1VarC = an1Var.c(wm1Var, ue2Var);
            this.h = tm1VarC;
            d68Var.y = tm1VarC;
            if (tm1Var != null) {
                tm1Var.c(wm1Var);
            }
        }
    }

    public final synchronized long B() {
        try {
        } catch (Throwable th) {
            throw th;
        }
        return this.s != this.p ? this.j[u(this.s)] : this.C;
    }

    public final int C(d68 d68Var, i61 i61Var, int i, boolean z) {
        int i2;
        boolean z2 = (i & 2) != 0;
        ud0 ud0Var = this.b;
        synchronized (this) {
            try {
                i61Var.C = false;
                i2 = -3;
                if (this.s != this.p) {
                    ue2 ue2Var = ((pc6) this.c.s(t())).a;
                    if (z2 || ue2Var != this.g) {
                        A(ue2Var, d68Var);
                        i2 = -5;
                    } else {
                        int iU = u(this.s);
                        if (y(iU)) {
                            ((w50) i61Var).y = this.m[iU];
                            if (this.s == this.p - 1 && (z || this.w)) {
                                i61Var.a(536870912);
                            }
                            i61Var.D = this.n[iU];
                            ud0Var.x = this.l[iU];
                            ud0Var.y = this.k[iU];
                            ud0Var.z = this.o[iU];
                            i2 = -4;
                        } else {
                            i61Var.C = true;
                        }
                    }
                } else if (z || this.w) {
                    ((w50) i61Var).y = 4;
                    i61Var.D = Long.MIN_VALUE;
                    i2 = -4;
                } else {
                    ue2 ue2Var2 = this.B;
                    if (ue2Var2 != null && (z2 || ue2Var2 != this.g)) {
                        A(ue2Var2, d68Var);
                        i2 = -5;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (i2 == -4 && !i61Var.i(4)) {
            boolean z3 = (i & 1) != 0;
            if ((i & 4) == 0) {
                oc6 oc6Var = this.a;
                ud0 ud0Var2 = this.b;
                if (z3) {
                    oc6.e(oc6Var.e, i61Var, ud0Var2, oc6Var.c);
                } else {
                    oc6Var.e = oc6.e(oc6Var.e, i61Var, ud0Var2, oc6Var.c);
                }
            }
            if (!z3) {
                this.s++;
            }
        }
        return i2;
    }

    public final void D(boolean z) {
        oc6 oc6Var = this.a;
        x40 x40Var = oc6Var.d;
        r9 r9Var = oc6Var.a;
        if (((q9) x40Var.z) != null) {
            r9Var.a(x40Var);
            x40Var.z = null;
            x40Var.A = null;
        }
        x40 x40Var2 = oc6Var.d;
        int i = oc6Var.b;
        t78.s(((q9) x40Var2.z) == null);
        x40Var2.x = 0L;
        x40Var2.y = i;
        x40 x40Var3 = oc6Var.d;
        oc6Var.e = x40Var3;
        oc6Var.f = x40Var3;
        oc6Var.g = 0L;
        r9Var.k();
        this.p = 0;
        this.q = 0;
        this.r = 0;
        this.s = 0;
        this.x = true;
        this.t = Long.MIN_VALUE;
        this.u = Long.MIN_VALUE;
        this.v = Long.MIN_VALUE;
        this.w = false;
        qi2 qi2Var = this.c;
        SparseArray sparseArray = (SparseArray) qi2Var.z;
        for (int i2 = 0; i2 < sparseArray.size(); i2++) {
            ((a66) qi2Var.A).accept(sparseArray.valueAt(i2));
        }
        qi2Var.y = -1;
        sparseArray.clear();
        if (z) {
            this.A = null;
            this.B = null;
            this.y = true;
            this.D = true;
        }
    }

    public final synchronized boolean E(int i) {
        synchronized (this) {
            this.s = 0;
            oc6 oc6Var = this.a;
            oc6Var.e = oc6Var.d;
        }
        int i2 = this.q;
        if (i >= i2 && i <= this.p + i2) {
            this.t = Long.MIN_VALUE;
            this.s = i - i2;
            return true;
        }
        return false;
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x0083 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final synchronized boolean F(long r12, boolean r14) {
        /*
            r11 = this;
            monitor-enter(r11)
            monitor-enter(r11)     // Catch: java.lang.Throwable -> L74
            r0 = 0
            r11.s = r0     // Catch: java.lang.Throwable -> L7c
            oc6 r1 = r11.a     // Catch: java.lang.Throwable -> L7c
            x40 r2 = r1.d     // Catch: java.lang.Throwable -> L7c
            r1.e = r2     // Catch: java.lang.Throwable -> L7c
            monitor-exit(r11)     // Catch: java.lang.Throwable -> L79
            int r6 = r11.u(r0)     // Catch: java.lang.Throwable -> L6f
            int r1 = r11.s     // Catch: java.lang.Throwable -> L74
            int r2 = r11.p     // Catch: java.lang.Throwable -> L74
            r9 = 1
            if (r1 == r2) goto L19
            r3 = r9
            goto L1a
        L19:
            r3 = r0
        L1a:
            if (r3 == 0) goto L2c
            long[] r3 = r11.n     // Catch: java.lang.Throwable -> L6f
            r4 = r3[r6]     // Catch: java.lang.Throwable -> L6f
            int r3 = (r12 > r4 ? 1 : (r12 == r4 ? 0 : -1))
            if (r3 < 0) goto L2c
            long r3 = r11.v     // Catch: java.lang.Throwable -> L6f
            int r3 = (r12 > r3 ? 1 : (r12 == r3 ? 0 : -1))
            if (r3 <= 0) goto L2e
            if (r14 != 0) goto L2e
        L2c:
            r3 = r11
            goto L72
        L2e:
            boolean r3 = r11.D     // Catch: java.lang.Throwable -> L6f
            r10 = -1
            if (r3 == 0) goto L56
            int r2 = r2 - r1
            r1 = r0
        L35:
            if (r1 >= r2) goto L4f
            long[] r3 = r11.n     // Catch: java.lang.Throwable -> L4b
            r4 = r3[r6]     // Catch: java.lang.Throwable -> L4b
            int r3 = (r4 > r12 ? 1 : (r4 == r12 ? 0 : -1))
            if (r3 < 0) goto L41
            r2 = r1
            goto L53
        L41:
            int r6 = r6 + 1
            int r3 = r11.i     // Catch: java.lang.Throwable -> L4b
            if (r6 != r3) goto L48
            r6 = r0
        L48:
            int r1 = r1 + 1
            goto L35
        L4b:
            r0 = move-exception
            r12 = r0
            r3 = r11
            goto L85
        L4f:
            if (r14 == 0) goto L52
            goto L53
        L52:
            r2 = r10
        L53:
            r3 = r11
            r4 = r12
            goto L5f
        L56:
            int r7 = r2 - r1
            r8 = 1
            r3 = r11
            r4 = r12
            int r2 = r3.o(r4, r6, r7, r8)     // Catch: java.lang.Throwable -> L6c
        L5f:
            if (r2 != r10) goto L63
            monitor-exit(r3)
            return r0
        L63:
            r3.t = r4     // Catch: java.lang.Throwable -> L6c
            int r11 = r3.s     // Catch: java.lang.Throwable -> L6c
            int r11 = r11 + r2
            r3.s = r11     // Catch: java.lang.Throwable -> L6c
            monitor-exit(r3)
            return r9
        L6c:
            r0 = move-exception
        L6d:
            r12 = r0
            goto L85
        L6f:
            r0 = move-exception
            r3 = r11
            goto L6d
        L72:
            monitor-exit(r3)
            return r0
        L74:
            r0 = move-exception
            r3 = r11
        L76:
            r11 = r0
            r12 = r11
            goto L85
        L79:
            r0 = move-exception
            r3 = r11
            goto L76
        L7c:
            r0 = move-exception
            r3 = r11
        L7e:
            r11 = r0
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L83
            throw r11     // Catch: java.lang.Throwable -> L81
        L81:
            r0 = move-exception
            goto L76
        L83:
            r0 = move-exception
            goto L7e
        L85:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L6c
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rc6.F(long, boolean):boolean");
    }

    public final synchronized void G(int i) {
        try {
            t78.g(i >= 0 && this.s + i <= this.p);
            this.s += i;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:75:0x010c */
    /* JADX WARN: Code duplicated, block: B:77:0x0115 */
    /* JADX WARN: Code duplicated, block: B:78:0x011c */
    /* JADX WARN: Code duplicated, block: B:81:0x0133 */
    /* JADX WARN: Code duplicated, block: B:83:0x0139 */
    /* JADX WARN: Code duplicated, block: B:84:0x013b */
    /* JADX WARN: Code duplicated, block: B:88:0x0147 */
    /* JADX WARN: Code duplicated, block: B:90:0x0152 */
    /* JADX WARN: Code duplicated, block: B:91:0x0154 */
    /* JADX WARN: Code duplicated, block: B:94:0x015a */
    public void a(long j, int i, int i2, int i3, od7 od7Var) {
        ue2 ue2Var;
        an1 an1Var;
        zm1 zm1VarD;
        qi2 qi2Var;
        int i4;
        SparseArray sparseArray;
        int iKeyAt;
        boolean z;
        boolean z2;
        boolean z3;
        if (this.z) {
            ue2 ue2Var2 = this.A;
            ue2Var2.getClass();
            g(ue2Var2);
        }
        int i5 = i & 1;
        boolean z4 = i5 != 0;
        if (this.x) {
            if (!z4) {
                return;
            } else {
                this.x = false;
            }
        }
        long j2 = j + this.F;
        if (this.D) {
            if (j2 < this.t) {
                return;
            }
            if (i5 == 0) {
                if (!this.E) {
                    q40.I("SampleQueue", "Overriding unexpected non-sync sample for format: " + this.B);
                    this.E = true;
                }
                i |= 1;
            }
        }
        if (this.G) {
            if (!z4) {
                return;
            }
            synchronized (this) {
                if (this.p == 0) {
                    z3 = j2 > this.u;
                } else if (r() >= j2) {
                    z3 = false;
                } else {
                    m(this.q + h(j2));
                    z3 = true;
                }
            }
            if (!z3) {
                return;
            } else {
                this.G = false;
            }
        }
        long j3 = (this.a.g - ((long) i2)) - ((long) i3);
        synchronized (this) {
            try {
                int i6 = this.p;
                if (i6 > 0) {
                    int iU = u(i6 - 1);
                    t78.g(this.k[iU] + ((long) this.l[iU]) <= j3);
                }
                this.w = (536870912 & i) != 0;
                this.v = Math.max(this.v, j2);
                int iU2 = u(this.p);
                this.n[iU2] = j2;
                this.k[iU2] = j3;
                this.l[iU2] = i2;
                this.m[iU2] = i;
                this.o[iU2] = od7Var;
                this.j[iU2] = this.C;
                if (((SparseArray) this.c.z).size() == 0) {
                    ue2Var = this.B;
                    ue2Var.getClass();
                    an1Var = this.d;
                    if (an1Var != null) {
                        zm1VarD = an1Var.d(this.e, ue2Var);
                    } else {
                        zm1VarD = zm1.f;
                    }
                    qi2Var = this.c;
                    i4 = this.q + this.p;
                    pc6 pc6Var = new pc6(ue2Var, zm1VarD);
                    sparseArray = (SparseArray) qi2Var.z;
                    if (qi2Var.y == -1) {
                        if (sparseArray.size() == 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        t78.s(z2);
                        qi2Var.y = 0;
                    }
                    if (sparseArray.size() > 0) {
                        iKeyAt = sparseArray.keyAt(sparseArray.size() - 1);
                        if (i4 >= iKeyAt) {
                            z = true;
                        } else {
                            z = false;
                        }
                        t78.g(z);
                        if (iKeyAt == i4) {
                            ((a66) qi2Var.A).accept(sparseArray.valueAt(sparseArray.size() - 1));
                        }
                    }
                    sparseArray.append(i4, pc6Var);
                } else {
                    SparseArray sparseArray2 = (SparseArray) this.c.z;
                    if (!((pc6) sparseArray2.valueAt(sparseArray2.size() - 1)).a.equals(this.B)) {
                        ue2Var = this.B;
                        ue2Var.getClass();
                        an1Var = this.d;
                        if (an1Var != null) {
                            zm1VarD = an1Var.d(this.e, ue2Var);
                        } else {
                            zm1VarD = zm1.f;
                        }
                        qi2Var = this.c;
                        i4 = this.q + this.p;
                        pc6 pc6Var2 = new pc6(ue2Var, zm1VarD);
                        sparseArray = (SparseArray) qi2Var.z;
                        if (qi2Var.y == -1) {
                            if (sparseArray.size() == 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            t78.s(z2);
                            qi2Var.y = 0;
                        }
                        if (sparseArray.size() > 0) {
                            iKeyAt = sparseArray.keyAt(sparseArray.size() - 1);
                            if (i4 >= iKeyAt) {
                                z = true;
                            } else {
                                z = false;
                            }
                            t78.g(z);
                            if (iKeyAt == i4) {
                                ((a66) qi2Var.A).accept(sparseArray.valueAt(sparseArray.size() - 1));
                            }
                        }
                        sparseArray.append(i4, pc6Var2);
                    }
                }
                int i7 = this.p + 1;
                this.p = i7;
                int i8 = this.i;
                if (i7 == i8) {
                    int i9 = i8 + 1000;
                    long[] jArr = new long[i9];
                    long[] jArr2 = new long[i9];
                    long[] jArr3 = new long[i9];
                    int[] iArr = new int[i9];
                    int[] iArr2 = new int[i9];
                    od7[] od7VarArr = new od7[i9];
                    int i10 = this.r;
                    int i11 = i8 - i10;
                    System.arraycopy(this.k, i10, jArr2, 0, i11);
                    System.arraycopy(this.n, this.r, jArr3, 0, i11);
                    System.arraycopy(this.m, this.r, iArr, 0, i11);
                    System.arraycopy(this.l, this.r, iArr2, 0, i11);
                    System.arraycopy(this.o, this.r, od7VarArr, 0, i11);
                    System.arraycopy(this.j, this.r, jArr, 0, i11);
                    int i12 = this.r;
                    System.arraycopy(this.k, 0, jArr2, i11, i12);
                    System.arraycopy(this.n, 0, jArr3, i11, i12);
                    System.arraycopy(this.m, 0, iArr, i11, i12);
                    System.arraycopy(this.l, 0, iArr2, i11, i12);
                    System.arraycopy(this.o, 0, od7VarArr, i11, i12);
                    System.arraycopy(this.j, 0, jArr, i11, i12);
                    this.k = jArr2;
                    this.n = jArr3;
                    this.m = iArr;
                    this.l = iArr2;
                    this.o = od7VarArr;
                    this.j = jArr;
                    this.r = 0;
                    this.i = i9;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b(y05 y05Var, int i, int i2) {
        while (true) {
            oc6 oc6Var = this.a;
            if (i <= 0) {
                oc6Var.getClass();
                return;
            }
            int iB = oc6Var.b(i);
            x40 x40Var = oc6Var.f;
            q9 q9Var = (q9) x40Var.z;
            y05Var.k(q9Var.a, ((int) (oc6Var.g - x40Var.x)) + q9Var.b, iB);
            i -= iB;
            long j = oc6Var.g + ((long) iB);
            oc6Var.g = j;
            x40 x40Var2 = oc6Var.f;
            if (j == x40Var2.y) {
                oc6Var.f = (x40) x40Var2.A;
            }
        }
    }

    public final int c(o21 o21Var, int i, boolean z) throws EOFException {
        oc6 oc6Var = this.a;
        int iB = oc6Var.b(i);
        x40 x40Var = oc6Var.f;
        q9 q9Var = (q9) x40Var.z;
        int i2 = o21Var.read(q9Var.a, ((int) (oc6Var.g - x40Var.x)) + q9Var.b, iB);
        if (i2 == -1) {
            if (z) {
                return -1;
            }
            p70.p();
            return 0;
        }
        long j = oc6Var.g + ((long) i2);
        oc6Var.g = j;
        x40 x40Var2 = oc6Var.f;
        if (j == x40Var2.y) {
            oc6Var.f = (x40) x40Var2.A;
        }
        return i2;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0059 */
    public final void g(ue2 ue2Var) {
        ue2 ue2VarP = p(ue2Var);
        boolean z = false;
        this.z = false;
        this.A = ue2Var;
        synchronized (this) {
            try {
                this.y = false;
                if (!Objects.equals(ue2VarP, this.B)) {
                    if (((SparseArray) this.c.z).size() == 0) {
                        this.B = ue2VarP;
                    } else {
                        SparseArray sparseArray = (SparseArray) this.c.z;
                        if (((pc6) sparseArray.valueAt(sparseArray.size() - 1)).a.equals(ue2VarP)) {
                            SparseArray sparseArray2 = (SparseArray) this.c.z;
                            this.B = ((pc6) sparseArray2.valueAt(sparseArray2.size() - 1)).a;
                        } else {
                            this.B = ue2VarP;
                        }
                    }
                    boolean z2 = this.D;
                    ue2 ue2Var2 = this.B;
                    this.D = z2 & je4.a(ue2Var2.n, ue2Var2.k);
                    this.E = false;
                    z = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        qc6 qc6Var = this.f;
        if (qc6Var == null || !z) {
            return;
        }
        qc6Var.b();
    }

    public final int h(long j) {
        int i = this.p;
        int iU = u(i - 1);
        while (i > this.s && this.n[iU] >= j) {
            i--;
            iU--;
            if (iU == -1) {
                iU = this.i - 1;
            }
        }
        return i;
    }

    public final long i(int i) {
        this.u = Math.max(this.u, s(i));
        this.p -= i;
        int i2 = this.q + i;
        this.q = i2;
        int i3 = this.r + i;
        this.r = i3;
        int i4 = this.i;
        if (i3 >= i4) {
            this.r = i3 - i4;
        }
        int i5 = this.s - i;
        this.s = i5;
        int i6 = 0;
        if (i5 < 0) {
            this.s = 0;
        }
        qi2 qi2Var = this.c;
        SparseArray sparseArray = (SparseArray) qi2Var.z;
        while (i6 < sparseArray.size() - 1) {
            int i7 = i6 + 1;
            if (i2 < sparseArray.keyAt(i7)) {
                break;
            }
            ((a66) qi2Var.A).accept(sparseArray.valueAt(i6));
            sparseArray.removeAt(i6);
            int i8 = qi2Var.y;
            if (i8 > 0) {
                qi2Var.y = i8 - 1;
            }
            i6 = i7;
        }
        if (this.p != 0) {
            return this.k[this.r];
        }
        int i9 = this.r;
        if (i9 == 0) {
            i9 = this.i;
        }
        int i10 = i9 - 1;
        return this.k[i10] + ((long) this.l[i10]);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0013 */
    public final void j(boolean z, boolean z2, long j) {
        Throwable th;
        Throwable th2;
        oc6 oc6Var = this.a;
        synchronized (this) {
            try {
                try {
                    int i = this.p;
                    long jI = -1;
                    if (i != 0) {
                        long[] jArr = this.n;
                        int i2 = this.r;
                        if (j >= jArr[i2]) {
                            if (z2) {
                                try {
                                    int i3 = this.s;
                                    if (i3 != i) {
                                        i = i3 + 1;
                                    }
                                } catch (Throwable th3) {
                                    th2 = th3;
                                    throw th2;
                                }
                            }
                            int iO = o(j, i2, i, z);
                            if (iO != -1) {
                                jI = i(iO);
                            }
                        }
                    }
                    oc6Var.a(jI);
                } catch (Throwable th4) {
                    th = th4;
                    th2 = th;
                    throw th2;
                }
            } catch (Throwable th5) {
                th = th5;
                th2 = th;
                throw th2;
            }
        }
    }

    public final void k() {
        long jI;
        oc6 oc6Var = this.a;
        synchronized (this) {
            int i = this.p;
            jI = i == 0 ? -1L : i(i);
        }
        oc6Var.a(jI);
    }

    public final void l(long j) {
        if (this.p == 0) {
            return;
        }
        t78.g(j > r());
        n(this.q + h(j));
    }

    public final long m(int i) {
        int i2 = this.q;
        int i3 = this.p;
        int i4 = (i2 + i3) - i;
        boolean z = false;
        t78.g(i4 >= 0 && i4 <= i3 - this.s);
        int i5 = this.p - i4;
        this.p = i5;
        this.v = Math.max(this.u, s(i5));
        if (i4 == 0 && this.w) {
            z = true;
        }
        this.w = z;
        qi2 qi2Var = this.c;
        SparseArray sparseArray = (SparseArray) qi2Var.z;
        for (int size = sparseArray.size() - 1; size >= 0 && i < sparseArray.keyAt(size); size--) {
            ((a66) qi2Var.A).accept(sparseArray.valueAt(size));
            sparseArray.removeAt(size);
        }
        qi2Var.y = sparseArray.size() > 0 ? Math.min(qi2Var.y, sparseArray.size() - 1) : -1;
        int i6 = this.p;
        if (i6 == 0) {
            return 0L;
        }
        int iU = u(i6 - 1);
        return this.k[iU] + ((long) this.l[iU]);
    }

    public final void n(int i) {
        x40 x40Var;
        long jM = m(i);
        oc6 oc6Var = this.a;
        int i2 = oc6Var.b;
        r9 r9Var = oc6Var.a;
        t78.g(jM <= oc6Var.g);
        oc6Var.g = jM;
        if (jM != 0) {
            x40 x40Var2 = oc6Var.d;
            if (jM != x40Var2.x) {
                while (true) {
                    long j = oc6Var.g;
                    long j2 = x40Var2.y;
                    x40Var = (x40) x40Var2.A;
                    if (j <= j2) {
                        break;
                    } else {
                        x40Var2 = x40Var;
                    }
                }
                x40Var.getClass();
                if (((q9) x40Var.z) != null) {
                    r9Var.a(x40Var);
                    x40Var.z = null;
                    x40Var.A = null;
                }
                x40 x40Var3 = new x40(x40Var2.y, i2);
                x40Var2.A = x40Var3;
                if (oc6Var.g == x40Var2.y) {
                    x40Var2 = x40Var3;
                }
                oc6Var.f = x40Var2;
                if (oc6Var.e == x40Var) {
                    oc6Var.e = x40Var3;
                    return;
                }
                return;
            }
        }
        x40 x40Var4 = oc6Var.d;
        if (((q9) x40Var4.z) != null) {
            r9Var.a(x40Var4);
            x40Var4.z = null;
            x40Var4.A = null;
        }
        x40 x40Var5 = new x40(oc6Var.g, i2);
        oc6Var.d = x40Var5;
        oc6Var.e = x40Var5;
        oc6Var.f = x40Var5;
    }

    public final int o(long j, int i, int i2, boolean z) {
        int i3 = -1;
        for (int i4 = 0; i4 < i2; i4++) {
            long j2 = this.n[i];
            if (j2 > j) {
                break;
            }
            if (!z || (this.m[i] & 1) != 0) {
                if (j2 == j) {
                    return i4;
                }
                i3 = i4;
            }
            i++;
            if (i == this.i) {
                i = 0;
            }
        }
        return i3;
    }

    public ue2 p(ue2 ue2Var) {
        if (this.F == 0 || ue2Var.s == Long.MAX_VALUE) {
            return ue2Var;
        }
        te2 te2VarA = ue2Var.a();
        te2VarA.r = ue2Var.s + this.F;
        return new ue2(te2VarA);
    }

    public final synchronized long q() {
        return this.v;
    }

    public final synchronized long r() {
        return Math.max(this.u, s(this.s));
    }

    public final long s(int i) {
        long jMax = Long.MIN_VALUE;
        if (i == 0) {
            return Long.MIN_VALUE;
        }
        int iU = u(i - 1);
        for (int i2 = 0; i2 < i; i2++) {
            jMax = Math.max(jMax, this.n[iU]);
            if ((this.m[iU] & 1) != 0) {
                return jMax;
            }
            iU--;
            if (iU == -1) {
                iU = this.i - 1;
            }
        }
        return jMax;
    }

    public final int t() {
        return this.q + this.s;
    }

    public final int u(int i) {
        int i2 = this.r + i;
        int i3 = this.i;
        return i2 < i3 ? i2 : i2 - i3;
    }

    public final synchronized int v(long j, boolean z) {
        Throwable th;
        try {
            try {
                int iU = u(this.s);
                int i = this.s;
                int i2 = this.p;
                if (!(i != i2) || j < this.n[iU]) {
                    return 0;
                }
                if (j > this.v && z) {
                    return i2 - i;
                }
                int iO = o(j, iU, i2 - i, true);
                if (iO == -1) {
                    return 0;
                }
                return iO;
            } catch (Throwable th2) {
                th = th2;
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            throw th;
        }
    }

    public final synchronized ue2 w() {
        return this.y ? null : this.B;
    }

    public final synchronized boolean x(boolean z) {
        ue2 ue2Var;
        boolean z2 = false;
        if (this.s != this.p) {
            if (((pc6) this.c.s(t())).a != this.g) {
                return true;
            }
            return y(u(this.s));
        }
        if (z || this.w || ((ue2Var = this.B) != null && ue2Var != this.g)) {
            z2 = true;
        }
        return z2;
    }

    public final boolean y(int i) {
        tm1 tm1Var = this.h;
        if (tm1Var == null || tm1Var.getState() == 4) {
            return true;
        }
        return (this.m[i] & 1073741824) == 0 && this.h.b();
    }

    public final void z() {
        tm1 tm1Var = this.h;
        if (tm1Var == null || tm1Var.getState() != 1) {
            return;
        }
        sm1 sm1VarF = this.h.f();
        sm1VarF.getClass();
        throw sm1VarF;
    }
}
