package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class cb2 extends ab2 implements uz0 {
    @Override // defpackage.vn3
    /* JADX INFO: renamed from: S */
    public final vn3 i0(bo3 bo3Var) {
        bo3Var.getClass();
        bq6 bq6Var = this.y;
        bq6Var.getClass();
        bq6 bq6Var2 = this.z;
        bq6Var2.getClass();
        return new cb2(bq6Var, bq6Var2);
    }

    @Override // defpackage.ln7
    public final ln7 h0(boolean z) {
        return l70.k(this.y.h0(z), this.z.h0(z));
    }

    @Override // defpackage.ln7
    /* JADX INFO: renamed from: i0 */
    public final ln7 S(bo3 bo3Var) {
        bo3Var.getClass();
        bq6 bq6Var = this.y;
        bq6Var.getClass();
        bq6 bq6Var2 = this.z;
        bq6Var2.getClass();
        return new cb2(bq6Var, bq6Var2);
    }

    @Override // defpackage.ln7
    public final ln7 k0(zg7 zg7Var) {
        zg7Var.getClass();
        return l70.k(this.y.k0(zg7Var), this.z.k0(zg7Var));
    }

    @Override // defpackage.uz0
    public final ln7 m(vn3 vn3Var) {
        ln7 ln7VarK;
        vn3Var.getClass();
        ln7 ln7VarD0 = vn3Var.d0();
        if (ln7VarD0 instanceof ab2) {
            ln7VarK = ln7VarD0;
        } else {
            if (!(ln7VarD0 instanceof bq6)) {
                c82.b();
                return null;
            }
            bq6 bq6Var = (bq6) ln7VarD0;
            ln7VarK = l70.k(bq6Var, bq6Var.h0(true));
        }
        return sn2.r(ln7VarK, ln7VarD0);
    }

    @Override // defpackage.ab2
    public final bq6 o0() {
        return this.y;
    }

    @Override // defpackage.uz0
    public final boolean q() {
        bq6 bq6Var = this.y;
        return (bq6Var.L().a() instanceof ai7) && t73.d(bq6Var.L(), this.z.L());
    }

    @Override // defpackage.ab2
    public final String q0(se1 se1Var, se1 se1Var2) {
        boolean zO = se1Var2.a.o();
        bq6 bq6Var = this.z;
        bq6 bq6Var2 = this.y;
        if (!zO) {
            return se1Var.F(se1Var.W(bq6Var2), se1Var.W(bq6Var), ml6.r(this));
        }
        return "(" + se1Var.W(bq6Var2) + ".." + se1Var.W(bq6Var) + ')';
    }

    @Override // defpackage.ab2
    public final String toString() {
        return "(" + this.y + ".." + this.z + ')';
    }
}
