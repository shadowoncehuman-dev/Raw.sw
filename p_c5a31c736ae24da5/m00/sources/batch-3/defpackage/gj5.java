package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class gj5 {
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final int e;
    public final boolean f;

    public gj5(float f, float f2, float f3, float f4, int i, boolean z) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        this.e = i;
        this.f = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gj5)) {
            return false;
        }
        gj5 gj5Var = (gj5) obj;
        return Float.compare(this.a, gj5Var.a) == 0 && Float.compare(this.b, gj5Var.b) == 0 && Float.compare(this.c, gj5Var.c) == 0 && Float.compare(this.d, gj5Var.d) == 0 && this.e == gj5Var.e && this.f == gj5Var.f;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f) + d37.d(this.e, dr0.b(this.d, dr0.b(this.c, dr0.b(this.b, Float.hashCode(this.a) * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        return "HoverSample(x=" + this.a + ", y=" + this.b + ", absoluteX=" + this.c + ", absoluteY=" + this.d + ", pointerType=" + this.e + ", pointerInside=" + this.f + ")";
    }
}
