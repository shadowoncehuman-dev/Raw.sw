package defpackage;

import java.util.Date;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class zm4 {
    public final Date a;
    public final Date b;
    public final Date c;
    public final Date d;
    public final Date e;
    public final Date f;
    public final Date g;
    public final Date h;
    public final Date i;
    public final Date j;
    public final Date k;
    public final Date l;
    public final double m;

    public zm4(Date date, Date date2, Date date3, Date date4, Date date5, Date date6, Date date7, Date date8, Date date9, Date date10, Date date11, Date date12, double d) {
        this.a = date;
        this.b = date2;
        this.c = date3;
        this.d = date4;
        this.e = date5;
        this.f = date6;
        this.g = date7;
        this.h = date8;
        this.i = date9;
        this.j = date10;
        this.k = date11;
        this.l = date12;
        this.m = d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zm4)) {
            return false;
        }
        zm4 zm4Var = (zm4) obj;
        return this.a.equals(zm4Var.a) && t73.d(this.b, zm4Var.b) && t73.d(this.c, zm4Var.c) && t73.d(this.d, zm4Var.d) && t73.d(this.e, zm4Var.e) && t73.d(this.f, zm4Var.f) && t73.d(this.g, zm4Var.g) && t73.d(this.h, zm4Var.h) && t73.d(this.i, zm4Var.i) && t73.d(this.j, zm4Var.j) && this.k.equals(zm4Var.k) && t73.d(this.l, zm4Var.l) && Double.compare(this.m, zm4Var.m) == 0;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Date date = this.b;
        int iHashCode2 = (iHashCode + (date == null ? 0 : date.hashCode())) * 31;
        Date date2 = this.c;
        int iHashCode3 = (iHashCode2 + (date2 == null ? 0 : date2.hashCode())) * 31;
        Date date3 = this.d;
        int iHashCode4 = (iHashCode3 + (date3 == null ? 0 : date3.hashCode())) * 31;
        Date date4 = this.e;
        int iHashCode5 = (iHashCode4 + (date4 == null ? 0 : date4.hashCode())) * 31;
        Date date5 = this.f;
        int iHashCode6 = (iHashCode5 + (date5 == null ? 0 : date5.hashCode())) * 31;
        Date date6 = this.g;
        int iHashCode7 = (iHashCode6 + (date6 == null ? 0 : date6.hashCode())) * 31;
        Date date7 = this.h;
        int iHashCode8 = (iHashCode7 + (date7 == null ? 0 : date7.hashCode())) * 31;
        Date date8 = this.i;
        int iHashCode9 = (iHashCode8 + (date8 == null ? 0 : date8.hashCode())) * 31;
        Date date9 = this.j;
        int iHashCode10 = (this.k.hashCode() + ((iHashCode9 + (date9 == null ? 0 : date9.hashCode())) * 31)) * 31;
        Date date10 = this.l;
        return Double.hashCode(this.m) + ((iHashCode10 + (date10 != null ? date10.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "Timings(fetchStart=" + this.a + ", domainLookupStart=" + this.b + ", domainLookupEnd=" + this.c + ", connectStart=" + this.d + ", connectEnd=" + this.e + ", secureConnectionStart=" + this.f + ", secureConnectionEnd=" + this.g + ", requestStart=" + this.h + ", requestEnd=" + this.i + ", responseStart=" + this.j + ", responseEnd=" + this.k + ", measuredResponseEnd=" + this.l + ", totalDuration=" + this.m + ")";
    }
}
