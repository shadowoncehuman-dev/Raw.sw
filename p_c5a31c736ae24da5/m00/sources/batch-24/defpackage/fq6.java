package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class fq6 extends jd1 implements ri7 {
    public final bq6 y;
    public final vn3 z;

    public fq6(bq6 bq6Var, vn3 vn3Var) {
        bq6Var.getClass();
        vn3Var.getClass();
        this.y = bq6Var;
        this.z = vn3Var;
    }

    @Override // defpackage.ri7
    public final vn3 j() {
        return this.z;
    }

    @Override // defpackage.bq6
    /* JADX INFO: renamed from: o0 */
    public final bq6 h0(boolean z) {
        ln7 ln7VarD = sn2.D(this.y.h0(z), this.z.d0().h0(z));
        ln7VarD.getClass();
        return (bq6) ln7VarD;
    }

    @Override // defpackage.bq6
    /* JADX INFO: renamed from: q0 */
    public final bq6 k0(zg7 zg7Var) {
        zg7Var.getClass();
        ln7 ln7VarD = sn2.D(this.y.k0(zg7Var), this.z);
        ln7VarD.getClass();
        return (bq6) ln7VarD;
    }

    @Override // defpackage.jd1
    public final bq6 r0() {
        return this.y;
    }

    @Override // defpackage.bq6
    public final String toString() {
        return "[@EnhancedForWarnings(" + this.z + ")] " + this.y;
    }

    @Override // defpackage.jd1
    public final jd1 u0(bq6 bq6Var) {
        return new fq6(bq6Var, this.z);
    }

    @Override // defpackage.jd1
    /* JADX INFO: renamed from: v0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final fq6 S(bo3 bo3Var) {
        bo3Var.getClass();
        bq6 bq6Var = this.y;
        bq6Var.getClass();
        vn3 vn3Var = this.z;
        vn3Var.getClass();
        return new fq6(bq6Var, vn3Var);
    }

    @Override // defpackage.ri7
    public final ln7 y() {
        return this.y;
    }
}
