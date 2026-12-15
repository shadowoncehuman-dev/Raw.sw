package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class u26 {
    public sa6 a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof u26) && t73.d(this.a, ((u26) obj).a);
    }

    public final int hashCode() {
        sa6 sa6Var = this.a;
        if (sa6Var == null) {
            return 0;
        }
        return sa6Var.hashCode();
    }

    public final String toString() {
        return "RequestHolder(request=" + this.a + ")";
    }
}
