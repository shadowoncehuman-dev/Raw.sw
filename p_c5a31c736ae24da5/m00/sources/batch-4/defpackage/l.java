package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class l extends xw {
    public static final int e = xw.a("ANIM");
    public int c;
    public int d;

    @Override // defpackage.xw
    public final void b(n18 n18Var) {
        this.c = n18Var.c();
        byte[] bArrEnsureBytes = n18.ensureBytes();
        n18Var.read(bArrEnsureBytes, 0, 2);
        this.d = (bArrEnsureBytes[0] & 255) | ((bArrEnsureBytes[1] & 255) << 8);
    }
}
