package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class d84 implements t84, u84 {
    public final /* synthetic */ int x;
    public final /* synthetic */ x84 y;
    public final /* synthetic */ int z;

    public /* synthetic */ d84(x84 x84Var, int i, int i2) {
        this.x = i2;
        this.y = x84Var;
        this.z = i;
    }

    public void a(p75 p75Var, r64 r64Var, List list) {
        int i = this.x;
        int i2 = this.z;
        x84 x84Var = this.y;
        switch (i) {
            case 1:
                p75Var.W(x84Var.J(r64Var, p75Var, i2), list);
                break;
            case 2:
                x84Var.getClass();
                if (list.size() != 1) {
                    p75Var.I(x84Var.J(r64Var, p75Var, i2), x84Var.J(r64Var, p75Var, i2 + 1), list);
                } else {
                    p75Var.A0(x84Var.J(r64Var, p75Var, i2), (y54) list.get(0));
                }
                break;
            default:
                p75Var.W(x84Var.J(r64Var, p75Var, i2), list);
                break;
        }
    }

    public void b(p75 p75Var, r64 r64Var) {
        int i = this.x;
        int i2 = this.z;
        x84 x84Var = this.y;
        switch (i) {
            case 0:
                p75Var.T(x84Var.J(r64Var, p75Var, i2));
                break;
            default:
                p75Var.L(x84Var.J(r64Var, p75Var, i2));
                break;
        }
    }
}
