package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ww0 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;

    public ww0(String str, String str2, String str3, String str4) {
        str.getClass();
        str3.getClass();
        str4.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ww0)) {
            return false;
        }
        ww0 ww0Var = (ww0) obj;
        return t73.d(this.a, ww0Var.a) && t73.d(this.b, ww0Var.b) && t73.d(this.c, ww0Var.c) && t73.d(this.d, ww0Var.d);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        return this.d.hashCode() + dr0.c((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.c);
    }

    public final String toString() {
        StringBuilder sbO = dr0.o("CrashReportEntity(id=", this.a, ", sessionId=", this.b, ", payload=");
        sbO.append(this.c);
        sbO.append(", createdAt=");
        sbO.append(this.d);
        sbO.append(")");
        return sbO.toString();
    }

    public /* synthetic */ ww0(String str, String str2, String str3) {
        this(dr0.e(), str, str2, str3);
    }
}
