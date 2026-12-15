package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class eq extends Exception {
    public final int x;
    public final boolean y;

    public eq(int i, boolean z) {
        super(pa3.g(i, "AudioOutput write failed: "));
        this.y = z;
        this.x = i;
    }
}
