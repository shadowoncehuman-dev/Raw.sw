package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class rm3 {
    public final nh3 a;

    public rm3(nh3 nh3Var) {
        nh3Var.getClass();
        this.a = nh3Var;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof rm3) {
            return t73.d(this.a, ((rm3) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return yh7.q(this.a).getName();
    }
}
