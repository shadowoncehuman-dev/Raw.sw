package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class mw6 implements pj2 {
    public final /* synthetic */ int x;
    public final /* synthetic */ wx5 y;

    public /* synthetic */ mw6(wx5 wx5Var, int i) {
        this.x = i;
        this.y = wx5Var;
    }

    public final Object invoke() {
        int i;
        int i2 = this.x;
        wx5 wx5Var = this.y;
        switch (i2) {
            case 0:
                i = wx5Var.x;
                wx5Var.x = i + 1;
                break;
            default:
                i = wx5Var.x;
                wx5Var.x = i + 1;
                break;
        }
        return Integer.valueOf(i);
    }
}
