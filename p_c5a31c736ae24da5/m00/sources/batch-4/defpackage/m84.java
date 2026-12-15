package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class m84 implements Runnable {
    public final /* synthetic */ l74 A;
    public final /* synthetic */ int B;
    public final /* synthetic */ v84 C;
    public final /* synthetic */ x84 x;
    public final /* synthetic */ r64 y;
    public final /* synthetic */ int z;

    public /* synthetic */ m84(x84 x84Var, r64 r64Var, int i, l74 l74Var, int i2, v84 v84Var) {
        this.x = x84Var;
        this.y = r64Var;
        this.z = i;
        this.A = l74Var;
        this.B = i2;
        this.C = v84Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        r57 r57Var = this.x.h;
        r64 r64Var = this.y;
        int i = this.z;
        boolean zK = r57Var.K(r64Var, i);
        l74 l74Var = this.A;
        int i2 = this.B;
        if (!zK) {
            x84.O(l74Var, r64Var, i2, new vk6(-4));
            return;
        }
        wo4 wo4Var = l74Var.e;
        l74Var.s(r64Var);
        wo4Var.getClass();
        v84 v84Var = this.C;
        if (i != 27) {
            r57Var.e(r64Var, i, new q84(v84Var, l74Var, r64Var, i2));
        } else {
            v84Var.m(l74Var, r64Var, i2);
            r57Var.e(r64Var, i, new p84());
        }
    }
}
