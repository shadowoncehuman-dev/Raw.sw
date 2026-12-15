package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ia0 {
    public final int a;
    public final boolean b;
    public final boolean c;

    public ia0(int i, boolean z, boolean z2) {
        this.a = i;
        this.b = z;
        this.c = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ia0)) {
            return false;
        }
        ia0 ia0Var = (ia0) obj;
        return this.a == ia0Var.a && this.b == ia0Var.b && this.c == ia0Var.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + bv0.c(Integer.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CacheKey(fontSize=");
        sb.append(this.a);
        sb.append(", isTitleEmpty=");
        sb.append(this.b);
        sb.append(", applyTopInset=");
        return bv0.k(sb, this.c, ")");
    }
}
