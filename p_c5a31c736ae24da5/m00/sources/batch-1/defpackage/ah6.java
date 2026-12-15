package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ah6 extends bh6 {
    public ah6() {
        super("TEXT", 0);
    }

    @Override // defpackage.bh6
    public final int a(wg6 wg6Var) {
        wg6Var.getClass();
        int iOrdinal = wg6Var.ordinal();
        if (iOrdinal == 0) {
            return 1;
        }
        if (iOrdinal == 1) {
            return 8192;
        }
        if (iOrdinal == 2) {
            return 16384;
        }
        if (iOrdinal == 3) {
            return 4096;
        }
        c82.b();
        return 0;
    }
}
