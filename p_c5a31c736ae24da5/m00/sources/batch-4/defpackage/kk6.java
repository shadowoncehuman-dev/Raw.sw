package defpackage;

import java.util.HashSet;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class kk6 {
    public static final String b;
    public final s33 a;

    static {
        new kk6(new HashSet());
        String str = sq7.a;
        b = Integer.toString(0, 36);
    }

    public kk6(HashSet hashSet) {
        this.a = s33.k(hashSet);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof kk6) {
            return this.a.equals(((kk6) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a);
    }
}
