package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class sa3 {
    public static final sa3 d = new sa3(d26.A, 6);
    public final d26 a;
    public final co3 b;
    public final d26 c;

    public sa3(d26 d26Var, int i) {
        this(d26Var, (i & 2) != 0 ? new co3(1, 0, 0) : null, d26Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sa3)) {
            return false;
        }
        sa3 sa3Var = (sa3) obj;
        return this.a == sa3Var.a && t73.d(this.b, sa3Var.b) && this.c == sa3Var.c;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        co3 co3Var = this.b;
        return this.c.hashCode() + ((iHashCode + (co3Var == null ? 0 : co3Var.A)) * 31);
    }

    public final String toString() {
        return "JavaNullabilityAnnotationsStatus(reportLevelBefore=" + this.a + ", sinceVersion=" + this.b + ", reportLevelAfter=" + this.c + ')';
    }

    public sa3(d26 d26Var, co3 co3Var, d26 d26Var2) {
        this.a = d26Var;
        this.b = co3Var;
        this.c = d26Var2;
    }
}
