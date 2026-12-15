package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class av1 extends bv1 {
    public final pb7 z;

    public av1(long j, pb7 pb7Var) {
        super(j);
        this.z = pb7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.z.run();
    }

    @Override // defpackage.bv1
    public final String toString() {
        return super.toString() + this.z;
    }
}
