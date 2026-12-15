package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class pf2 implements Runnable {
    public final /* synthetic */ int x;
    public final /* synthetic */ uf2 y;

    public /* synthetic */ pf2(int i, uf2 uf2Var) {
        this.x = i;
        this.y = uf2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.x;
        uf2 uf2Var = this.y;
        switch (i) {
            case 0:
                uf2Var.Z();
                break;
            default:
                uf2Var.k(false);
                break;
        }
    }
}
