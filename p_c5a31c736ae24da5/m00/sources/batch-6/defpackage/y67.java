package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class y67 extends bv4 {
    public final /* synthetic */ int b;
    public final /* synthetic */ z67 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y67(z67 z67Var) {
        super(a77.y);
        this.b = 1;
        this.c = z67Var;
    }

    public final void a(wj3 wj3Var, Object obj, Object obj2) {
        int i = this.b;
        z67 z67Var = this.c;
        wj3Var.getClass();
        switch (i) {
            case 0:
                if (!t73.d((String) obj2, (String) obj)) {
                    z67Var.g = true;
                }
                break;
            case 1:
                if (((a77) obj2) != ((a77) obj)) {
                    z67Var.g = true;
                }
                break;
            default:
                if (!t73.d((String) obj2, (String) obj)) {
                    z67Var.g = true;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ y67(z67 z67Var, int i) {
        super(null);
        this.b = i;
        this.c = z67Var;
    }
}
