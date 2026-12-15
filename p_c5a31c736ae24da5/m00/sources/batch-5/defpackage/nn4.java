package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class nn4 {
    public final boolean a;
    public final tn4 b;
    public final Boolean c;
    public final Boolean d;

    public nn4(boolean z, tn4 tn4Var, Boolean bool, Boolean bool2) {
        this.a = z;
        this.b = tn4Var;
        this.c = bool;
        this.d = bool2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nn4)) {
            return false;
        }
        nn4 nn4Var = (nn4) obj;
        return this.a == nn4Var.a && this.b == nn4Var.b && t73.d(this.c, nn4Var.c) && t73.d(this.d, nn4Var.d);
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (Boolean.hashCode(this.a) * 31)) * 31;
        Boolean bool = this.c;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.d;
        return iHashCode2 + (bool2 != null ? bool2.hashCode() : 0);
    }

    public final String toString() {
        return "NetworkState(connected=" + this.a + ", transport=" + this.b + ", isExpensive=" + this.c + ", dataSaverEnabled=" + this.d + ")";
    }
}
