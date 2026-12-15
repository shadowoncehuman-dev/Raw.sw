package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class b84 implements t84, u84, bs0 {
    public final /* synthetic */ x84 x;
    public final /* synthetic */ int y;
    public final /* synthetic */ int z;

    public /* synthetic */ b84(x84 x84Var, int i, int i2) {
        this.x = x84Var;
        this.y = i;
        this.z = i2;
    }

    @Override // defpackage.u84
    public void a(p75 p75Var, r64 r64Var, List list) {
        x84 x84Var = this.x;
        p75Var.I(x84Var.J(r64Var, p75Var, this.y), x84Var.J(r64Var, p75Var, this.z), list);
    }

    @Override // defpackage.bs0
    public void accept(Object obj) {
        x84 x84Var = this.x;
        ((l74) x84Var.g.get()).getClass();
        w84 w84Var = x84Var.l;
        if (w84Var != null) {
            w84Var.setFixedSize(this.y, this.z);
        }
    }

    @Override // defpackage.t84
    public void b(p75 p75Var, r64 r64Var) {
        x84 x84Var = this.x;
        p75Var.N(x84Var.J(r64Var, p75Var, this.y), x84Var.J(r64Var, p75Var, this.z));
    }
}
