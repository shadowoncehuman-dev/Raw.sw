package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ln4 {
    public final String a;
    public final double b;
    public final Integer c;
    public final Double d;
    public final Long e;

    public ln4(String str, double d, Integer num, Double d2, Long l) {
        this.a = str;
        this.b = d;
        this.c = num;
        this.d = d2;
        this.e = l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ln4)) {
            return false;
        }
        ln4 ln4Var = (ln4) obj;
        return t73.d(this.a, ln4Var.a) && Double.compare(this.b, ln4Var.b) == 0 && t73.d(this.c, ln4Var.c) && t73.d(this.d, ln4Var.d) && t73.d(this.e, ln4Var.e);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (Double.hashCode(this.b) + ((str == null ? 0 : str.hashCode()) * 31)) * 31;
        Integer num = this.c;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Double d = this.d;
        int iHashCode3 = (iHashCode2 + (d == null ? 0 : d.hashCode())) * 31;
        Long l = this.e;
        return iHashCode3 + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        return "SlowestRequest(host=" + this.a + ", duration=" + this.b + ", statusCode=" + this.c + ", timeToFirstByte=" + this.d + ", bytesReceived=" + this.e + ")";
    }
}
