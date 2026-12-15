package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class gu extends om4 {
    public final nm4 a;
    public final mm4 b;

    public gu(nm4 nm4Var, mm4 mm4Var) {
        this.a = nm4Var;
        this.b = mm4Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof om4) {
            om4 om4Var = (om4) obj;
            nm4 nm4Var = this.a;
            if (nm4Var != null ? nm4Var.equals(((gu) om4Var).a) : ((gu) om4Var).a == null) {
                mm4 mm4Var = this.b;
                if (mm4Var != null ? mm4Var.equals(((gu) om4Var).b) : ((gu) om4Var).b == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        nm4 nm4Var = this.a;
        int iHashCode = ((nm4Var == null ? 0 : nm4Var.hashCode()) ^ 1000003) * 1000003;
        mm4 mm4Var = this.b;
        return iHashCode ^ (mm4Var != null ? mm4Var.hashCode() : 0);
    }

    public final String toString() {
        return "NetworkConnectionInfo{networkType=" + this.a + ", mobileSubtype=" + this.b + "}";
    }
}
