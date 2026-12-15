package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class la0 {
    public final List a;
    public final boolean b;
    public final boolean c;

    public la0(List list, boolean z, boolean z2) {
        this.a = list;
        this.b = z;
        this.c = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof la0)) {
            return false;
        }
        la0 la0Var = (la0) obj;
        return this.a.equals(la0Var.a) && this.b == la0Var.b && this.c == la0Var.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + bv0.c(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CachePolicy(varyHeaders=");
        sb.append(this.a);
        sb.append(", isCacheable=");
        sb.append(this.b);
        sb.append(", allowsAuthorizedReuse=");
        return bv0.k(sb, this.c, ")");
    }
}
