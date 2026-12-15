package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class de0 extends r27 implements Comparable {
    public long H;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        de0 de0Var = (de0) obj;
        if (i(4) != de0Var.i(4)) {
            return i(4) ? 1 : -1;
        }
        long j = this.D - de0Var.D;
        if (j == 0) {
            j = this.H - de0Var.H;
            if (j == 0) {
                return 0;
            }
        }
        return j > 0 ? 1 : -1;
    }
}
