package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class p74 implements Runnable {
    public final /* synthetic */ int x;
    public final /* synthetic */ x74 y;
    public final /* synthetic */ p75 z;

    public /* synthetic */ p74(x74 x74Var, p75 p75Var, int i) {
        this.x = i;
        this.y = x74Var;
        this.z = p75Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.x;
        p75 p75Var = this.z;
        x74 x74Var = this.y;
        switch (i) {
            case 0:
                x74Var.k.e0(x74Var.F(p75Var));
                x74Var.i.t(p75Var.k().a(17) ? p75Var.y0() : kb7.a);
                break;
            default:
                x74Var.k.e0(x74Var.F(p75Var));
                break;
        }
    }
}
