package defpackage;

import android.util.Pair;
import android.util.SparseArray;
import java.math.RoundingMode;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Objects;
import java.util.PriorityQueue;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class nh2 implements a12 {
    public static final byte[] P = {-94, 57, 79, 82, 90, -101, 79, 20, -94, 68, 108, 66, 124, 100, -115, -12};
    public static final ue2 Q;
    public long A;
    public long B;
    public long C;
    public mh2 D;
    public int E;
    public int F;
    public int G;
    public boolean H;
    public boolean I;
    public c12 J;
    public pd7[] K;
    public pd7[] L;
    public boolean M;
    public boolean N;
    public long O;
    public final t27 a;
    public final int b;
    public final jd7 c;
    public final List d;
    public final byte[] i;
    public final y05 j;
    public final qb7 k;
    public final k8 p;
    public final pd7 q;
    public final k66 r;
    public g06 s;
    public int t;
    public int u;
    public long v;
    public int w;
    public y05 x;
    public long y;
    public int z;
    public final be1 l = new be1(13);
    public final y05 m = new y05(16);
    public final y05 f = new y05(ej2.c);
    public final y05 g = new y05(6);
    public final y05 h = new y05();
    public final ArrayDeque n = new ArrayDeque();
    public final ArrayDeque o = new ArrayDeque();
    public final SparseArray e = new SparseArray();

    static {
        te2 te2Var = new te2();
        te2Var.m = je4.p("application/x-emsg");
        Q = new ue2(te2Var);
    }

    public nh2(t27 t27Var, int i, qb7 qb7Var, jd7 jd7Var, List list, l65 l65Var) {
        this.a = t27Var;
        this.b = i;
        this.k = qb7Var;
        this.c = jd7Var;
        this.d = Collections.unmodifiableList(list);
        this.q = l65Var;
        byte[] bArr = new byte[16];
        this.i = bArr;
        this.j = new y05(bArr);
        c33 c33Var = e33.y;
        this.s = g06.B;
        this.B = -9223372036854775807L;
        this.A = -9223372036854775807L;
        this.C = -9223372036854775807L;
        this.J = c12.h;
        this.K = new pd7[0];
        this.L = new pd7[0];
        this.p = new k8(new js(20, this));
        this.r = new k66(7);
        this.O = -1L;
    }

    public static rm1 h(List list) {
        int size = list.size();
        ArrayList arrayList = null;
        for (int i = 0; i < size; i++) {
            vg4 vg4Var = (vg4) list.get(i);
            if (((w50) vg4Var).y == 1886614376) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                byte[] bArr = vg4Var.z.a;
                mr8 mr8VarO = bj2.o(bArr);
                UUID uuid = mr8VarO == null ? null : (UUID) mr8VarO.b;
                if (uuid == null) {
                    q40.I("FragmentedMp4Extractor", "Skipped pssh atom (failed to extract uuid)");
                } else {
                    arrayList.add(new qm1(uuid, null, "video/mp4", bArr));
                }
            }
        }
        if (arrayList == null) {
            return null;
        }
        return new rm1(null, false, (qm1[]) arrayList.toArray(new qm1[0]));
    }

    public static void i(y05 y05Var, int i, ld7 ld7Var) throws b15 {
        y05Var.N(i + 8);
        int iM = y05Var.m();
        byte[] bArr = b50.a;
        if ((iM & 1) != 0) {
            throw b15.c("Overriding TrackEncryptionBox parameters is unsupported.");
        }
        boolean z = (iM & 2) != 0;
        int iE = y05Var.E();
        if (iE == 0) {
            Arrays.fill(ld7Var.l, 0, ld7Var.e, false);
            return;
        }
        int i2 = ld7Var.e;
        y05 y05Var2 = ld7Var.n;
        if (iE != i2) {
            StringBuilder sbL = d37.l("Senc sample count ", iE, " is different from fragment sample count");
            sbL.append(ld7Var.e);
            throw b15.a(null, sbL.toString());
        }
        Arrays.fill(ld7Var.l, 0, iE, z);
        y05Var2.K(y05Var.a());
        ld7Var.k = true;
        ld7Var.o = true;
        y05Var.k(y05Var2.a, 0, y05Var2.c);
        y05Var2.N(0);
        ld7Var.o = false;
    }

    public static Pair j(long j, y05 y05Var) throws b15 {
        long jG;
        long jG2;
        y05 y05Var2 = y05Var;
        y05Var2.N(8);
        int iE = b50.e(y05Var2.m());
        y05Var2.O(4);
        long jC = y05Var2.C();
        if (iE == 0) {
            jG = y05Var2.C();
            jG2 = y05Var2.C();
        } else {
            jG = y05Var2.G();
            jG2 = y05Var2.G();
        }
        long j2 = jG2 + j;
        String str = sq7.a;
        long jW = sq7.W(jG, 1000000L, jC, RoundingMode.DOWN);
        y05Var2.O(2);
        int iH = y05Var2.H();
        int[] iArr = new int[iH];
        long[] jArr = new long[iH];
        long[] jArr2 = new long[iH];
        long[] jArr3 = new long[iH];
        long j3 = j2;
        long j4 = jW;
        int i = 0;
        while (i < iH) {
            int iM = y05Var2.m();
            if ((Integer.MIN_VALUE & iM) != 0) {
                throw b15.a(null, "Unhandled indirect reference");
            }
            long jC2 = y05Var2.C();
            iArr[i] = iM & Integer.MAX_VALUE;
            jArr[i] = j3;
            jArr3[i] = j4;
            jG += jC2;
            long[] jArr4 = jArr2;
            long[] jArr5 = jArr3;
            long jW2 = sq7.W(jG, 1000000L, jC, RoundingMode.DOWN);
            jArr4[i] = jW2 - jArr5[i];
            y05Var2.O(4);
            j3 += (long) iArr[i];
            i++;
            iH = iH;
            y05Var2 = y05Var;
            j4 = jW2;
            jArr2 = jArr4;
            jArr3 = jArr5;
        }
        return Pair.create(Long.valueOf(jW), new pg0(iArr, jArr, jArr2, jArr3));
    }

    /* JADX WARN: Code duplicated, block: B:110:0x0209 */
    /* JADX WARN: Code duplicated, block: B:131:0x0278 */
    /* JADX WARN: Code duplicated, block: B:522:0x0285 */
    public final int b(b12 b12Var, ka2 ka2Var) throws b15 {
        k8 k8Var;
        y05 y05Var;
        ArrayDeque arrayDeque;
        int i;
        qb7 qb7Var;
        mh2 mh2Var;
        boolean z;
        int i2;
        mh2 mh2Var2;
        String str;
        int i3;
        int iF;
        int i4;
        boolean z2;
        int i5;
        int i6;
        String strV;
        String strV2;
        long j;
        long jA;
        long jW;
        long jC;
        while (true) {
            int i7 = this.t;
            ArrayDeque arrayDeque2 = this.n;
            k8Var = this.p;
            y05Var = this.j;
            k66 k66Var = this.r;
            SparseArray sparseArray = this.e;
            boolean z3 = true;
            if (i7 != 0) {
                arrayDeque = this.o;
                i = this.b;
                qb7Var = this.k;
                if (i7 != 1) {
                    long j2 = Long.MAX_VALUE;
                    if (i7 != 2) {
                        mh2Var = this.D;
                        if (mh2Var != null) {
                            z = true;
                            i2 = 8;
                            break;
                        }
                        int size = sparseArray.size();
                        int i8 = 0;
                        mh2 mh2Var3 = null;
                        while (i8 < size) {
                            mh2 mh2Var4 = (mh2) sparseArray.valueAt(i8);
                            boolean z4 = z3;
                            boolean z5 = mh2Var4.m;
                            ld7 ld7Var = mh2Var4.b;
                            if (z5) {
                                i6 = size;
                            } else {
                                i6 = size;
                                if (mh2Var4.f != mh2Var4.d.b) {
                                }
                                i8++;
                                z3 = z4;
                                size = i6;
                            }
                            if (!z5 || mh2Var4.h != ld7Var.d) {
                                long j3 = !z5 ? mh2Var4.d.c[mh2Var4.f] : ld7Var.f[mh2Var4.h];
                                if (j3 < j2) {
                                    mh2Var3 = mh2Var4;
                                    j2 = j3;
                                }
                            }
                            i8++;
                            z3 = z4;
                            size = i6;
                        }
                        z = z3;
                        i2 = 8;
                        if (mh2Var3 != null) {
                            int position = (int) ((!mh2Var3.m ? mh2Var3.d.c[mh2Var3.f] : mh2Var3.b.f[mh2Var3.h]) - b12Var.getPosition());
                            if (position < 0) {
                                q40.I("FragmentedMp4Extractor", "Ignoring negative offset to sample data.");
                                position = 0;
                            }
                            b12Var.t(position);
                            this.D = mh2Var3;
                            mh2Var = mh2Var3;
                            break;
                        }
                        int position2 = (int) (this.y - b12Var.getPosition());
                        if (position2 < 0) {
                            throw b15.a(null, "Offset to end of mdat was negative.");
                        }
                        b12Var.t(position2);
                        g();
                    } else {
                        int size2 = sparseArray.size();
                        mh2 mh2Var5 = null;
                        for (int i9 = 0; i9 < size2; i9++) {
                            ld7 ld7Var2 = ((mh2) sparseArray.valueAt(i9)).b;
                            if (ld7Var2.o) {
                                long j4 = ld7Var2.c;
                                if (j4 < j2) {
                                    mh2Var5 = (mh2) sparseArray.valueAt(i9);
                                    j2 = j4;
                                }
                            }
                        }
                        if (mh2Var5 == null) {
                            this.t = 3;
                        } else {
                            int position3 = (int) (j2 - b12Var.getPosition());
                            if (position3 < 0) {
                                throw b15.a(null, "Offset to encryption data was negative.");
                            }
                            b12Var.t(position3);
                            ld7 ld7Var3 = mh2Var5.b;
                            y05 y05Var2 = ld7Var3.n;
                            b12Var.readFully(y05Var2.a, 0, y05Var2.c);
                            y05Var2.N(0);
                            ld7Var3.o = false;
                        }
                    }
                } else {
                    int i10 = (int) (this.v - ((long) this.w));
                    y05 y05Var3 = this.x;
                    if (y05Var3 != null) {
                        b12Var.readFully(y05Var3.a, 8, i10);
                        int i11 = this.u;
                        vg4 vg4Var = new vg4(i11, y05Var3);
                        if (!arrayDeque2.isEmpty()) {
                            ((ug4) arrayDeque2.peek()).A.add(vg4Var);
                        } else if (i11 == 1936286840) {
                            Pair pairJ = j(b12Var.getPosition(), y05Var3);
                            k66Var.e((pg0) pairJ.second);
                            if (!this.M) {
                                this.C = ((Long) pairJ.first).longValue();
                                this.J.v((zh6) pairJ.second);
                                this.M = true;
                            } else if ((i & 256) != 0 && !this.N && ((LinkedHashMap) k66Var.x).size() > 1) {
                                this.O = b12Var.getPosition();
                            }
                        } else if (i11 == 1701671783 && this.K.length != 0) {
                            y05Var3.N(8);
                            int iE = b50.e(y05Var3.m());
                            long j5 = -9223372036854775807L;
                            if (iE == 0) {
                                strV = y05Var3.v();
                                strV.getClass();
                                strV2 = y05Var3.v();
                                strV2.getClass();
                                long jC2 = y05Var3.C();
                                long jC3 = y05Var3.C();
                                RoundingMode roundingMode = RoundingMode.DOWN;
                                long jW2 = sq7.W(jC3, 1000000L, jC2, roundingMode);
                                long j6 = this.C;
                                long j7 = j6 != -9223372036854775807L ? j6 + jW2 : -9223372036854775807L;
                                j = jW2;
                                jA = j7;
                                jW = sq7.W(y05Var3.C(), 1000L, jC2, roundingMode);
                                jC = y05Var3.C();
                            } else if (iE != 1) {
                                bv0.t("Skipping unsupported emsg version: ", iE, "FragmentedMp4Extractor");
                            } else {
                                long jC4 = y05Var3.C();
                                long jG = y05Var3.G();
                                RoundingMode roundingMode2 = RoundingMode.DOWN;
                                jA = sq7.W(jG, 1000000L, jC4, roundingMode2);
                                long jW3 = sq7.W(y05Var3.C(), 1000L, jC4, roundingMode2);
                                long jC5 = y05Var3.C();
                                strV = y05Var3.v();
                                strV.getClass();
                                strV2 = y05Var3.v();
                                strV2.getClass();
                                jW = jW3;
                                jC = jC5;
                                j = -9223372036854775807L;
                            }
                            String str2 = strV;
                            String str3 = strV2;
                            byte[] bArr = new byte[y05Var3.a()];
                            y05Var3.k(bArr, 0, y05Var3.a());
                            y05 y05Var4 = new y05(this.l.i(new ev1(str2, str3, jW, jC, bArr)));
                            int iA = y05Var4.a();
                            pd7[] pd7VarArr = this.K;
                            int length = pd7VarArr.length;
                            int i12 = 0;
                            while (i12 < length) {
                                pd7 pd7Var = pd7VarArr[i12];
                                y05Var4.N(0);
                                pd7Var.e(iA, y05Var4);
                                i12++;
                                j5 = j5;
                            }
                            if (jA == j5) {
                                arrayDeque.addLast(new lh2(iA, j, true));
                                this.z += iA;
                            } else if (!arrayDeque.isEmpty()) {
                                arrayDeque.addLast(new lh2(iA, jA, false));
                                this.z += iA;
                            } else if (qb7Var == null || qb7Var.e()) {
                                if (qb7Var != null) {
                                    jA = qb7Var.a(jA);
                                }
                                long j8 = jA;
                                for (pd7 pd7Var2 : this.K) {
                                    pd7Var2.a(j8, 1, iA, 0, null);
                                }
                            } else {
                                arrayDeque.addLast(new lh2(iA, jA, false));
                                this.z += iA;
                            }
                        }
                    } else {
                        b12Var.t(i10);
                    }
                    k(b12Var.getPosition());
                }
            } else {
                int i13 = this.w;
                long length2 = 0;
                y05 y05Var5 = this.m;
                if (i13 == 0) {
                    if (!b12Var.d(y05Var5.a, 0, 8, true)) {
                        long j9 = this.O;
                        if (j9 == -1) {
                            k8Var.i(0);
                            return -1;
                        }
                        ka2Var.b = j9;
                        this.O = -1L;
                        c12 c12Var = this.J;
                        k66Var.getClass();
                        ArrayList arrayList = new ArrayList();
                        ArrayList arrayList2 = new ArrayList();
                        ArrayList arrayList3 = new ArrayList();
                        ArrayList arrayList4 = new ArrayList();
                        for (pg0 pg0Var : ((LinkedHashMap) k66Var.x).values()) {
                            arrayList.add(pg0Var.b);
                            arrayList2.add(pg0Var.c);
                            arrayList3.add(pg0Var.d);
                            arrayList4.add(pg0Var.e);
                        }
                        int[][] iArr = (int[][]) arrayList.toArray(new int[arrayList.size()][]);
                        for (int[] iArr2 : iArr) {
                            length2 += (long) iArr2.length;
                        }
                        int i14 = (int) length2;
                        t78.c(length2, "the total number of elements (%s) in the arrays must fit in an int", length2 == ((long) i14));
                        int[] iArr3 = new int[i14];
                        int length3 = 0;
                        for (int[] iArr4 : iArr) {
                            System.arraycopy(iArr4, 0, iArr3, length3, iArr4.length);
                            length3 += iArr4.length;
                        }
                        c12Var.v(new pg0(iArr3, g07.f((long[][]) arrayList2.toArray(new long[arrayList2.size()][])), g07.f((long[][]) arrayList3.toArray(new long[arrayList3.size()][])), g07.f((long[][]) arrayList4.toArray(new long[arrayList4.size()][]))));
                        this.N = true;
                        return 1;
                    }
                    this.w = 8;
                    y05Var5.N(0);
                    this.v = y05Var5.C();
                    this.u = y05Var5.m();
                }
                long j10 = this.v;
                if (j10 == 1) {
                    b12Var.readFully(y05Var5.a, 8, 8);
                    this.w += 8;
                    this.v = y05Var5.G();
                } else if (j10 == 0) {
                    long length4 = b12Var.getLength();
                    if (length4 == -1 && !arrayDeque2.isEmpty()) {
                        length4 = ((ug4) arrayDeque2.peek()).z;
                    }
                    if (length4 != -1) {
                        this.v = (length4 - b12Var.getPosition()) + ((long) this.w);
                    }
                }
                long j11 = this.v;
                int i15 = this.w;
                long j12 = i15;
                if (j11 < j12) {
                    if (this.u != 1718773093 || i15 != 8) {
                        throw b15.c("Atom size less than header length (unsupported).");
                    }
                    this.v = j12;
                }
                if (this.O != -1) {
                    int i16 = this.u;
                    long j13 = this.v;
                    if (i16 == 1936286840) {
                        y05Var.K((int) j13);
                        System.arraycopy(y05Var5.a, 0, y05Var.a, 0, 8);
                        b12Var.readFully(y05Var.a, 8, (int) (this.v - ((long) this.w)));
                        k66Var.e((pg0) j(b12Var.i(), y05Var).second);
                    } else {
                        b12Var.f((int) (j13 - j12), true);
                    }
                    g();
                } else {
                    long position4 = b12Var.getPosition() - ((long) this.w);
                    int i17 = this.u;
                    if ((i17 == 1836019558 || i17 == 1835295092) && !this.M) {
                        this.J.v(new tu(this.B, position4));
                        this.M = true;
                    }
                    if (this.u == 1836019558) {
                        int size3 = sparseArray.size();
                        for (int i18 = 0; i18 < size3; i18++) {
                            ld7 ld7Var4 = ((mh2) sparseArray.valueAt(i18)).b;
                            ld7Var4.getClass();
                            ld7Var4.c = position4;
                            ld7Var4.b = position4;
                        }
                    }
                    int i19 = this.u;
                    if (i19 == 1835295092) {
                        this.D = null;
                        this.y = position4 + this.v;
                        this.t = 2;
                    } else if (i19 == 1836019574 || i19 == 1953653099 || i19 == 1835297121 || i19 == 1835626086 || i19 == 1937007212 || i19 == 1836019558 || i19 == 1953653094 || i19 == 1836475768 || i19 == 1701082227 || i19 == 1835365473) {
                        long position5 = b12Var.getPosition();
                        long j14 = this.v;
                        long j15 = (position5 + j14) - 8;
                        if (j14 != this.w && this.u == 1835365473) {
                            y05Var.K(8);
                            b12Var.x(y05Var.a, 0, 8);
                            b50.a(y05Var);
                            b12Var.t(y05Var.b);
                            b12Var.r();
                        }
                        arrayDeque2.push(new ug4(this.u, j15));
                        if (this.v == this.w) {
                            k(j15);
                        } else {
                            g();
                        }
                    } else if (i19 == 1751411826 || i19 == 1835296868 || i19 == 1836476516 || i19 == 1936286840 || i19 == 1937011556 || i19 == 1937011827 || i19 == 1668576371 || i19 == 1937011555 || i19 == 1937011578 || i19 == 1937013298 || i19 == 1937007471 || i19 == 1668232756 || i19 == 1937011571 || i19 == 1952867444 || i19 == 1952868452 || i19 == 1953196132 || i19 == 1953654136 || i19 == 1953658222 || i19 == 1886614376 || i19 == 1935763834 || i19 == 1935763823 || i19 == 1936027235 || i19 == 1970628964 || i19 == 1935828848 || i19 == 1936158820 || i19 == 1701606260 || i19 == 1835362404 || i19 == 1701671783 || i19 == 1969517665 || i19 == 1801812339 || i19 == 1768715124) {
                        if (this.w != 8) {
                            throw b15.c("Leaf atom defines extended atom size (unsupported).");
                        }
                        if (this.v > 2147483647L) {
                            throw b15.c("Leaf atom with length > 2147483647 (unsupported).");
                        }
                        y05 y05Var6 = new y05((int) this.v);
                        System.arraycopy(y05Var5.a, 0, y05Var6.a, 0, 8);
                        this.x = y05Var6;
                        this.t = 1;
                    } else {
                        if (this.v > 2147483647L) {
                            throw b15.c("Skipping atom with length > 2147483647 (unsupported).");
                        }
                        this.x = null;
                        this.t = 1;
                    }
                }
            }
        }
        ld7 ld7Var5 = mh2Var.b;
        String str4 = "video/avc";
        if (this.t == 3) {
            this.E = !mh2Var.m ? mh2Var.d.d[mh2Var.f] : ld7Var5.h[mh2Var.f];
            ue2 ue2Var = mh2Var.d.a.g;
            this.H = !((!Objects.equals(ue2Var.n, "video/avc") ? !(!Objects.equals(ue2Var.n, "video/hevc") || (i & 128) == 0) : (i & 64) != 0) ? false : z);
            if (mh2Var.f < mh2Var.i) {
                b12Var.t(this.E);
                kd7 kd7VarB = mh2Var.b();
                if (kd7VarB != null) {
                    y05 y05Var7 = ld7Var5.n;
                    int i20 = kd7VarB.d;
                    if (i20 != 0) {
                        y05Var7.O(i20);
                    }
                    int i21 = mh2Var.f;
                    if (ld7Var5.k && ld7Var5.l[i21]) {
                        y05Var7.O(y05Var7.H() * 6);
                    }
                }
                if (!mh2Var.c()) {
                    this.D = null;
                }
                this.t = 3;
                return 0;
            }
            if (mh2Var.d.a.h == (z ? 1 : 0)) {
                this.E -= 8;
                b12Var.t(i2);
            }
            boolean zEquals = "audio/ac4".equals(mh2Var.d.a.g.n);
            int i22 = this.E;
            if (zEquals) {
                this.F = mh2Var.d(i22, 7);
                ua1.j(this.E, y05Var);
                mh2Var.a.e(7, y05Var);
                this.F += 7;
                i5 = 0;
            } else {
                i5 = 0;
                this.F = mh2Var.d(i22, 0);
            }
            this.E += this.F;
            this.t = 4;
            this.G = i5;
        }
        qd7 qd7Var = mh2Var.d;
        jd7 jd7Var = qd7Var.a;
        pd7 pd7Var3 = mh2Var.a;
        long jA2 = mh2Var.m ? ld7Var5.i[mh2Var.f] : qd7Var.f[mh2Var.f];
        if (qb7Var != null) {
            jA2 = qb7Var.a(jA2);
        }
        int i23 = jd7Var.k;
        ue2 ue2Var2 = jd7Var.g;
        if (i23 == 0) {
            mh2Var2 = mh2Var;
            while (true) {
                int i24 = this.F;
                int i25 = this.E;
                if (i24 >= i25) {
                    break;
                }
                this.F += pd7Var3.f(b12Var, i25 - i24, false);
            }
        } else {
            y05 y05Var8 = this.g;
            byte[] bArr2 = y05Var8.a;
            bArr2[0] = 0;
            bArr2[1] = 0;
            bArr2[2] = 0;
            int i26 = 4 - i23;
            mh2Var2 = mh2Var;
            while (true) {
                int i27 = i23;
                if (this.F >= this.E) {
                    break;
                }
                int i28 = this.G;
                if (i28 == 0) {
                    if (this.L.length > 0 || !this.H) {
                        int iB = ej2.B(ue2Var2);
                        if (i27 + iB <= this.E - this.F) {
                            i4 = iB;
                        } else {
                            i4 = 0;
                        }
                    } else {
                        i4 = 0;
                    }
                    b12Var.readFully(bArr2, i26, i27 + i4);
                    y05Var8.N(0);
                    int iM = y05Var8.m();
                    if (iM < 0) {
                        throw b15.a(null, "Invalid NAL length");
                    }
                    this.G = iM - i4;
                    y05 y05Var9 = this.f;
                    i3 = i26;
                    y05Var9.N(0);
                    pd7Var3.e(4, y05Var9);
                    this.F += 4;
                    this.E += i3;
                    if (this.L.length <= 0 || i4 <= 0) {
                        str = str4;
                    } else {
                        byte b = bArr2[4];
                        String strQ = ej2.q(ue2Var2);
                        if (Objects.equals(strQ, str4)) {
                            str = str4;
                            if ((b & 31) != 6) {
                            }
                            z2 = true;
                            this.I = z2;
                            pd7Var3.e(i4, y05Var8);
                            this.F += i4;
                            if (i4 <= 0 && !this.H && ej2.w(bArr2, i4, ue2Var2)) {
                                this.H = true;
                            }
                        } else {
                            str = str4;
                        }
                        if (Objects.equals(strQ, "video/hevc") && ((b & 126) >> 1) == 39) {
                            z2 = true;
                        }
                        this.I = z2;
                        pd7Var3.e(i4, y05Var8);
                        this.F += i4;
                        if (i4 <= 0) {
                        }
                    }
                    z2 = false;
                    this.I = z2;
                    pd7Var3.e(i4, y05Var8);
                    this.F += i4;
                    if (i4 <= 0) {
                    }
                } else {
                    str = str4;
                    i3 = i26;
                    if (this.I) {
                        y05 y05Var10 = this.h;
                        y05Var10.K(i28);
                        b12Var.readFully(y05Var10.a, 0, this.G);
                        pd7Var3.e(this.G, y05Var10);
                        int i29 = this.G;
                        int iN = ej2.N(y05Var10.a, y05Var10.c);
                        y05Var10.N(0);
                        y05Var10.M(iN);
                        int i30 = ue2Var2.p;
                        if (i30 == -1) {
                            if (k8Var.a != 0) {
                                k8Var.v(0);
                            }
                        } else if (k8Var.a != i30) {
                            k8Var.v(i30);
                        }
                        k8Var.a(jA2, y05Var10);
                        if ((mh2Var2.a() & 4) != 0) {
                            k8Var.i(0);
                        }
                        iF = i29;
                    } else {
                        iF = pd7Var3.f(b12Var, i28, false);
                    }
                    this.F += iF;
                    this.G -= iF;
                }
                i23 = i27;
                i26 = i3;
                str4 = str;
            }
        }
        int iA2 = mh2Var2.a();
        if (!this.H) {
            iA2 |= 67108864;
        }
        int i31 = iA2;
        kd7 kd7VarB2 = mh2Var2.b();
        long j16 = jA2;
        pd7Var3.a(j16, i31, this.E, 0, kd7VarB2 != null ? kd7VarB2.c : null);
        while (!arrayDeque.isEmpty()) {
            lh2 lh2Var = (lh2) arrayDeque.removeFirst();
            this.z -= lh2Var.c;
            long jA3 = lh2Var.a;
            if (lh2Var.b) {
                jA3 += j16;
            }
            if (qb7Var != null) {
                jA3 = qb7Var.a(jA3);
            }
            long j17 = jA3;
            for (pd7 pd7Var4 : this.K) {
                pd7Var4.a(j17, 1, lh2Var.c, this.z, null);
            }
        }
        if (!mh2Var2.c()) {
            this.D = null;
        }
        this.t = 3;
        return 0;
    }

    public final boolean c(b12 b12Var) {
        g06 g06VarO;
        fs6 fs6VarJ = yh7.J(b12Var, true, false);
        if (fs6VarJ != null) {
            g06VarO = e33.o(fs6VarJ);
        } else {
            c33 c33Var = e33.y;
            g06VarO = g06.B;
        }
        this.s = g06VarO;
        return fs6VarJ == null;
    }

    public final void d(long j, long j2) {
        SparseArray sparseArray = this.e;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            ((mh2) sparseArray.valueAt(i)).e();
        }
        this.o.clear();
        this.z = 0;
        ((PriorityQueue) this.p.e).clear();
        this.A = j2;
        this.n.clear();
        g();
    }

    public final List e() {
        return this.s;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00b8 */
    public final void f(c12 c12Var) {
        int i;
        String str;
        int i2 = this.b;
        this.J = (i2 & 32) == 0 ? new cj2(c12Var, this.a) : c12Var;
        g();
        pd7[] pd7VarArr = new pd7[2];
        this.K = pd7VarArr;
        pd7 pd7Var = this.q;
        if (pd7Var != null) {
            pd7VarArr[0] = pd7Var;
            i = 1;
        } else {
            i = 0;
        }
        int i3 = 100;
        if ((i2 & 4) != 0) {
            pd7VarArr[i] = this.J.u(100, 5);
            i3 = 101;
            i++;
        }
        pd7[] pd7VarArr2 = (pd7[]) sq7.Q(i, this.K);
        this.K = pd7VarArr2;
        for (pd7 pd7Var2 : pd7VarArr2) {
            pd7Var2.g(Q);
        }
        List list = this.d;
        this.L = new pd7[list.size()];
        int i4 = 0;
        while (i4 < this.L.length) {
            pd7 pd7VarU = this.J.u(i3, 3);
            pd7VarU.g((ue2) list.get(i4));
            this.L[i4] = pd7VarU;
            i4++;
            i3++;
        }
        jd7 jd7Var = this.c;
        if (jd7Var != null) {
            ue2 ue2Var = jd7Var.g;
            te2 te2VarA = ue2Var.a();
            String str2 = ue2Var.n;
            if (je4.o(str2)) {
                str = "video/mp4";
            } else if (je4.k(str2)) {
                str = "audio/mp4";
            } else if (!je4.m(str2)) {
                str = "application/mp4";
            } else if (Objects.equals(str2, "image/heic")) {
                str = "image/heif";
            } else if (Objects.equals(str2, "image/avif")) {
                str = "image/avif";
            } else {
                str = "application/mp4";
            }
            te2VarA.l = je4.p(str);
            this.e.put(0, new mh2(this.J.u(0, jd7Var.b), new qd7(this.c, new long[0], new int[0], 0, new long[0], new int[0], new int[0], false, 0L, 0), new qa1(0, 0, 0, 0), new ue2(te2VarA)));
            this.J.o();
        }
    }

    public final void g() {
        this.t = 0;
        this.w = 0;
    }

    /* JADX WARN: Code duplicated, block: B:172:0x0441 */
    /* JADX WARN: Code duplicated, block: B:285:0x0677 */
    public final void k(long j) throws b15 {
        jd4 jd4Var;
        int i;
        long j2;
        qa1 qa1Var;
        int i2;
        qa1 qa1Var2;
        rm1 rm1Var;
        boolean z;
        int i3;
        int i4;
        byte[] bArr;
        int i5;
        boolean z2;
        while (true) {
            ArrayDeque arrayDeque = this.n;
            if (arrayDeque.isEmpty() || ((ug4) arrayDeque.peek()).z != j) {
                break;
            }
            ug4 ug4Var = (ug4) arrayDeque.pop();
            int i6 = ((w50) ug4Var).y;
            ArrayList arrayList = ug4Var.B;
            ArrayList arrayList2 = ug4Var.A;
            int i7 = 12;
            int i8 = this.b;
            jd7 jd7Var = this.c;
            SparseArray sparseArray = this.e;
            if (i6 == 1836019574) {
                t78.r("Unexpected moov box.", jd7Var == null);
                rm1 rm1VarH = h(arrayList2);
                ug4 ug4VarX = ug4Var.x(1836475768);
                ug4VarX.getClass();
                ArrayList arrayList3 = ug4VarX.A;
                SparseArray sparseArray2 = new SparseArray();
                int size = arrayList3.size();
                long jC = -9223372036854775807L;
                int i9 = 0;
                while (i9 < size) {
                    vg4 vg4Var = (vg4) arrayList3.get(i9);
                    int i10 = ((w50) vg4Var).y;
                    y05 y05Var = vg4Var.z;
                    if (i10 == 1953654136) {
                        y05Var.N(i7);
                        rm1Var = rm1VarH;
                        Pair pairCreate = Pair.create(Integer.valueOf(y05Var.m()), new qa1(y05Var.m() - 1, y05Var.m(), y05Var.m(), y05Var.m()));
                        sparseArray2.put(((Integer) pairCreate.first).intValue(), (qa1) pairCreate.second);
                    } else {
                        rm1Var = rm1VarH;
                        if (i10 == 1835362404) {
                            y05Var.N(8);
                            jC = b50.e(y05Var.m()) == 0 ? y05Var.C() : y05Var.G();
                        }
                    }
                    i9++;
                    rm1VarH = rm1Var;
                    i7 = 12;
                }
                rm1 rm1Var2 = rm1VarH;
                int i11 = 0;
                ug4 ug4VarX2 = ug4Var.x(1835365473);
                jd4 jd4VarF = ug4VarX2 != null ? b50.f(ug4VarX2) : null;
                nl2 nl2Var = new nl2();
                vg4 vg4VarY = ug4Var.y(1969517665);
                if (vg4VarY != null) {
                    jd4 jd4VarK = b50.k(vg4VarY);
                    nl2Var.b(jd4VarK);
                    jd4Var = jd4VarK;
                } else {
                    jd4Var = null;
                }
                vg4 vg4VarY2 = ug4Var.y(1836476516);
                vg4VarY2.getClass();
                jd4 jd4Var2 = new jd4(new fd4[]{b50.g(vg4VarY2.z)});
                ArrayList arrayListJ = b50.j(ug4Var, nl2Var, jC, rm1Var2, (i8 & 16) != 0, false, new c82(12, this), false);
                int size2 = arrayListJ.size();
                if (sparseArray.size() == 0) {
                    String strY = qx4.y(arrayListJ);
                    int i12 = 0;
                    while (i12 < size2) {
                        qd7 qd7Var = (qd7) arrayListJ.get(i12);
                        jd7 jd7Var2 = qd7Var.a;
                        c12 c12Var = this.J;
                        int i13 = jd7Var2.b;
                        int i14 = jd7Var2.a;
                        String str = strY;
                        ue2 ue2Var = jd7Var2.g;
                        long j3 = jd7Var2.e;
                        pd7 pd7VarU = c12Var.u(i12, i13);
                        pd7VarU.d(j3);
                        int i15 = i12;
                        te2 te2VarA = ue2Var.a();
                        ArrayList arrayList4 = arrayListJ;
                        te2VarA.l = je4.p(str);
                        if (i13 == 1) {
                            int i16 = nl2Var.a;
                            i = size2;
                            j2 = j3;
                            if (i16 != -1 && (i2 = nl2Var.b) != -1) {
                                te2VarA.H = i16;
                                te2VarA.I = i2;
                            }
                        } else {
                            i = size2;
                            j2 = j3;
                        }
                        j93.V(i13, jd4VarF, te2VarA, ue2Var.l, new jd4[]{jd4Var, jd4Var2});
                        if (sparseArray2.size() == 1) {
                            qa1Var = (qa1) sparseArray2.valueAt(i11);
                        } else {
                            qa1Var = (qa1) sparseArray2.get(i14);
                            qa1Var.getClass();
                        }
                        sparseArray.put(i14, new mh2(pd7VarU, qd7Var, qa1Var, new ue2(te2VarA)));
                        this.B = Math.max(this.B, j2);
                        i12 = i15 + 1;
                        strY = str;
                        arrayListJ = arrayList4;
                        size2 = i;
                        i11 = 0;
                    }
                    this.J.o();
                } else {
                    ArrayList arrayList5 = arrayListJ;
                    t78.s(sparseArray.size() == size2);
                    int i17 = 0;
                    while (i17 < size2) {
                        ArrayList arrayList6 = arrayList5;
                        qd7 qd7Var2 = (qd7) arrayList6.get(i17);
                        jd7 jd7Var3 = qd7Var2.a;
                        mh2 mh2Var = (mh2) sparseArray.get(jd7Var3.a);
                        int i18 = jd7Var3.a;
                        if (sparseArray2.size() == 1) {
                            qa1Var2 = (qa1) sparseArray2.valueAt(0);
                        } else {
                            qa1Var2 = (qa1) sparseArray2.get(i18);
                            qa1Var2.getClass();
                        }
                        mh2Var.d = qd7Var2;
                        mh2Var.e = qa1Var2;
                        mh2Var.a.g(mh2Var.j);
                        mh2Var.e();
                        i17++;
                        arrayList5 = arrayList6;
                    }
                }
            } else if (i6 == 1836019558) {
                boolean z3 = jd7Var != null;
                int size3 = arrayList.size();
                int i19 = 0;
                while (i19 < size3) {
                    ug4 ug4Var2 = (ug4) arrayList.get(i19);
                    if (((w50) ug4Var2).y == 1953653094) {
                        vg4 vg4VarY3 = ug4Var2.y(1952868452);
                        ArrayList arrayList7 = ug4Var2.A;
                        vg4VarY3.getClass();
                        y05 y05Var2 = vg4VarY3.z;
                        y05Var2.N(8);
                        int iM = y05Var2.m();
                        byte[] bArr2 = b50.a;
                        mh2 mh2Var2 = (mh2) (z3 ? sparseArray.valueAt(0) : sparseArray.get(y05Var2.m()));
                        if (mh2Var2 == null) {
                            size3 = size3;
                            i19 = i19;
                            arrayList = arrayList;
                            arrayList2 = arrayList2;
                            mh2Var2 = null;
                        } else {
                            ld7 ld7Var = mh2Var2.b;
                            if ((iM & 1) != 0) {
                                long jG = y05Var2.G();
                                ld7Var.b = jG;
                                ld7Var.c = jG;
                            }
                            qa1 qa1Var3 = mh2Var2.e;
                            ld7Var.a = new qa1((iM & 2) != 0 ? y05Var2.m() - 1 : qa1Var3.a, (iM & 8) != 0 ? y05Var2.m() : qa1Var3.b, (iM & 16) != 0 ? y05Var2.m() : qa1Var3.c, (iM & 32) != 0 ? y05Var2.m() : qa1Var3.d);
                        }
                        if (mh2Var2 != null) {
                            ld7 ld7Var2 = mh2Var2.b;
                            long j4 = ld7Var2.p;
                            boolean z4 = ld7Var2.q;
                            mh2Var2.e();
                            mh2Var2.m = true;
                            vg4 vg4VarY4 = ug4Var2.y(1952867444);
                            if (vg4VarY4 == null || (i8 & 2) != 0) {
                                ld7Var2.p = j4;
                                ld7Var2.q = z4;
                            } else {
                                y05 y05Var3 = vg4VarY4.z;
                                y05Var3.N(8);
                                ld7Var2.p = b50.e(y05Var3.m()) == 1 ? y05Var3.G() : y05Var3.C();
                                ld7Var2.q = true;
                            }
                            int size4 = arrayList7.size();
                            int i20 = 0;
                            int i21 = 0;
                            int i22 = 0;
                            while (true) {
                                i4 = 1953658222;
                                if (i20 >= size4) {
                                    break;
                                }
                                vg4 vg4Var2 = (vg4) arrayList7.get(i20);
                                int i23 = i20;
                                if (((w50) vg4Var2).y == 1953658222) {
                                    y05 y05Var4 = vg4Var2.z;
                                    y05Var4.N(12);
                                    int iE = y05Var4.E();
                                    if (iE > 0) {
                                        i22 += iE;
                                        i21++;
                                    }
                                }
                                i20 = i23 + 1;
                            }
                            mh2Var2.h = 0;
                            mh2Var2.g = 0;
                            mh2Var2.f = 0;
                            ld7Var2.d = i21;
                            ld7Var2.e = i22;
                            if (ld7Var2.g.length < i21) {
                                ld7Var2.f = new long[i21];
                                ld7Var2.g = new int[i21];
                            }
                            if (ld7Var2.h.length < i22) {
                                int i24 = (i22 * 125) / 100;
                                ld7Var2.h = new int[i24];
                                ld7Var2.i = new long[i24];
                                ld7Var2.j = new boolean[i24];
                                ld7Var2.l = new boolean[i24];
                            }
                            int i25 = 0;
                            int i26 = 0;
                            int i27 = 0;
                            while (true) {
                                long j5 = 0;
                                if (i25 >= size4) {
                                    z = z3;
                                    i3 = i8;
                                    jd7 jd7Var4 = mh2Var2.d.a;
                                    qa1 qa1Var4 = ld7Var2.a;
                                    qa1Var4.getClass();
                                    int i28 = qa1Var4.a;
                                    kd7[] kd7VarArr = jd7Var4.l;
                                    kd7 kd7Var = kd7VarArr == null ? null : kd7VarArr[i28];
                                    vg4 vg4VarY5 = ug4Var2.y(1935763834);
                                    if (vg4VarY5 != null) {
                                        kd7Var.getClass();
                                        y05 y05Var5 = vg4VarY5.z;
                                        int i29 = kd7Var.d;
                                        y05Var5.N(8);
                                        int iM2 = y05Var5.m();
                                        byte[] bArr3 = b50.a;
                                        if ((iM2 & 1) == 1) {
                                            y05Var5.O(8);
                                        }
                                        int iA = y05Var5.A();
                                        int iE2 = y05Var5.E();
                                        if (iE2 > ld7Var2.e) {
                                            StringBuilder sbL = d37.l("Saiz sample count ", iE2, " is greater than fragment sample count");
                                            sbL.append(ld7Var2.e);
                                            throw b15.a(null, sbL.toString());
                                        }
                                        if (iA == 0) {
                                            boolean[] zArr = ld7Var2.l;
                                            i5 = 0;
                                            for (int i30 = 0; i30 < iE2; i30++) {
                                                int iA2 = y05Var5.A();
                                                i5 += iA2;
                                                zArr[i30] = iA2 > i29;
                                            }
                                            z2 = false;
                                        } else {
                                            i5 = iA * iE2;
                                            z2 = false;
                                            Arrays.fill(ld7Var2.l, 0, iE2, iA > i29);
                                        }
                                        Arrays.fill(ld7Var2.l, iE2, ld7Var2.e, z2);
                                        if (i5 > 0) {
                                            ld7Var2.n.K(i5);
                                            ld7Var2.k = true;
                                            ld7Var2.o = true;
                                        }
                                    }
                                    vg4 vg4VarY6 = ug4Var2.y(1935763823);
                                    if (vg4VarY6 != null) {
                                        y05 y05Var6 = vg4VarY6.z;
                                        y05Var6.N(8);
                                        int iM3 = y05Var6.m();
                                        byte[] bArr4 = b50.a;
                                        if ((iM3 & 1) == 1) {
                                            y05Var6.O(8);
                                        }
                                        int iE3 = y05Var6.E();
                                        if (iE3 != 1) {
                                            throw b15.a(null, "Unexpected saio entry count: " + iE3);
                                        }
                                        ld7Var2.c += b50.e(iM3) == 0 ? y05Var6.C() : y05Var6.G();
                                    }
                                    vg4 vg4VarY7 = ug4Var2.y(1936027235);
                                    if (vg4VarY7 != null) {
                                        i(vg4VarY7.z, 0, ld7Var2);
                                    }
                                    String str2 = kd7Var != null ? kd7Var.b : null;
                                    y05 y05Var7 = null;
                                    y05 y05Var8 = null;
                                    for (int i31 = 0; i31 < arrayList7.size(); i31++) {
                                        vg4 vg4Var3 = (vg4) arrayList7.get(i31);
                                        y05 y05Var9 = vg4Var3.z;
                                        int i32 = ((w50) vg4Var3).y;
                                        if (i32 == 1935828848) {
                                            y05Var9.N(12);
                                            if (y05Var9.m() == 1936025959) {
                                                y05Var7 = y05Var9;
                                            }
                                        } else if (i32 == 1936158820) {
                                            y05Var9.N(12);
                                            if (y05Var9.m() == 1936025959) {
                                                y05Var8 = y05Var9;
                                            }
                                        }
                                    }
                                    if (y05Var7 != null && y05Var8 != null) {
                                        y05Var7.N(8);
                                        int iE4 = b50.e(y05Var7.m());
                                        y05Var7.O(4);
                                        if (iE4 == 1) {
                                            y05Var7.O(4);
                                        }
                                        if (y05Var7.m() != 1) {
                                            throw b15.c("Entry count in sbgp != 1 (unsupported).");
                                        }
                                        y05Var8.N(8);
                                        int iE5 = b50.e(y05Var8.m());
                                        y05Var8.O(4);
                                        if (iE5 == 1) {
                                            if (y05Var8.C() == 0) {
                                                throw b15.c("Variable length description in sgpd found (unsupported)");
                                            }
                                        } else if (iE5 >= 2) {
                                            y05Var8.O(4);
                                        }
                                        if (y05Var8.C() != 1) {
                                            throw b15.c("Entry count in sgpd != 1 (unsupported).");
                                        }
                                        y05Var8.O(1);
                                        int iA3 = y05Var8.A();
                                        int i33 = (iA3 & 240) >> 4;
                                        int i34 = iA3 & 15;
                                        boolean z5 = y05Var8.A() == 1;
                                        if (z5) {
                                            int iA4 = y05Var8.A();
                                            byte[] bArr5 = new byte[16];
                                            y05Var8.k(bArr5, 0, 16);
                                            if (iA4 == 0) {
                                                int iA5 = y05Var8.A();
                                                byte[] bArr6 = new byte[iA5];
                                                y05Var8.k(bArr6, 0, iA5);
                                                bArr = bArr6;
                                            } else {
                                                bArr = null;
                                            }
                                            ld7Var2.k = true;
                                            ld7Var2.m = new kd7(z5, str2, iA4, bArr5, i33, i34, bArr);
                                        }
                                    }
                                    int size5 = arrayList7.size();
                                    for (int i35 = 0; i35 < size5; i35++) {
                                        vg4 vg4Var4 = (vg4) arrayList7.get(i35);
                                        if (((w50) vg4Var4).y == 1970628964) {
                                            y05 y05Var10 = vg4Var4.z;
                                            y05Var10.N(8);
                                            byte[] bArr7 = this.i;
                                            y05Var10.k(bArr7, 0, 16);
                                            if (Arrays.equals(bArr7, P)) {
                                                i(y05Var10, 16, ld7Var2);
                                            }
                                        }
                                    }
                                    break;
                                }
                                vg4 vg4Var5 = (vg4) arrayList7.get(i25);
                                int i36 = size4;
                                if (((w50) vg4Var5).y == i4) {
                                    int i37 = i26 + 1;
                                    y05 y05Var11 = vg4Var5.z;
                                    y05Var11.N(8);
                                    int iM4 = y05Var11.m();
                                    byte[] bArr8 = b50.a;
                                    jd7 jd7Var5 = mh2Var2.d.a;
                                    qa1 qa1Var5 = ld7Var2.a;
                                    String str3 = sq7.a;
                                    int i38 = i26;
                                    ld7Var2.g[i38] = y05Var11.E();
                                    long[] jArr = ld7Var2.f;
                                    int i39 = i27;
                                    long j6 = ld7Var2.b;
                                    jArr[i38] = j6;
                                    if ((iM4 & 1) != 0) {
                                        jArr[i38] = j6 + ((long) y05Var11.m());
                                    }
                                    boolean z6 = (iM4 & 4) != 0;
                                    int iM5 = qa1Var5.d;
                                    if (z6) {
                                        iM5 = y05Var11.m();
                                    }
                                    boolean z7 = z6;
                                    boolean z8 = (iM4 & 256) != 0;
                                    boolean z9 = (iM4 & 512) != 0;
                                    boolean z10 = (iM4 & 1024) != 0;
                                    boolean z11 = (iM4 & 2048) != 0;
                                    boolean z12 = z10;
                                    long[] jArr2 = jd7Var5.i;
                                    int i40 = iM5;
                                    long[] jArr3 = jd7Var5.j;
                                    if (jArr2 != null && jArr2.length == 1 && jArr3 != null) {
                                        long j7 = jArr2[0];
                                        if (j7 == 0) {
                                            j5 = jArr3[0];
                                        } else {
                                            long j8 = jd7Var5.d;
                                            RoundingMode roundingMode = RoundingMode.DOWN;
                                            if (sq7.W(j7, 1000000L, j8, roundingMode) + sq7.W(jArr3[0], 1000000L, jd7Var5.c, roundingMode) >= jd7Var5.e) {
                                                j5 = jArr3[0];
                                            }
                                        }
                                    }
                                    int[] iArr = ld7Var2.h;
                                    long[] jArr4 = ld7Var2.i;
                                    boolean[] zArr2 = ld7Var2.j;
                                    boolean z13 = jd7Var5.b == 2 && (i8 & 1) != 0;
                                    i27 = i39 + ld7Var2.g[i38];
                                    long j9 = jd7Var5.c;
                                    long j10 = ld7Var2.p;
                                    int i41 = i39;
                                    while (i41 < i27) {
                                        int iM6 = z8 ? y05Var11.m() : qa1Var5.b;
                                        boolean z14 = z13;
                                        if (iM6 < 0) {
                                            throw b15.a(null, "Unexpected negative value: " + iM6);
                                        }
                                        int iM7 = z9 ? y05Var11.m() : qa1Var5.c;
                                        if (iM7 < 0) {
                                            throw b15.a(null, "Unexpected negative value: " + iM7);
                                        }
                                        int iM8 = z12 ? y05Var11.m() : (i41 == 0 && z7) ? i40 : qa1Var5.d;
                                        long jW = sq7.W((((long) (z11 ? y05Var11.m() : 0)) + j10) - j5, 1000000L, j9, RoundingMode.DOWN);
                                        jArr4[i41] = jW;
                                        if (!ld7Var2.q) {
                                            jArr4[i41] = jW + mh2Var2.d.i;
                                        }
                                        iArr[i41] = iM7;
                                        zArr2[i41] = ((iM8 >> 16) & 1) == 0 && (!z14 || i41 == 0);
                                        j10 += (long) iM6;
                                        i41++;
                                        i27 = i27;
                                        z13 = z14;
                                        qa1Var5 = qa1Var5;
                                    }
                                    ld7Var2.p = j10;
                                    i26 = i37;
                                }
                                i25++;
                                size4 = i36;
                                i8 = i8;
                                z3 = z3;
                                i4 = 1953658222;
                            }
                        }
                        i19++;
                        size3 = size3;
                        arrayList = arrayList;
                        arrayList2 = arrayList2;
                        i8 = i3;
                        z3 = z;
                    } else {
                        size3 = size3;
                        i19 = i19;
                        arrayList = arrayList;
                        arrayList2 = arrayList2;
                    }
                    z = z3;
                    i3 = i8;
                    i19++;
                    size3 = size3;
                    arrayList = arrayList;
                    arrayList2 = arrayList2;
                    i8 = i3;
                    z3 = z;
                }
                rm1 rm1VarH2 = h(arrayList2);
                if (rm1VarH2 != null) {
                    int size6 = sparseArray.size();
                    for (int i42 = 0; i42 < size6; i42++) {
                        mh2 mh2Var3 = (mh2) sparseArray.valueAt(i42);
                        jd7 jd7Var6 = mh2Var3.d.a;
                        qa1 qa1Var6 = mh2Var3.b.a;
                        String str4 = sq7.a;
                        int i43 = qa1Var6.a;
                        kd7[] kd7VarArr2 = jd7Var6.l;
                        kd7 kd7Var2 = kd7VarArr2 == null ? null : kd7VarArr2[i43];
                        rm1 rm1VarA = rm1VarH2.a(kd7Var2 != null ? kd7Var2.b : null);
                        te2 te2VarA2 = mh2Var3.j.a();
                        te2VarA2.q = rm1VarA;
                        mh2Var3.a.g(new ue2(te2VarA2));
                    }
                }
                if (this.A != -9223372036854775807L) {
                    int size7 = sparseArray.size();
                    for (int i44 = 0; i44 < size7; i44++) {
                        mh2 mh2Var4 = (mh2) sparseArray.valueAt(i44);
                        long j11 = this.A;
                        int i45 = mh2Var4.f;
                        while (true) {
                            ld7 ld7Var3 = mh2Var4.b;
                            if (i45 >= ld7Var3.e || ld7Var3.i[i45] > j11) {
                                break;
                            }
                            if (ld7Var3.j[i45]) {
                                mh2Var4.i = i45;
                            }
                            i45++;
                        }
                    }
                    this.A = -9223372036854775807L;
                }
            } else if (!arrayDeque.isEmpty()) {
                ((ug4) arrayDeque.peek()).B.add(ug4Var);
            }
        }
        g();
    }

    public final void a() {
    }
}
