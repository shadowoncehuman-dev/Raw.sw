package defpackage;

import android.net.Uri;
import android.util.SparseArray;
import java.io.IOException;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class rs2 implements k64, jt2 {
    public final h71 A;
    public final an1 B;
    public final wm1 C;
    public final wo4 D;
    public final qi2 E;
    public final r9 F;
    public final IdentityHashMap G;
    public final hq6 H;
    public final o71 I;
    public final boolean J;
    public final int K;
    public final g75 L;
    public final z98 M = new z98(20, this);
    public j64 N;
    public int O;
    public nd7 P;
    public qt2[] Q;
    public qt2[] R;
    public int S;
    public po0 T;
    public final y81 x;
    public final b91 y;
    public final jm4 z;

    public rs2(y81 y81Var, b91 b91Var, jm4 jm4Var, h71 h71Var, an1 an1Var, wm1 wm1Var, wo4 wo4Var, qi2 qi2Var, r9 r9Var, o71 o71Var, boolean z, int i, g75 g75Var) {
        this.x = y81Var;
        this.y = b91Var;
        this.z = jm4Var;
        this.A = h71Var;
        this.B = an1Var;
        this.C = wm1Var;
        this.D = wo4Var;
        this.E = qi2Var;
        this.F = r9Var;
        this.I = o71Var;
        this.J = z;
        this.K = i;
        this.L = g75Var;
        o71Var.getClass();
        c33 c33Var = e33.y;
        g06 g06Var = g06.B;
        this.T = new po0(g06Var, g06Var);
        this.G = new IdentityHashMap();
        hq6 hq6Var = new hq6();
        hq6Var.x = new SparseArray();
        this.H = hq6Var;
        this.Q = new qt2[0];
        this.R = new qt2[0];
    }

    public static ue2 h(ue2 ue2Var, ue2 ue2Var2, boolean z) {
        jd4 jd4Var;
        int i;
        String str;
        String str2;
        e33 e33Var;
        int i2;
        int i3;
        String str3;
        c33 c33Var = e33.y;
        g06 g06Var = g06.B;
        if (ue2Var2 != null) {
            str2 = ue2Var2.k;
            jd4Var = ue2Var2.l;
            i2 = ue2Var2.F;
            i = ue2Var2.e;
            i3 = ue2Var2.f;
            str = ue2Var2.d;
            str3 = ue2Var2.b;
            e33Var = ue2Var2.c;
        } else {
            String strV = sq7.v(1, ue2Var.k);
            jd4Var = ue2Var.l;
            if (z) {
                i2 = ue2Var.F;
                i = ue2Var.e;
                i3 = ue2Var.f;
                str = ue2Var.d;
                str3 = ue2Var.b;
                str2 = strV;
                e33Var = ue2Var.c;
            } else {
                i = 0;
                str = null;
                str2 = strV;
                e33Var = g06Var;
                i2 = -1;
                i3 = 0;
                str3 = null;
            }
        }
        String strE = je4.e(str2);
        int i4 = z ? ue2Var.h : -1;
        int i5 = z ? ue2Var.i : -1;
        te2 te2Var = new te2();
        te2Var.a = ue2Var.a;
        te2Var.b = str3;
        te2Var.c = e33.k(e33Var);
        te2Var.l = je4.p(ue2Var.m);
        te2Var.m = je4.p(strE);
        te2Var.j = str2;
        te2Var.k = jd4Var;
        te2Var.h = i4;
        te2Var.i = i5;
        te2Var.E = i2;
        te2Var.e = i;
        te2Var.f = i3;
        te2Var.d = str;
        return new ue2(te2Var);
    }

    public final void a() {
        for (qt2 qt2Var : this.Q) {
            t58 t58Var = qt2Var.G;
            os2 os2Var = qt2Var.A;
            ArrayList arrayList = qt2Var.K;
            if (!arrayList.isEmpty()) {
                qs2 qs2Var = (qs2) sn2.m(arrayList);
                int iB = os2Var.b(qs2Var);
                int i = qs2Var.L;
                if (iB == 1) {
                    if (!qs2Var.h()) {
                        t78.s(i != -1);
                        at2 at2VarA = os2Var.g.a(false, os2Var.e[os2Var.h.a(((og0) qs2Var).A)]);
                        at2VarA.getClass();
                        e33 e33Var = at2VarA.r;
                        int i2 = (int) (((d44) qs2Var).G - at2VarA.k);
                        qs2Var.h0 = i2 < 0 ? 0L : ((ys2) ((vs2) (i2 < e33Var.size() ? ((xs2) e33Var.get(i2)).J : at2VarA.s).get(i))).z;
                    }
                } else if (iB == 0) {
                    qt2Var.O.post(new e(qt2Var, 28, qs2Var));
                } else if (iB == 2 && !qt2Var.q0 && t58Var.M()) {
                    t58Var.u();
                }
            }
        }
        this.N.h(this);
    }

    public final boolean b(Uri uri, sw swVar, boolean z) {
        int iS;
        boolean z2;
        x53 x53VarP;
        boolean z3 = true;
        for (qt2 qt2Var : this.Q) {
            os2 os2Var = qt2Var.A;
            Uri[] uriArr = os2Var.e;
            if (sq7.m(uri, uriArr)) {
                long j = (z || (x53VarP = qt2Var.F.p(q58.A(os2Var.r), swVar)) == null || x53VarP.x != 2) ? -9223372036854775807L : x53VarP.y;
                int i = 0;
                while (true) {
                    if (i >= uriArr.length) {
                        i = -1;
                        break;
                    }
                    if (uriArr[i].equals(uri)) {
                        break;
                    }
                    i++;
                }
                if (i != -1 && (iS = os2Var.r.s(i)) != -1) {
                    os2Var.o = uri;
                    if (j != -9223372036854775807L && os2Var.r.n(iS, j)) {
                        a91 a91Var = (a91) os2Var.g.A.get(uri);
                        if (a91Var != null ? a91.a(a91Var, j) : false) {
                        }
                    }
                    z2 = false;
                }
                z3 &= z2;
            }
            z2 = true;
            z3 &= z2;
        }
        this.N.h(this);
        return z3;
    }

    public final long c(long j, ai6 ai6Var) {
        for (qt2 qt2Var : this.R) {
            if (qt2Var.X == 2) {
                os2 os2Var = qt2Var.A;
                b91 b91Var = os2Var.g;
                int iD = os2Var.r.d();
                Uri[] uriArr = os2Var.e;
                at2 at2VarA = (iD >= uriArr.length || iD == -1) ? null : b91Var.a(true, uriArr[os2Var.r.k()]);
                if (at2VarA == null) {
                    break;
                }
                e33 e33Var = at2VarA.r;
                if (e33Var.isEmpty()) {
                    break;
                }
                long j2 = at2VarA.h - b91Var.K;
                long j3 = j - j2;
                int iD2 = sq7.d(e33Var, Long.valueOf(j3), true);
                long j4 = ((ys2) ((xs2) e33Var.get(iD2))).B;
                return ai6Var.a(j3, j4, (!((ft2) at2VarA).c || iD2 == e33Var.size() - 1) ? j4 : ((ys2) ((xs2) e33Var.get(iD2 + 1))).B) + j2;
            }
        }
        return j;
    }

    public final boolean d() {
        return this.T.d();
    }

    public final qt2 e(String str, int i, Uri[] uriArr, ue2[] ue2VarArr, ue2 ue2Var, List list, Map map, long j) {
        return new qt2(str, i, this.M, new os2(this.x, this.y, uriArr, ue2VarArr, this.z, this.A, this.H, list, this.L), map, this.F, j, ue2Var, this.B, this.C, this.D, this.E, this.K, null);
    }

    /* JADX WARN: Code duplicated, block: B:120:0x027f */
    /* JADX WARN: Code duplicated, block: B:122:0x0287 */
    /* JADX WARN: Code duplicated, block: B:124:0x028b */
    /* JADX WARN: Code duplicated, block: B:126:0x0291 */
    /* JADX WARN: Code duplicated, block: B:156:0x02fa */
    /* JADX WARN: Code duplicated, block: B:195:0x028d */
    /* JADX WARN: Code duplicated, block: B:85:0x0199 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r30v0 */
    /* JADX WARN: Type inference failed for: r30v2 */
    /* JADX WARN: Type inference failed for: r30v3, types: [int] */
    /* JADX WARN: Type inference failed for: r30v5 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v49 */
    /* JADX WARN: Type inference failed for: r7v5, types: [int] */
    /* JADX WARN: Type inference failed for: r7v50 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v40 */
    /* JADX WARN: Type inference failed for: r9v5 */
    public final long f(jy1[] jy1VarArr, boolean[] zArr, tc6[] tc6VarArr, boolean[] zArr2, long j) {
        IdentityHashMap identityHashMap;
        Object[] objArr;
        int[] iArr;
        boolean z;
        os2 os2Var;
        int i;
        int i2;
        Object[] objArr2;
        int i3;
        int[] iArr2;
        qt2[] qt2VarArr;
        qt2 qt2Var;
        boolean z2;
        boolean z3;
        Object[] objArr3;
        int i4;
        int i5;
        Object[] objArr4;
        Object[] objArr5;
        int i6;
        ?? r30;
        int[] iArr3 = new int[jy1VarArr.length];
        int[] iArr4 = new int[jy1VarArr.length];
        int i7 = 0;
        while (true) {
            int length = jy1VarArr.length;
            identityHashMap = this.G;
            if (i7 >= length) {
                break;
            }
            tc6 tc6Var = tc6VarArr[i7];
            iArr3[i7] = tc6Var == null ? -1 : ((Integer) identityHashMap.get(tc6Var)).intValue();
            iArr4[i7] = -1;
            jy1 jy1Var = jy1VarArr[i7];
            if (jy1Var != null) {
                md7 md7VarC = jy1Var.c();
                int i8 = 0;
                while (true) {
                    qt2[] qt2VarArr2 = this.Q;
                    if (i8 >= qt2VarArr2.length) {
                        break;
                    }
                    qt2 qt2Var2 = qt2VarArr2[i8];
                    qt2Var2.h();
                    if (qt2Var2.f0.b(md7VarC) != -1) {
                        iArr4[i7] = i8;
                        break;
                    }
                    i8++;
                }
            }
            i7++;
        }
        identityHashMap.clear();
        int length2 = jy1VarArr.length;
        int length3 = jy1VarArr.length;
        tc6[] tc6VarArr2 = new tc6[length3];
        int length4 = jy1VarArr.length;
        jy1[] jy1VarArr2 = new jy1[length4];
        boolean z4 = false;
        qt2[] qt2VarArr3 = new qt2[this.Q.length];
        int i9 = length3;
        int i10 = 0;
        int i11 = 0;
        boolean z5 = false;
        Object[] objArr6 = new tc6[length2];
        Object[] objArr7 = tc6VarArr2;
        while (i10 < this.Q.length) {
            int i12 = length2;
            ?? r7 = z4;
            Object[] objArr8 = objArr6;
            while (true) {
                objArr = objArr8;
                if (r7 >= jy1VarArr.length) {
                    break;
                }
                objArr7[r7] = iArr3[r7] == i10 ? tc6VarArr[r7] : null;
                jy1VarArr2[r7] = iArr4[r7] == i10 ? jy1VarArr[r7] : null;
                objArr8 = objArr;
                r7++;
            }
            qt2 qt2Var3 = this.Q[i10];
            t58 t58Var = qt2Var3.G;
            int i13 = i10;
            os2 os2Var2 = qt2Var3.A;
            Uri[] uriArr = os2Var2.e;
            b91 b91Var = os2Var2.g;
            ArrayList arrayList = qt2Var3.K;
            qt2Var3.h();
            int i14 = qt2Var3.b0;
            Object[] objArr9 = objArr7;
            ?? r8 = z4;
            while (r8 < length4) {
                mt2 mt2Var = (mt2) objArr9[r8];
                if (mt2Var == null || (jy1VarArr2[r8] != null && zArr[r8])) {
                    r30 = r8;
                } else {
                    r30 = r8;
                    qt2Var3.b0--;
                    if (mt2Var.z != -1) {
                        qt2 qt2Var4 = mt2Var.y;
                        int i15 = mt2Var.x;
                        qt2Var4.h();
                        qt2Var4.h0.getClass();
                        int i16 = qt2Var4.h0[i15];
                        t78.s(qt2Var4.k0[i16]);
                        qt2Var4.k0[i16] = z4;
                        mt2Var.z = -1;
                    }
                    objArr9[r30 == true ? 1 : 0] = null;
                }
                jy1VarArr2 = jy1VarArr2;
                r8 = r30 + 1;
            }
            jy1[] jy1VarArr3 = jy1VarArr2;
            boolean z6 = true;
            if (z5) {
                iArr = iArr3;
                z = true;
            } else {
                if (qt2Var3.p0) {
                    if (i14 != 0) {
                        iArr = iArr3;
                    }
                    iArr = iArr3;
                    z = true;
                } else {
                    iArr = iArr3;
                    if (j != qt2Var3.m0) {
                        z = true;
                    }
                }
                z = z4;
            }
            jy1 jy1Var2 = os2Var2.r;
            boolean z7 = z;
            jy1 jy1Var3 = jy1Var2;
            ?? r9 = z4;
            while (r9 < length4) {
                ?? r31 = r9;
                jy1 jy1Var4 = jy1VarArr3[r31 == true ? 1 : 0];
                if (jy1Var4 == null) {
                    i6 = length4;
                } else {
                    i6 = length4;
                    boolean z8 = z7;
                    int iB = qt2Var3.f0.b(jy1Var4.c());
                    if (iB == qt2Var3.i0) {
                        a91 a91Var = (a91) b91Var.A.get(uriArr[os2Var2.r.k()]);
                        if (a91Var != null) {
                            a91Var.H = z4;
                        }
                        os2Var2.r = jy1Var4;
                        jy1Var3 = jy1Var4;
                    }
                    if (objArr9[r31 == true ? 1 : 0] == null) {
                        qt2Var3.b0++;
                        mt2 mt2Var2 = new mt2(qt2Var3, iB);
                        objArr9[r31 == true ? 1 : 0] = mt2Var2;
                        zArr2[r31 == true ? 1 : 0] = z6;
                        if (qt2Var3.h0 != null) {
                            mt2Var2.a();
                            if (z8) {
                                z7 = z8;
                            } else {
                                pt2 pt2Var = qt2Var3.S[qt2Var3.h0[iB]];
                                z7 = (pt2Var.t() == 0 || pt2Var.F(j, z6)) ? false : true;
                            }
                        } else {
                            z7 = z8;
                        }
                    } else {
                        z7 = z8;
                    }
                }
                length4 = i6;
                z4 = false;
                z6 = true;
                r9 = (r31 == true ? 1 : 0) + 1;
            }
            int i17 = length4;
            boolean z9 = z7;
            if (qt2Var3.b0 == 0) {
                a91 a91Var2 = (a91) b91Var.A.get(uriArr[os2Var2.r.k()]);
                if (a91Var2 != null) {
                    a91Var2.H = false;
                }
                os2Var2.n = null;
                qt2Var3.d0 = null;
                qt2Var3.o0 = true;
                arrayList.clear();
                if (t58Var.M()) {
                    if (qt2Var3.Z) {
                        for (pt2 pt2Var2 : qt2Var3.S) {
                            pt2Var2.k();
                        }
                    }
                    t58Var.u();
                } else {
                    qt2Var3.I();
                }
                os2Var = os2Var2;
                i4 = i9;
                i2 = i12;
                objArr3 = objArr;
                i3 = i13;
                z3 = z9;
                iArr2 = iArr4;
                qt2VarArr = qt2VarArr3;
                qt2Var = qt2Var3;
            } else {
                boolean z10 = true;
                if (arrayList.isEmpty() || Objects.equals(jy1Var3, jy1Var2)) {
                    os2Var = os2Var2;
                    i = i9;
                    i2 = i12;
                    objArr2 = objArr;
                    i3 = i13;
                    iArr2 = iArr4;
                    qt2VarArr = qt2VarArr3;
                    qt2Var = qt2Var3;
                } else {
                    if (qt2Var3.p0) {
                        os2Var = os2Var2;
                        i = i9;
                        i2 = i12;
                        objArr4 = objArr;
                        i3 = i13;
                        iArr2 = iArr4;
                        qt2VarArr = qt2VarArr3;
                        qt2Var = qt2Var3;
                    } else {
                        long j2 = j < 0 ? -j : 0L;
                        qs2 qs2VarC = qt2Var3.C();
                        long j3 = j2;
                        e44[] e44VarArrA = os2Var2.a(qs2VarC, j);
                        os2Var = os2Var2;
                        List list = qt2Var3.L;
                        i = i9;
                        i2 = i12;
                        Object[] objArr10 = objArr;
                        i3 = i13;
                        iArr2 = iArr4;
                        qt2VarArr = qt2VarArr3;
                        qt2Var = qt2Var3;
                        jy1 jy1Var5 = jy1Var3;
                        jy1Var5.b(j, j3, -9223372036854775807L, list, e44VarArrA);
                        if (jy1Var5.k() != os2Var.h.a(((og0) qs2VarC).A)) {
                            z10 = true;
                            objArr4 = objArr10;
                        } else {
                            z10 = true;
                            objArr2 = objArr10;
                        }
                    }
                    qt2Var.o0 = z10;
                    z2 = z10;
                    z3 = z2;
                    objArr3 = objArr4;
                    if (z3) {
                        qt2Var.J(j, z2);
                        i4 = i;
                        i5 = 0;
                        while (i5 < i4) {
                            if (objArr9[i5] != null) {
                                zArr2[i5] = z10;
                            }
                            i5++;
                            z10 = true;
                        }
                    } else {
                        i4 = i;
                    }
                }
                z2 = z5;
                z3 = z9;
                objArr3 = objArr2;
                if (z3) {
                    qt2Var.J(j, z2);
                    i4 = i;
                    i5 = 0;
                    while (i5 < i4) {
                        if (objArr9[i5] != null) {
                            zArr2[i5] = z10;
                        }
                        i5++;
                        z10 = true;
                    }
                } else {
                    i4 = i;
                }
            }
            ArrayList arrayList2 = qt2Var.P;
            arrayList2.clear();
            for (int i18 = 0; i18 < i4; i18++) {
                Object obj = objArr9[i18];
                if (obj != null) {
                    arrayList2.add((mt2) obj);
                }
            }
            qt2Var.p0 = true;
            int i19 = 0;
            boolean z11 = false;
            Object[] objArr11 = objArr3;
            while (i19 < jy1VarArr.length) {
                Object obj2 = objArr9[i19];
                int i20 = i3;
                if (iArr2[i19] == i20) {
                    obj2.getClass();
                    objArr5 = objArr11;
                    objArr5[i19] = obj2;
                    identityHashMap.put(obj2, Integer.valueOf(i20));
                    z11 = true;
                } else {
                    objArr5 = objArr11;
                    if (iArr[i19] == i20) {
                        t78.s(obj2 == null);
                    }
                }
                i19++;
                objArr11 = objArr5;
                i3 = i20;
            }
            Object[] objArr12 = objArr11;
            int i21 = i3;
            int i22 = i11;
            if (z11) {
                qt2VarArr[i22] = qt2Var;
                i11 = i22 + 1;
                if (i22 == 0) {
                    os2Var.l = true;
                    if (z3) {
                        ((SparseArray) this.H.x).clear();
                        z5 = true;
                    } else {
                        qt2[] qt2VarArr4 = this.R;
                        if (qt2VarArr4.length == 0 || qt2Var != qt2VarArr4[0]) {
                            ((SparseArray) this.H.x).clear();
                            z5 = true;
                        }
                    }
                } else {
                    os2Var.l = i21 < this.S;
                }
            }
            i10 = i21 + 1;
            iArr4 = iArr2;
            iArr3 = iArr;
            qt2VarArr3 = qt2VarArr;
            objArr7 = objArr9;
            jy1VarArr2 = jy1VarArr3;
            length2 = i2;
            z4 = false;
            i9 = i4;
            objArr6 = objArr12;
            length4 = i17;
        }
        boolean z12 = z4;
        System.arraycopy(objArr6, z12 ? 1 : 0, tc6VarArr, z12 ? 1 : 0, length2);
        qt2[] qt2VarArr5 = (qt2[]) sq7.Q(i11, qt2VarArr3);
        this.R = qt2VarArr5;
        g06 g06VarL = e33.l(qt2VarArr5);
        AbstractList abstractListE = e74.E(g06VarL, new c82(19));
        this.I.getClass();
        this.T = new po0(g06VarL, abstractListE);
        return j;
    }

    public final long g() {
        return this.T.g();
    }

    public final void i() throws IOException {
        for (qt2 qt2Var : this.Q) {
            qt2Var.G();
            if (qt2Var.q0 && !qt2Var.a0) {
                throw b15.a(null, "Loading finished before preparation is complete.");
            }
        }
    }

    public final long k(long j) {
        qt2[] qt2VarArr = this.R;
        if (qt2VarArr.length > 0) {
            boolean zJ = qt2VarArr[0].J(j, false);
            int i = 1;
            while (true) {
                qt2[] qt2VarArr2 = this.R;
                if (i >= qt2VarArr2.length) {
                    break;
                }
                qt2VarArr2[i].J(j, zJ);
                i++;
            }
            if (zJ) {
                ((SparseArray) this.H.x).clear();
            }
        }
        return j;
    }

    public final long n() {
        return -9223372036854775807L;
    }

    public final void p(j64 j64Var, long j) {
        boolean z;
        List list;
        List list2;
        qt2[] qt2VarArr;
        HashSet hashSet;
        int i;
        boolean z2;
        int i2;
        boolean z3;
        Uri[] uriArr;
        this.N = j64Var;
        b91 b91Var = this.y;
        b91Var.getClass();
        b91Var.B.add(this);
        et2 et2Var = b91Var.G;
        et2Var.getClass();
        List list3 = et2Var.g;
        List list4 = et2Var.e;
        Map map = Collections.EMPTY_MAP;
        boolean zIsEmpty = list4.isEmpty();
        List list5 = et2Var.h;
        int i3 = 0;
        this.O = 0;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        y81 y81Var = this.x;
        boolean z4 = this.J;
        if (zIsEmpty) {
            y81Var = y81Var;
            z = z4;
            list = list3;
            list2 = list5;
        } else {
            ue2 ue2Var = et2Var.j;
            int size = list4.size();
            int[] iArr = new int[size];
            int i4 = 0;
            int i5 = 0;
            while (true) {
                list2 = list5;
                if (i4 >= list4.size()) {
                    break;
                }
                ue2 ue2Var2 = ((dt2) list4.get(i4)).b;
                int i6 = ue2Var2.v;
                String str = ue2Var2.k;
                if (i6 > 0 || sq7.v(2, str) != null) {
                    iArr[i4] = 2;
                    i5++;
                } else if (sq7.v(1, str) != null) {
                    iArr[i4] = 1;
                    i3++;
                } else {
                    iArr[i4] = -1;
                }
                i4++;
                list5 = list2;
            }
            if (i5 > 0) {
                z3 = false;
                i2 = i5;
                z2 = true;
            } else if (i3 < size) {
                z2 = false;
                i2 = size - i3;
                z3 = true;
            } else {
                z2 = false;
                i2 = size;
                z3 = false;
            }
            Uri[] uriArr2 = new Uri[i2];
            ue2[] ue2VarArr = new ue2[i2];
            int[] iArr2 = new int[i2];
            int i7 = 0;
            int i8 = 0;
            while (i7 < list4.size()) {
                if (z2) {
                    uriArr = uriArr2;
                    if (iArr[i7] == 2) {
                    }
                    i7++;
                    uriArr2 = uriArr;
                } else {
                    uriArr = uriArr2;
                }
                if (!z3 || iArr[i7] != 1) {
                    dt2 dt2Var = (dt2) list4.get(i7);
                    uriArr[i8] = dt2Var.a;
                    ue2VarArr[i8] = dt2Var.b;
                    iArr2[i8] = i7;
                    i8++;
                }
                i7++;
                uriArr2 = uriArr;
            }
            Uri[] uriArr3 = uriArr2;
            String str2 = ue2VarArr[0].k;
            int iU = sq7.u(2, str2);
            int iU2 = sq7.u(1, str2);
            boolean z5 = (iU2 == 1 || (iU2 == 0 && list3.isEmpty())) && iU <= 1 && iU2 + iU > 0;
            list = list3;
            z = z4;
            qt2 qt2VarE = e("main", (z2 || iU2 <= 0) ? 0 : 1, uriArr3, ue2VarArr, et2Var.j, et2Var.k, map, j);
            arrayList.add(qt2VarE);
            arrayList2.add(iArr2);
            if (z && z5) {
                ArrayList arrayList3 = new ArrayList();
                if (iU > 0) {
                    ue2[] ue2VarArr2 = new ue2[i2];
                    int i9 = 0;
                    while (i9 < i2) {
                        ue2 ue2Var3 = ue2VarArr[i9];
                        String strV = sq7.v(2, ue2Var3.k);
                        String strE = je4.e(strV);
                        te2 te2Var = new te2();
                        te2Var.a = ue2Var3.a;
                        te2Var.b = ue2Var3.b;
                        te2Var.c = e33.k(ue2Var3.c);
                        te2Var.l = je4.p(ue2Var3.m);
                        te2Var.m = je4.p(strE);
                        te2Var.j = strV;
                        te2Var.k = ue2Var3.l;
                        te2Var.h = ue2Var3.h;
                        te2Var.i = ue2Var3.i;
                        te2Var.t = ue2Var3.u;
                        te2Var.u = ue2Var3.v;
                        te2Var.x = ue2Var3.y;
                        te2Var.e = ue2Var3.e;
                        te2Var.f = ue2Var3.f;
                        ue2VarArr2[i9] = new ue2(te2Var);
                        i9++;
                        ue2VarArr = ue2VarArr;
                    }
                    ue2[] ue2VarArr3 = ue2VarArr;
                    arrayList3.add(new md7("main", ue2VarArr2));
                    if (iU2 > 0 && (ue2Var != null || list.isEmpty())) {
                        arrayList3.add(new md7("main:audio", new ue2[]{h(ue2VarArr3[0], ue2Var, false)}));
                    }
                    List list6 = et2Var.k;
                    if (list6 != null) {
                        for (int i10 = 0; i10 < list6.size(); i10++) {
                            arrayList3.add(new md7(pa3.g(i10, "main:cc:"), new ue2[]{y81Var.b((ue2) list6.get(i10))}));
                        }
                    }
                } else {
                    ue2[] ue2VarArr4 = new ue2[i2];
                    for (int i11 = 0; i11 < i2; i11++) {
                        ue2VarArr4[i11] = h(ue2VarArr[i11], ue2Var, true);
                    }
                    arrayList3.add(new md7("main", ue2VarArr4));
                }
                te2 te2Var2 = new te2();
                te2Var2.a = "ID3";
                te2Var2.m = je4.p("application/id3");
                md7 md7Var = new md7("main:id3", new ue2[]{new ue2(te2Var2)});
                arrayList3.add(md7Var);
                qt2VarE.H((md7[]) arrayList3.toArray(new md7[0]), arrayList3.indexOf(md7Var));
            } else {
                y81Var = y81Var;
            }
        }
        ArrayList arrayList4 = new ArrayList(list.size());
        ArrayList arrayList5 = new ArrayList(list.size());
        ArrayList arrayList6 = new ArrayList(list.size());
        HashSet hashSet2 = new HashSet();
        int i12 = 0;
        while (i12 < list.size()) {
            List list7 = list;
            String str3 = ((ct2) list7.get(i12)).c;
            if (hashSet2.add(str3)) {
                arrayList4.clear();
                arrayList5.clear();
                arrayList6.clear();
                boolean z6 = true;
                for (int i13 = 0; i13 < list7.size(); i13++) {
                    if (str3.equals(((ct2) list7.get(i13)).c)) {
                        ct2 ct2Var = (ct2) list7.get(i13);
                        arrayList6.add(Integer.valueOf(i13));
                        Uri uri = ct2Var.a;
                        ue2 ue2Var4 = ct2Var.b;
                        arrayList4.add(uri);
                        arrayList5.add(ue2Var4);
                        z6 &= sq7.u(1, ue2Var4.k) == 1;
                    }
                }
                String strConcat = "audio:".concat(str3);
                String str4 = sq7.a;
                list = list7;
                hashSet = hashSet2;
                i = i12;
                qt2 qt2VarE2 = e(strConcat, 1, (Uri[]) arrayList4.toArray(new Uri[0]), (ue2[]) arrayList5.toArray(new ue2[0]), null, Collections.EMPTY_LIST, map, j);
                arrayList2.add(ml6.P(arrayList6));
                arrayList.add(qt2VarE2);
                if (z && z6) {
                    qt2VarE2.H(new md7[]{new md7(strConcat, (ue2[]) arrayList5.toArray(new ue2[0]))}, new int[0]);
                }
            } else {
                hashSet = hashSet2;
                i = i12;
                list = list7;
            }
            i12 = i + 1;
            hashSet2 = hashSet;
        }
        this.S = arrayList.size();
        ArrayList arrayList7 = new ArrayList(list2.size());
        ArrayList arrayList8 = new ArrayList(list2.size());
        ArrayList arrayList9 = new ArrayList(list2.size());
        HashSet hashSet3 = new HashSet();
        int i14 = 0;
        while (i14 < list2.size()) {
            List list8 = list2;
            String str5 = ((ct2) list8.get(i14)).c;
            if (hashSet3.add(str5)) {
                arrayList7.clear();
                arrayList8.clear();
                arrayList9.clear();
                for (int i15 = 0; i15 < list8.size(); i15++) {
                    if (str5.equals(((ct2) list8.get(i15)).c)) {
                        ct2 ct2Var2 = (ct2) list8.get(i15);
                        arrayList9.add(Integer.valueOf(i15));
                        arrayList7.add(ct2Var2.a);
                        arrayList8.add(ct2Var2.b);
                    }
                }
                String strConcat2 = "subtitle:".concat(str5);
                ue2[] ue2VarArr5 = (ue2[]) arrayList8.toArray(new ue2[0]);
                String str6 = sq7.a;
                Uri[] uriArr4 = (Uri[]) arrayList7.toArray(new Uri[0]);
                c33 c33Var = e33.y;
                qt2 qt2VarE3 = e(strConcat2, 3, uriArr4, ue2VarArr5, null, g06.B, map, j);
                arrayList2.add(ml6.P(arrayList9));
                arrayList.add(qt2VarE3);
                int length = ue2VarArr5.length;
                ue2[] ue2VarArr6 = new ue2[length];
                for (int i16 = 0; i16 < length; i16++) {
                    ue2VarArr6[i16] = y81Var.b(ue2VarArr5[i16]);
                }
                qt2VarE3.H(new md7[]{new md7(strConcat2, ue2VarArr6)}, new int[0]);
            }
            i14++;
            hashSet3 = hashSet3;
        }
        this.Q = (qt2[]) arrayList.toArray(new qt2[0]);
        this.O = this.Q.length;
        int i17 = 0;
        while (true) {
            int i18 = this.S;
            qt2VarArr = this.Q;
            if (i17 >= i18) {
                break;
            }
            qt2VarArr[i17].A.l = true;
            i17++;
        }
        for (qt2 qt2Var : qt2VarArr) {
            if (!qt2Var.a0) {
                gv3 gv3Var = new gv3();
                gv3Var.a = qt2Var.m0;
                qt2Var.r(new hv3(gv3Var));
            }
        }
        this.R = this.Q;
    }

    public final nd7 q() {
        nd7 nd7Var = this.P;
        nd7Var.getClass();
        return nd7Var;
    }

    public final boolean r(hv3 hv3Var) {
        if (this.P != null) {
            return this.T.r(hv3Var);
        }
        for (qt2 qt2Var : this.Q) {
            if (!qt2Var.a0) {
                gv3 gv3Var = new gv3();
                gv3Var.a = qt2Var.m0;
                qt2Var.r(new hv3(gv3Var));
            }
        }
        return false;
    }

    public final long s() {
        return this.T.s();
    }

    public final void t(long j, boolean z) {
        for (qt2 qt2Var : this.R) {
            if (qt2Var.Z && !qt2Var.E()) {
                int length = qt2Var.S.length;
                for (int i = 0; i < length; i++) {
                    qt2Var.S[i].j(z, qt2Var.k0[i], j);
                }
            }
        }
    }

    public final void x(long j) {
        this.T.x(j);
    }
}
