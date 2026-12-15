package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class dp1 {
    public final float a;
    public final float b;
    public final float c;
    public final float d;

    public dp1(float f, float f2, float f3, float f4) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dp1)) {
            return false;
        }
        dp1 dp1Var = (dp1) obj;
        return Float.compare(this.a, dp1Var.a) == 0 && Float.compare(this.b, dp1Var.b) == 0 && Float.compare(this.c, dp1Var.c) == 0 && Float.compare(this.d, dp1Var.d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.d) + dr0.b(this.c, dr0.b(this.b, Float.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        return "EdgeInsets(top=" + this.a + ", right=" + this.b + ", bottom=" + this.c + ", left=" + this.d + ")";
    }
}
