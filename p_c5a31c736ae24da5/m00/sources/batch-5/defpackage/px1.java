package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class px1 implements mt3, bs0 {
    public final /* synthetic */ int x;
    public final /* synthetic */ boolean y;

    public /* synthetic */ px1(int i, boolean z) {
        this.x = i;
        this.y = z;
    }

    public void accept(Object obj) {
        int i = this.x;
        boolean z = this.y;
        p75 p75Var = (p75) obj;
        switch (i) {
            case 2:
                p75Var.S(z);
                break;
            case 3:
                p75Var.o0(z);
                break;
            default:
                p75Var.p(z);
                break;
        }
    }

    public void invoke(Object obj) {
        int i = this.x;
        boolean z = this.y;
        o55 o55Var = (o55) obj;
        switch (i) {
            case 0:
                o55Var.w(z);
                break;
            default:
                o55Var.H(z);
                break;
        }
    }
}
