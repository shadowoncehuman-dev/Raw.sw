package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class n72 {
    public final String a;
    public final int b;
    public final boolean c;

    public n72(String str, int i, boolean z) {
        this.a = str;
        this.b = i;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n72)) {
            return false;
        }
        n72 n72Var = (n72) obj;
        return t73.d(this.a, n72Var.a) && this.b == n72Var.b && this.c == n72Var.c;
    }

    public final int hashCode() {
        String str = this.a;
        return Boolean.hashCode(this.c) + d37.d(this.b, (str == null ? 0 : str.hashCode()) * 31, 31);
    }

    public final String toString() {
        return bv0.k(dr0.o("MergedEvent(changedPath=", this.a, ", flags=", bv0.g("WatchEventFlags(rawValue=", this.b, ")"), ", isDirectory="), this.c, ")");
    }
}
