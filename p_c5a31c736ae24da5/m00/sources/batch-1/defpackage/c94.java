package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class c94 implements bs0 {
    public final /* synthetic */ int A;
    public final /* synthetic */ qi2 x;
    public final /* synthetic */ au3 y;
    public final /* synthetic */ b64 z;

    public /* synthetic */ c94(qi2 qi2Var, au3 au3Var, b64 b64Var, int i) {
        this.x = qi2Var;
        this.y = au3Var;
        this.z = b64Var;
        this.A = i;
    }

    @Override // defpackage.bs0
    public final void accept(Object obj) {
        g94 g94Var = (g94) obj;
        qi2 qi2Var = this.x;
        g94Var.P(qi2Var.y, (z84) qi2Var.z, this.y, this.z, this.A);
    }
}
