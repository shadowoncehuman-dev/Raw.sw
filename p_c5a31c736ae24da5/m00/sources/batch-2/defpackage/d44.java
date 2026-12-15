package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class d44 extends og0 {
    public final long G;

    public d44(w21 w21Var, f31 f31Var, ue2 ue2Var, int i, Object obj, long j, long j2, long j3) {
        super(w21Var, f31Var, 1, ue2Var, i, obj, j, j2);
        ue2Var.getClass();
        this.G = j3;
    }

    public long a() {
        long j = this.G;
        if (j != -1) {
            return j + 1;
        }
        return -1L;
    }

    public abstract boolean d();
}
