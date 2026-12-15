package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class qc5 implements tc6 {
    public final int x;
    public final /* synthetic */ sc5 y;

    public qc5(sc5 sc5Var, int i) {
        this.y = sc5Var;
        this.x = i;
    }

    public final void b() throws IOException {
        int i = this.x;
        sc5 sc5Var = this.y;
        sc5Var.S[i].z();
        t58 t58Var = sc5Var.J;
        int iT = sc5Var.A.t(sc5Var.c0);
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
    }

    public final boolean h() {
        sc5 sc5Var = this.y;
        return !sc5Var.G() && sc5Var.S[this.x].x(sc5Var.m0);
    }

    public final int l(long j) {
        sc5 sc5Var = this.y;
        if (sc5Var.G()) {
            return 0;
        }
        int i = this.x;
        sc5Var.B(i);
        rc6 rc6Var = sc5Var.S[i];
        int iV = rc6Var.v(j, sc5Var.m0);
        rc6Var.G(iV);
        if (iV == 0) {
            sc5Var.C(i);
        }
        return iV;
    }

    public final int o(d68 d68Var, i61 i61Var, int i) {
        sc5 sc5Var = this.y;
        if (sc5Var.G()) {
            return -3;
        }
        int i2 = this.x;
        sc5Var.B(i2);
        int iC = sc5Var.S[i2].C(d68Var, i61Var, i, sc5Var.m0);
        if (iC == -3) {
            sc5Var.C(i2);
        }
        return iC;
    }
}
