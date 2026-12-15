package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class zf1 extends td5 implements ff1 {
    public final if5 Y;
    public final wi4 Z;
    public final ki7 a0;
    public final et7 b0;
    public final pf1 c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zf1(f51 f51Var, rd5 rd5Var, cd cdVar, ze4 ze4Var, bf1 bf1Var, boolean z, vi4 vi4Var, int i, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, if5 if5Var, wi4 wi4Var, ki7 ki7Var, et7 et7Var, pf1 pf1Var) {
        super(f51Var, rd5Var, cdVar, ze4Var, bf1Var, z, vi4Var, i, dt6.l, z2, z3, z6, z4, z5);
        f51Var.getClass();
        cdVar.getClass();
        ze4Var.getClass();
        bf1Var.getClass();
        vi4Var.getClass();
        if (i == 0) {
            throw null;
        }
        if5Var.getClass();
        wi4Var.getClass();
        ki7Var.getClass();
        et7Var.getClass();
        this.Y = if5Var;
        this.Z = wi4Var;
        this.a0 = ki7Var;
        this.b0 = et7Var;
        this.c0 = pf1Var;
    }

    public final ki7 F() {
        return this.a0;
    }

    public final wi4 M() {
        return this.Z;
    }

    public final pf1 O() {
        return this.c0;
    }

    @Override // defpackage.td5
    public final boolean isExternal() {
        return ya2.E.c(this.Y.A).booleanValue();
    }

    @Override // defpackage.td5
    public final td5 l1(f51 f51Var, ze4 ze4Var, bf1 bf1Var, rd5 rd5Var, int i, vi4 vi4Var) {
        f51Var.getClass();
        ze4Var.getClass();
        bf1Var.getClass();
        if (i == 0) {
            throw null;
        }
        vi4Var.getClass();
        return new zf1(f51Var, rd5Var, getAnnotations(), ze4Var, bf1Var, this.D, vi4Var, i, this.L, this.M, isExternal(), this.P, this.N, this.Y, this.Z, this.a0, this.b0, this.c0);
    }

    public final s3 u() {
        return this.Y;
    }
}
