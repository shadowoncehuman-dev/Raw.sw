package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@xj6
public final class b25 {
    public static final a25 Companion = new a25();
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;

    public /* synthetic */ b25(int i, String str, String str2, String str3, String str4, String str5, String str6) {
        if (53 != (i & 53)) {
            f66.C(i, 53, z15.a.d());
            throw null;
        }
        this.a = str;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str2;
        }
        this.c = str3;
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = str4;
        }
        this.e = str5;
        this.f = str6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b25)) {
            return false;
        }
        b25 b25Var = (b25) obj;
        return t73.d(this.a, b25Var.a) && t73.d(this.b, b25Var.b) && t73.d(this.c, b25Var.c) && t73.d(this.d, b25Var.d) && t73.d(this.e, b25Var.e) && t73.d(this.f, b25Var.f);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iC = dr0.c((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.c);
        String str2 = this.d;
        return this.f.hashCode() + dr0.c((iC + (str2 != null ? str2.hashCode() : 0)) * 31, 31, this.e);
    }

    public final String toString() {
        StringBuilder sbO = dr0.o("PendingError(source=", this.a, ", type=", this.b, ", message=");
        dr0.s(sbO, this.c, ", stacktrace=", this.d, ", sessionId=");
        sbO.append(this.e);
        sbO.append(", timestamp=");
        sbO.append(this.f);
        sbO.append(")");
        return sbO.toString();
    }

    public b25(String str, String str2, String str3, String str4, String str5, String str6) {
        str.getClass();
        str3.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
    }
}
