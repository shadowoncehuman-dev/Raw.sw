package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ei2 implements Runnable {
    public final /* synthetic */ int x;
    public final /* synthetic */ ph2 y;
    public final /* synthetic */ gi2 z;

    public /* synthetic */ ei2(gi2 gi2Var, ph2 ph2Var, int i) {
        this.x = i;
        this.z = gi2Var;
        this.y = ph2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.x;
        ph2 ph2Var = this.y;
        gi2 gi2Var = this.z;
        switch (i) {
            case 0:
                gi2Var.f.add(ph2Var);
                break;
            default:
                gi2Var.f.remove(ph2Var);
                break;
        }
    }
}
