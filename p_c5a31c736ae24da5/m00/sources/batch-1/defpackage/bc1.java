package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class bc1 extends ac1 {
    public final boolean B;
    public final wb1 C;
    public final boolean D;
    public final boolean E;
    public final boolean F;
    public final int G;
    public final int H;
    public final int I;
    public final int J;
    public final int K;
    public final int L;
    public final int M;
    public final boolean N;
    public final int O;
    public final boolean P;
    public final int Q;
    public final boolean R;
    public final boolean S;
    public final int T;

    /* JADX WARN: Code duplicated, block: B:127:0x0181 */
    /* JADX WARN: Code duplicated, block: B:25:0x0044 */
    /* JADX WARN: Code duplicated, block: B:45:0x0072 */
    public bc1(int i, md7 md7Var, int i2, wb1 wb1Var, int i3, String str, int i4, boolean z) {
        boolean z2;
        boolean z3;
        int i5;
        int iC;
        int i6;
        int i7;
        ue2 ue2Var;
        int i8;
        int i9;
        int i10;
        ue2 ue2Var2;
        int i11;
        int i12;
        int i13;
        super(i, md7Var, i2);
        this.C = wb1Var;
        boolean z4 = wb1Var.x0;
        e33 e33Var = ((vd7) wb1Var).m;
        e33 e33Var2 = ((vd7) wb1Var).o;
        int i14 = z4 ? 24 : 16;
        int i15 = 0;
        this.P = false;
        if (!z || (((i11 = (ue2Var2 = this.A).u) != -1 && i11 > ((vd7) wb1Var).a) || ((i12 = ue2Var2.v) != -1 && i12 > ((vd7) wb1Var).b))) {
            z2 = false;
        } else {
            float f = ue2Var2.y;
            if ((f == -1.0f || f <= ((vd7) wb1Var).c) && ((i13 = ue2Var2.j) == -1 || i13 <= ((vd7) wb1Var).d)) {
                z2 = true;
            } else {
                z2 = false;
            }
        }
        this.B = z2;
        if (!z || (((i8 = (ue2Var = this.A).u) != -1 && i8 < ((vd7) wb1Var).e) || ((i9 = ue2Var.v) != -1 && i9 < ((vd7) wb1Var).f))) {
            z3 = false;
        } else {
            float f2 = ue2Var.y;
            if ((f2 == -1.0f || f2 >= ((vd7) wb1Var).g) && ((i10 = ue2Var.j) == -1 || i10 >= ((vd7) wb1Var).h)) {
                z3 = true;
            } else {
                z3 = false;
            }
        }
        this.D = z3;
        this.E = py.n(i3, false);
        ue2 ue2Var3 = this.A;
        float f3 = ue2Var3.y;
        this.F = f3 != -1.0f && f3 >= 10.0f;
        this.G = ue2Var3.j;
        int i16 = ue2Var3.u;
        this.H = (i16 == -1 || (i7 = ue2Var3.v) == -1) ? -1 : i16 * i7;
        int i17 = 0;
        while (true) {
            i5 = Integer.MAX_VALUE;
            if (i17 >= e33Var2.size()) {
                iC = 0;
                i17 = Integer.MAX_VALUE;
                break;
            } else {
                iC = cc1.c(this.A, (String) e33Var2.get(i17), false);
                if (iC > 0) {
                    break;
                } else {
                    i17++;
                }
            }
        }
        this.J = i17;
        this.K = iC;
        int i18 = this.A.f;
        int i19 = ((vd7) wb1Var).p;
        jy4 jy4Var = cc1.k;
        this.L = (i18 == 0 || i18 != i19) ? Integer.bitCount(i18 & i19) : Integer.MAX_VALUE;
        int i20 = this.A.f;
        this.N = i20 == 0 || (i20 & 1) != 0;
        this.O = cc1.c(this.A, str, cc1.f(str) == null);
        for (int i21 = 0; i21 < e33Var.size(); i21++) {
            String str2 = this.A.n;
            if (str2 != null && str2.equals(e33Var.get(i21))) {
                i5 = i21;
                break;
            }
        }
        this.I = i5;
        this.M = cc1.a(this.A, ((vd7) wb1Var).n);
        this.R = (i3 & 384) == 128;
        this.S = (i3 & 64) == 64;
        ue2 ue2Var4 = this.A;
        String str3 = ue2Var4.n;
        if (str3 != null) {
            i6 = 4;
            switch (str3) {
                case "video/dolby-vision":
                    i6 = 5;
                    break;
                case "video/av01":
                    break;
                case "video/hevc":
                    i6 = 3;
                    break;
                case "video/avc":
                    i6 = 1;
                    break;
                case "video/x-vnd.on2.vp9":
                    i6 = 2;
                    break;
                default:
                    i6 = 0;
                    break;
            }
        } else {
            i6 = 0;
        }
        this.T = i6;
        boolean z5 = this.B;
        wb1 wb1Var2 = this.C;
        if ((ue2Var4.f & 16384) == 0 && py.n(i3, wb1Var2.B0) && (z5 || wb1Var2.w0)) {
            i15 = (!py.n(i3, false) || !this.D || !z5 || ue2Var4.j == -1 || ((vd7) wb1Var2).G || ((vd7) wb1Var2).F || (i14 & i3) == 0) ? 1 : 2;
        }
        this.Q = i15;
    }

    public static int c(bc1 bc1Var, bc1 bc1Var2) {
        ym0 ym0VarC = ym0.a.c(bc1Var.E, bc1Var2.E);
        Integer numValueOf = Integer.valueOf(bc1Var.J);
        Integer numValueOf2 = Integer.valueOf(bc1Var2.J);
        hl4 hl4Var = hl4.z;
        ym0 ym0VarB = ym0VarC.b(numValueOf, numValueOf2, hl4Var).a(bc1Var.K, bc1Var2.K).a(bc1Var.L, bc1Var2.L).b(Integer.valueOf(bc1Var.M), Integer.valueOf(bc1Var2.M), hl4Var).c(bc1Var.N, bc1Var2.N).a(bc1Var.O, bc1Var2.O).c(bc1Var.F, bc1Var2.F).c(bc1Var.B, bc1Var2.B).c(bc1Var.D, bc1Var2.D).b(Integer.valueOf(bc1Var.I), Integer.valueOf(bc1Var2.I), hl4Var);
        boolean z = bc1Var.R;
        ym0 ym0VarC2 = ym0VarB.c(z, bc1Var2.R);
        boolean z2 = bc1Var.S;
        ym0 ym0VarC3 = ym0VarC2.c(z2, bc1Var2.S);
        if (z && z2) {
            ym0VarC3 = ym0VarC3.a(bc1Var.T, bc1Var2.T);
        }
        return ym0VarC3.e();
    }

    @Override // defpackage.ac1
    public final int a() {
        return this.Q;
    }

    @Override // defpackage.ac1
    public final boolean b(ac1 ac1Var) {
        bc1 bc1Var = (bc1) ac1Var;
        if (!this.P && !Objects.equals(this.A.n, bc1Var.A.n)) {
            return false;
        }
        this.C.getClass();
        return this.R == bc1Var.R && this.S == bc1Var.S;
    }
}
