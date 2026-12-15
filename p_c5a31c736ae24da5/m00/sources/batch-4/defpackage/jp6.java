package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class jp6 {
    public final kr7 a;
    public final c02 b;

    public jp6(kr7 kr7Var, c02 c02Var) {
        this.a = kr7Var;
        this.b = c02Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jp6)) {
            return false;
        }
        jp6 jp6Var = (jp6) obj;
        return this.a == jp6Var.a && t73.d(this.b, jp6Var.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        c02 c02Var = this.b;
        return iHashCode + (c02Var == null ? 0 : c02Var.hashCode());
    }

    public final String toString() {
        return "SignatureValidationResult(validationResult=" + this.a + ", expoProjectInformation=" + this.b + ")";
    }
}
