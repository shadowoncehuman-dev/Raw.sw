package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class g74 implements k74, w74 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ boolean x;
    public final /* synthetic */ boolean y;
    public final /* synthetic */ Object z;

    public /* synthetic */ g74(x74 x74Var, y54 y54Var, boolean z, boolean z2) {
        this.z = x74Var;
        this.A = y54Var;
        this.x = z;
        this.y = z2;
    }

    @Override // defpackage.w74
    public void c(r64 r64Var) {
        x74 x74Var = (x74) this.z;
        nl6 nl6VarQ = x74Var.g.q(r64Var, e33.o((y54) this.A), -1, -9223372036854775807L);
        zp0 zp0Var = new zp0();
        zp0Var.A = x74Var;
        zp0Var.z = r64Var;
        zp0Var.x = this.x;
        zp0Var.y = this.y;
        nl6VarQ.h(new jl2(nl6VarQ, 0, zp0Var), zh1.x);
    }

    public void e(q64 q64Var, int i) {
        q64Var.j(i, (uk6) this.z, this.x, this.y, ((r64) this.A).c);
    }

    public /* synthetic */ g74(uk6 uk6Var, boolean z, boolean z2, r64 r64Var) {
        this.z = uk6Var;
        this.x = z;
        this.y = z2;
        this.A = r64Var;
    }
}
