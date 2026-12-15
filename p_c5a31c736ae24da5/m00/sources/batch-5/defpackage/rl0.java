package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class rl0 {
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    public rl0(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rl0)) {
            return false;
        }
        rl0 rl0Var = (rl0) obj;
        return this.a == rl0Var.a && this.b == rl0Var.b && this.c == rl0Var.c && this.d == rl0Var.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + d37.d(this.c, d37.d(this.b, Integer.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sbN = dr0.n(this.a, "ColorEdges(left=", this.b, ", top=", ", right=");
        sbN.append(this.c);
        sbN.append(", bottom=");
        sbN.append(this.d);
        sbN.append(")");
        return sbN.toString();
    }
}
