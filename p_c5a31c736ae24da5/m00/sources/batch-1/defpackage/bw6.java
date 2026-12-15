package defpackage;

import java.util.AbstractList;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class bw6 implements k64, fj6 {
    public final an1 A;
    public final wm1 B;
    public final wo4 C;
    public final qi2 D;
    public final r9 E;
    public final nd7 F;
    public final o71 G;
    public j64 H;
    public uv6 I;
    public sg0[] J;
    public po0 K;
    public final wq6 x;
    public final h71 y;
    public final su3 z;

    public bw6(uv6 uv6Var, wq6 wq6Var, h71 h71Var, o71 o71Var, an1 an1Var, wm1 wm1Var, wo4 wo4Var, qi2 qi2Var, su3 su3Var, r9 r9Var) {
        this.I = uv6Var;
        this.x = wq6Var;
        this.y = h71Var;
        this.z = su3Var;
        this.A = an1Var;
        this.B = wm1Var;
        this.C = wo4Var;
        this.D = qi2Var;
        this.E = r9Var;
        this.G = o71Var;
        md7[] md7VarArr = new md7[uv6Var.f.length];
        int i = 0;
        while (true) {
            tv6[] tv6VarArr = uv6Var.f;
            if (i >= tv6VarArr.length) {
                this.F = new nd7(md7VarArr);
                this.J = new sg0[0];
                o71Var.getClass();
                c33 c33Var = e33.y;
                g06 g06Var = g06.B;
                this.K = new po0(g06Var, g06Var);
                return;
            }
            ue2[] ue2VarArr = tv6VarArr[i].j;
            ue2[] ue2VarArr2 = new ue2[ue2VarArr.length];
            for (int i2 = 0; i2 < ue2VarArr.length; i2++) {
                ue2 ue2Var = ue2VarArr[i2];
                te2 te2VarA = ue2Var.a();
                te2VarA.N = an1Var.f(ue2Var);
                ue2 ue2Var2 = new ue2(te2VarA);
                if (wq6Var.x && ((v60) wq6Var.z).e(ue2Var2)) {
                    te2 te2VarA2 = ue2Var2.a();
                    te2VarA2.m = je4.p("application/x-media3-cues");
                    te2VarA2.K = ((v60) wq6Var.z).o(ue2Var2);
                    StringBuilder sb = new StringBuilder();
                    sb.append(ue2Var2.n);
                    String str = ue2Var2.k;
                    sb.append(str != null ? " ".concat(str) : "");
                    te2VarA2.j = sb.toString();
                    te2VarA2.r = Long.MAX_VALUE;
                    ue2Var2 = new ue2(te2VarA2);
                }
                ue2VarArr2[i2] = ue2Var2;
            }
            md7VarArr[i] = new md7(Integer.toString(i), ue2VarArr2);
            i++;
        }
    }

    @Override // defpackage.k64
    public final long c(long j, ai6 ai6Var) {
        for (sg0 sg0Var : this.J) {
            if (sg0Var.x == 2) {
                return sg0Var.B.c(j, ai6Var);
            }
        }
        return j;
    }

    @Override // defpackage.gj6
    public final boolean d() {
        return this.K.d();
    }

    @Override // defpackage.k64
    public final long f(jy1[] jy1VarArr, boolean[] zArr, tc6[] tc6VarArr, boolean[] zArr2, long j) {
        ArrayList arrayList;
        int i;
        jy1 jy1Var;
        ArrayList arrayList2 = new ArrayList();
        int i2 = 0;
        while (i2 < jy1VarArr.length) {
            tc6 tc6Var = tc6VarArr[i2];
            if (tc6Var != null) {
                sg0 sg0Var = (sg0) tc6Var;
                jy1 jy1Var2 = jy1VarArr[i2];
                if (jy1Var2 == null || !zArr[i2]) {
                    sg0Var.C(null);
                    tc6VarArr[i2] = null;
                } else {
                    ((jb1) sg0Var.B).e = jy1Var2;
                    arrayList2.add(sg0Var);
                }
            }
            if (tc6VarArr[i2] != null || (jy1Var = jy1VarArr[i2]) == null) {
                arrayList = arrayList2;
                i = i2;
            } else {
                int iB = this.F.b(jy1Var.c());
                uv6 uv6Var = this.I;
                wq6 wq6Var = this.x;
                w21 w21VarM = ((t21) wq6Var.y).m();
                h71 h71Var = this.y;
                if (h71Var != null) {
                    w21VarM.w(h71Var);
                }
                i = i2;
                arrayList = arrayList2;
                sg0 sg0Var2 = new sg0(this.I.f[iB].a, null, null, new jb1(this.z, uv6Var, iB, jy1Var, w21VarM, (v60) wq6Var.z, wq6Var.x), this, this.E, j, this.A, this.B, this.C, this.D, false, null);
                arrayList.add(sg0Var2);
                tc6VarArr[i] = sg0Var2;
                zArr2[i] = true;
            }
            i2 = i + 1;
            arrayList2 = arrayList;
        }
        ArrayList arrayList3 = arrayList2;
        sg0[] sg0VarArr = new sg0[arrayList3.size()];
        this.J = sg0VarArr;
        arrayList3.toArray(sg0VarArr);
        AbstractList abstractListE = e74.E(arrayList3, new a66(13));
        this.G.getClass();
        this.K = new po0(arrayList3, abstractListE);
        return j;
    }

    @Override // defpackage.gj6
    public final long g() {
        return this.K.g();
    }

    @Override // defpackage.fj6
    public final void h(gj6 gj6Var) {
        j64 j64Var = this.H;
        j64Var.getClass();
        j64Var.h(this);
    }

    @Override // defpackage.k64
    public final void i() {
        this.z.b();
    }

    @Override // defpackage.k64
    public final long k(long j) {
        for (sg0 sg0Var : this.J) {
            sg0Var.D(j);
        }
        return j;
    }

    @Override // defpackage.k64
    public final long n() {
        return -9223372036854775807L;
    }

    @Override // defpackage.k64
    public final void p(j64 j64Var, long j) {
        this.H = j64Var;
        j64Var.b(this);
    }

    @Override // defpackage.k64
    public final nd7 q() {
        return this.F;
    }

    @Override // defpackage.gj6
    public final boolean r(hv3 hv3Var) {
        return this.K.r(hv3Var);
    }

    @Override // defpackage.gj6
    public final long s() {
        return this.K.s();
    }

    @Override // defpackage.k64
    public final void t(long j, boolean z) {
        for (sg0 sg0Var : this.J) {
            sg0Var.t(j, z);
        }
    }

    @Override // defpackage.gj6
    public final void x(long j) {
        this.K.x(j);
    }
}
