package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class d94 implements bs0 {
    public final /* synthetic */ b64 A;
    public final /* synthetic */ int x;
    public final /* synthetic */ qi2 y;
    public final /* synthetic */ au3 z;

    public /* synthetic */ d94(qi2 qi2Var, au3 au3Var, b64 b64Var, int i) {
        this.x = i;
        this.y = qi2Var;
        this.z = au3Var;
        this.A = b64Var;
    }

    public final void accept(Object obj) {
        int i = this.x;
        b64 b64Var = this.A;
        au3 au3Var = this.z;
        qi2 qi2Var = this.y;
        g94 g94Var = (g94) obj;
        switch (i) {
            case 0:
                g94Var.v(qi2Var.y, (z84) qi2Var.z, au3Var, b64Var);
                break;
            default:
                g94Var.r(qi2Var.y, (z84) qi2Var.z, au3Var, b64Var);
                break;
        }
    }
}
