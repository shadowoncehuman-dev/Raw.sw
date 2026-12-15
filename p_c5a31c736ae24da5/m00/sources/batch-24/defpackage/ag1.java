package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ag1 extends wp6 implements ff1 {
    public final af5 b0;
    public final wi4 c0;
    public final ki7 d0;
    public final et7 e0;
    public final pf1 f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ag1(f51 f51Var, wp6 wp6Var, cd cdVar, vi4 vi4Var, int i, af5 af5Var, wi4 wi4Var, ki7 ki7Var, et7 et7Var, pf1 pf1Var, dt6 dt6Var) {
        super(f51Var, wp6Var, cdVar, vi4Var, i, dt6Var == null ? dt6.l : dt6Var);
        f51Var.getClass();
        cdVar.getClass();
        if (i == 0) {
            throw null;
        }
        af5Var.getClass();
        wi4Var.getClass();
        ki7Var.getClass();
        et7Var.getClass();
        this.b0 = af5Var;
        this.c0 = wi4Var;
        this.d0 = ki7Var;
        this.e0 = et7Var;
        this.f0 = pf1Var;
    }

    @Override // defpackage.sf1
    public final ki7 F() {
        return this.d0;
    }

    @Override // defpackage.sf1
    public final wi4 M() {
        return this.c0;
    }

    @Override // defpackage.sf1
    public final pf1 O() {
        return this.f0;
    }

    @Override // defpackage.wp6, defpackage.vk2
    public final vk2 l1(int i, cd cdVar, f51 f51Var, tk2 tk2Var, vi4 vi4Var, dt6 dt6Var) {
        vi4 vi4Var2;
        f51Var.getClass();
        if (i == 0) {
            throw null;
        }
        cdVar.getClass();
        wp6 wp6Var = (wp6) tk2Var;
        if (vi4Var == null) {
            vi4 name = getName();
            name.getClass();
            vi4Var2 = name;
        } else {
            vi4Var2 = vi4Var;
        }
        ag1 ag1Var = new ag1(f51Var, wp6Var, cdVar, vi4Var2, i, this.b0, this.c0, this.d0, this.e0, this.f0, dt6Var);
        ag1Var.T = this.T;
        return ag1Var;
    }

    @Override // defpackage.sf1
    public final s3 u() {
        return this.b0;
    }
}
