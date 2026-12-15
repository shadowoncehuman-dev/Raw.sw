package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class db2 extends ab2 implements ri7 {
    public final ab2 A;
    public final vn3 B;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public db2(ab2 ab2Var, vn3 vn3Var) {
        super(ab2Var.y, ab2Var.z);
        ab2Var.getClass();
        vn3Var.getClass();
        this.A = ab2Var;
        this.B = vn3Var;
    }

    @Override // defpackage.vn3
    /* JADX INFO: renamed from: S */
    public final vn3 i0(bo3 bo3Var) {
        bo3Var.getClass();
        ab2 ab2Var = this.A;
        ab2Var.getClass();
        vn3 vn3Var = this.B;
        vn3Var.getClass();
        return new db2(ab2Var, vn3Var);
    }

    @Override // defpackage.ln7
    public final ln7 h0(boolean z) {
        return sn2.D(this.A.h0(z), this.B.d0().h0(z));
    }

    @Override // defpackage.ln7
    /* JADX INFO: renamed from: i0 */
    public final ln7 S(bo3 bo3Var) {
        bo3Var.getClass();
        ab2 ab2Var = this.A;
        ab2Var.getClass();
        vn3 vn3Var = this.B;
        vn3Var.getClass();
        return new db2(ab2Var, vn3Var);
    }

    @Override // defpackage.ri7
    public final vn3 j() {
        return this.B;
    }

    @Override // defpackage.ln7
    public final ln7 k0(zg7 zg7Var) {
        zg7Var.getClass();
        return sn2.D(this.A.k0(zg7Var), this.B);
    }

    @Override // defpackage.ab2
    public final bq6 o0() {
        return this.A.o0();
    }

    @Override // defpackage.ab2
    public final String q0(se1 se1Var, se1 se1Var2) {
        p30 p30Var = se1Var2.a.m;
        wj3 wj3Var = ve1.Y[11];
        p30Var.getClass();
        wj3Var.getClass();
        return ((Boolean) p30Var.a).booleanValue() ? se1Var.W(this.B) : this.A.q0(se1Var, se1Var2);
    }

    @Override // defpackage.ab2
    public final String toString() {
        return "[@EnhancedForWarnings(" + this.B + ")] " + this.A;
    }

    @Override // defpackage.ri7
    public final ln7 y() {
        return this.A;
    }
}
