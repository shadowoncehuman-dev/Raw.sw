package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@xj6
public final class xw3 {
    public static final ww3 Companion = new ww3();
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final ge3 f;
    public final int g;

    public /* synthetic */ xw3(int i, String str, String str2, String str3, String str4, String str5, ge3 ge3Var, int i2) {
        if (23 != (i & 23)) {
            f66.C(i, 23, vw3.a.d());
            throw null;
        }
        this.a = str;
        this.b = str2;
        this.c = str3;
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = str4;
        }
        this.e = str5;
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = ge3Var;
        }
        if ((i & 64) == 0) {
            this.g = 0;
        } else {
            this.g = i2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xw3)) {
            return false;
        }
        xw3 xw3Var = (xw3) obj;
        return t73.d(this.a, xw3Var.a) && t73.d(this.b, xw3Var.b) && t73.d(this.c, xw3Var.c) && t73.d(this.d, xw3Var.d) && t73.d(this.e, xw3Var.e) && t73.d(this.f, xw3Var.f) && this.g == xw3Var.g;
    }

    public final int hashCode() {
        int iC = dr0.c(dr0.c(this.a.hashCode() * 31, 31, this.b), 31, this.c);
        String str = this.d;
        int iC2 = dr0.c((iC + (str == null ? 0 : str.hashCode())) * 31, 31, this.e);
        ge3 ge3Var = this.f;
        return Integer.hashCode(this.g) + ((iC2 + (ge3Var != null ? ge3Var.x.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbO = dr0.o("LogEvent(sessionId=", this.a, ", timestamp=", this.b, ", name=");
        dr0.s(sbO, this.c, ", body=", this.d, ", severity=");
        sbO.append(this.e);
        sbO.append(", attributes=");
        sbO.append(this.f);
        sbO.append(", droppedAttributesCount=");
        return dr0.l(sbO, this.g, ")");
    }

    public xw3(String str, String str2, String str3, String str4, String str5, ge3 ge3Var, int i) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str5.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = ge3Var;
        this.g = i;
    }
}
