package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class sp0 implements pj2 {
    public final /* synthetic */ int x;
    public final /* synthetic */ be1 y;
    public final /* synthetic */ String z;

    public /* synthetic */ sp0(be1 be1Var, String str, int i) {
        this.x = i;
        this.y = be1Var;
        this.z = str;
    }

    public final Object invoke() {
        int i = this.x;
        String str = this.z;
        be1 be1Var = this.y;
        switch (i) {
            case 0:
                w76 w76VarC = be1Var.c(str);
                v05.K(w76VarC, "PRAGMA query_only = 1");
                return w76VarC;
            default:
                return be1Var.c(str);
        }
    }
}
