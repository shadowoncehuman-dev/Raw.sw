package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class zu0 {
    public final float a;
    public final float b;

    public zu0(pq3 pq3Var, float f, float f2) {
        this(pq3Var.a(f), pq3Var.a(f2));
    }

    public final zu0 a() {
        return new zu0(ak4.E(this.a), ak4.E(this.b));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zu0)) {
            return false;
        }
        zu0 zu0Var = (zu0) obj;
        return Float.compare(this.a, zu0Var.a) == 0 && Float.compare(this.b, zu0Var.b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.b) + (Float.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "CornerRadii(horizontal=" + this.a + ", vertical=" + this.b + ")";
    }

    public zu0(float f, float f2) {
        this.a = f;
        this.b = f2;
    }
}
