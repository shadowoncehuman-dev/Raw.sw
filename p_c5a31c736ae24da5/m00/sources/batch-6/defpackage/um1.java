package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class um1 implements Runnable {
    public final /* synthetic */ int x;
    public final /* synthetic */ wm1 y;
    public final /* synthetic */ xm1 z;

    public /* synthetic */ um1(wm1 wm1Var, xm1 xm1Var, int i) {
        this.x = i;
        this.y = wm1Var;
        this.z = xm1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.x;
        xm1 xm1Var = this.z;
        wm1 wm1Var = this.y;
        switch (i) {
            case 0:
                xm1Var.K(wm1Var.a, wm1Var.b);
                break;
            default:
                xm1Var.z(wm1Var.a, wm1Var.b);
                break;
        }
    }
}
