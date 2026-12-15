package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class pb7 extends yd6 implements Runnable {
    public final long D;

    public pb7(long j, tt0 tt0Var) {
        super(tt0Var, tt0Var.getContext());
        this.D = j;
    }

    public final String P() {
        return super.P() + "(timeMillis=" + this.D + ')';
    }

    @Override // java.lang.Runnable
    public final void run() {
        ek8.q(((k1) this).B);
        n(new ob7("Timed out waiting for " + this.D + " ms", this));
    }
}
