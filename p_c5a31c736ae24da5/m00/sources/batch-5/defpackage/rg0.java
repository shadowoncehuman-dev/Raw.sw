package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class rg0 implements tc6 {
    public boolean A;
    public final /* synthetic */ sg0 B;
    public final sg0 x;
    public final rc6 y;
    public final int z;

    public rg0(sg0 sg0Var, sg0 sg0Var2, rc6 rc6Var, int i) {
        this.B = sg0Var;
        this.x = sg0Var2;
        this.y = rc6Var;
        this.z = i;
    }

    public final void a() {
        if (this.A) {
            return;
        }
        sg0 sg0Var = this.B;
        qi2 qi2Var = sg0Var.D;
        int[] iArr = sg0Var.y;
        int i = this.z;
        qi2Var.q(iArr[i], sg0Var.z[i], 0, null, sg0Var.Q);
        this.A = true;
    }

    public final boolean h() {
        sg0 sg0Var = this.B;
        return !sg0Var.z() && this.y.x(sg0Var.V);
    }

    public final int l(long j) {
        sg0 sg0Var = this.B;
        if (sg0Var.z()) {
            return 0;
        }
        boolean z = sg0Var.V;
        rc6 rc6Var = this.y;
        int iV = rc6Var.v(j, z);
        vx vxVar = sg0Var.S;
        if (vxVar != null) {
            iV = Math.min(iV, vxVar.e(this.z + 1) - rc6Var.t());
        }
        rc6Var.G(iV);
        if (iV > 0) {
            a();
        }
        return iV;
    }

    public final int o(d68 d68Var, i61 i61Var, int i) {
        sg0 sg0Var = this.B;
        if (sg0Var.z()) {
            return -3;
        }
        vx vxVar = sg0Var.S;
        rc6 rc6Var = this.y;
        if (vxVar != null && vxVar.e(this.z + 1) <= rc6Var.t()) {
            return -3;
        }
        a();
        return rc6Var.C(d68Var, i61Var, i, sg0Var.V);
    }

    public final void b() {
    }
}
