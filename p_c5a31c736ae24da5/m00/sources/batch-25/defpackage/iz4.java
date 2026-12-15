package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class iz4 {
    public final boolean a;
    public final zy4 b;

    public iz4(boolean z, zy4 zy4Var) {
        this.a = z;
        this.b = zy4Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof iz4)) {
            return false;
        }
        iz4 iz4Var = (iz4) obj;
        return this.a == iz4Var.a && t73.d(this.b, iz4Var.b);
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.a) * 31;
        zy4 zy4Var = this.b;
        return iHashCode + (zy4Var == null ? 0 : zy4Var.hashCode());
    }

    public final String toString() {
        return "ConcreteKey(isNullable=" + this.a + ", introspection=" + this.b + ")";
    }
}
