package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class sg0 implements tc6, gj6, gu3, lu3 {
    public final boolean[] A;
    public final tg0 B;
    public final fj6 C;
    public final qi2 D;
    public final wo4 E;
    public final t58 F;
    public final b40 G;
    public final ArrayList H;
    public final List I;
    public final rc6 J;
    public final rc6[] K;
    public final d68 L;
    public og0 M;
    public ue2 N;
    public t11 O;
    public long P;
    public long Q;
    public int R;
    public vx S;
    public boolean T;
    public boolean U;
    public boolean V;
    public final int x;
    public final int[] y;
    public final ue2[] z;

    public sg0(int i, int[] iArr, ue2[] ue2VarArr, tg0 tg0Var, fj6 fj6Var, r9 r9Var, long j, an1 an1Var, wm1 wm1Var, wo4 wo4Var, qi2 qi2Var, boolean z, r06 r06Var) {
        this.x = i;
        int i2 = 0;
        iArr = iArr == null ? new int[0] : iArr;
        this.y = iArr;
        this.z = ue2VarArr == null ? new ue2[0] : ue2VarArr;
        this.B = tg0Var;
        this.C = fj6Var;
        this.D = qi2Var;
        this.E = wo4Var;
        this.T = z;
        this.F = r06Var != null ? new t58(2, r06Var) : new t58("ChunkSampleStream", 2);
        this.G = new b40(1);
        ArrayList arrayList = new ArrayList();
        this.H = arrayList;
        this.I = Collections.unmodifiableList(arrayList);
        int length = iArr.length;
        this.K = new rc6[length];
        this.A = new boolean[length];
        int i3 = length + 1;
        int[] iArr2 = new int[i3];
        rc6[] rc6VarArr = new rc6[i3];
        an1Var.getClass();
        rc6 rc6Var = new rc6(r9Var, an1Var, wm1Var);
        this.J = rc6Var;
        iArr2[0] = i;
        rc6VarArr[0] = rc6Var;
        while (i2 < length) {
            rc6 rc6Var2 = new rc6(r9Var, null, null);
            this.K[i2] = rc6Var2;
            int i4 = i2 + 1;
            rc6VarArr[i4] = rc6Var2;
            iArr2[i4] = this.y[i2];
            i2 = i4;
        }
        this.L = new d68(iArr2, 5, rc6VarArr);
        this.P = j;
        this.Q = j;
    }

    public final void A() {
        int iB = B(this.J.t(), this.R - 1);
        while (true) {
            int i = this.R;
            if (i > iB) {
                return;
            }
            this.R = i + 1;
            vx vxVar = (vx) this.H.get(i);
            ue2 ue2Var = ((og0) vxVar).A;
            if (!ue2Var.equals(this.N)) {
                this.D.q(this.x, ue2Var, ((og0) vxVar).B, ((og0) vxVar).C, ((og0) vxVar).D);
            }
            this.N = ue2Var;
        }
    }

    public final int B(int i, int i2) {
        ArrayList arrayList;
        do {
            i2++;
            arrayList = this.H;
            if (i2 >= arrayList.size()) {
                return arrayList.size() - 1;
            }
        } while (((vx) arrayList.get(i2)).e(0) <= i);
        return i2 - 1;
    }

    public final void C(t11 t11Var) {
        this.O = t11Var;
        rc6 rc6Var = this.J;
        rc6Var.k();
        tm1 tm1Var = rc6Var.h;
        if (tm1Var != null) {
            tm1Var.c(rc6Var.e);
            rc6Var.h = null;
            rc6Var.g = null;
        }
        for (rc6 rc6Var2 : this.K) {
            rc6Var2.k();
            tm1 tm1Var2 = rc6Var2.h;
            if (tm1Var2 != null) {
                tm1Var2.c(rc6Var2.e);
                rc6Var2.h = null;
                rc6Var2.g = null;
            }
        }
        this.F.O(this);
    }

    public final void D(long j) {
        ArrayList arrayList;
        vx vxVar;
        boolean zF;
        this.Q = j;
        int i = 0;
        this.T = false;
        if (z()) {
            this.P = j;
            return;
        }
        int i2 = 0;
        while (true) {
            arrayList = this.H;
            if (i2 < arrayList.size()) {
                vxVar = (vx) arrayList.get(i2);
                long j2 = ((og0) vxVar).D;
                if (j2 == j && vxVar.H == -9223372036854775807L) {
                    break;
                } else if (j2 <= j) {
                    i2++;
                }
            }
            vxVar = null;
            break;
        }
        rc6 rc6Var = this.J;
        if (vxVar != null) {
            zF = rc6Var.E(vxVar.e(0));
        } else {
            long jG = g();
            zF = rc6Var.F(j, jG == Long.MIN_VALUE || j < jG);
        }
        rc6[] rc6VarArr = this.K;
        if (zF) {
            this.R = B(rc6Var.t(), 0);
            int length = rc6VarArr.length;
            while (i < length) {
                rc6VarArr[i].F(j, true);
                i++;
            }
            return;
        }
        this.P = j;
        this.V = false;
        arrayList.clear();
        this.R = 0;
        t58 t58Var = this.F;
        if (t58Var.M()) {
            rc6Var.k();
            int length2 = rc6VarArr.length;
            while (i < length2) {
                rc6VarArr[i].k();
                i++;
            }
            t58Var.u();
            return;
        }
        t58Var.A = null;
        rc6Var.D(false);
        for (rc6 rc6Var2 : rc6VarArr) {
            rc6Var2.D(false);
        }
    }

    public final void a() {
        rc6 rc6Var = this.J;
        rc6Var.D(true);
        tm1 tm1Var = rc6Var.h;
        if (tm1Var != null) {
            tm1Var.c(rc6Var.e);
            rc6Var.h = null;
            rc6Var.g = null;
        }
        for (rc6 rc6Var2 : this.K) {
            rc6Var2.D(true);
            tm1 tm1Var2 = rc6Var2.h;
            if (tm1Var2 != null) {
                tm1Var2.c(rc6Var2.e);
                rc6Var2.h = null;
                rc6Var2.g = null;
            }
        }
        this.B.a();
        t11 t11Var = this.O;
        if (t11Var != null) {
            synchronized (t11Var) {
                l65 l65Var = (l65) t11Var.K.remove(this);
                if (l65Var != null) {
                    rc6 rc6Var3 = l65Var.a;
                    rc6Var3.D(true);
                    tm1 tm1Var3 = rc6Var3.h;
                    if (tm1Var3 != null) {
                        tm1Var3.c(rc6Var3.e);
                        rc6Var3.h = null;
                        rc6Var3.g = null;
                    }
                }
            }
        }
    }

    public final void b() throws IOException {
        t58 t58Var = this.F;
        t58Var.b();
        this.J.z();
        if (t58Var.M()) {
            return;
        }
        this.B.b();
    }

    public final boolean d() {
        return this.F.M();
    }

    public final void e(iu3 iu3Var, long j, long j2, boolean z) {
        og0 og0Var = (og0) iu3Var;
        this.M = null;
        this.S = null;
        long j3 = og0Var.x;
        f31 f31Var = og0Var.y;
        h07 h07Var = og0Var.F;
        au3 au3Var = new au3(f31Var, h07Var.z, h07Var.A, j, j2, h07Var.y);
        this.E.getClass();
        this.D.G(au3Var, og0Var.z, this.x, og0Var.A, og0Var.B, og0Var.C, og0Var.D, og0Var.E);
        if (z) {
            return;
        }
        if (z()) {
            this.J.D(false);
            for (rc6 rc6Var : this.K) {
                rc6Var.D(false);
            }
        } else if (og0Var instanceof vx) {
            ArrayList arrayList = this.H;
            u(arrayList.size() - 1);
            if (arrayList.isEmpty()) {
                this.P = this.Q;
            }
        }
        this.C.h(this);
    }

    public final long g() {
        if (z()) {
            return this.P;
        }
        if (this.V) {
            return Long.MIN_VALUE;
        }
        return ((og0) v()).E;
    }

    public final boolean h() {
        return !z() && this.J.x(this.V);
    }

    public final void j(iu3 iu3Var, long j, long j2) {
        og0 og0Var = (og0) iu3Var;
        this.M = null;
        this.B.f(og0Var);
        long j3 = og0Var.x;
        f31 f31Var = og0Var.y;
        h07 h07Var = og0Var.F;
        au3 au3Var = new au3(f31Var, h07Var.z, h07Var.A, j, j2, h07Var.y);
        this.E.getClass();
        this.D.I(au3Var, og0Var.z, this.x, og0Var.A, og0Var.B, og0Var.C, og0Var.D, og0Var.E);
        this.C.h(this);
    }

    public final int l(long j) {
        if (z()) {
            return 0;
        }
        boolean z = this.V;
        rc6 rc6Var = this.J;
        int iV = rc6Var.v(j, z);
        vx vxVar = this.S;
        if (vxVar != null) {
            iV = Math.min(iV, vxVar.e(0) - rc6Var.t());
        }
        rc6Var.G(iV);
        A();
        return iV;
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
        this.D.M(au3Var, og0Var.z, this.x, og0Var.A, og0Var.B, og0Var.C, og0Var.D, og0Var.E, i);
    }

    public final int o(d68 d68Var, i61 i61Var, int i) {
        if (z()) {
            return -3;
        }
        vx vxVar = this.S;
        rc6 rc6Var = this.J;
        if (vxVar != null && vxVar.e(0) <= rc6Var.t()) {
            return -3;
        }
        A();
        return rc6Var.C(d68Var, i61Var, i, this.V);
    }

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
        long j;
        List list;
        if (!this.V) {
            t58 t58Var = this.F;
            if (!t58Var.M() && !t58Var.I()) {
                boolean z = z();
                if (z) {
                    list = Collections.EMPTY_LIST;
                    j = this.P;
                } else {
                    j = ((og0) v()).E;
                    list = this.I;
                }
                this.B.d(hv3Var, j, list, this.G);
                b40 b40Var = this.G;
                boolean z2 = b40Var.y;
                og0 og0Var = (og0) b40Var.z;
                b40Var.z = null;
                b40Var.y = false;
                if (z2) {
                    this.P = -9223372036854775807L;
                    this.V = true;
                    return true;
                }
                if (og0Var != null) {
                    this.M = og0Var;
                    boolean z3 = og0Var instanceof vx;
                    d68 d68Var = this.L;
                    if (z3) {
                        vx vxVar = (vx) og0Var;
                        if (z) {
                            long j2 = ((og0) vxVar).D;
                            long j3 = this.P;
                            if (j2 < j3) {
                                this.J.t = j3;
                                for (rc6 rc6Var : this.K) {
                                    rc6Var.t = this.P;
                                }
                                if (this.T) {
                                    ue2 ue2Var = ((og0) vxVar).A;
                                    this.U = !je4.a(ue2Var.n, ue2Var.k);
                                }
                            }
                            this.T = false;
                            this.P = -9223372036854775807L;
                        }
                        vxVar.J = d68Var;
                        rc6[] rc6VarArr = (rc6[]) d68Var.z;
                        int[] iArr = new int[rc6VarArr.length];
                        for (int i = 0; i < rc6VarArr.length; i++) {
                            rc6 rc6Var2 = rc6VarArr[i];
                            iArr[i] = rc6Var2.q + rc6Var2.p;
                        }
                        vxVar.K = iArr;
                        this.H.add(vxVar);
                    } else if (og0Var instanceof v43) {
                        ((v43) og0Var).H = d68Var;
                    }
                    t58Var.Q(og0Var, this, this.E.t(og0Var.z));
                    return true;
                }
            }
        }
        return false;
    }

    public final long s() {
        if (this.V) {
            return Long.MIN_VALUE;
        }
        if (z()) {
            return this.P;
        }
        long jMax = this.Q;
        vx vxVarV = v();
        if (!vxVarV.d()) {
            ArrayList arrayList = this.H;
            vxVarV = arrayList.size() > 1 ? (vx) bv0.d(2, arrayList) : null;
        }
        if (vxVarV != null) {
            jMax = Math.max(jMax, ((og0) vxVarV).E);
        }
        return Math.max(jMax, this.J.q());
    }

    public final void t(long j, boolean z) {
        long j2;
        if (z()) {
            return;
        }
        rc6 rc6Var = this.J;
        int i = rc6Var.q;
        rc6Var.j(z, true, j);
        rc6 rc6Var2 = this.J;
        int i2 = rc6Var2.q;
        if (i2 > i) {
            synchronized (rc6Var2) {
                j2 = rc6Var2.p == 0 ? Long.MIN_VALUE : rc6Var2.n[rc6Var2.r];
            }
            int i3 = 0;
            while (true) {
                rc6[] rc6VarArr = this.K;
                if (i3 >= rc6VarArr.length) {
                    break;
                }
                rc6VarArr[i3].j(z, this.A[i3], j2);
                i3++;
            }
        }
        int iMin = Math.min(B(i2, 0), this.R);
        if (iMin > 0) {
            sq7.T(this.H, 0, iMin);
            this.R -= iMin;
        }
    }

    public final vx u(int i) {
        ArrayList arrayList = this.H;
        vx vxVar = (vx) arrayList.get(i);
        sq7.T(arrayList, i, arrayList.size());
        this.R = Math.max(this.R, arrayList.size());
        int i2 = 0;
        this.J.n(vxVar.e(0));
        while (true) {
            rc6[] rc6VarArr = this.K;
            if (i2 >= rc6VarArr.length) {
                return vxVar;
            }
            rc6 rc6Var = rc6VarArr[i2];
            i2++;
            rc6Var.n(vxVar.e(i2));
        }
    }

    public final vx v() {
        return (vx) bv0.d(1, this.H);
    }

    public final x53 w(iu3 iu3Var, long j, long j2, IOException iOException, int i) {
        x53 x53Var;
        og0 og0Var = (og0) iu3Var;
        long j3 = og0Var.F.y;
        boolean z = og0Var instanceof vx;
        ArrayList arrayList = this.H;
        int size = arrayList.size() - 1;
        boolean z2 = (j3 != 0 && z && y(size)) ? false : true;
        f31 f31Var = og0Var.y;
        h07 h07Var = og0Var.F;
        boolean z3 = z2;
        au3 au3Var = new au3(f31Var, h07Var.z, h07Var.A, j, j2, j3);
        sq7.c0(og0Var.D);
        sq7.c0(og0Var.E);
        sw swVar = new sw(i, 12, iOException);
        tg0 tg0Var = this.B;
        wo4 wo4Var = this.E;
        if (!tg0Var.e(og0Var, z3, swVar, wo4Var)) {
            x53Var = null;
        } else if (z3) {
            if (z) {
                t78.s(u(size) == og0Var);
                if (arrayList.isEmpty()) {
                    this.P = this.Q;
                }
            }
            x53Var = t58.C;
        } else {
            q40.I("ChunkSampleStream", "Ignoring attempt to cancel non-cancelable load.");
            x53Var = null;
        }
        if (x53Var == null) {
            wo4Var.getClass();
            long jU = wo4.u(swVar);
            x53Var = jU != -9223372036854775807L ? new x53(0, jU, false) : t58.D;
        }
        boolean zA = x53Var.a();
        this.D.J(au3Var, og0Var.z, this.x, og0Var.A, og0Var.B, og0Var.C, og0Var.D, og0Var.E, iOException, !zA);
        if (!zA) {
            this.M = null;
            wo4Var.getClass();
            this.C.h(this);
        }
        return x53Var;
    }

    public final void x(long j) {
        t58 t58Var = this.F;
        if (t58Var.I() || z()) {
            return;
        }
        boolean zM = t58Var.M();
        List list = this.I;
        tg0 tg0Var = this.B;
        ArrayList arrayList = this.H;
        if (zM) {
            og0 og0Var = this.M;
            og0Var.getClass();
            boolean z = og0Var instanceof vx;
            if (!(z && y(arrayList.size() - 1)) && tg0Var.g(j, og0Var, list)) {
                t58Var.u();
                if (z) {
                    this.S = (vx) og0Var;
                    return;
                }
                return;
            }
            return;
        }
        int iH = tg0Var.h(j, list);
        if (iH < arrayList.size()) {
            t78.s(!t58Var.M());
            int size = arrayList.size();
            while (true) {
                if (iH >= size) {
                    iH = -1;
                    break;
                } else if (!y(iH)) {
                    break;
                } else {
                    iH++;
                }
            }
            if (iH == -1) {
                return;
            }
            long j2 = ((og0) v()).E;
            vx vxVarU = u(iH);
            if (arrayList.isEmpty()) {
                this.P = this.Q;
            }
            this.V = false;
            this.D.a0(((og0) vxVarU).D, j2, this.x);
        }
    }

    public final boolean y(int i) {
        int iT;
        vx vxVar = (vx) this.H.get(i);
        if (this.J.t() > vxVar.e(0)) {
            return true;
        }
        int i2 = 0;
        do {
            rc6[] rc6VarArr = this.K;
            if (i2 >= rc6VarArr.length) {
                return false;
            }
            iT = rc6VarArr[i2].t();
            i2++;
        } while (iT <= vxVar.e(i2));
        return true;
    }

    public final boolean z() {
        return this.P != -9223372036854775807L;
    }
}
