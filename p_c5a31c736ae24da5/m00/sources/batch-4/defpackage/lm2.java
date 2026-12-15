package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class lm2 {
    public final int a;
    public float b;
    public float c;
    public float d;
    public float e;

    public lm2(float f, float f2, float f3, float f4, int i) {
        this.a = i;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = f4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lm2)) {
            return false;
        }
        lm2 lm2Var = (lm2) obj;
        return this.a == lm2Var.a && Float.compare(this.b, lm2Var.b) == 0 && Float.compare(this.c, lm2Var.c) == 0 && Float.compare(this.d, lm2Var.d) == 0 && Float.compare(this.e, lm2Var.e) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.e) + dr0.b(this.d, dr0.b(this.c, dr0.b(this.b, Integer.hashCode(this.a) * 31, 31), 31), 31);
    }

    public final String toString() {
        return "PointerData(pointerId=" + this.a + ", x=" + this.b + ", y=" + this.c + ", absoluteX=" + this.d + ", absoluteY=" + this.e + ")";
    }
}
