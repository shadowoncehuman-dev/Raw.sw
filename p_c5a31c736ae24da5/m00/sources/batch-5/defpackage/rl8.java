package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class rl8 implements Runnable {
    public final /* synthetic */ boolean A;
    public final /* synthetic */ wl8 B;
    public final /* synthetic */ pl8 x;
    public final /* synthetic */ pl8 y;
    public final /* synthetic */ long z;

    public rl8(wl8 wl8Var, pl8 pl8Var, pl8 pl8Var2, long j, boolean z) {
        this.x = pl8Var;
        this.y = pl8Var2;
        this.z = j;
        this.A = z;
        this.B = wl8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.B.q1(this.x, this.y, this.z, this.A, null);
    }
}
