package defpackage;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class w01 extends n0 {
    public final /* synthetic */ int y;
    public int z;

    public w01(y[] yVarArr, int i) {
        this.y = i;
        this.x = yVarArr;
    }

    public final void h(no2 no2Var, boolean z) {
        int i = 0;
        switch (this.y) {
            case 0:
                no2Var.m0(48, z);
                u01 u01VarU = no2Var.U();
                int length = this.x.length;
                if (this.z >= 0 || length > 16) {
                    no2Var.h0(x());
                    while (i < length) {
                        this.x[i].b().m().h(u01VarU, true);
                        i++;
                    }
                } else {
                    l0[] l0VarArr = new l0[length];
                    int iJ = 0;
                    for (int i2 = 0; i2 < length; i2++) {
                        l0 l0VarM = this.x[i2].b().m();
                        l0VarArr[i2] = l0VarM;
                        iJ += l0VarM.j(true);
                    }
                    this.z = iJ;
                    no2Var.h0(iJ);
                    while (i < length) {
                        l0VarArr[i].h(u01VarU, true);
                        i++;
                    }
                }
                break;
            default:
                no2Var.m0(48, z);
                h11 h11VarV = no2Var.V();
                int length2 = this.x.length;
                if (this.z >= 0 || length2 > 16) {
                    no2Var.h0(y());
                    while (i < length2) {
                        h11VarV.n0(this.x[i].b());
                        i++;
                    }
                } else {
                    l0[] l0VarArr2 = new l0[length2];
                    int iJ2 = 0;
                    for (int i3 = 0; i3 < length2; i3++) {
                        l0 l0VarN = this.x[i3].b().n();
                        l0VarArr2[i3] = l0VarN;
                        iJ2 += l0VarN.j(true);
                    }
                    this.z = iJ2;
                    no2Var.h0(iJ2);
                    while (i < length2) {
                        h11VarV.n0(l0VarArr2[i]);
                        i++;
                    }
                }
                break;
        }
    }

    public final int j(boolean z) {
        switch (this.y) {
            case 0:
                return no2.X(x(), z);
            default:
                return no2.X(y(), z);
        }
    }

    @Override // defpackage.n0
    public l0 m() {
        switch (this.y) {
            case 0:
                return this;
            default:
                return super.m();
        }
    }

    @Override // defpackage.n0
    public final l0 n() {
        int i = this.y;
        return this;
    }

    @Override // defpackage.n0
    public final v t() {
        switch (this.y) {
            case 0:
                return new l01(dv.r(o()), 0);
            default:
                return new l01(dv.r(o()), 1);
        }
    }

    @Override // defpackage.n0
    public final i0 u() {
        switch (this.y) {
            case 0:
                break;
        }
        return new t01(gv.o(r()));
    }

    @Override // defpackage.n0
    public final o0 v() {
        switch (this.y) {
            case 0:
                break;
        }
        return new x01(this.x);
    }

    public int x() {
        if (this.z < 0) {
            int length = this.x.length;
            int iJ = 0;
            for (int i = 0; i < length; i++) {
                iJ += this.x[i].b().m().j(true);
            }
            this.z = iJ;
        }
        return this.z;
    }

    public int y() {
        if (this.z < 0) {
            int length = this.x.length;
            int iJ = 0;
            for (int i = 0; i < length; i++) {
                iJ += this.x[i].b().n().j(true);
            }
            this.z = iJ;
        }
        return this.z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w01(y yVar, int i) {
        super(yVar);
        this.y = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w01(z zVar, int i) {
        super(zVar);
        this.y = i;
    }

    public /* synthetic */ w01() {
        this.y = 1;
    }
}
