package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@xj6
public final class yo1 {
    public static final xo1 Companion = new xo1();
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final double e;
    public final String f;
    public final String g;
    public final ge3 h;

    public /* synthetic */ yo1(int i, String str, String str2, String str3, String str4, double d, String str5, String str6, ge3 ge3Var) {
        if (31 != (i & 31)) {
            f66.C(i, 31, wo1.a.d());
            throw null;
        }
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = d;
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = str5;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = str6;
        }
        if ((i & 128) == 0) {
            this.h = null;
        } else {
            this.h = ge3Var;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yo1)) {
            return false;
        }
        yo1 yo1Var = (yo1) obj;
        return t73.d(this.a, yo1Var.a) && t73.d(this.b, yo1Var.b) && t73.d(this.c, yo1Var.c) && t73.d(this.d, yo1Var.d) && Double.compare(this.e, yo1Var.e) == 0 && t73.d(this.f, yo1Var.f) && t73.d(this.g, yo1Var.g) && t73.d(this.h, yo1Var.h);
    }

    public final int hashCode() {
        int iHashCode = (Double.hashCode(this.e) + dr0.c(dr0.c(dr0.c(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d)) * 31;
        String str = this.f;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.g;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        ge3 ge3Var = this.h;
        return iHashCode3 + (ge3Var != null ? ge3Var.x.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbO = dr0.o("EASMetric(sessionId=", this.a, ", timestamp=", this.b, ", category=");
        dr0.s(sbO, this.c, ", name=", this.d, ", value=");
        sbO.append(this.e);
        sbO.append(", routeName=");
        sbO.append(this.f);
        sbO.append(", updateId=");
        sbO.append(this.g);
        sbO.append(", customParams=");
        sbO.append(this.h);
        sbO.append(")");
        return sbO.toString();
    }

    public yo1(String str, String str2, String str3, String str4, double d, String str5, String str6, ge3 ge3Var) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = d;
        this.f = str5;
        this.g = str6;
        this.h = ge3Var;
    }
}
