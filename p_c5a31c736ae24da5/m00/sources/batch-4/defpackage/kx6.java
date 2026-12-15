package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class kx6 {
    public final String a;
    public final jx6 b;
    public final px6 c;

    public kx6(String str, jx6 jx6Var, px6 px6Var) {
        this.a = str;
        this.b = jx6Var;
        this.c = px6Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kx6)) {
            return false;
        }
        kx6 kx6Var = (kx6) obj;
        return this.a.equals(kx6Var.a) && this.b.equals(kx6Var.b) && t73.d(this.c, kx6Var.c);
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
        px6 px6Var = this.c;
        return iHashCode + (px6Var == null ? 0 : px6Var.hashCode());
    }

    public final String toString() {
        return "StackHeaderToolbarMenuElementRawUpdate(id=" + this.a + ", options=" + this.b + ", iconSource=" + this.c + ")";
    }
}
