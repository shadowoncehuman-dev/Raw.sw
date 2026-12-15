package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class eh6 implements Runnable {
    public final /* synthetic */ int x;
    public final /* synthetic */ gz0 y;

    public /* synthetic */ eh6(gz0 gz0Var, int i) {
        this.x = i;
        this.y = gz0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.x;
        gz0 gz0Var = this.y;
        switch (i) {
            case 0:
                gz0Var.t();
                break;
            default:
                sy0 sy0Var = ((oh6) gz0Var).q0;
                if (sy0Var instanceof f37) {
                    sy0Var.b(null);
                }
                break;
        }
    }
}
