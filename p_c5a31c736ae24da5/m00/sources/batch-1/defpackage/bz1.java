package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class bz1 implements x26 {
    public final /* synthetic */ List A;
    public final /* synthetic */ vx5 x;
    public final /* synthetic */ cd5 y;
    public final /* synthetic */ wx5 z;

    public bz1(vx5 vx5Var, cd5 cd5Var, wx5 wx5Var, List list) {
        this.x = vx5Var;
        this.y = cd5Var;
        this.z = wx5Var;
        this.A = list;
    }

    @Override // defpackage.x26
    public final boolean d(Object obj, Object obj2, h77 h77Var, u21 u21Var) {
        obj2.getClass();
        h77Var.getClass();
        u21Var.getClass();
        wx5 wx5Var = this.z;
        int i = wx5Var.x + 1;
        wx5Var.x = i;
        vx5 vx5Var = this.x;
        if (!vx5Var.x && i == this.A.size()) {
            vx5Var.x = true;
            this.y.a(true);
        }
        return true;
    }

    @Override // defpackage.x26
    public final boolean k(yn2 yn2Var, Object obj, h77 h77Var) {
        h77Var.getClass();
        vx5 vx5Var = this.x;
        if (!vx5Var.x) {
            vx5Var.x = true;
            this.y.a(false);
        }
        return true;
    }
}
