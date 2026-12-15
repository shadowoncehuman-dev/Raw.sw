package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class aj5 {
    public final double a;
    public final double b;
    public final double c;
    public final double d;
    public final int e;
    public final int f;
    public final boolean g;

    public aj5(double d, double d2, double d3, double d4, int i, int i2, boolean z) {
        this.a = d;
        this.b = d2;
        this.c = d3;
        this.d = d4;
        this.e = i;
        this.f = i2;
        this.g = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof aj5)) {
            return false;
        }
        aj5 aj5Var = (aj5) obj;
        return Double.compare(this.a, aj5Var.a) == 0 && Double.compare(this.b, aj5Var.b) == 0 && Double.compare(this.c, aj5Var.c) == 0 && Double.compare(this.d, aj5Var.d) == 0 && this.e == aj5Var.e && this.f == aj5Var.f && this.g == aj5Var.g;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.g) + d37.d(this.f, d37.d(this.e, (Double.hashCode(this.d) + ((Double.hashCode(this.c) + ((Double.hashCode(this.b) + (Double.hashCode(this.a) * 31)) * 31)) * 31)) * 31, 31), 31);
    }

    public final String toString() {
        return "ButtonEventData(x=" + this.a + ", y=" + this.b + ", absoluteX=" + this.c + ", absoluteY=" + this.d + ", numberOfPointers=" + this.e + ", pointerType=" + this.f + ", pointerInside=" + this.g + ")";
    }
}
