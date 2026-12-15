package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class zq4 {
    public final yq4 a;
    public final boolean b;

    public zq4(yq4 yq4Var) {
        this.a = yq4Var;
        this.b = false;
    }

    public static zq4 a(zq4 zq4Var, yq4 yq4Var, boolean z, int i) {
        if ((i & 1) != 0) {
            yq4Var = zq4Var.a;
        }
        if ((i & 2) != 0) {
            z = zq4Var.b;
        }
        zq4Var.getClass();
        yq4Var.getClass();
        return new zq4(yq4Var, z);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zq4)) {
            return false;
        }
        zq4 zq4Var = (zq4) obj;
        return this.a == zq4Var.a && this.b == zq4Var.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "NullabilityQualifierWithMigrationStatus(qualifier=" + this.a + ", isForWarningOnly=" + this.b + ')';
    }

    public zq4(yq4 yq4Var, boolean z) {
        this.a = yq4Var;
        this.b = z;
    }
}
