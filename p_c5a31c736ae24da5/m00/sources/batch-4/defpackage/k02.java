package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class k02 implements Runnable {
    public final /* synthetic */ int x;
    public final /* synthetic */ l02 y;

    public /* synthetic */ k02(l02 l02Var, int i) {
        this.x = i;
        this.y = l02Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.x;
        l02 l02Var = this.y;
        switch (i) {
            case 0:
                l02Var.measureAndLayout();
                break;
            default:
                if (l02Var.isAttachedToWindow() && l02Var.isLayoutRequested()) {
                    l02Var.measureAndLayout();
                    break;
                }
                break;
        }
    }
}
