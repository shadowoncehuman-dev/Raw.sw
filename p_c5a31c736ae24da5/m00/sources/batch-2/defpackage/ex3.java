package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@xj6
public final class ex3 {
    public static final dx3 Companion = new dx3();
    public final long a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final int h;

    public /* synthetic */ ex3(int i, long j, String str, String str2, String str3, String str4, String str5, String str6, int i2) {
        if (46 != (i & 46)) {
            f66.C(i, 46, cx3.a.d());
            throw null;
        }
        this.a = (i & 1) == 0 ? 0L : j;
        this.b = str;
        this.c = str2;
        this.d = str3;
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = str4;
        }
        this.f = str5;
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = str6;
        }
        if ((i & 128) == 0) {
            this.h = 0;
        } else {
            this.h = i2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ex3)) {
            return false;
        }
        ex3 ex3Var = (ex3) obj;
        return this.a == ex3Var.a && t73.d(this.b, ex3Var.b) && t73.d(this.c, ex3Var.c) && t73.d(this.d, ex3Var.d) && t73.d(this.e, ex3Var.e) && t73.d(this.f, ex3Var.f) && t73.d(this.g, ex3Var.g) && this.h == ex3Var.h;
    }

    public final int hashCode() {
        int iC = dr0.c(dr0.c(dr0.c(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d);
        String str = this.e;
        int iC2 = dr0.c((iC + (str == null ? 0 : str.hashCode())) * 31, 31, this.f);
        String str2 = this.g;
        return Integer.hashCode(this.h) + ((iC2 + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LogRecord(id=");
        sb.append(this.a);
        sb.append(", sessionId=");
        sb.append(this.b);
        dr0.s(sb, ", timestamp=", this.c, ", name=", this.d);
        dr0.s(sb, ", body=", this.e, ", severity=", this.f);
        sb.append(", attributes=");
        sb.append(this.g);
        sb.append(", droppedAttributesCount=");
        sb.append(this.h);
        sb.append(")");
        return sb.toString();
    }

    public ex3(long j, String str, String str2, String str3, String str4, String str5, String str6, int i) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str5.getClass();
        this.a = j;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = str5;
        this.g = str6;
        this.h = i;
    }

    public /* synthetic */ ex3(String str, String str2, String str3, String str4, String str5, String str6, int i, int i2) {
        this(0L, str, str2, str3, (i2 & 16) != 0 ? null : str4, str5, str6, (i2 & 128) != 0 ? 0 : i);
    }
}
