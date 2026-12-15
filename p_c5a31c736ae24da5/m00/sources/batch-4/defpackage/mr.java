package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class mr extends Exception {
    public final int x;
    public final boolean y;
    public final ue2 z;

    public mr(int i, ue2 ue2Var, boolean z) {
        super(pa3.g(i, "AudioTrack write failed: "));
        this.y = z;
        this.x = i;
        this.z = ue2Var;
    }
}
