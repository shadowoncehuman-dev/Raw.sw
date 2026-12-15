package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ht6 {
    public final long a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final int g;
    public final long h;
    public final long i;
    public final Integer j;
    public final String k;
    public final String l;
    public final String m;

    public ht6(long j, String str, String str2, String str3, String str4, String str5, int i, long j2, long j3, Integer num, String str6, String str7, String str8) {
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
        this.g = i;
        this.h = j2;
        this.i = j3;
        this.j = num;
        this.k = str6;
        this.l = str7;
        this.m = str8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ht6)) {
            return false;
        }
        ht6 ht6Var = (ht6) obj;
        return this.a == ht6Var.a && t73.d(this.b, ht6Var.b) && t73.d(this.c, ht6Var.c) && t73.d(this.d, ht6Var.d) && t73.d(this.e, ht6Var.e) && t73.d(this.f, ht6Var.f) && this.g == ht6Var.g && this.h == ht6Var.h && this.i == ht6Var.i && t73.d(this.j, ht6Var.j) && t73.d(this.k, ht6Var.k) && t73.d(this.l, ht6Var.l) && t73.d(this.m, ht6Var.m);
    }

    public final int hashCode() {
        int iC = dr0.c(dr0.c(dr0.c(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d);
        String str = this.e;
        int iF = d37.f(d37.f(d37.d(this.g, dr0.c((iC + (str == null ? 0 : str.hashCode())) * 31, 31, this.f), 31), 31, this.h), 31, this.i);
        Integer num = this.j;
        int iHashCode = (iF + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.k;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.l;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.m;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Span(id=");
        sb.append(this.a);
        sb.append(", sessionId=");
        sb.append(this.b);
        dr0.s(sb, ", traceId=", this.c, ", spanId=", this.d);
        dr0.s(sb, ", parentSpanId=", this.e, ", name=", this.f);
        sb.append(", kind=");
        sb.append(this.g);
        sb.append(", startTimestampMs=");
        sb.append(this.h);
        sb.append(", endTimestampMs=");
        sb.append(this.i);
        sb.append(", statusCode=");
        sb.append(this.j);
        sb.append(", statusMessage=");
        sb.append(this.k);
        sb.append(", attributes=");
        sb.append(this.l);
        sb.append(", events=");
        sb.append(this.m);
        sb.append(")");
        return sb.toString();
    }
}
