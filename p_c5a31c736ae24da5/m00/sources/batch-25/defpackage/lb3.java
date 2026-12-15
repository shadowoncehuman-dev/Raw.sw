package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class lb3 {
    public static final lb3 e = new lb3(null, false);
    public final yq4 a;
    public final ci4 b;
    public final boolean c;
    public final boolean d;

    public lb3(yq4 yq4Var, ci4 ci4Var, boolean z, boolean z2) {
        this.a = yq4Var;
        this.b = ci4Var;
        this.c = z;
        this.d = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lb3)) {
            return false;
        }
        lb3 lb3Var = (lb3) obj;
        return this.a == lb3Var.a && this.b == lb3Var.b && this.c == lb3Var.c && this.d == lb3Var.d;
    }

    public final int hashCode() {
        yq4 yq4Var = this.a;
        int iHashCode = (yq4Var == null ? 0 : yq4Var.hashCode()) * 31;
        ci4 ci4Var = this.b;
        return Boolean.hashCode(this.d) + bv0.c((iHashCode + (ci4Var != null ? ci4Var.hashCode() : 0)) * 31, 31, this.c);
    }

    public final String toString() {
        return "JavaTypeQualifiers(nullability=" + this.a + ", mutability=" + this.b + ", definitelyNotNull=" + this.c + ", isNullabilityQualifierForWarning=" + this.d + ')';
    }

    public /* synthetic */ lb3(yq4 yq4Var, boolean z) {
        this(yq4Var, null, z, false);
    }
}
