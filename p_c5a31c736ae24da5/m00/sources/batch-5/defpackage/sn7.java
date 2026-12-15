package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class sn7 {
    public final q46 a;
    public final un7 b;
    public final tn7 c;

    public sn7(q46 q46Var, un7 un7Var, tn7 tn7Var) {
        this.a = q46Var;
        this.b = un7Var;
        this.c = tn7Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sn7)) {
            return false;
        }
        sn7 sn7Var = (sn7) obj;
        return t73.d(this.a, sn7Var.a) && t73.d(this.b, sn7Var.b) && t73.d(this.c, sn7Var.c);
    }

    public final int hashCode() {
        q46 q46Var = this.a;
        int iHashCode = (q46Var == null ? 0 : q46Var.hashCode()) * 31;
        un7 un7Var = this.b;
        int iHashCode2 = (iHashCode + (un7Var == null ? 0 : un7Var.d.hashCode())) * 31;
        tn7 tn7Var = this.c;
        return iHashCode2 + (tn7Var != null ? tn7Var.d.hashCode() : 0);
    }

    public final String toString() {
        return "UpdateResponse(responseHeaderData=" + this.a + ", manifestUpdateResponsePart=" + this.b + ", directiveUpdateResponsePart=" + this.c + ")";
    }
}
