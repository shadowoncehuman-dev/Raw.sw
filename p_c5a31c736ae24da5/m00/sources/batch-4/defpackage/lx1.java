package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class lx1 implements mt3, bs0 {
    public final /* synthetic */ int x;
    public final /* synthetic */ float y;

    public /* synthetic */ lx1(float f, int i) {
        this.x = i;
        this.y = f;
    }

    public void accept(Object obj) {
        int i = this.x;
        float f = this.y;
        p75 p75Var = (p75) obj;
        switch (i) {
            case 1:
                p75Var.c(f);
                break;
            default:
                p75Var.P(f);
                break;
        }
    }

    public void invoke(Object obj) {
        ((o55) obj).p(this.y);
    }
}
