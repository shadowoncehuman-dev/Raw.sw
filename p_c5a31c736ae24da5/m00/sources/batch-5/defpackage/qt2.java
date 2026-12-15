package defpackage;

import android.net.Uri;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Pair;
import android.util.SparseArray;
import android.util.SparseIntArray;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class qt2 implements gu3, lu3, gj6, c12, qc6 {
    public static final Set v0 = Collections.unmodifiableSet(new HashSet(Arrays.asList(1, 2, 5)));
    public final os2 A;
    public final r9 B;
    public final ue2 C;
    public final an1 D;
    public final wm1 E;
    public final wo4 F;
    public final t58 G;
    public final qi2 H;
    public final int I;
    public final dk8 J;
    public final ArrayList K;
    public final List L;
    public final nt2 M;
    public final nt2 N;
    public final Handler O;
    public final ArrayList P;
    public final Map Q;
    public og0 R;
    public pt2[] S;
    public int[] T;
    public final HashSet U;
    public final SparseIntArray V;
    public ot2 W;
    public int X;
    public int Y;
    public boolean Z;
    public boolean a0;
    public int b0;
    public ue2 c0;
    public ue2 d0;
    public boolean e0;
    public nd7 f0;
    public Set g0;
    public int[] h0;
    public int i0;
    public boolean j0;
    public boolean[] k0;
    public boolean[] l0;
    public long m0;
    public long n0;
    public boolean o0;
    public boolean p0;
    public boolean q0;
    public boolean r0;
    public long s0;
    public rm1 t0;
    public qs2 u0;
    public final String x;
    public final int y;
    public final z98 z;

    /* JADX WARN: Type inference failed for: r2v12, types: [nt2] */
    /* JADX WARN: Type inference failed for: r2v13, types: [nt2] */
    public qt2(String str, int i, z98 z98Var, os2 os2Var, Map map, r9 r9Var, long j, ue2 ue2Var, an1 an1Var, wm1 wm1Var, wo4 wo4Var, qi2 qi2Var, int i2, r06 r06Var) {
        this.x = str;
        this.y = i;
        this.z = z98Var;
        this.A = os2Var;
        this.Q = map;
        this.B = r9Var;
        this.C = ue2Var;
        this.D = an1Var;
        this.E = wm1Var;
        this.F = wo4Var;
        this.H = qi2Var;
        this.I = i2;
        this.G = r06Var != null ? new t58(2, r06Var) : new t58("Loader:HlsSampleStreamWrapper", 2);
        dk8 dk8Var = new dk8(4);
        dk8Var.z = null;
        final int i3 = 0;
        dk8Var.y = false;
        dk8Var.A = null;
        this.J = dk8Var;
        this.T = new int[0];
        Set set = v0;
        this.U = new HashSet(set.size());
        this.V = new SparseIntArray(set.size());
        this.S = new pt2[0];
        this.l0 = new boolean[0];
        this.k0 = new boolean[0];
        ArrayList arrayList = new ArrayList();
        this.K = arrayList;
        this.L = Collections.unmodifiableList(arrayList);
        this.P = new ArrayList();
        this.M = new Runnable(this) { // from class: nt2
            public final /* synthetic */ qt2 y;

            {
                this.y = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                int i4 = i3;
                qt2 qt2Var = this.y;
                switch (i4) {
                    case 0:
                        qt2Var.F();
                        break;
                    default:
                        qt2Var.Z = true;
                        qt2Var.F();
                        break;
                }
            }
        };
        final int i4 = 1;
        this.N = new Runnable(this) { // from class: nt2
            public final /* synthetic */ qt2 y;

            {
                this.y = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                int i5 = i4;
                qt2 qt2Var = this.y;
                switch (i5) {
                    case 0:
                        qt2Var.F();
                        break;
                    default:
                        qt2Var.Z = true;
                        qt2Var.F();
                        break;
                }
            }
        };
        this.O = sq7.p(null);
        this.m0 = j;
        this.n0 = j;
    }

    public static ue2 A(ue2 ue2Var, ue2 ue2Var2, boolean z) {
        String strC;
        if (ue2Var == null) {
            return ue2Var2;
        }
        String str = ue2Var.k;
        String strE = ue2Var2.n;
        int i = je4.i(strE);
        if (sq7.u(i, str) == 1) {
            strC = sq7.v(i, str);
            strE = je4.e(strC);
        } else {
            strC = je4.c(str, strE);
        }
        te2 te2VarA = ue2Var2.a();
        te2VarA.a = ue2Var.a;
        te2VarA.b = ue2Var.b;
        te2VarA.c = e33.k(ue2Var.c);
        te2VarA.d = ue2Var.d;
        te2VarA.e = ue2Var.e;
        te2VarA.f = ue2Var.f;
        te2VarA.h = z ? ue2Var.h : -1;
        te2VarA.i = z ? ue2Var.i : -1;
        te2VarA.j = strC;
        if (i == 2) {
            te2VarA.t = ue2Var.u;
            te2VarA.u = ue2Var.v;
            te2VarA.x = ue2Var.y;
        }
        if (strE != null) {
            te2VarA.m = je4.p(strE);
        }
        int i2 = ue2Var.F;
        if (i2 != -1 && i == 1) {
            te2VarA.E = i2;
        }
        jd4 jd4VarB = ue2Var.l;
        if (jd4VarB != null) {
            jd4 jd4Var = ue2Var2.l;
            if (jd4Var != null) {
                jd4VarB = jd4Var.b(jd4VarB);
            }
            te2VarA.k = jd4VarB;
        }
        return new ue2(te2VarA);
    }

    public static int D(int i) {
        if (i == 1) {
            return 2;
        }
        if (i != 2) {
            return i != 3 ? 0 : 1;
        }
        return 3;
    }

    public static ii1 y(int i, int i2) {
        q40.I("HlsSampleStreamWrapper", "Unmapped track with id " + i + " of type " + i2);
        return new ii1();
    }

    public final void B(int i) {
        ArrayList arrayList;
        t78.s(!this.G.M());
        while (true) {
            arrayList = this.K;
            if (i >= arrayList.size()) {
                i = -1;
                break;
            } else if (l(i)) {
                break;
            } else {
                i++;
            }
        }
        if (i == -1) {
            return;
        }
        long j = ((og0) C()).E;
        qs2 qs2Var = (qs2) arrayList.get(i);
        sq7.T(arrayList, i, arrayList.size());
        for (int i2 = 0; i2 < this.S.length; i2++) {
            this.S[i2].n(qs2Var.g(i2));
        }
        if (arrayList.isEmpty()) {
            this.n0 = this.m0;
        } else {
            ((qs2) sn2.m(arrayList)).g0 = true;
        }
        this.q0 = false;
        this.H.a0(((og0) qs2Var).D, j, this.X);
    }

    public final qs2 C() {
        return (qs2) bv0.d(1, this.K);
    }

    public final boolean E() {
        return this.n0 != -9223372036854775807L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void F() {
        int i;
        if (!this.e0 && this.h0 == null && this.Z) {
            int i2 = 0;
            for (pt2 pt2Var : this.S) {
                if (pt2Var.w() == null) {
                    return;
                }
            }
            nd7 nd7Var = this.f0;
            if (nd7Var != null) {
                int i3 = nd7Var.a;
                int[] iArr = new int[i3];
                this.h0 = iArr;
                Arrays.fill(iArr, -1);
                for (int i4 = 0; i4 < i3; i4++) {
                    int i5 = 0;
                    while (true) {
                        pt2[] pt2VarArr = this.S;
                        if (i5 >= pt2VarArr.length) {
                            break;
                        }
                        ue2 ue2VarW = pt2VarArr[i5].w();
                        ue2VarW.getClass();
                        ue2 ue2Var = this.f0.a(i4).d[0];
                        String str = ue2VarW.n;
                        String str2 = ue2Var.n;
                        int i6 = je4.i(str);
                        if (i6 != 3) {
                            if (i6 == je4.i(str2)) {
                                this.h0[i4] = i5;
                                break;
                            }
                            i5++;
                        } else {
                            if (Objects.equals(str, str2) && (!("application/cea-608".equals(str) || "application/cea-708".equals(str)) || ue2VarW.K == ue2Var.K)) {
                                this.h0[i4] = i5;
                                break;
                                break;
                            }
                            i5++;
                        }
                    }
                }
                Iterator it = this.P.iterator();
                while (it.hasNext()) {
                    ((mt2) it.next()).a();
                }
                return;
            }
            int length = this.S.length;
            int i7 = 0;
            int i8 = -1;
            int i9 = -2;
            while (true) {
                int i10 = 1;
                if (i7 >= length) {
                    break;
                }
                ue2 ue2VarW2 = this.S[i7].w();
                ue2VarW2.getClass();
                String str3 = ue2VarW2.n;
                if (je4.o(str3)) {
                    i10 = 2;
                } else if (!je4.k(str3)) {
                    i10 = je4.n(str3) ? 3 : -2;
                }
                if (D(i10) > D(i9)) {
                    i8 = i7;
                    i9 = i10;
                } else if (i10 == i9 && i8 != -1) {
                    i8 = -1;
                }
                i7++;
            }
            md7 md7Var = this.A.h;
            int i11 = md7Var.a;
            this.i0 = -1;
            this.h0 = new int[length];
            for (int i12 = 0; i12 < length; i12++) {
                this.h0[i12] = i12;
            }
            md7[] md7VarArr = new md7[length];
            int i13 = 0;
            while (i13 < length) {
                ue2 ue2VarW3 = this.S[i13].w();
                ue2VarW3.getClass();
                String str4 = this.x;
                ue2 ue2Var2 = this.C;
                if (i13 == i8) {
                    ue2[] ue2VarArr = new ue2[i11];
                    for (int i14 = i2; i14 < i11; i14++) {
                        ue2 ue2VarD = md7Var.d[i14];
                        if (i9 == 1 && ue2Var2 != null) {
                            ue2VarD = ue2VarD.d(ue2Var2);
                        }
                        ue2VarArr[i14] = i11 == 1 ? ue2VarW3.d(ue2VarD) : A(ue2VarD, ue2VarW3, true);
                    }
                    md7VarArr[i13] = new md7(str4, ue2VarArr);
                    this.i0 = i13;
                    i = 0;
                } else {
                    if (i9 != 2 || !je4.k(ue2VarW3.n)) {
                        ue2Var2 = null;
                    }
                    StringBuilder sbO = pa3.o(str4, ":muxed:");
                    sbO.append(i13 < i8 ? i13 : i13 - 1);
                    i = 0;
                    md7VarArr[i13] = new md7(sbO.toString(), new ue2[]{A(ue2Var2, ue2VarW3, false)});
                }
                i13++;
                i2 = i;
            }
            int i15 = i2;
            this.f0 = z(md7VarArr);
            t78.s(this.g0 == null ? 1 : i15);
            this.g0 = Collections.EMPTY_SET;
            this.a0 = true;
            this.z.m();
        }
    }

    public final void G() throws IOException {
        this.G.b();
        os2 os2Var = this.A;
        pz pzVar = os2Var.n;
        if (pzVar != null) {
            throw pzVar;
        }
        Uri uri = os2Var.o;
        if (uri == null || !uri.equals(os2Var.p)) {
            return;
        }
        b91 b91Var = os2Var.g;
        a91 a91Var = (a91) b91Var.A.get(os2Var.o);
        a91Var.y.b();
        IOException iOException = a91Var.G;
        if (iOException != null) {
            throw iOException;
        }
    }

    public final void H(md7[] md7VarArr, int... iArr) {
        this.f0 = z(md7VarArr);
        this.g0 = new HashSet();
        for (int i : iArr) {
            this.g0.add(this.f0.a(i));
        }
        this.i0 = 0;
        this.O.post(new lt1(10, this.z));
        this.a0 = true;
    }

    public final void I() {
        for (pt2 pt2Var : this.S) {
            pt2Var.D(this.o0);
        }
        this.o0 = false;
    }

    public final boolean J(long j, boolean z) {
        qs2 qs2Var;
        boolean zF;
        this.m0 = j;
        if (E()) {
            this.n0 = j;
            return true;
        }
        boolean z2 = this.A.q;
        ArrayList arrayList = this.K;
        if (!z2) {
            qs2Var = null;
            break;
        }
        int i = 0;
        while (true) {
            if (i >= arrayList.size()) {
                qs2Var = null;
                break;
            }
            qs2Var = (qs2) arrayList.get(i);
            if (((og0) qs2Var).D == j) {
                break;
            }
            i++;
        }
        if (this.Z && !z && !arrayList.isEmpty()) {
            int length = this.S.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    return false;
                }
                pt2 pt2Var = this.S[i2];
                if (qs2Var != null) {
                    zF = pt2Var.E(qs2Var.g(i2));
                } else {
                    long jG = g();
                    zF = pt2Var.F(j, jG == Long.MIN_VALUE || j < jG);
                }
                if (!zF && (this.l0[i2] || !this.j0)) {
                    break;
                }
                i2++;
            }
        }
        this.n0 = j;
        this.q0 = false;
        arrayList.clear();
        t58 t58Var = this.G;
        if (!t58Var.M()) {
            t58Var.A = null;
            I();
            return true;
        }
        if (this.Z) {
            for (pt2 pt2Var2 : this.S) {
                pt2Var2.k();
            }
        }
        t58Var.u();
        return true;
    }

    public final void a() {
        for (pt2 pt2Var : this.S) {
            pt2Var.D(true);
            tm1 tm1Var = pt2Var.h;
            if (tm1Var != null) {
                tm1Var.c(pt2Var.e);
                pt2Var.h = null;
                pt2Var.g = null;
            }
        }
    }

    @Override // defpackage.qc6
    public final void b() {
        this.O.post(this.M);
    }

    public final boolean d() {
        return this.G.M();
    }

    public final void e(iu3 iu3Var, long j, long j2, boolean z) {
        og0 og0Var = (og0) iu3Var;
        this.R = null;
        long j3 = og0Var.x;
        f31 f31Var = og0Var.y;
        h07 h07Var = og0Var.F;
        au3 au3Var = new au3(f31Var, h07Var.z, h07Var.A, j, j2, h07Var.y);
        this.F.getClass();
        this.H.G(au3Var, og0Var.z, this.y, og0Var.A, og0Var.B, og0Var.C, og0Var.D, og0Var.E);
        if (z) {
            return;
        }
        if (E() || this.b0 == 0) {
            I();
        }
        if (this.b0 > 0) {
            this.z.h(this);
        }
    }

    public final long g() {
        if (E()) {
            return this.n0;
        }
        if (this.q0) {
            return Long.MIN_VALUE;
        }
        return ((og0) C()).E;
    }

    public final void h() {
        t78.s(this.a0);
        this.f0.getClass();
        this.g0.getClass();
    }

    public final void j(iu3 iu3Var, long j, long j2) {
        og0 og0Var = (og0) iu3Var;
        this.R = null;
        if (og0Var instanceof ks2) {
            ks2 ks2Var = (ks2) og0Var;
            byte[] bArr = ks2Var.G;
            os2 os2Var = this.A;
            os2Var.m = bArr;
            k66 k66Var = os2Var.j;
            Uri uri = ((og0) ks2Var).y.a;
            byte[] bArr2 = ks2Var.I;
            bArr2.getClass();
            hj2 hj2Var = (hj2) k66Var.x;
            uri.getClass();
        }
        long j3 = og0Var.x;
        f31 f31Var = og0Var.y;
        h07 h07Var = og0Var.F;
        au3 au3Var = new au3(f31Var, h07Var.z, h07Var.A, j, j2, h07Var.y);
        this.F.getClass();
        this.H.I(au3Var, og0Var.z, this.y, og0Var.A, og0Var.B, og0Var.C, og0Var.D, og0Var.E);
        if (this.a0) {
            this.z.h(this);
            return;
        }
        gv3 gv3Var = new gv3();
        gv3Var.a = this.m0;
        r(new hv3(gv3Var));
    }

    public final boolean l(int i) {
        int i2 = i;
        while (true) {
            ArrayList arrayList = this.K;
            if (i2 >= arrayList.size()) {
                qs2 qs2Var = (qs2) arrayList.get(i);
                for (int i3 = 0; i3 < this.S.length; i3++) {
                    if (this.S[i3].t() > qs2Var.g(i3)) {
                        return false;
                    }
                }
                return true;
            }
            if (((qs2) arrayList.get(i2)).i0) {
                return false;
            }
            i2++;
        }
    }

    public final void m(iu3 iu3Var, long j, long j2, int i) {
        au3 au3Var;
        og0 og0Var = (og0) iu3Var;
        if (i == 0) {
            long j3 = og0Var.x;
            au3Var = new au3(og0Var.y, j);
        } else {
            long j4 = og0Var.x;
            f31 f31Var = og0Var.y;
            h07 h07Var = og0Var.F;
            au3Var = new au3(f31Var, h07Var.z, h07Var.A, j, j2, h07Var.y);
        }
        this.H.M(au3Var, og0Var.z, this.y, og0Var.A, og0Var.B, og0Var.C, og0Var.D, og0Var.E, i);
    }

    public final void o() {
        this.r0 = true;
        this.O.post(this.N);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x020d */
    /* JADX WARN: Code duplicated, block: B:102:0x0212 */
    /* JADX WARN: Code duplicated, block: B:108:0x0236 */
    /* JADX WARN: Code duplicated, block: B:110:0x0246 */
    /* JADX WARN: Code duplicated, block: B:115:0x0253 */
    /* JADX WARN: Code duplicated, block: B:119:0x025e */
    /* JADX WARN: Code duplicated, block: B:121:0x0262 */
    /* JADX WARN: Code duplicated, block: B:123:0x0267 */
    /* JADX WARN: Code duplicated, block: B:127:0x0275 */
    /* JADX WARN: Code duplicated, block: B:129:0x0279 */
    /* JADX WARN: Code duplicated, block: B:131:0x0280 */
    /* JADX WARN: Code duplicated, block: B:136:0x028a */
    /* JADX WARN: Code duplicated, block: B:137:0x028d */
    /* JADX WARN: Code duplicated, block: B:139:0x0291 */
    /* JADX WARN: Code duplicated, block: B:141:0x0296 */
    /* JADX WARN: Code duplicated, block: B:143:0x029e */
    /* JADX WARN: Code duplicated, block: B:146:0x02a3 */
    /* JADX WARN: Code duplicated, block: B:148:0x02a7 */
    /* JADX WARN: Code duplicated, block: B:152:0x02af */
    /* JADX WARN: Code duplicated, block: B:156:0x02d1 */
    /* JADX WARN: Code duplicated, block: B:157:0x02dc */
    /* JADX WARN: Code duplicated, block: B:159:0x02ee */
    /* JADX WARN: Code duplicated, block: B:160:0x02f0 */
    /* JADX WARN: Code duplicated, block: B:163:0x030f */
    /* JADX WARN: Code duplicated, block: B:165:0x0316 */
    /* JADX WARN: Code duplicated, block: B:168:0x0331 */
    /* JADX WARN: Code duplicated, block: B:169:0x0334 */
    /* JADX WARN: Code duplicated, block: B:171:0x0338 */
    /* JADX WARN: Code duplicated, block: B:172:0x0342 */
    /* JADX WARN: Code duplicated, block: B:174:0x0345 */
    /* JADX WARN: Code duplicated, block: B:175:0x0350 */
    /* JADX WARN: Code duplicated, block: B:178:0x0356 */
    /* JADX WARN: Code duplicated, block: B:179:0x0358 */
    /* JADX WARN: Code duplicated, block: B:180:0x035a */
    /* JADX WARN: Code duplicated, block: B:182:0x035d */
    /* JADX WARN: Code duplicated, block: B:184:0x0369 */
    /* JADX WARN: Code duplicated, block: B:187:0x0392 */
    /* JADX WARN: Code duplicated, block: B:188:0x039b */
    /* JADX WARN: Code duplicated, block: B:190:0x03a3 */
    /* JADX WARN: Code duplicated, block: B:193:0x03b8 */
    /* JADX WARN: Code duplicated, block: B:195:0x03bc */
    /* JADX WARN: Code duplicated, block: B:203:0x03d5 */
    /* JADX WARN: Code duplicated, block: B:206:0x03de */
    /* JADX WARN: Code duplicated, block: B:209:0x03e4 */
    /* JADX WARN: Code duplicated, block: B:212:0x03eb */
    /* JADX WARN: Code duplicated, block: B:218:0x03f8 */
    /* JADX WARN: Code duplicated, block: B:221:0x0400 */
    /* JADX WARN: Code duplicated, block: B:224:0x0428 */
    /* JADX WARN: Code duplicated, block: B:92:0x01f2 */
    /* JADX WARN: Code duplicated, block: B:95:0x01f9 */
    /* JADX WARN: Code duplicated, block: B:97:0x0203 */
    /* JADX WARN: Code duplicated, block: B:99:0x0209 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class oO00o0oOoo0.OOoOo000o000o$o00OO0OoO0O00o
    	at oO00o0oOoo0.OOoOo000o000o.OOO0OooOo0O000(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:17)
    	at ooO0OOo0oo00Oo0.O0OO00O0oooo0o.o00O0Oo0o0O(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:3)
    	at OoOOoOO00O0.o00O0Oo0o0O.o00oo0o0o000oOo(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:14)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.OOOO00oOO0O0o(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:102)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.ooO0Oo0O0OOo0(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:74)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.OOoo0o0ooo0O(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:21)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.OOoooOoOo0OO(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:1)
    	at oOoOOOOO000O.O0ooOOOO00OOOOO.apply(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:44)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.O0ooOOOO00OOOOO(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:32)
     */
    public final boolean r(hv3 hv3Var) {
        long jMax;
        long j;
        List list;
        dk8 dk8Var;
        long j2;
        dk8 dk8Var2;
        long j3;
        at2 at2Var;
        Uri uri;
        ns2 ns2VarD;
        String str;
        boolean z;
        long j4;
        ns2 ns2VarD2;
        boolean z2;
        ys2 ys2Var;
        xs2 xs2Var;
        long j5;
        Uri uriO;
        ks2 ks2VarE;
        String str2;
        Uri uriO2;
        ks2 ks2VarE2;
        boolean z3;
        boolean z4;
        w21 w21Var;
        k66 k66Var;
        byte[] bArr;
        byte[] bArr2;
        Map map;
        int i;
        boolean z5;
        byte[] bArrF;
        w21 a9Var;
        xs2 xs2Var2;
        f31 f31Var;
        w21 w21Var2;
        boolean z6;
        int i2;
        sy2 sy2Var;
        y05 y05Var;
        hb hbVar;
        SparseArray sparseArray;
        qb7 qb7Var;
        f31 f31Var2;
        boolean z7;
        boolean z8;
        hb hbVar2;
        boolean z9;
        byte[] bArrF2;
        w21 a9Var2;
        String str3;
        a91 a91Var;
        if (!this.q0) {
            t58 t58Var = this.G;
            if (!t58Var.M() && !t58Var.I()) {
                if (E()) {
                    List list2 = Collections.EMPTY_LIST;
                    jMax = this.n0;
                    for (pt2 pt2Var : this.S) {
                        pt2Var.t = this.n0;
                    }
                    list = list2;
                    j = jMax;
                } else {
                    qs2 qs2VarC = C();
                    boolean z10 = qs2VarC.e0;
                    long j6 = ((og0) qs2VarC).D;
                    if (z10 && qs2VarC.h()) {
                        long j7 = qs2VarC.h0;
                        jMax = j7 != -9223372036854775807L ? j6 + j7 : -9223372036854775807L;
                    } else {
                        jMax = Math.max(this.m0, j6);
                    }
                    long jMax2 = this.m0;
                    boolean z11 = this.Z;
                    List list3 = this.L;
                    if (z11) {
                        for (pt2 pt2Var2 : this.S) {
                            jMax2 = Math.max(jMax2, pt2Var2.r());
                        }
                    }
                    j = jMax2;
                    list = list3;
                }
                dk8 dk8Var3 = this.J;
                dk8Var3.z = null;
                dk8Var3.y = false;
                dk8Var3.A = null;
                boolean z12 = this.a0 || !list.isEmpty();
                os2 os2Var = this.A;
                k66 k66Var2 = os2Var.j;
                Uri[] uriArr = os2Var.e;
                b91 b91Var = os2Var.g;
                qs2 qs2Var = list.isEmpty() ? null : (qs2) sn2.m(list);
                int iA = qs2Var == null ? -1 : os2Var.h.a(((og0) qs2Var).A);
                long j8 = hv3Var.a;
                long jMax3 = jMax - j8;
                long j9 = os2Var.s;
                long jMax4 = j9 != -9223372036854775807L ? j9 - j8 : -9223372036854775807L;
                if (qs2Var == null || os2Var.q) {
                    dk8Var = dk8Var3;
                    j2 = j8;
                } else {
                    dk8Var = dk8Var3;
                    long j10 = ((og0) qs2Var).E - ((og0) qs2Var).D;
                    j2 = j8;
                    jMax3 = Math.max(0L, jMax3 - j10);
                    if (jMax4 != -9223372036854775807L) {
                        jMax4 = Math.max(0L, jMax4 - j10);
                    }
                }
                qs2 qs2Var2 = qs2Var;
                os2Var.r.b(j2, jMax3, jMax4, list, os2Var.a(qs2Var, jMax));
                int iK = os2Var.r.k();
                int i3 = iA;
                boolean z13 = iA != iK;
                Uri uri2 = uriArr[iK];
                if (b91Var.c(uri2)) {
                    dk8 dk8Var4 = dk8Var;
                    at2 at2VarA = b91Var.a(true, uri2);
                    at2VarA.getClass();
                    long j11 = at2VarA.h;
                    os2Var.q = ((ft2) at2VarA).c;
                    os2Var.s = at2VarA.o ? -9223372036854775807L : (at2VarA.u + j11) - b91Var.K;
                    long j12 = j11 - b91Var.K;
                    dk8Var2 = dk8Var4;
                    long j13 = jMax;
                    Pair pairC = os2Var.c(qs2Var2, z13, at2VarA, j12, j13);
                    long jLongValue = ((Long) pairC.first).longValue();
                    int iIntValue = ((Integer) pairC.second).intValue();
                    if (z13 && qs2Var2 != null) {
                        j3 = j12;
                        if (jLongValue < at2VarA.k || ((ns2VarD = os2.d(at2VarA, jLongValue, iIntValue)) != null && j3 + ns2VarD.a.B < j)) {
                            Uri uri3 = uriArr[i3];
                            at2 at2VarA2 = b91Var.a(true, uri3);
                            at2VarA2.getClass();
                            long j14 = at2VarA2.h - b91Var.K;
                            Pair pairC2 = os2Var.c(qs2Var2, false, at2VarA2, j14, j13);
                            long jLongValue2 = ((Long) pairC2.first).longValue();
                            j3 = j14;
                            iK = i3;
                            at2Var = at2VarA2;
                            uri = uri3;
                            iIntValue = ((Integer) pairC2.second).intValue();
                            jLongValue = jLongValue2;
                        }
                        str = ((ft2) at2Var).a;
                        z = ((ft2) at2Var).c;
                        j4 = at2Var.k;
                        e33 e33Var = at2Var.r;
                        if (iK != i3 && i3 != -1) {
                            a91Var = (a91) b91Var.A.get(uriArr[i3]);
                            if (a91Var != null) {
                                a91Var.H = false;
                            }
                        }
                        if (jLongValue < j4) {
                            os2Var.n = new pz();
                        } else {
                            ns2VarD2 = os2.d(at2Var, jLongValue, iIntValue);
                            if (ns2VarD2 != null) {
                                z2 = ns2VarD2.d;
                                ys2Var = ns2VarD2.a;
                                os2Var.p = null;
                                SystemClock.elapsedRealtime();
                                xs2Var = ys2Var.y;
                                j5 = ys2Var.B;
                                if (xs2Var != null || (str3 = ((ys2) xs2Var).D) == null) {
                                    uriO = null;
                                } else {
                                    uriO = eo7.O(str, str3);
                                }
                                ks2VarE = os2Var.e(uriO, iK, true);
                                dk8Var2.z = ks2VarE;
                                if (ks2VarE == null) {
                                    str2 = ys2Var.D;
                                    if (str2 == null) {
                                        uriO2 = null;
                                    } else {
                                        uriO2 = eo7.O(str, str2);
                                    }
                                    ks2VarE2 = os2Var.e(uriO2, iK, false);
                                    dk8Var2.z = ks2VarE2;
                                    if (ks2VarE2 == null) {
                                        if (!(ys2Var instanceof vs2)) {
                                            z3 = z;
                                        } else if (!((vs2) ys2Var).I || (ns2VarD2.c == 0 && z)) {
                                            z3 = true;
                                        } else {
                                            z3 = false;
                                        }
                                        if (qs2Var == null) {
                                            AtomicInteger atomicInteger = qs2.j0;
                                        } else {
                                            if (uri.equals(qs2Var.J) || !qs2Var.e0) {
                                                z4 = z3 || j3 + j5 < j13;
                                            }
                                            if (z4 || !z2) {
                                                y81 y81Var = os2Var.a;
                                                w21Var = os2Var.b;
                                                ue2 ue2Var = os2Var.f[iK];
                                                List list4 = os2Var.i;
                                                int iM = os2Var.r.m();
                                                Object objP = os2Var.r.p();
                                                boolean z14 = os2Var.l;
                                                hq6 hq6Var = os2Var.d;
                                                if (uriO2 == null) {
                                                    k66Var2.getClass();
                                                    k66Var = k66Var2;
                                                    bArr = null;
                                                } else {
                                                    k66Var = k66Var2;
                                                    bArr = (byte[]) ((hj2) k66Var.x).get(uriO2);
                                                }
                                                if (uriO == null) {
                                                    bArr2 = null;
                                                } else {
                                                    bArr2 = (byte[]) ((hj2) k66Var.x).get(uriO);
                                                }
                                                g75 g75Var = os2Var.k;
                                                AtomicInteger atomicInteger2 = qs2.j0;
                                                map = Collections.EMPTY_MAP;
                                                Uri uriO3 = eo7.O(str, ys2Var.x);
                                                long j15 = ys2Var.F;
                                                long j16 = ys2Var.G;
                                                if (z2) {
                                                    i = 8;
                                                } else {
                                                    i = 0;
                                                }
                                                t78.o(uriO3, "The uri must be set.");
                                                f31 f31Var3 = new f31(uriO3, 0L, 1, null, map, j15, j16, null, i);
                                                if (bArr != null) {
                                                    z5 = true;
                                                } else {
                                                    z5 = false;
                                                }
                                                if (z5) {
                                                    String str4 = ys2Var.E;
                                                    str4.getClass();
                                                    bArrF = qs2.f(str4);
                                                } else {
                                                    bArrF = null;
                                                }
                                                if (bArr != null) {
                                                    bArrF.getClass();
                                                    a9Var = new a9(w21Var, bArr, bArrF);
                                                } else {
                                                    a9Var = w21Var;
                                                }
                                                xs2Var2 = ys2Var.y;
                                                if (xs2Var2 != null) {
                                                    if (bArr2 != null) {
                                                        z9 = true;
                                                    } else {
                                                        z9 = false;
                                                    }
                                                    if (z9) {
                                                        String str5 = ((ys2) xs2Var2).E;
                                                        str5.getClass();
                                                        bArrF2 = qs2.f(str5);
                                                    } else {
                                                        bArrF2 = null;
                                                    }
                                                    boolean z15 = z9;
                                                    Uri uriO4 = eo7.O(str, ((ys2) xs2Var2).x);
                                                    long j17 = ((ys2) xs2Var2).F;
                                                    long j18 = ((ys2) xs2Var2).G;
                                                    t78.o(uriO4, "The uri must be set.");
                                                    f31 f31Var4 = new f31(uriO4, 0L, 1, null, map, j17, j18, null, 0);
                                                    if (bArr2 != null) {
                                                        bArrF2.getClass();
                                                        a9Var2 = new a9(w21Var, bArr2, bArrF2);
                                                    } else {
                                                        a9Var2 = w21Var;
                                                    }
                                                    z6 = z15;
                                                    w21Var2 = a9Var2;
                                                    f31Var = f31Var4;
                                                } else {
                                                    f31Var = null;
                                                    w21Var2 = null;
                                                    z6 = false;
                                                }
                                                long j19 = j3 + j5;
                                                long j20 = j19 + ys2Var.z;
                                                i2 = at2Var.j + ys2Var.A;
                                                if (qs2Var != null) {
                                                    f31Var2 = qs2Var.N;
                                                    if (f31Var != f31Var2 || (f31Var != null && f31Var2 != null && f31Var.a.equals(f31Var2.a) && f31Var.f == f31Var2.f)) {
                                                        z7 = true;
                                                    } else {
                                                        z7 = false;
                                                    }
                                                    if (uri.equals(qs2Var.J) || !qs2Var.e0) {
                                                        z8 = false;
                                                    } else {
                                                        z8 = true;
                                                    }
                                                    sy2Var = qs2Var.V;
                                                    y05Var = qs2Var.W;
                                                    if (z7 || !z8 || qs2Var.g0 || qs2Var.I != i2) {
                                                        hbVar2 = null;
                                                    } else {
                                                        hbVar2 = qs2Var.Z;
                                                    }
                                                    hbVar = hbVar2;
                                                } else {
                                                    sy2Var = new sy2(null);
                                                    y05Var = new y05(10);
                                                    hbVar = null;
                                                }
                                                sy2 sy2Var2 = sy2Var;
                                                y05 y05Var2 = y05Var;
                                                long j21 = ns2VarD2.b;
                                                int i4 = ns2VarD2.c;
                                                boolean z16 = !z2;
                                                boolean z17 = ys2Var.H;
                                                sparseArray = (SparseArray) hq6Var.x;
                                                qb7Var = (qb7) sparseArray.get(i2);
                                                if (qb7Var == null) {
                                                    qb7Var = new qb7(9223372036854775806L);
                                                    sparseArray.put(i2, qb7Var);
                                                }
                                                dk8Var2 = dk8Var;
                                                dk8Var2.z = new qs2(y81Var, a9Var, f31Var3, ue2Var, z5, w21Var2, f31Var, z6, uri, list4, iM, objP, j19, j20, j21, i4, z16, i2, z17, z14, qb7Var, ys2Var.C, hbVar, sy2Var2, y05Var2, z4, z3, g75Var);
                                            }
                                        }
                                        if (z4) {
                                        }
                                        y81 y81Var2 = os2Var.a;
                                        w21Var = os2Var.b;
                                        ue2 ue2Var2 = os2Var.f[iK];
                                        List list5 = os2Var.i;
                                        int iM2 = os2Var.r.m();
                                        Object objP2 = os2Var.r.p();
                                        boolean z18 = os2Var.l;
                                        hq6 hq6Var2 = os2Var.d;
                                        if (uriO2 == null) {
                                            k66Var2.getClass();
                                            k66Var = k66Var2;
                                            bArr = null;
                                        } else {
                                            k66Var = k66Var2;
                                            bArr = (byte[]) ((hj2) k66Var.x).get(uriO2);
                                        }
                                        if (uriO == null) {
                                            bArr2 = null;
                                        } else {
                                            bArr2 = (byte[]) ((hj2) k66Var.x).get(uriO);
                                        }
                                        g75 g75Var2 = os2Var.k;
                                        AtomicInteger atomicInteger3 = qs2.j0;
                                        map = Collections.EMPTY_MAP;
                                        Uri uriO5 = eo7.O(str, ys2Var.x);
                                        long j110 = ys2Var.F;
                                        long j111 = ys2Var.G;
                                        if (z2) {
                                            i = 8;
                                        } else {
                                            i = 0;
                                        }
                                        t78.o(uriO5, "The uri must be set.");
                                        f31 f31Var5 = new f31(uriO5, 0L, 1, null, map, j110, j111, null, i);
                                        if (bArr != null) {
                                            z5 = true;
                                        } else {
                                            z5 = false;
                                        }
                                        if (z5) {
                                            String str6 = ys2Var.E;
                                            str6.getClass();
                                            bArrF = qs2.f(str6);
                                        } else {
                                            bArrF = null;
                                        }
                                        if (bArr != null) {
                                            bArrF.getClass();
                                            a9Var = new a9(w21Var, bArr, bArrF);
                                        } else {
                                            a9Var = w21Var;
                                        }
                                        xs2Var2 = ys2Var.y;
                                        if (xs2Var2 != null) {
                                            if (bArr2 != null) {
                                                z9 = true;
                                            } else {
                                                z9 = false;
                                            }
                                            if (z9) {
                                                String str7 = ((ys2) xs2Var2).E;
                                                str7.getClass();
                                                bArrF2 = qs2.f(str7);
                                            } else {
                                                bArrF2 = null;
                                            }
                                            boolean z19 = z9;
                                            Uri uriO6 = eo7.O(str, ((ys2) xs2Var2).x);
                                            long j112 = ((ys2) xs2Var2).F;
                                            long j113 = ((ys2) xs2Var2).G;
                                            t78.o(uriO6, "The uri must be set.");
                                            f31 f31Var6 = new f31(uriO6, 0L, 1, null, map, j112, j113, null, 0);
                                            if (bArr2 != null) {
                                                bArrF2.getClass();
                                                a9Var2 = new a9(w21Var, bArr2, bArrF2);
                                            } else {
                                                a9Var2 = w21Var;
                                            }
                                            z6 = z19;
                                            w21Var2 = a9Var2;
                                            f31Var = f31Var6;
                                        } else {
                                            f31Var = null;
                                            w21Var2 = null;
                                            z6 = false;
                                        }
                                        long j114 = j3 + j5;
                                        long j22 = j114 + ys2Var.z;
                                        i2 = at2Var.j + ys2Var.A;
                                        if (qs2Var != null) {
                                            f31Var2 = qs2Var.N;
                                            if (f31Var != f31Var2) {
                                                z7 = true;
                                            } else {
                                                z7 = true;
                                            }
                                            if (uri.equals(qs2Var.J)) {
                                                z8 = false;
                                            } else {
                                                z8 = false;
                                            }
                                            sy2Var = qs2Var.V;
                                            y05Var = qs2Var.W;
                                            if (z7) {
                                                hbVar2 = null;
                                            } else {
                                                hbVar2 = null;
                                            }
                                            hbVar = hbVar2;
                                        } else {
                                            sy2Var = new sy2(null);
                                            y05Var = new y05(10);
                                            hbVar = null;
                                        }
                                        sy2 sy2Var3 = sy2Var;
                                        y05 y05Var3 = y05Var;
                                        long j23 = ns2VarD2.b;
                                        int i5 = ns2VarD2.c;
                                        boolean z110 = !z2;
                                        boolean z111 = ys2Var.H;
                                        sparseArray = (SparseArray) hq6Var2.x;
                                        qb7Var = (qb7) sparseArray.get(i2);
                                        if (qb7Var == null) {
                                            qb7Var = new qb7(9223372036854775806L);
                                            sparseArray.put(i2, qb7Var);
                                        }
                                        dk8Var2 = dk8Var;
                                        dk8Var2.z = new qs2(y81Var2, a9Var, f31Var5, ue2Var2, z5, w21Var2, f31Var, z6, uri, list5, iM2, objP2, j114, j22, j23, i5, z110, i2, z111, z18, qb7Var, ys2Var.C, hbVar, sy2Var3, y05Var3, z4, z3, g75Var2);
                                    }
                                }
                            } else if (!at2Var.o) {
                                dk8Var2.A = uri;
                                os2Var.p = uri;
                            } else if (!z12 || e33Var.isEmpty()) {
                                dk8Var2.y = true;
                            } else {
                                ns2VarD2 = new ns2((ys2) sn2.m(e33Var), (j4 + ((long) e33Var.size())) - 1, -1);
                                z2 = ns2VarD2.d;
                                ys2Var = ns2VarD2.a;
                                os2Var.p = null;
                                SystemClock.elapsedRealtime();
                                xs2Var = ys2Var.y;
                                j5 = ys2Var.B;
                                if (xs2Var != null) {
                                    uriO = null;
                                } else {
                                    uriO = null;
                                }
                                ks2VarE = os2Var.e(uriO, iK, true);
                                dk8Var2.z = ks2VarE;
                                if (ks2VarE == null) {
                                    str2 = ys2Var.D;
                                    if (str2 == null) {
                                        uriO2 = null;
                                    } else {
                                        uriO2 = eo7.O(str, str2);
                                    }
                                    ks2VarE2 = os2Var.e(uriO2, iK, false);
                                    dk8Var2.z = ks2VarE2;
                                    if (ks2VarE2 == null) {
                                        if (!(ys2Var instanceof vs2)) {
                                            z3 = z;
                                        } else if (((vs2) ys2Var).I) {
                                            z3 = true;
                                        } else {
                                            z3 = true;
                                        }
                                        if (qs2Var == null) {
                                            AtomicInteger atomicInteger4 = qs2.j0;
                                        } else {
                                            if (uri.equals(qs2Var.J)) {
                                                if (z3) {
                                                }
                                            } else if (z3) {
                                            }
                                            if (z4) {
                                            }
                                            y81 y81Var3 = os2Var.a;
                                            w21Var = os2Var.b;
                                            ue2 ue2Var3 = os2Var.f[iK];
                                            List list6 = os2Var.i;
                                            int iM3 = os2Var.r.m();
                                            Object objP3 = os2Var.r.p();
                                            boolean z112 = os2Var.l;
                                            hq6 hq6Var3 = os2Var.d;
                                            if (uriO2 == null) {
                                                k66Var2.getClass();
                                                k66Var = k66Var2;
                                                bArr = null;
                                            } else {
                                                k66Var = k66Var2;
                                                bArr = (byte[]) ((hj2) k66Var.x).get(uriO2);
                                            }
                                            if (uriO == null) {
                                                bArr2 = null;
                                            } else {
                                                bArr2 = (byte[]) ((hj2) k66Var.x).get(uriO);
                                            }
                                            g75 g75Var3 = os2Var.k;
                                            AtomicInteger atomicInteger5 = qs2.j0;
                                            map = Collections.EMPTY_MAP;
                                            Uri uriO7 = eo7.O(str, ys2Var.x);
                                            long j115 = ys2Var.F;
                                            long j116 = ys2Var.G;
                                            if (z2) {
                                                i = 8;
                                            } else {
                                                i = 0;
                                            }
                                            t78.o(uriO7, "The uri must be set.");
                                            f31 f31Var7 = new f31(uriO7, 0L, 1, null, map, j115, j116, null, i);
                                            if (bArr != null) {
                                                z5 = true;
                                            } else {
                                                z5 = false;
                                            }
                                            if (z5) {
                                                String str8 = ys2Var.E;
                                                str8.getClass();
                                                bArrF = qs2.f(str8);
                                            } else {
                                                bArrF = null;
                                            }
                                            if (bArr != null) {
                                                bArrF.getClass();
                                                a9Var = new a9(w21Var, bArr, bArrF);
                                            } else {
                                                a9Var = w21Var;
                                            }
                                            xs2Var2 = ys2Var.y;
                                            if (xs2Var2 != null) {
                                                if (bArr2 != null) {
                                                    z9 = true;
                                                } else {
                                                    z9 = false;
                                                }
                                                if (z9) {
                                                    String str9 = ((ys2) xs2Var2).E;
                                                    str9.getClass();
                                                    bArrF2 = qs2.f(str9);
                                                } else {
                                                    bArrF2 = null;
                                                }
                                                boolean z113 = z9;
                                                Uri uriO8 = eo7.O(str, ((ys2) xs2Var2).x);
                                                long j117 = ((ys2) xs2Var2).F;
                                                long j118 = ((ys2) xs2Var2).G;
                                                t78.o(uriO8, "The uri must be set.");
                                                f31 f31Var8 = new f31(uriO8, 0L, 1, null, map, j117, j118, null, 0);
                                                if (bArr2 != null) {
                                                    bArrF2.getClass();
                                                    a9Var2 = new a9(w21Var, bArr2, bArrF2);
                                                } else {
                                                    a9Var2 = w21Var;
                                                }
                                                z6 = z113;
                                                w21Var2 = a9Var2;
                                                f31Var = f31Var8;
                                            } else {
                                                f31Var = null;
                                                w21Var2 = null;
                                                z6 = false;
                                            }
                                            long j119 = j3 + j5;
                                            long j24 = j119 + ys2Var.z;
                                            i2 = at2Var.j + ys2Var.A;
                                            if (qs2Var != null) {
                                                f31Var2 = qs2Var.N;
                                                if (f31Var != f31Var2) {
                                                    z7 = true;
                                                } else {
                                                    z7 = true;
                                                }
                                                if (uri.equals(qs2Var.J)) {
                                                    z8 = false;
                                                } else {
                                                    z8 = false;
                                                }
                                                sy2Var = qs2Var.V;
                                                y05Var = qs2Var.W;
                                                if (z7) {
                                                    hbVar2 = null;
                                                } else {
                                                    hbVar2 = null;
                                                }
                                                hbVar = hbVar2;
                                            } else {
                                                sy2Var = new sy2(null);
                                                y05Var = new y05(10);
                                                hbVar = null;
                                            }
                                            sy2 sy2Var4 = sy2Var;
                                            y05 y05Var4 = y05Var;
                                            long j25 = ns2VarD2.b;
                                            int i6 = ns2VarD2.c;
                                            boolean z114 = !z2;
                                            boolean z115 = ys2Var.H;
                                            sparseArray = (SparseArray) hq6Var3.x;
                                            qb7Var = (qb7) sparseArray.get(i2);
                                            if (qb7Var == null) {
                                                qb7Var = new qb7(9223372036854775806L);
                                                sparseArray.put(i2, qb7Var);
                                            }
                                            dk8Var2 = dk8Var;
                                            dk8Var2.z = new qs2(y81Var3, a9Var, f31Var7, ue2Var3, z5, w21Var2, f31Var, z6, uri, list6, iM3, objP3, j119, j24, j25, i6, z114, i2, z115, z112, qb7Var, ys2Var.C, hbVar, sy2Var4, y05Var4, z4, z3, g75Var3);
                                        }
                                        if (z4) {
                                        }
                                        y81 y81Var4 = os2Var.a;
                                        w21Var = os2Var.b;
                                        ue2 ue2Var4 = os2Var.f[iK];
                                        List list7 = os2Var.i;
                                        int iM4 = os2Var.r.m();
                                        Object objP4 = os2Var.r.p();
                                        boolean z116 = os2Var.l;
                                        hq6 hq6Var4 = os2Var.d;
                                        if (uriO2 == null) {
                                            k66Var2.getClass();
                                            k66Var = k66Var2;
                                            bArr = null;
                                        } else {
                                            k66Var = k66Var2;
                                            bArr = (byte[]) ((hj2) k66Var.x).get(uriO2);
                                        }
                                        if (uriO == null) {
                                            bArr2 = null;
                                        } else {
                                            bArr2 = (byte[]) ((hj2) k66Var.x).get(uriO);
                                        }
                                        g75 g75Var4 = os2Var.k;
                                        AtomicInteger atomicInteger6 = qs2.j0;
                                        map = Collections.EMPTY_MAP;
                                        Uri uriO9 = eo7.O(str, ys2Var.x);
                                        long j1110 = ys2Var.F;
                                        long j1111 = ys2Var.G;
                                        if (z2) {
                                            i = 8;
                                        } else {
                                            i = 0;
                                        }
                                        t78.o(uriO9, "The uri must be set.");
                                        f31 f31Var9 = new f31(uriO9, 0L, 1, null, map, j1110, j1111, null, i);
                                        if (bArr != null) {
                                            z5 = true;
                                        } else {
                                            z5 = false;
                                        }
                                        if (z5) {
                                            String str10 = ys2Var.E;
                                            str10.getClass();
                                            bArrF = qs2.f(str10);
                                        } else {
                                            bArrF = null;
                                        }
                                        if (bArr != null) {
                                            bArrF.getClass();
                                            a9Var = new a9(w21Var, bArr, bArrF);
                                        } else {
                                            a9Var = w21Var;
                                        }
                                        xs2Var2 = ys2Var.y;
                                        if (xs2Var2 != null) {
                                            if (bArr2 != null) {
                                                z9 = true;
                                            } else {
                                                z9 = false;
                                            }
                                            if (z9) {
                                                String str11 = ((ys2) xs2Var2).E;
                                                str11.getClass();
                                                bArrF2 = qs2.f(str11);
                                            } else {
                                                bArrF2 = null;
                                            }
                                            boolean z117 = z9;
                                            Uri uriO10 = eo7.O(str, ((ys2) xs2Var2).x);
                                            long j1112 = ((ys2) xs2Var2).F;
                                            long j1113 = ((ys2) xs2Var2).G;
                                            t78.o(uriO10, "The uri must be set.");
                                            f31 f31Var10 = new f31(uriO10, 0L, 1, null, map, j1112, j1113, null, 0);
                                            if (bArr2 != null) {
                                                bArrF2.getClass();
                                                a9Var2 = new a9(w21Var, bArr2, bArrF2);
                                            } else {
                                                a9Var2 = w21Var;
                                            }
                                            z6 = z117;
                                            w21Var2 = a9Var2;
                                            f31Var = f31Var10;
                                        } else {
                                            f31Var = null;
                                            w21Var2 = null;
                                            z6 = false;
                                        }
                                        long j1114 = j3 + j5;
                                        long j26 = j1114 + ys2Var.z;
                                        i2 = at2Var.j + ys2Var.A;
                                        if (qs2Var != null) {
                                            f31Var2 = qs2Var.N;
                                            if (f31Var != f31Var2) {
                                                z7 = true;
                                            } else {
                                                z7 = true;
                                            }
                                            if (uri.equals(qs2Var.J)) {
                                                z8 = false;
                                            } else {
                                                z8 = false;
                                            }
                                            sy2Var = qs2Var.V;
                                            y05Var = qs2Var.W;
                                            if (z7) {
                                                hbVar2 = null;
                                            } else {
                                                hbVar2 = null;
                                            }
                                            hbVar = hbVar2;
                                        } else {
                                            sy2Var = new sy2(null);
                                            y05Var = new y05(10);
                                            hbVar = null;
                                        }
                                        sy2 sy2Var5 = sy2Var;
                                        y05 y05Var5 = y05Var;
                                        long j27 = ns2VarD2.b;
                                        int i7 = ns2VarD2.c;
                                        boolean z118 = !z2;
                                        boolean z119 = ys2Var.H;
                                        sparseArray = (SparseArray) hq6Var4.x;
                                        qb7Var = (qb7) sparseArray.get(i2);
                                        if (qb7Var == null) {
                                            qb7Var = new qb7(9223372036854775806L);
                                            sparseArray.put(i2, qb7Var);
                                        }
                                        dk8Var2 = dk8Var;
                                        dk8Var2.z = new qs2(y81Var4, a9Var, f31Var9, ue2Var4, z5, w21Var2, f31Var, z6, uri, list7, iM4, objP4, j1114, j26, j27, i7, z118, i2, z119, z116, qb7Var, ys2Var.C, hbVar, sy2Var5, y05Var5, z4, z3, g75Var4);
                                    }
                                }
                            }
                        }
                    } else {
                        j3 = j12;
                    }
                    at2Var = at2VarA;
                    uri = uri2;
                    str = ((ft2) at2Var).a;
                    z = ((ft2) at2Var).c;
                    j4 = at2Var.k;
                    e33 e33Var2 = at2Var.r;
                    if (iK != i3) {
                        a91Var = (a91) b91Var.A.get(uriArr[i3]);
                        if (a91Var != null) {
                            a91Var.H = false;
                        }
                    }
                    if (jLongValue < j4) {
                        os2Var.n = new pz();
                    } else {
                        ns2VarD2 = os2.d(at2Var, jLongValue, iIntValue);
                        if (ns2VarD2 != null) {
                            z2 = ns2VarD2.d;
                            ys2Var = ns2VarD2.a;
                            os2Var.p = null;
                            SystemClock.elapsedRealtime();
                            xs2Var = ys2Var.y;
                            j5 = ys2Var.B;
                            if (xs2Var != null) {
                                uriO = null;
                            } else {
                                uriO = null;
                            }
                            ks2VarE = os2Var.e(uriO, iK, true);
                            dk8Var2.z = ks2VarE;
                            if (ks2VarE == null) {
                                str2 = ys2Var.D;
                                if (str2 == null) {
                                    uriO2 = null;
                                } else {
                                    uriO2 = eo7.O(str, str2);
                                }
                                ks2VarE2 = os2Var.e(uriO2, iK, false);
                                dk8Var2.z = ks2VarE2;
                                if (ks2VarE2 == null) {
                                    if (!(ys2Var instanceof vs2)) {
                                        z3 = z;
                                    } else if (((vs2) ys2Var).I) {
                                        z3 = true;
                                    } else {
                                        z3 = true;
                                    }
                                    if (qs2Var == null) {
                                        AtomicInteger atomicInteger7 = qs2.j0;
                                    } else {
                                        if (uri.equals(qs2Var.J)) {
                                            if (z3) {
                                            }
                                        } else if (z3) {
                                        }
                                        if (z4) {
                                        }
                                        y81 y81Var5 = os2Var.a;
                                        w21Var = os2Var.b;
                                        ue2 ue2Var5 = os2Var.f[iK];
                                        List list8 = os2Var.i;
                                        int iM5 = os2Var.r.m();
                                        Object objP5 = os2Var.r.p();
                                        boolean z1110 = os2Var.l;
                                        hq6 hq6Var5 = os2Var.d;
                                        if (uriO2 == null) {
                                            k66Var2.getClass();
                                            k66Var = k66Var2;
                                            bArr = null;
                                        } else {
                                            k66Var = k66Var2;
                                            bArr = (byte[]) ((hj2) k66Var.x).get(uriO2);
                                        }
                                        if (uriO == null) {
                                            bArr2 = null;
                                        } else {
                                            bArr2 = (byte[]) ((hj2) k66Var.x).get(uriO);
                                        }
                                        g75 g75Var5 = os2Var.k;
                                        AtomicInteger atomicInteger8 = qs2.j0;
                                        map = Collections.EMPTY_MAP;
                                        Uri uriO11 = eo7.O(str, ys2Var.x);
                                        long j1115 = ys2Var.F;
                                        long j1116 = ys2Var.G;
                                        if (z2) {
                                            i = 8;
                                        } else {
                                            i = 0;
                                        }
                                        t78.o(uriO11, "The uri must be set.");
                                        f31 f31Var11 = new f31(uriO11, 0L, 1, null, map, j1115, j1116, null, i);
                                        if (bArr != null) {
                                            z5 = true;
                                        } else {
                                            z5 = false;
                                        }
                                        if (z5) {
                                            String str12 = ys2Var.E;
                                            str12.getClass();
                                            bArrF = qs2.f(str12);
                                        } else {
                                            bArrF = null;
                                        }
                                        if (bArr != null) {
                                            bArrF.getClass();
                                            a9Var = new a9(w21Var, bArr, bArrF);
                                        } else {
                                            a9Var = w21Var;
                                        }
                                        xs2Var2 = ys2Var.y;
                                        if (xs2Var2 != null) {
                                            if (bArr2 != null) {
                                                z9 = true;
                                            } else {
                                                z9 = false;
                                            }
                                            if (z9) {
                                                String str13 = ((ys2) xs2Var2).E;
                                                str13.getClass();
                                                bArrF2 = qs2.f(str13);
                                            } else {
                                                bArrF2 = null;
                                            }
                                            boolean z1111 = z9;
                                            Uri uriO12 = eo7.O(str, ((ys2) xs2Var2).x);
                                            long j1117 = ((ys2) xs2Var2).F;
                                            long j1118 = ((ys2) xs2Var2).G;
                                            t78.o(uriO12, "The uri must be set.");
                                            f31 f31Var12 = new f31(uriO12, 0L, 1, null, map, j1117, j1118, null, 0);
                                            if (bArr2 != null) {
                                                bArrF2.getClass();
                                                a9Var2 = new a9(w21Var, bArr2, bArrF2);
                                            } else {
                                                a9Var2 = w21Var;
                                            }
                                            z6 = z1111;
                                            w21Var2 = a9Var2;
                                            f31Var = f31Var12;
                                        } else {
                                            f31Var = null;
                                            w21Var2 = null;
                                            z6 = false;
                                        }
                                        long j1119 = j3 + j5;
                                        long j28 = j1119 + ys2Var.z;
                                        i2 = at2Var.j + ys2Var.A;
                                        if (qs2Var != null) {
                                            f31Var2 = qs2Var.N;
                                            if (f31Var != f31Var2) {
                                                z7 = true;
                                            } else {
                                                z7 = true;
                                            }
                                            if (uri.equals(qs2Var.J)) {
                                                z8 = false;
                                            } else {
                                                z8 = false;
                                            }
                                            sy2Var = qs2Var.V;
                                            y05Var = qs2Var.W;
                                            if (z7) {
                                                hbVar2 = null;
                                            } else {
                                                hbVar2 = null;
                                            }
                                            hbVar = hbVar2;
                                        } else {
                                            sy2Var = new sy2(null);
                                            y05Var = new y05(10);
                                            hbVar = null;
                                        }
                                        sy2 sy2Var6 = sy2Var;
                                        y05 y05Var6 = y05Var;
                                        long j29 = ns2VarD2.b;
                                        int i8 = ns2VarD2.c;
                                        boolean z1112 = !z2;
                                        boolean z1113 = ys2Var.H;
                                        sparseArray = (SparseArray) hq6Var5.x;
                                        qb7Var = (qb7) sparseArray.get(i2);
                                        if (qb7Var == null) {
                                            qb7Var = new qb7(9223372036854775806L);
                                            sparseArray.put(i2, qb7Var);
                                        }
                                        dk8Var2 = dk8Var;
                                        dk8Var2.z = new qs2(y81Var5, a9Var, f31Var11, ue2Var5, z5, w21Var2, f31Var, z6, uri, list8, iM5, objP5, j1119, j28, j29, i8, z1112, i2, z1113, z1110, qb7Var, ys2Var.C, hbVar, sy2Var6, y05Var6, z4, z3, g75Var5);
                                    }
                                    if (z4) {
                                    }
                                    y81 y81Var6 = os2Var.a;
                                    w21Var = os2Var.b;
                                    ue2 ue2Var6 = os2Var.f[iK];
                                    List list9 = os2Var.i;
                                    int iM6 = os2Var.r.m();
                                    Object objP6 = os2Var.r.p();
                                    boolean z1114 = os2Var.l;
                                    hq6 hq6Var6 = os2Var.d;
                                    if (uriO2 == null) {
                                        k66Var2.getClass();
                                        k66Var = k66Var2;
                                        bArr = null;
                                    } else {
                                        k66Var = k66Var2;
                                        bArr = (byte[]) ((hj2) k66Var.x).get(uriO2);
                                    }
                                    if (uriO == null) {
                                        bArr2 = null;
                                    } else {
                                        bArr2 = (byte[]) ((hj2) k66Var.x).get(uriO);
                                    }
                                    g75 g75Var6 = os2Var.k;
                                    AtomicInteger atomicInteger9 = qs2.j0;
                                    map = Collections.EMPTY_MAP;
                                    Uri uriO13 = eo7.O(str, ys2Var.x);
                                    long j11110 = ys2Var.F;
                                    long j11111 = ys2Var.G;
                                    if (z2) {
                                        i = 8;
                                    } else {
                                        i = 0;
                                    }
                                    t78.o(uriO13, "The uri must be set.");
                                    f31 f31Var13 = new f31(uriO13, 0L, 1, null, map, j11110, j11111, null, i);
                                    if (bArr != null) {
                                        z5 = true;
                                    } else {
                                        z5 = false;
                                    }
                                    if (z5) {
                                        String str14 = ys2Var.E;
                                        str14.getClass();
                                        bArrF = qs2.f(str14);
                                    } else {
                                        bArrF = null;
                                    }
                                    if (bArr != null) {
                                        bArrF.getClass();
                                        a9Var = new a9(w21Var, bArr, bArrF);
                                    } else {
                                        a9Var = w21Var;
                                    }
                                    xs2Var2 = ys2Var.y;
                                    if (xs2Var2 != null) {
                                        if (bArr2 != null) {
                                            z9 = true;
                                        } else {
                                            z9 = false;
                                        }
                                        if (z9) {
                                            String str15 = ((ys2) xs2Var2).E;
                                            str15.getClass();
                                            bArrF2 = qs2.f(str15);
                                        } else {
                                            bArrF2 = null;
                                        }
                                        boolean z1115 = z9;
                                        Uri uriO14 = eo7.O(str, ((ys2) xs2Var2).x);
                                        long j11112 = ((ys2) xs2Var2).F;
                                        long j11113 = ((ys2) xs2Var2).G;
                                        t78.o(uriO14, "The uri must be set.");
                                        f31 f31Var14 = new f31(uriO14, 0L, 1, null, map, j11112, j11113, null, 0);
                                        if (bArr2 != null) {
                                            bArrF2.getClass();
                                            a9Var2 = new a9(w21Var, bArr2, bArrF2);
                                        } else {
                                            a9Var2 = w21Var;
                                        }
                                        z6 = z1115;
                                        w21Var2 = a9Var2;
                                        f31Var = f31Var14;
                                    } else {
                                        f31Var = null;
                                        w21Var2 = null;
                                        z6 = false;
                                    }
                                    long j11114 = j3 + j5;
                                    long j210 = j11114 + ys2Var.z;
                                    i2 = at2Var.j + ys2Var.A;
                                    if (qs2Var != null) {
                                        f31Var2 = qs2Var.N;
                                        if (f31Var != f31Var2) {
                                            z7 = true;
                                        } else {
                                            z7 = true;
                                        }
                                        if (uri.equals(qs2Var.J)) {
                                            z8 = false;
                                        } else {
                                            z8 = false;
                                        }
                                        sy2Var = qs2Var.V;
                                        y05Var = qs2Var.W;
                                        if (z7) {
                                            hbVar2 = null;
                                        } else {
                                            hbVar2 = null;
                                        }
                                        hbVar = hbVar2;
                                    } else {
                                        sy2Var = new sy2(null);
                                        y05Var = new y05(10);
                                        hbVar = null;
                                    }
                                    sy2 sy2Var7 = sy2Var;
                                    y05 y05Var7 = y05Var;
                                    long j211 = ns2VarD2.b;
                                    int i9 = ns2VarD2.c;
                                    boolean z1116 = !z2;
                                    boolean z1117 = ys2Var.H;
                                    sparseArray = (SparseArray) hq6Var6.x;
                                    qb7Var = (qb7) sparseArray.get(i2);
                                    if (qb7Var == null) {
                                        qb7Var = new qb7(9223372036854775806L);
                                        sparseArray.put(i2, qb7Var);
                                    }
                                    dk8Var2 = dk8Var;
                                    dk8Var2.z = new qs2(y81Var6, a9Var, f31Var13, ue2Var6, z5, w21Var2, f31Var, z6, uri, list9, iM6, objP6, j11114, j210, j211, i9, z1116, i2, z1117, z1114, qb7Var, ys2Var.C, hbVar, sy2Var7, y05Var7, z4, z3, g75Var6);
                                }
                            }
                        } else if (!at2Var.o) {
                            dk8Var2.A = uri;
                            os2Var.p = uri;
                        } else {
                            if (z12) {
                            }
                            dk8Var2.y = true;
                        }
                    }
                } else {
                    dk8 dk8Var5 = dk8Var;
                    dk8Var5.A = uri2;
                    os2Var.p = uri2;
                    dk8Var2 = dk8Var5;
                }
                boolean z20 = dk8Var2.y;
                og0 og0Var = (og0) dk8Var2.z;
                Uri uri4 = (Uri) dk8Var2.A;
                if (z20) {
                    this.n0 = -9223372036854775807L;
                    this.q0 = true;
                    return true;
                }
                if (og0Var == null) {
                    if (uri4 == null) {
                        return false;
                    }
                    ((a91) ((rs2) this.z.y).y.A.get(uri4)).c(true);
                    return false;
                }
                if (og0Var instanceof qs2) {
                    qs2 qs2Var3 = (qs2) og0Var;
                    ArrayList arrayList = this.K;
                    if (!arrayList.isEmpty()) {
                        if (!C().h()) {
                            B(arrayList.size() - 1);
                        }
                        if (qs2Var3.K && qs2Var3.i0) {
                            for (int size = arrayList.size() - 1; size >= 0; size--) {
                                long j30 = ((og0) ((qs2) arrayList.get(size))).D;
                                long j31 = ((og0) qs2Var3).D;
                                if (j30 < j31) {
                                    break;
                                }
                                if (j30 == j31 && l(size)) {
                                    B(size);
                                    qs2Var3.i0 = false;
                                    break;
                                }
                            }
                        }
                    }
                    this.u0 = qs2Var3;
                    this.c0 = ((og0) qs2Var3).A;
                    this.n0 = -9223372036854775807L;
                    arrayList.add(qs2Var3);
                    b33 b33VarJ = e33.j();
                    for (pt2 pt2Var3 : this.S) {
                        b33VarJ.c(Integer.valueOf(pt2Var3.q + pt2Var3.p));
                    }
                    g06 g06VarG = b33VarJ.g();
                    qs2Var3.a0 = this;
                    qs2Var3.f0 = g06VarG;
                    for (pt2 pt2Var4 : this.S) {
                        pt2Var4.getClass();
                        pt2Var4.C = qs2Var3.H;
                        if (qs2Var3.i0) {
                            pt2Var4.G = true;
                        }
                    }
                }
                this.R = og0Var;
                t58Var.Q(og0Var, this, this.F.t(og0Var.z));
                return true;
            }
        }
        return false;
    }

    public final long s() {
        if (this.q0) {
            return Long.MIN_VALUE;
        }
        if (E()) {
            return this.n0;
        }
        long jMax = this.m0;
        qs2 qs2VarC = C();
        if (!qs2VarC.e0) {
            ArrayList arrayList = this.K;
            qs2VarC = arrayList.size() > 1 ? (qs2) bv0.d(2, arrayList) : null;
        }
        if (qs2VarC != null) {
            jMax = Math.max(jMax, ((og0) qs2VarC).E);
        }
        if (this.Z) {
            for (pt2 pt2Var : this.S) {
                jMax = Math.max(jMax, pt2Var.q());
            }
        }
        return jMax;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15, types: [pt2[]] */
    /* JADX WARN: Type inference failed for: r1v1, types: [pt2[]] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [pd7] */
    /* JADX WARN: Type inference failed for: r5v4, types: [pt2, rc6] */
    /* JADX WARN: Type inference failed for: r5v6, types: [ii1] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    public final pd7 u(int i, int i2) {
        Integer numValueOf = Integer.valueOf(i2);
        Set set = v0;
        boolean zContains = set.contains(numValueOf);
        HashSet hashSet = this.U;
        SparseIntArray sparseIntArray = this.V;
        ?? pt2Var = 0;
        pt2Var = 0;
        if (zContains) {
            t78.g(set.contains(Integer.valueOf(i2)));
            int i3 = sparseIntArray.get(i2, -1);
            if (i3 != -1) {
                if (hashSet.add(Integer.valueOf(i2))) {
                    this.T[i3] = i;
                }
                pt2Var = this.T[i3] == i ? this.S[i3] : y(i, i2);
            }
        } else {
            int i4 = 0;
            while (true) {
                ?? r1 = this.S;
                if (i4 >= r1.length) {
                    break;
                }
                if (this.T[i4] == i) {
                    pt2Var = r1[i4];
                    break;
                }
                i4++;
            }
        }
        if (pt2Var == 0) {
            if (this.r0) {
                return y(i, i2);
            }
            int length = this.S.length;
            boolean z = i2 == 1 || i2 == 2;
            pt2Var = new pt2(this.B, this.D, this.E, this.Q);
            pt2Var.t = this.m0;
            if (z) {
                pt2Var.I = this.t0;
                pt2Var.z = true;
            }
            long j = this.s0;
            if (pt2Var.F != j) {
                pt2Var.F = j;
                pt2Var.z = true;
            }
            qs2 qs2Var = this.u0;
            if (qs2Var != null) {
                pt2Var.C = qs2Var.H;
            }
            pt2Var.f = this;
            int i5 = length + 1;
            int[] iArrCopyOf = Arrays.copyOf(this.T, i5);
            this.T = iArrCopyOf;
            iArrCopyOf[length] = i;
            pt2[] pt2VarArr = this.S;
            String str = sq7.a;
            ?? CopyOf = Arrays.copyOf(pt2VarArr, pt2VarArr.length + 1);
            CopyOf[pt2VarArr.length] = pt2Var;
            this.S = (pt2[]) CopyOf;
            boolean[] zArrCopyOf = Arrays.copyOf(this.l0, i5);
            this.l0 = zArrCopyOf;
            zArrCopyOf[length] = z;
            this.j0 |= z;
            hashSet.add(Integer.valueOf(i2));
            sparseIntArray.append(i2, length);
            if (D(i2) > D(this.X)) {
                this.Y = length;
                this.X = i2;
            }
            this.k0 = Arrays.copyOf(this.k0, i5);
        }
        if (i2 != 5) {
            return pt2Var;
        }
        if (this.W == null) {
            this.W = new ot2(pt2Var, this.I);
        }
        return this.W;
    }

    public final x53 w(iu3 iu3Var, long j, long j2, IOException iOException, int i) {
        boolean zN;
        x53 x53Var;
        int i2;
        og0 og0Var = (og0) iu3Var;
        boolean z = og0Var instanceof qs2;
        if (z && !((qs2) og0Var).h() && (iOException instanceof av2) && ((i2 = ((av2) iOException).z) == 410 || i2 == 404)) {
            return t58.B;
        }
        long j3 = og0Var.F.y;
        f31 f31Var = og0Var.y;
        h07 h07Var = og0Var.F;
        au3 au3Var = new au3(f31Var, h07Var.z, h07Var.A, j, j2, j3);
        sq7.c0(og0Var.D);
        sq7.c0(og0Var.E);
        sw swVar = new sw(i, 12, iOException);
        os2 os2Var = this.A;
        x53 x53VarP = this.F.p(q58.A(os2Var.r), swVar);
        if (x53VarP == null || x53VarP.x != 2) {
            zN = false;
        } else {
            long j4 = x53VarP.y;
            jy1 jy1Var = os2Var.r;
            zN = jy1Var.n(jy1Var.s(os2Var.h.a(og0Var.A)), j4);
        }
        if (zN) {
            if (z && j3 == 0) {
                ArrayList arrayList = this.K;
                t78.s(((qs2) arrayList.remove(arrayList.size() - 1)) == og0Var);
                if (arrayList.isEmpty()) {
                    this.n0 = this.m0;
                } else {
                    ((qs2) sn2.m(arrayList)).g0 = true;
                }
            }
            x53Var = t58.C;
        } else {
            long jU = wo4.u(swVar);
            x53Var = jU != -9223372036854775807L ? new x53(0, jU, false) : t58.D;
        }
        x53 x53Var2 = x53Var;
        boolean zA = x53Var2.a();
        this.H.J(au3Var, og0Var.z, this.y, og0Var.A, og0Var.B, og0Var.C, og0Var.D, og0Var.E, iOException, !zA);
        if (!zA) {
            this.R = null;
        }
        if (zN) {
            if (!this.a0) {
                gv3 gv3Var = new gv3();
                gv3Var.a = this.m0;
                r(new hv3(gv3Var));
                return x53Var2;
            }
            this.z.h(this);
        }
        return x53Var2;
    }

    public final void x(long j) {
        t58 t58Var = this.G;
        if (t58Var.I() || E()) {
            return;
        }
        boolean zM = t58Var.M();
        os2 os2Var = this.A;
        List list = this.L;
        if (zM) {
            this.R.getClass();
            if (os2Var.n != null ? false : os2Var.r.f(j, this.R, list)) {
                t58Var.u();
                return;
            }
            return;
        }
        int size = list.size();
        while (size > 0 && os2Var.b((qs2) list.get(size - 1)) == 2) {
            size--;
        }
        if (size < list.size()) {
            B(size);
        }
        int size2 = (os2Var.n != null || os2Var.r.length() < 2) ? list.size() : os2Var.r.j(j, list);
        if (size2 < this.K.size()) {
            B(size2);
        }
    }

    public final nd7 z(md7[] md7VarArr) {
        for (int i = 0; i < md7VarArr.length; i++) {
            md7 md7Var = md7VarArr[i];
            ue2[] ue2VarArr = new ue2[md7Var.a];
            for (int i2 = 0; i2 < md7Var.a; i2++) {
                ue2 ue2Var = md7Var.d[i2];
                int iF = this.D.f(ue2Var);
                te2 te2VarA = ue2Var.a();
                te2VarA.N = iF;
                ue2VarArr[i2] = new ue2(te2VarA);
            }
            md7VarArr[i] = new md7(md7Var.b, ue2VarArr);
        }
        return new nd7(md7VarArr);
    }

    public final void v(zh6 zh6Var) {
    }
}
