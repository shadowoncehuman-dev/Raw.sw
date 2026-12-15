package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class pq3 {
    public final float a;
    public final qq3 b;

    public pq3(float f, qq3 qq3Var) {
        this.a = f;
        this.b = qq3Var;
    }

    public final float a(float f) {
        qq3 qq3Var = this.b;
        qq3 qq3Var2 = qq3.y;
        float f2 = this.a;
        return qq3Var == qq3Var2 ? (f2 / 100.0f) * f : f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pq3)) {
            return false;
        }
        pq3 pq3Var = (pq3) obj;
        return Float.compare(this.a, pq3Var.a) == 0 && this.b == pq3Var.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (Float.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "LengthPercentage(value=" + this.a + ", type=" + this.b + ")";
    }
}
