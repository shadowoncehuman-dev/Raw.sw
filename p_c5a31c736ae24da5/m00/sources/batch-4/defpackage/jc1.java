package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class jc1 implements Runnable {
    public final /* synthetic */ int x;
    public final /* synthetic */ s58 y;

    public /* synthetic */ jc1(s58 s58Var, int i) {
        this.x = i;
        this.y = s58Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.x;
        s58 s58Var = this.y;
        switch (i) {
            case 0:
                ((kc1) s58Var.z).h.b();
                break;
            default:
                ((kc1) s58Var.z).h.c();
                break;
        }
    }
}
