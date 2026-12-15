package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class mn4 {
    public static final mn4 h = new mn4(0, 0, 0L, 0L, 0.0d, null, null);
    public final int a;
    public final int b;
    public final long c;
    public final long d;
    public final double e;
    public final ln4 f;
    public final Double g;

    public mn4(int i, int i2, long j, long j2, double d, ln4 ln4Var, Double d2) {
        this.a = i;
        this.b = i2;
        this.c = j;
        this.d = j2;
        this.e = d;
        this.f = ln4Var;
        this.g = d2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mn4)) {
            return false;
        }
        mn4 mn4Var = (mn4) obj;
        return this.a == mn4Var.a && this.b == mn4Var.b && this.c == mn4Var.c && this.d == mn4Var.d && Double.compare(this.e, mn4Var.e) == 0 && t73.d(this.f, mn4Var.f) && t73.d(this.g, mn4Var.g);
    }

    public final int hashCode() {
        int iHashCode = (Double.hashCode(this.e) + d37.f(d37.f(d37.d(this.b, Integer.hashCode(this.a) * 31, 31), 31, this.c), 31, this.d)) * 31;
        ln4 ln4Var = this.f;
        int iHashCode2 = (iHashCode + (ln4Var == null ? 0 : ln4Var.hashCode())) * 31;
        Double d = this.g;
        return iHashCode2 + (d != null ? d.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbN = dr0.n(this.a, "NetworkRequestSummary(count=", this.b, ", failed=", ", bytesReceived=");
        sbN.append(this.c);
        sbN.append(", bytesSent=");
        sbN.append(this.d);
        sbN.append(", totalDuration=");
        sbN.append(this.e);
        sbN.append(", slowest=");
        sbN.append(this.f);
        sbN.append(", throughputBytesPerSecond=");
        sbN.append(this.g);
        sbN.append(")");
        return sbN.toString();
    }
}
