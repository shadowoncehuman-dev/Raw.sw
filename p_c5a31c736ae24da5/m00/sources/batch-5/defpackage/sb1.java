package defpackage;

import android.content.res.Resources;
import android.text.TextUtils;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class sb1 extends ac1 implements Comparable {
    public final int B;
    public final boolean C;
    public final String D;
    public final wb1 E;
    public final boolean F;
    public final int G;
    public final int H;
    public final int I;
    public final int J;
    public final boolean K;
    public final boolean L;
    public final int M;
    public final int N;
    public final boolean O;
    public final int P;
    public final int Q;
    public final int R;
    public final int S;
    public final boolean T;
    public final boolean U;
    public final boolean V;

    /* JADX WARN: Code duplicated, block: B:120:0x0190 */
    /* JADX WARN: Code duplicated, block: B:49:0x00b1 */
    /* JADX WARN: Code duplicated, block: B:85:0x013a */
    /* JADX WARN: Code duplicated, block: B:86:0x013c */
    /* JADX WARN: Code duplicated, block: B:89:0x0145 */
    /* JADX WARN: Code duplicated, block: B:90:0x0147 */
    public sb1(int i, md7 md7Var, int i2, wb1 wb1Var, int i3, boolean z, rb1 rb1Var, int i4) {
        int i5;
        int iC;
        boolean z2;
        int iC2;
        boolean z3;
        boolean z4;
        boolean z5;
        super(i, md7Var, i2);
        this.E = wb1Var;
        boolean z6 = wb1Var.z0;
        e33 e33Var = ((vd7) wb1Var).v;
        e33 e33Var2 = ((vd7) wb1Var).q;
        int i6 = z6 ? 24 : 16;
        int i7 = 0;
        this.K = false;
        this.D = cc1.f(((ac1) this).A.d);
        this.F = py.n(i3, false);
        int i8 = 0;
        while (true) {
            i5 = Integer.MAX_VALUE;
            if (i8 >= e33Var2.size()) {
                iC = 0;
                i8 = Integer.MAX_VALUE;
                break;
            } else {
                iC = cc1.c(((ac1) this).A, (String) e33Var2.get(i8), false);
                if (iC > 0) {
                    break;
                } else {
                    i8++;
                }
            }
        }
        this.H = i8;
        this.G = iC;
        int i9 = ((ac1) this).A.f;
        int i10 = ((vd7) wb1Var).s;
        this.I = (i9 == 0 || i9 != i10) ? Integer.bitCount(i9 & i10) : Integer.MAX_VALUE;
        this.J = cc1.a(((ac1) this).A, ((vd7) wb1Var).r);
        ue2 ue2Var = ((ac1) this).A;
        int i11 = ue2Var.f;
        this.L = i11 == 0 || (i11 & 1) != 0;
        this.O = (ue2Var.e & 1) != 0;
        String str = ue2Var.n;
        if (str != null) {
            switch (str) {
                case "audio/eac3-joc":
                case "audio/ac4":
                case "audio/iamf":
                    z2 = true;
                    break;
                default:
                    z2 = false;
                    break;
            }
        } else {
            z2 = false;
        }
        this.V = z2;
        int i12 = ue2Var.F;
        this.P = i12;
        this.Q = ue2Var.G;
        int i13 = ue2Var.j;
        this.R = i13;
        this.C = (i13 == -1 || i13 <= ((vd7) wb1Var).u) && (i12 == -1 || i12 <= ((vd7) wb1Var).t) && rb1Var.apply(ue2Var);
        String[] strArrSplit = Resources.getSystem().getConfiguration().getLocales().toLanguageTags().split(",", -1);
        for (int i14 = 0; i14 < strArrSplit.length; i14++) {
            strArrSplit[i14] = sq7.P(strArrSplit[i14]);
        }
        int i15 = 0;
        while (true) {
            if (i15 < strArrSplit.length) {
                iC2 = cc1.c(((ac1) this).A, strArrSplit[i15], false);
                if (iC2 <= 0) {
                    i15++;
                }
            } else {
                iC2 = 0;
                i15 = Integer.MAX_VALUE;
            }
        }
        this.M = i15;
        this.N = iC2;
        for (int i16 = 0; i16 < e33Var.size(); i16++) {
            String str2 = ((ac1) this).A.n;
            if (str2 != null && str2.equals(e33Var.get(i16))) {
                i5 = i16;
                this.S = i5;
                if ((i3 & 384) == 128) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                this.T = z3;
                if ((i3 & 64) == 64) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                this.U = z4;
                ue2 ue2Var2 = ((ac1) this).A;
                boolean z7 = this.C;
                wb1 wb1Var2 = this.E;
                z5 = wb1Var2.B0;
                td7 td7Var = ((vd7) wb1Var2).w;
                if (py.n(i3, z5) && ((z7 || wb1Var2.y0) && (td7Var.a != 2 || cc1.h(wb1Var2, i3, ue2Var2)))) {
                    if (py.n(i3, false) || !z7 || ue2Var2.j == -1 || ((vd7) wb1Var2).G || ((vd7) wb1Var2).F || ((!wb1Var2.C0 && z) || td7Var.a == 2 || (i6 & i3) == 0)) {
                        i7 = 1;
                    } else {
                        i7 = 2;
                    }
                }
                this.B = i7;
            }
        }
        this.S = i5;
        if ((i3 & 384) == 128) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.T = z3;
        if ((i3 & 64) == 64) {
            z4 = true;
        } else {
            z4 = false;
        }
        this.U = z4;
        ue2 ue2Var3 = ((ac1) this).A;
        boolean z8 = this.C;
        wb1 wb1Var3 = this.E;
        z5 = wb1Var3.B0;
        td7 td7Var2 = ((vd7) wb1Var3).w;
        if (py.n(i3, z5)) {
            if (py.n(i3, false)) {
                i7 = 1;
            } else {
                i7 = 1;
            }
        }
        this.B = i7;
    }

    public final int a() {
        return this.B;
    }

    public final boolean b(ac1 ac1Var) {
        int i;
        String str;
        sb1 sb1Var = (sb1) ac1Var;
        ue2 ue2Var = ((ac1) sb1Var).A;
        this.E.getClass();
        ue2 ue2Var2 = ((ac1) this).A;
        int i2 = ue2Var2.F;
        if (i2 == -1 || i2 != ue2Var.F) {
            return false;
        }
        return (this.K || ((str = ue2Var2.n) != null && TextUtils.equals(str, ue2Var.n))) && (i = ue2Var2.G) != -1 && i == ue2Var.G && this.T == sb1Var.T && this.U == sb1Var.U;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
    public final int compareTo(sb1 sb1Var) {
        boolean z = this.F;
        boolean z2 = this.C;
        jy4 jy4VarA = (z2 && z) ? cc1.k : cc1.k.a();
        boolean z3 = sb1Var.F;
        int i = sb1Var.R;
        ym0 ym0VarC = ym0.a.c(z, z3);
        Integer numValueOf = Integer.valueOf(this.H);
        Integer numValueOf2 = Integer.valueOf(sb1Var.H);
        hl4 hl4Var = hl4.z;
        ym0 ym0VarB = ym0VarC.b(numValueOf, numValueOf2, hl4Var).a(this.G, sb1Var.G).a(this.I, sb1Var.I).b(Integer.valueOf(this.J), Integer.valueOf(sb1Var.J), hl4Var).c(this.O, sb1Var.O).c(this.L, sb1Var.L).b(Integer.valueOf(this.M), Integer.valueOf(sb1Var.M), hl4Var).a(this.N, sb1Var.N).c(z2, sb1Var.C).b(Integer.valueOf(this.S), Integer.valueOf(sb1Var.S), hl4Var);
        boolean z4 = ((vd7) this.E).F;
        int i2 = this.R;
        if (z4) {
            ym0VarB = ym0VarB.b(Integer.valueOf(i2), Integer.valueOf(i), cc1.k.a());
        }
        ym0 ym0VarB2 = ym0VarB.c(this.T, sb1Var.T).c(this.U, sb1Var.U).c(this.V, sb1Var.V).b(Integer.valueOf(this.P), Integer.valueOf(sb1Var.P), jy4VarA).b(Integer.valueOf(this.Q), Integer.valueOf(sb1Var.Q), jy4VarA);
        if (Objects.equals(this.D, sb1Var.D)) {
            ym0VarB2 = ym0VarB2.b(Integer.valueOf(i2), Integer.valueOf(i), jy4VarA);
        }
        return ym0VarB2.e();
    }
}
