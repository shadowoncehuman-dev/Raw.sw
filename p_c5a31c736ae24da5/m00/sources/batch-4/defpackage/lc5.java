package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class lc5 implements Runnable {
    public final /* synthetic */ int x;
    public final /* synthetic */ sc5 y;

    public /* synthetic */ lc5(sc5 sc5Var, int i) {
        this.x = i;
        this.y = sc5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.x;
        sc5 sc5Var = this.y;
        switch (i) {
            case 0:
                sc5Var.h0 = true;
                break;
            case 1:
                sc5Var.A();
                break;
            default:
                if (!sc5Var.n0) {
                    j64 j64Var = sc5Var.P;
                    j64Var.getClass();
                    j64Var.h(sc5Var);
                }
                break;
        }
    }
}
