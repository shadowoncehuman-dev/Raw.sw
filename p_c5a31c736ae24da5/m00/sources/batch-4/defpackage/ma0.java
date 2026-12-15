package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ma0 {
    public final String a;
    public final boolean b;
    public final boolean c;

    public ma0(String str, boolean z, boolean z2) {
        this.a = str;
        this.b = z;
        this.c = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ma0)) {
            return false;
        }
        ma0 ma0Var = (ma0) obj;
        return t73.d(this.a, ma0Var.a) && this.b == ma0Var.b && this.c == ma0Var.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + bv0.c(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CacheStorageKey(storageKey=");
        sb.append(this.a);
        sb.append(", canReadFromCache=");
        sb.append(this.b);
        sb.append(", cacheable=");
        return bv0.k(sb, this.c, ")");
    }
}
