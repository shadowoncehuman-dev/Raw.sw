package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class v74 implements q64 {
    public final y74 x;

    public v74(y74 y74Var) {
        this.x = y74Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || obj.getClass() != v74.class) {
            return false;
        }
        return Objects.equals(this.x, ((v74) obj).x);
    }

    public final int hashCode() {
        return Objects.hash(this.x);
    }
}
