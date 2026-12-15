package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class dd1 implements Runnable {
    public final /* synthetic */ int x;
    public final /* synthetic */ Runnable y;
    public final /* synthetic */ r21 z;

    public /* synthetic */ dd1(Runnable runnable, r21 r21Var, int i) {
        this.x = i;
        this.y = runnable;
        this.z = r21Var;
    }

    @Override // java.lang.Runnable
    public final void run() throws Exception {
        int i = this.x;
        r21 r21Var = this.z;
        Runnable runnable = this.y;
        switch (i) {
            case 0:
                try {
                    runnable.run();
                    return;
                } catch (Exception e) {
                    ((id1) r21Var.x).k(e);
                    throw e;
                }
            case 1:
                try {
                    runnable.run();
                    return;
                } catch (Exception e2) {
                    ((id1) r21Var.x).k(e2);
                    return;
                }
            default:
                id1 id1Var = (id1) r21Var.x;
                try {
                    runnable.run();
                    id1Var.j(null);
                    return;
                } catch (Exception e3) {
                    id1Var.k(e3);
                    return;
                }
        }
    }
}
