package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class gf1 extends jh0 implements ff1 {
    public final ne5 c0;
    public final wi4 d0;
    public final ki7 e0;
    public final et7 f0;
    public final pf1 g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gf1(if4 if4Var, as0 as0Var, cd cdVar, boolean z, int i, ne5 ne5Var, wi4 wi4Var, ki7 ki7Var, et7 et7Var, pf1 pf1Var, dt6 dt6Var) {
        super(if4Var, as0Var, cdVar, z, i, dt6Var == null ? dt6.l : dt6Var);
        if4Var.getClass();
        cdVar.getClass();
        if (i == 0) {
            throw null;
        }
        ne5Var.getClass();
        wi4Var.getClass();
        ki7Var.getClass();
        et7Var.getClass();
        this.c0 = ne5Var;
        this.d0 = wi4Var;
        this.e0 = ki7Var;
        this.f0 = et7Var;
        this.g0 = pf1Var;
    }

    public final gf1 A1(f51 f51Var, tk2 tk2Var, int i, cd cdVar, dt6 dt6Var) {
        f51Var.getClass();
        if (i == 0) {
            throw null;
        }
        cdVar.getClass();
        gf1 gf1Var = new gf1((if4) f51Var, (as0) tk2Var, cdVar, this.b0, i, this.c0, this.d0, this.e0, this.f0, this.g0, dt6Var);
        gf1Var.T = this.T;
        return gf1Var;
    }

    @Override // defpackage.vk2, defpackage.tk2
    public final boolean E() {
        return false;
    }

    @Override // defpackage.sf1
    public final ki7 F() {
        return this.e0;
    }

    @Override // defpackage.sf1
    public final wi4 M() {
        return this.d0;
    }

    @Override // defpackage.sf1
    public final pf1 O() {
        return this.g0;
    }

    @Override // defpackage.vk2, defpackage.z94
    public final boolean isExternal() {
        return false;
    }

    @Override // defpackage.vk2, defpackage.tk2
    public final boolean isInline() {
        return false;
    }

    @Override // defpackage.vk2, defpackage.tk2
    public final boolean isSuspend() {
        return false;
    }

    @Override // defpackage.jh0, defpackage.vk2
    public final /* bridge */ /* synthetic */ vk2 l1(int i, cd cdVar, f51 f51Var, tk2 tk2Var, vi4 vi4Var, dt6 dt6Var) {
        return A1(f51Var, tk2Var, i, cdVar, dt6Var);
    }

    @Override // defpackage.sf1
    public final s3 u() {
        return this.c0;
    }

    @Override // defpackage.jh0
    /* JADX INFO: renamed from: u1 */
    public final /* bridge */ /* synthetic */ jh0 l1(int i, cd cdVar, f51 f51Var, tk2 tk2Var, vi4 vi4Var, dt6 dt6Var) {
        return A1(f51Var, tk2Var, i, cdVar, dt6Var);
    }
}
