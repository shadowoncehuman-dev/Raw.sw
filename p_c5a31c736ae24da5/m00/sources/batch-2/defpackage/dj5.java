package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class dj5 implements Runnable {
    public final /* synthetic */ hj5 x;
    public final /* synthetic */ long y;

    public /* synthetic */ dj5(hj5 hj5Var, long j) {
        this.x = hj5Var;
        this.y = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        hj5.n(this.x, this.y);
    }
}
