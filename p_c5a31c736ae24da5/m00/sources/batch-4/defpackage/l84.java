package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class l84 implements Runnable {
    public final /* synthetic */ l74 A;
    public final /* synthetic */ int B;
    public final /* synthetic */ int C;
    public final /* synthetic */ v84 D;
    public final /* synthetic */ x84 x;
    public final /* synthetic */ r64 y;
    public final /* synthetic */ jk6 z;

    public /* synthetic */ l84(x84 x84Var, r64 r64Var, jk6 jk6Var, l74 l74Var, int i, int i2, v84 v84Var) {
        this.x = x84Var;
        this.y = r64Var;
        this.z = jk6Var;
        this.A = l74Var;
        this.B = i;
        this.C = i2;
        this.D = v84Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        r57 r57Var = this.x.h;
        r64 r64Var = this.y;
        if (r57Var.J(r64Var)) {
            jk6 jk6Var = this.z;
            l74 l74Var = this.A;
            int i = this.B;
            if (jk6Var != null) {
                if (!r57Var.O(r64Var, jk6Var)) {
                    x84.O(l74Var, r64Var, i, new vk6(-4));
                    return;
                }
            } else if (!r57Var.N(r64Var, this.C)) {
                x84.O(l74Var, r64Var, i, new vk6(-4));
                return;
            }
            this.D.m(l74Var, r64Var, i);
        }
    }
}
