package defpackage;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class x01 extends o0 {
    public int A;
    public final /* synthetic */ int z = 1;

    public x01(y[] yVarArr) {
        super(false, yVarArr);
        this.A = -1;
    }

    public final void h(no2 no2Var, boolean z) {
        int i = this.z;
        y[] yVarArr = this.x;
        int i2 = 0;
        switch (i) {
            case 0:
                no2Var.m0(49, z);
                u01 u01VarU = no2Var.U();
                int length = yVarArr.length;
                if (this.A >= 0 || length > 16) {
                    no2Var.h0(s());
                    while (i2 < length) {
                        yVarArr[i2].b().m().h(u01VarU, true);
                        i2++;
                    }
                } else {
                    l0[] l0VarArr = new l0[length];
                    int iJ = 0;
                    for (int i3 = 0; i3 < length; i3++) {
                        l0 l0VarM = yVarArr[i3].b().m();
                        l0VarArr[i3] = l0VarM;
                        iJ += l0VarM.j(true);
                    }
                    this.A = iJ;
                    no2Var.h0(iJ);
                    while (i2 < length) {
                        l0VarArr[i2].h(u01VarU, true);
                        i2++;
                    }
                }
                break;
            default:
                no2Var.m0(49, z);
                h11 h11VarV = no2Var.V();
                int length2 = yVarArr.length;
                if (this.A >= 0 || length2 > 16) {
                    no2Var.h0(t());
                    while (i2 < length2) {
                        h11VarV.n0(yVarArr[i2].b());
                        i2++;
                    }
                } else {
                    l0[] l0VarArr2 = new l0[length2];
                    int iJ2 = 0;
                    for (int i4 = 0; i4 < length2; i4++) {
                        l0 l0VarN = yVarArr[i4].b().n();
                        l0VarArr2[i4] = l0VarN;
                        iJ2 += l0VarN.j(true);
                    }
                    this.A = iJ2;
                    no2Var.h0(iJ2);
                    while (i2 < length2) {
                        h11VarV.n0(l0VarArr2[i2]);
                        i2++;
                    }
                }
                break;
        }
    }

    public final int j(boolean z) {
        switch (this.z) {
            case 0:
                return no2.X(s(), z);
            default:
                return no2.X(t(), z);
        }
    }

    @Override // defpackage.o0
    public l0 m() {
        switch (this.z) {
            case 0:
                return this.y != null ? this : super.m();
            default:
                return super.m();
        }
    }

    @Override // defpackage.o0
    public final l0 n() {
        int i = this.z;
        return this;
    }

    public int s() {
        if (this.A < 0) {
            int iJ = 0;
            for (y yVar : this.x) {
                iJ += yVar.b().m().j(true);
            }
            this.A = iJ;
        }
        return this.A;
    }

    public int t() {
        if (this.A < 0) {
            int iJ = 0;
            for (y yVar : this.x) {
                iJ += yVar.b().n().j(true);
            }
            this.A = iJ;
        }
        return this.A;
    }

    public /* synthetic */ x01(z zVar) {
        super(zVar);
    }

    public /* synthetic */ x01(boolean z, y[] yVarArr) {
        super(z, yVarArr);
    }

    public /* synthetic */ x01() {
    }

    public /* synthetic */ x01(y[] yVarArr, y[] yVarArr2) {
        super(yVarArr, yVarArr2);
    }
}
