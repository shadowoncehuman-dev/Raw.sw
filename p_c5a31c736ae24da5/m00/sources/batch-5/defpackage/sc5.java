package defpackage;

import android.net.Uri;
import android.os.Handler;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class sc5 implements k64, c12, gu3, lu3, qc6 {
    public static final Map o0;
    public static final ue2 p0;
    public final wo4 A;
    public final qi2 B;
    public final wm1 C;
    public final vc5 D;
    public final r9 E;
    public final String F;
    public final long G;
    public final ue2 H;
    public final long I;
    public final t58 J;
    public final t58 K;
    public final fp0 L;
    public final lc5 M;
    public final lc5 N;
    public final Handler O;
    public j64 P;
    public oy2 Q;
    public oc5[] R;
    public rc6[] S;
    public rc5[] T;
    public boolean U;
    public boolean V;
    public boolean W;
    public boolean X;
    public r57 Y;
    public zh6 Z;
    public long a0;
    public boolean b0;
    public int c0;
    public boolean d0;
    public boolean e0;
    public boolean f0;
    public int g0;
    public boolean h0;
    public long i0;
    public long j0;
    public boolean k0;
    public int l0;
    public boolean m0;
    public boolean n0;
    public final Uri x;
    public final w21 y;
    public final an1 z;

    static {
        HashMap map = new HashMap();
        map.put("Icy-MetaData", "1");
        o0 = Collections.unmodifiableMap(map);
        te2 te2Var = new te2();
        te2Var.a = "icy";
        te2Var.m = je4.p("application/x-icy");
        p0 = new ue2(te2Var);
    }

    public sc5(Uri uri, w21 w21Var, t58 t58Var, an1 an1Var, wm1 wm1Var, wo4 wo4Var, qi2 qi2Var, vc5 vc5Var, r9 r9Var, String str, int i, ue2 ue2Var, long j, r06 r06Var) {
        this.x = uri;
        this.y = w21Var;
        this.z = an1Var;
        this.C = wm1Var;
        this.A = wo4Var;
        this.B = qi2Var;
        this.D = vc5Var;
        this.E = r9Var;
        this.F = str;
        this.G = i;
        this.H = ue2Var;
        this.J = r06Var != null ? new t58(2, r06Var) : new t58("ProgressiveMediaPeriod", 2);
        this.K = t58Var;
        this.I = j;
        this.L = new fp0();
        this.M = new lc5(this, 1);
        this.N = new lc5(this, 2);
        this.O = sq7.p(null);
        this.T = new rc5[0];
        this.S = new rc6[0];
        this.R = new oc5[0];
        this.j0 = -9223372036854775807L;
        this.c0 = 1;
    }

    public final void A() {
        long j = this.I;
        if (this.n0 || this.V || !this.U || this.Z == null) {
            return;
        }
        for (rc6 rc6Var : this.S) {
            if (rc6Var.w() == null) {
                return;
            }
        }
        fp0 fp0Var = this.L;
        synchronized (fp0Var) {
            fp0Var.b = false;
        }
        int length = this.S.length;
        md7[] md7VarArr = new md7[length];
        boolean[] zArr = new boolean[length];
        for (int i = 0; i < length; i++) {
            ue2 ue2VarW = this.S[i].w();
            ue2VarW.getClass();
            String str = ue2VarW.n;
            boolean zK = je4.k(str);
            boolean z = zK || je4.o(str);
            zArr[i] = z;
            this.W = z | this.W;
            this.X = j != -9223372036854775807L && length == 1 && je4.m(str);
            oy2 oy2Var = this.Q;
            if (oy2Var != null) {
                int i2 = oy2Var.a;
                if (zK || this.T[i].b) {
                    jd4 jd4Var = ue2VarW.l;
                    jd4 jd4Var2 = jd4Var == null ? new jd4(new fd4[]{oy2Var}) : jd4Var.a(new fd4[]{oy2Var});
                    te2 te2VarA = ue2VarW.a();
                    te2VarA.k = jd4Var2;
                    ue2VarW = new ue2(te2VarA);
                }
                if (zK && ue2VarW.h == -1 && ue2VarW.i == -1 && i2 != -1) {
                    te2 te2VarA2 = ue2VarW.a();
                    te2VarA2.h = i2;
                    ue2VarW = new ue2(te2VarA2);
                }
            }
            int iF = this.z.f(ue2VarW);
            te2 te2VarA3 = ue2VarW.a();
            te2VarA3.N = iF;
            ue2 ue2Var = new ue2(te2VarA3);
            md7VarArr[i] = new md7(Integer.toString(i), new ue2[]{ue2Var});
            this.f0 = ue2Var.t | this.f0;
        }
        this.Y = new r57(new nd7(md7VarArr), zArr);
        if (this.X && this.a0 == -9223372036854775807L) {
            this.a0 = j;
            this.Z = new mc5(this, this.Z);
        }
        this.D.z(this.a0, this.Z, this.b0);
        this.V = true;
        j64 j64Var = this.P;
        j64Var.getClass();
        j64Var.b(this);
    }

    public final void B(int i) {
        h();
        r57 r57Var = this.Y;
        boolean[] zArr = (boolean[]) r57Var.B;
        if (zArr[i]) {
            return;
        }
        ue2 ue2Var = ((nd7) r57Var.y).a(i).d[0];
        this.B.q(je4.i(ue2Var.n), ue2Var, 0, null, this.i0);
        zArr[i] = true;
    }

    public final void C(int i) {
        h();
        if (this.k0) {
            if ((!this.W || ((boolean[]) this.Y.z)[i]) && !this.S[i].x(false)) {
                this.j0 = 0L;
                this.k0 = false;
                this.e0 = true;
                this.i0 = 0L;
                this.l0 = 0;
                for (rc6 rc6Var : this.S) {
                    rc6Var.D(false);
                }
                j64 j64Var = this.P;
                j64Var.getClass();
                j64Var.h(this);
            }
        }
    }

    public final pd7 D(rc5 rc5Var) {
        int length = this.S.length;
        for (int i = 0; i < length; i++) {
            if (rc5Var.equals(this.T[i])) {
                return this.S[i];
            }
        }
        if (this.U) {
            q40.I("ProgressiveMediaPeriod", "Extractor added new track (id=" + rc5Var.a + ") after finishing tracks.");
            return new ii1();
        }
        an1 an1Var = this.z;
        an1Var.getClass();
        rc6 rc6Var = new rc6(this.E, an1Var, this.C);
        oc5 oc5Var = new oc5(rc6Var);
        rc6Var.f = this;
        int i2 = length + 1;
        rc5[] rc5VarArr = (rc5[]) Arrays.copyOf(this.T, i2);
        rc5VarArr[length] = rc5Var;
        this.T = rc5VarArr;
        rc6[] rc6VarArr = (rc6[]) Arrays.copyOf(this.S, i2);
        rc6VarArr[length] = rc6Var;
        this.S = rc6VarArr;
        oc5[] oc5VarArr = (oc5[]) Arrays.copyOf(this.R, i2);
        oc5VarArr[length] = oc5Var;
        this.R = oc5VarArr;
        return oc5Var;
    }

    public final void E(zh6 zh6Var) {
        this.Z = this.Q == null ? zh6Var : new tu(-9223372036854775807L);
        this.a0 = zh6Var.f();
        boolean z = !this.h0 && zh6Var.f() == -9223372036854775807L;
        this.b0 = z;
        this.c0 = z ? 7 : 1;
        if (this.V) {
            this.D.z(this.a0, zh6Var, z);
        } else {
            A();
        }
    }

    public final void F() {
        pc5 pc5Var = new pc5(this, this.x, this.y, this.K, this, this.L);
        if (this.V) {
            t78.s(z());
            long j = this.a0;
            if (j != -9223372036854775807L && this.j0 > j) {
                this.m0 = true;
                this.j0 = -9223372036854775807L;
                return;
            }
            zh6 zh6Var = this.Z;
            zh6Var.getClass();
            long j2 = zh6Var.d(this.j0).a.b;
            long j3 = this.j0;
            pc5Var.C.b = j2;
            pc5Var.F = j3;
            pc5Var.E = true;
            pc5Var.I = false;
            for (rc6 rc6Var : this.S) {
                rc6Var.t = this.j0;
            }
            this.j0 = -9223372036854775807L;
        }
        this.l0 = l();
        this.J.Q(pc5Var, this, this.A.t(this.c0));
    }

    public final boolean G() {
        return this.e0 || z();
    }

    public final void a() {
        for (rc6 rc6Var : this.S) {
            rc6Var.D(true);
            tm1 tm1Var = rc6Var.h;
            if (tm1Var != null) {
                tm1Var.c(rc6Var.e);
                rc6Var.h = null;
                rc6Var.g = null;
            }
        }
        t58 t58Var = this.K;
        a12 a12Var = (a12) t58Var.z;
        if (a12Var != null) {
            a12Var.a();
            t58Var.z = null;
        }
        t58Var.A = null;
    }

    @Override // defpackage.qc6
    public final void b() {
        this.O.post(this.M);
    }

    public final long c(long j, ai6 ai6Var) {
        h();
        if (!this.Z.b()) {
            return 0L;
        }
        yh6 yh6VarD = this.Z.d(j);
        return ai6Var.a(j, yh6VarD.a.a, yh6VarD.b.a);
    }

    public final boolean d() {
        boolean z;
        if (!this.J.M()) {
            return false;
        }
        fp0 fp0Var = this.L;
        synchronized (fp0Var) {
            z = fp0Var.b;
        }
        return z;
    }

    public final void e(iu3 iu3Var, long j, long j2, boolean z) {
        pc5 pc5Var = (pc5) iu3Var;
        h07 h07Var = pc5Var.y;
        au3 au3Var = new au3(pc5Var.G, h07Var.z, h07Var.A, j, j2, h07Var.y);
        this.A.getClass();
        this.B.G(au3Var, 1, -1, null, 0, null, pc5Var.F, this.a0);
        if (z) {
            return;
        }
        for (rc6 rc6Var : this.S) {
            rc6Var.D(false);
        }
        if (this.g0 > 0) {
            j64 j64Var = this.P;
            j64Var.getClass();
            j64Var.h(this);
        }
    }

    public final long f(jy1[] jy1VarArr, boolean[] zArr, tc6[] tc6VarArr, boolean[] zArr2, long j) {
        jy1 jy1Var;
        h();
        r57 r57Var = this.Y;
        nd7 nd7Var = (nd7) r57Var.y;
        boolean[] zArr3 = (boolean[]) r57Var.A;
        int i = this.g0;
        int i2 = 0;
        for (int i3 = 0; i3 < jy1VarArr.length; i3++) {
            tc6 tc6Var = tc6VarArr[i3];
            if (tc6Var != null && (jy1VarArr[i3] == null || !zArr[i3])) {
                int i4 = ((qc5) tc6Var).x;
                t78.s(zArr3[i4]);
                this.g0--;
                zArr3[i4] = false;
                tc6VarArr[i3] = null;
            }
        }
        boolean z = !this.d0 ? j == 0 || this.X : i != 0;
        for (int i5 = 0; i5 < jy1VarArr.length; i5++) {
            if (tc6VarArr[i5] == null && (jy1Var = jy1VarArr[i5]) != null) {
                t78.s(jy1Var.length() == 1);
                t78.s(jy1Var.i(0) == 0);
                int iB = nd7Var.b(jy1Var.c());
                t78.s(!zArr3[iB]);
                this.g0++;
                zArr3[iB] = true;
                this.f0 = jy1Var.l().t | this.f0;
                tc6VarArr[i5] = new qc5(this, iB);
                zArr2[i5] = true;
                if (!z) {
                    rc6 rc6Var = this.S[iB];
                    z = (rc6Var.t() == 0 || rc6Var.F(j, true)) ? false : true;
                }
            }
        }
        if (this.g0 == 0) {
            this.k0 = false;
            this.e0 = false;
            this.f0 = false;
            t58 t58Var = this.J;
            if (t58Var.M()) {
                rc6[] rc6VarArr = this.S;
                int length = rc6VarArr.length;
                while (i2 < length) {
                    rc6VarArr[i2].k();
                    i2++;
                }
                t58Var.u();
            } else {
                this.m0 = false;
                for (rc6 rc6Var2 : this.S) {
                    rc6Var2.D(false);
                }
            }
        } else if (z) {
            j = k(j);
            while (i2 < tc6VarArr.length) {
                if (tc6VarArr[i2] != null) {
                    zArr2[i2] = true;
                }
                i2++;
            }
        }
        this.d0 = true;
        return j;
    }

    public final long g() {
        return s();
    }

    public final void h() {
        t78.s(this.V);
        this.Y.getClass();
        this.Z.getClass();
    }

    public final void i() throws IOException {
        int iT = this.A.t(this.c0);
        t58 t58Var = this.J;
        IOException iOException = (IOException) t58Var.A;
        if (iOException != null) {
            throw iOException;
        }
        hu3 hu3Var = (hu3) t58Var.z;
        if (hu3Var != null) {
            if (iT == Integer.MIN_VALUE) {
                iT = hu3Var.x;
            }
            IOException iOException2 = hu3Var.B;
            if (iOException2 != null && hu3Var.C > iT) {
                throw iOException2;
            }
        }
        if (this.m0 && !this.V) {
            throw b15.a(null, "Loading finished before preparation is complete.");
        }
    }

    public final void j(iu3 iu3Var, long j, long j2) {
        pc5 pc5Var = (pc5) iu3Var;
        if (this.a0 == -9223372036854775807L && this.Z != null) {
            long jY = y(true);
            long j3 = jY == Long.MIN_VALUE ? 0L : jY + 10000;
            this.a0 = j3;
            this.D.z(j3, this.Z, this.b0);
        }
        h07 h07Var = pc5Var.y;
        au3 au3Var = new au3(pc5Var.G, h07Var.z, h07Var.A, j, j2, h07Var.y);
        this.A.getClass();
        this.B.I(au3Var, 1, -1, null, 0, null, pc5Var.F, this.a0);
        this.m0 = true;
        j64 j64Var = this.P;
        j64Var.getClass();
        j64Var.h(this);
    }

    /* JADX WARN: Code duplicated, block: B:41:0x008a */
    /* JADX WARN: Code duplicated, block: B:43:0x008f */
    /* JADX WARN: Code duplicated, block: B:46:0x009b */
    /* JADX WARN: Code duplicated, block: B:48:0x00a4 */
    /* JADX WARN: Instruction removed from duplicated block: B:41:0x008a, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:46:0x009b, please report this as an issue */
    public final long k(long j) {
        int i;
        h();
        boolean[] zArr = (boolean[]) this.Y.z;
        if (!this.Z.b()) {
            j = 0;
        }
        this.e0 = false;
        boolean z = this.i0 == j;
        this.i0 = j;
        if (z()) {
            this.j0 = j;
            return j;
        }
        int i2 = this.c0;
        t58 t58Var = this.J;
        if (i2 == 7 || !(this.m0 || t58Var.M())) {
            this.k0 = false;
            this.j0 = j;
            this.m0 = false;
            this.f0 = false;
            if (t58Var.M()) {
                t58Var.A = null;
                for (rc6 rc6Var : this.S) {
                    rc6Var.D(false);
                }
                break;
            }
            for (rc6 rc6Var2 : this.S) {
                rc6Var2.k();
            }
            t58Var.u();
            return j;
        }
        int length = this.S.length;
        for (int i3 = 0; i3 < length; i3++) {
            rc6 rc6Var3 = this.S[i3];
            if (this.R[i3].d.get() == nc5.x && (rc6Var3.t() != 0 || !z)) {
                if (!(this.X ? rc6Var3.E(rc6Var3.q) : rc6Var3.F(j, this.m0)) && (zArr[i3] || !this.W)) {
                    this.k0 = false;
                    this.j0 = j;
                    this.m0 = false;
                    this.f0 = false;
                    if (t58Var.M()) {
                        t58Var.A = null;
                        while (i < r0) {
                            rc6Var.D(false);
                        }
                        break;
                        break;
                    }
                    while (i < r0) {
                        rc6Var2.k();
                    }
                    t58Var.u();
                    return j;
                }
            }
        }
        return j;
    }

    public final int l() {
        int i = 0;
        for (rc6 rc6Var : this.S) {
            i += rc6Var.q + rc6Var.p;
        }
        return i;
    }

    public final void m(iu3 iu3Var, long j, long j2, int i) {
        pc5 pc5Var = (pc5) iu3Var;
        h07 h07Var = pc5Var.y;
        this.B.M(i == 0 ? new au3(pc5Var.G, j) : new au3(pc5Var.G, h07Var.z, h07Var.A, j, j2, h07Var.y), 1, -1, null, 0, null, pc5Var.F, this.a0, i);
    }

    public final long n() {
        if (this.f0) {
            this.f0 = false;
            return this.i0;
        }
        if (!this.e0) {
            return -9223372036854775807L;
        }
        if (!this.m0 && l() <= this.l0) {
            return -9223372036854775807L;
        }
        this.e0 = false;
        return this.i0;
    }

    public final void o() {
        this.U = true;
        this.O.post(this.M);
    }

    public final void p(j64 j64Var, long j) {
        this.P = j64Var;
        ue2 ue2Var = this.H;
        if (ue2Var == null) {
            this.L.c();
            F();
        } else {
            u(0, 3).g(ue2Var);
            E(new k43(-9223372036854775807L, new long[]{0}, new long[]{0}));
            o();
            this.j0 = j;
        }
    }

    public final nd7 q() {
        h();
        return (nd7) this.Y.y;
    }

    public final boolean r(hv3 hv3Var) {
        if (this.m0) {
            return false;
        }
        t58 t58Var = this.J;
        if (t58Var.I() || this.k0) {
            return false;
        }
        if ((this.V || this.H != null) && this.g0 == 0) {
            return false;
        }
        boolean zC = this.L.c();
        if (t58Var.M()) {
            return zC;
        }
        F();
        return true;
    }

    public final long s() {
        long jY;
        boolean z;
        h();
        if (this.m0 || this.g0 == 0) {
            return Long.MIN_VALUE;
        }
        if (z()) {
            return this.j0;
        }
        if (this.W) {
            int length = this.S.length;
            jY = Long.MAX_VALUE;
            for (int i = 0; i < length; i++) {
                r57 r57Var = this.Y;
                if (((boolean[]) r57Var.z)[i] && ((boolean[]) r57Var.A)[i]) {
                    rc6 rc6Var = this.S[i];
                    synchronized (rc6Var) {
                        z = rc6Var.w;
                    }
                    if (!z) {
                        jY = Math.min(jY, this.S[i].q());
                    }
                }
            }
        } else {
            jY = Long.MAX_VALUE;
        }
        if (jY == Long.MAX_VALUE) {
            jY = y(false);
        }
        return jY == Long.MIN_VALUE ? this.i0 : jY;
    }

    public final void t(long j, boolean z) {
        if (this.X) {
            return;
        }
        h();
        if (z()) {
            return;
        }
        boolean[] zArr = (boolean[]) this.Y.A;
        int length = this.S.length;
        for (int i = 0; i < length; i++) {
            this.S[i].j(z, zArr[i], j);
        }
    }

    public final pd7 u(int i, int i2) {
        return D(new rc5(i, false));
    }

    public final void v(zh6 zh6Var) {
        this.O.post(new j03(this, 24, zh6Var));
    }

    public final x53 w(iu3 iu3Var, long j, long j2, IOException iOException, int i) {
        long jMin;
        x53 x53Var;
        zh6 zh6Var;
        pc5 pc5Var = (pc5) iu3Var;
        h07 h07Var = pc5Var.y;
        au3 au3Var = new au3(pc5Var.G, h07Var.z, h07Var.A, j, j2, h07Var.y);
        String str = sq7.a;
        this.A.getClass();
        Throwable cause = iOException;
        while (true) {
            if (cause == null) {
                jMin = Math.min((i - 1) * 1000, 5000);
                break;
            }
            if ((cause instanceof b15) || (cause instanceof FileNotFoundException) || (cause instanceof xu2) || (cause instanceof mu3) || ((cause instanceof z21) && ((z21) cause).x == 2008)) {
                jMin = -9223372036854775807L;
                break;
            }
            cause = cause.getCause();
        }
        if (jMin == -9223372036854775807L) {
            x53Var = t58.D;
        } else {
            int iL = l();
            int i2 = iL > this.l0 ? 1 : 0;
            if (this.h0 || !((zh6Var = this.Z) == null || zh6Var.f() == -9223372036854775807L)) {
                this.l0 = iL;
            } else if (!this.V || G()) {
                this.e0 = this.V;
                this.i0 = 0L;
                this.l0 = 0;
                for (rc6 rc6Var : this.S) {
                    rc6Var.D(false);
                }
                pc5Var.C.b = 0L;
                pc5Var.F = 0L;
                pc5Var.E = true;
                pc5Var.I = false;
            } else {
                this.k0 = true;
                x53Var = t58.C;
            }
            x53Var = new x53(i2, jMin, false);
        }
        this.B.J(au3Var, 1, -1, null, 0, null, pc5Var.F, this.a0, iOException, !x53Var.a());
        return x53Var;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0017 */
    public final long y(boolean z) {
        long jMax = Long.MIN_VALUE;
        for (int i = 0; i < this.S.length; i++) {
            if (z) {
                jMax = Math.max(jMax, this.S[i].q());
            } else {
                r57 r57Var = this.Y;
                r57Var.getClass();
                if (((boolean[]) r57Var.A)[i]) {
                    jMax = Math.max(jMax, this.S[i].q());
                }
            }
        }
        return jMax;
    }

    public final boolean z() {
        return this.j0 != -9223372036854775807L;
    }

    public final void x(long j) {
    }
}
