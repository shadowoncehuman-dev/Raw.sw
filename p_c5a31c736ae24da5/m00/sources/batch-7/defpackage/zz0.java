package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class zz0 {
    public final nh5 a;
    public final boolean b;

    public zz0(nh5 nh5Var, boolean z) {
        this.a = nh5Var;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zz0) {
            zz0 zz0Var = (zz0) obj;
            if (zz0Var.a.equals(this.a) && zz0Var.b == this.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.valueOf(this.b).hashCode() ^ ((this.a.hashCode() ^ 1000003) * 1000003);
    }
}
