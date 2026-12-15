package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ek6 implements Runnable {
    public final ir3 x;
    public final uq3 y;
    public boolean z;

    public ek6(ir3 ir3Var, uq3 uq3Var) {
        ir3Var.getClass();
        uq3Var.getClass();
        this.x = ir3Var;
        this.y = uq3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.z) {
            return;
        }
        this.x.d(this.y);
        this.z = true;
    }
}
