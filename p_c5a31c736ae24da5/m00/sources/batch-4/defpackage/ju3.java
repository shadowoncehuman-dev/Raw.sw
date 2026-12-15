package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ju3 {
    public final rn7 a;
    public final ko8 b;

    public ju3(rn7 rn7Var, ko8 ko8Var) {
        this.a = rn7Var;
        this.b = ko8Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ju3)) {
            return false;
        }
        ju3 ju3Var = (ju3) obj;
        return t73.d(this.a, ju3Var.a) && t73.d(this.b, ju3Var.b);
    }

    public final int hashCode() {
        rn7 rn7Var = this.a;
        int iHashCode = (rn7Var == null ? 0 : rn7Var.hashCode()) * 31;
        ko8 ko8Var = this.b;
        return iHashCode + (ko8Var != null ? ko8Var.hashCode() : 0);
    }

    public final String toString() {
        return "LoaderResult(updateEntity=" + this.a + ", updateDirective=" + this.b + ")";
    }
}
