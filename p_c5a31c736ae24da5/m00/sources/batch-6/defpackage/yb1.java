package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class yb1 extends ac1 implements Comparable {
    public final int B;
    public final boolean C;
    public final boolean D;
    public final boolean E;
    public final int F;
    public final int G;
    public final int H;
    public final int I;
    public final int J;
    public final boolean K;

    public yb1(int i, md7 md7Var, int i2, wb1 wb1Var, int i3, String str, String str2) {
        int iC;
        super(i, md7Var, i2);
        int i4 = 0;
        this.C = py.n(i3, false);
        int i5 = ((ac1) this).A.e;
        int i6 = wb1Var.C;
        e33 e33Var = wb1Var.y;
        int i7 = i5 & (~i6);
        this.D = (i7 & 1) != 0;
        this.E = (i7 & 2) != 0;
        e33 e33VarO = str2 != null ? e33.o(str2) : e33Var.isEmpty() ? e33.o("") : e33Var;
        int i8 = 0;
        while (true) {
            if (i8 >= e33VarO.size()) {
                iC = 0;
                i8 = Integer.MAX_VALUE;
                break;
            } else {
                iC = cc1.c(((ac1) this).A, (String) e33VarO.get(i8), wb1Var.D);
                if (iC > 0) {
                    break;
                } else {
                    i8++;
                }
            }
        }
        this.F = i8;
        this.G = iC;
        int i9 = str2 != null ? 1088 : wb1Var.A;
        int i10 = ((ac1) this).A.f;
        jy4 jy4Var = cc1.k;
        int iBitCount = (i10 == 0 || i10 != i9) ? Integer.bitCount(i9 & i10) : Integer.MAX_VALUE;
        this.H = iBitCount;
        ue2 ue2Var = ((ac1) this).A;
        this.K = (1088 & ue2Var.f) != 0;
        int iA = cc1.a(ue2Var, wb1Var.z);
        this.I = iA;
        int iC2 = cc1.c(((ac1) this).A, str, cc1.f(str) == null);
        this.J = iC2;
        boolean z = iC > 0 || (e33Var.isEmpty() && iBitCount > 0) || ((e33Var.isEmpty() && iA != Integer.MAX_VALUE) || this.D || ((this.E && iC2 > 0) || wb1Var.x));
        if (py.n(i3, wb1Var.B0) && z) {
            i4 = 1;
        }
        this.B = i4;
    }

    public final int a() {
        return this.B;
    }

    public final /* bridge */ /* synthetic */ boolean b(ac1 ac1Var) {
        return false;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
    public final int compareTo(yb1 yb1Var) {
        ym0 ym0VarC = ym0.a.c(this.C, yb1Var.C);
        Integer numValueOf = Integer.valueOf(this.F);
        Integer numValueOf2 = Integer.valueOf(yb1Var.F);
        hl4 hl4Var = hl4.y;
        hl4 hl4Var2 = hl4.z;
        ym0 ym0VarB = ym0VarC.b(numValueOf, numValueOf2, hl4Var2);
        int i = yb1Var.G;
        int i2 = this.G;
        ym0 ym0VarA = ym0VarB.a(i2, i);
        int i3 = yb1Var.H;
        int i4 = this.H;
        ym0 ym0VarC2 = ym0VarA.a(i4, i3).b(Integer.valueOf(this.I), Integer.valueOf(yb1Var.I), hl4Var2).c(this.D, yb1Var.D);
        Boolean boolValueOf = Boolean.valueOf(this.E);
        Boolean boolValueOf2 = Boolean.valueOf(yb1Var.E);
        if (i2 != 0) {
            hl4Var = hl4Var2;
        }
        ym0 ym0VarA2 = ym0VarC2.b(boolValueOf, boolValueOf2, hl4Var).a(this.J, yb1Var.J);
        if (i4 == 0) {
            ym0VarA2 = ym0VarA2.d(this.K, yb1Var.K);
        }
        return ym0VarA2.e();
    }
}
