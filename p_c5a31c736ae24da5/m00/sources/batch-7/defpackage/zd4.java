package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@xj6
public final class zd4 {
    public static final yd4 Companion = new yd4();
    public final long a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final double f;
    public final String g;
    public final String h;
    public final String i;

    public /* synthetic */ zd4(int i, long j, String str, String str2, String str3, String str4, double d, String str5, String str6, String str7) {
        if (62 != (i & 62)) {
            f66.C(i, 62, xd4.a.d());
            throw null;
        }
        this.a = (i & 1) == 0 ? 0L : j;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = d;
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = str5;
        }
        if ((i & 128) == 0) {
            this.h = null;
        } else {
            this.h = str6;
        }
        if ((i & 256) == 0) {
            this.i = null;
        } else {
            this.i = str7;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zd4)) {
            return false;
        }
        zd4 zd4Var = (zd4) obj;
        return this.a == zd4Var.a && t73.d(this.b, zd4Var.b) && t73.d(this.c, zd4Var.c) && t73.d(this.d, zd4Var.d) && t73.d(this.e, zd4Var.e) && Double.compare(this.f, zd4Var.f) == 0 && t73.d(this.g, zd4Var.g) && t73.d(this.h, zd4Var.h) && t73.d(this.i, zd4Var.i);
    }

    public final int hashCode() {
        int iHashCode = (Double.hashCode(this.f) + dr0.c(dr0.c(dr0.c(dr0.c(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e)) * 31;
        String str = this.g;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.h;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.i;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Metric(id=");
        sb.append(this.a);
        sb.append(", sessionId=");
        sb.append(this.b);
        dr0.s(sb, ", timestamp=", this.c, ", category=", this.d);
        sb.append(", name=");
        sb.append(this.e);
        sb.append(", value=");
        sb.append(this.f);
        sb.append(", routeName=");
        sb.append(this.g);
        dr0.s(sb, ", updateId=", this.h, ", params=", this.i);
        sb.append(")");
        return sb.toString();
    }

    public zd4(long j, String str, String str2, String str3, String str4, double d, String str5, String str6, String str7) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        this.a = j;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = d;
        this.g = str5;
        this.h = str6;
        this.i = str7;
    }

    public /* synthetic */ zd4(String str, String str2, String str3, String str4, double d, String str5, String str6, String str7, int i) {
        this(0L, str, str2, str3, str4, d, (i & 64) != 0 ? null : str5, (i & 128) != 0 ? null : str6, (i & 256) != 0 ? null : str7);
    }
}
