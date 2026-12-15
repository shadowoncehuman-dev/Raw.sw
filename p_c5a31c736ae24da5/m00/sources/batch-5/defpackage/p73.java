package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class p73 {
    public final int a;
    public final int b;
    public final String c;

    public p73(int i, int i2, String str) {
        this.a = i;
        this.b = i2;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p73)) {
            return false;
        }
        p73 p73Var = (p73) obj;
        return this.a == p73Var.a && this.b == p73Var.b && this.c.equals(p73Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + d37.d(this.b, Integer.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        return bv0.j(dr0.n(this.a, "Interval(start=", this.b, ", end=", ", id="), this.c, ")");
    }
}
