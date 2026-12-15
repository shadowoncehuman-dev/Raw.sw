package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class vk8 implements Runnable {
    public final /* synthetic */ boolean A;
    public final /* synthetic */ fl8 B;
    public final /* synthetic */ int x;
    public final /* synthetic */ uj8 y;
    public final /* synthetic */ long z;

    public /* synthetic */ vk8(fl8 fl8Var, uj8 uj8Var, long j, boolean z, int i) {
        this.x = i;
        this.y = uj8Var;
        this.z = j;
        this.A = z;
        this.B = fl8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.x;
        long j = this.z;
        boolean z = this.A;
        uj8 uj8Var = this.y;
        fl8 fl8Var = this.B;
        switch (i) {
            case 0:
                fl8Var.k1(uj8Var);
                fl8Var.w1(uj8Var, j, z);
                break;
            default:
                fl8Var.k1(uj8Var);
                fl8Var.w1(uj8Var, j, z);
                break;
        }
    }
}
