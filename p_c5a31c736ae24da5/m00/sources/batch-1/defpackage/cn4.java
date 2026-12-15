package defpackage;

import java.io.IOException;
import java.util.Date;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class cn4 {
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
    public final Date m;
    public final Date n;
    public final Long o;
    public final Long p;
    public final IOException q;

    public cn4(Date date, Date date2, Date date3, Date date4, Date date5, Date date6, Date date7, Date date8, Date date9, Date date10, Date date11, Date date12, Date date13, Date date14, Long l, Long l2, IOException iOException) {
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
        this.m = date13;
        this.n = date14;
        this.o = l;
        this.p = l2;
        this.q = iOException;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cn4)) {
            return false;
        }
        cn4 cn4Var = (cn4) obj;
        return t73.d(this.a, cn4Var.a) && t73.d(this.b, cn4Var.b) && t73.d(this.c, cn4Var.c) && t73.d(this.d, cn4Var.d) && t73.d(this.e, cn4Var.e) && t73.d(this.f, cn4Var.f) && t73.d(this.g, cn4Var.g) && t73.d(this.h, cn4Var.h) && t73.d(this.i, cn4Var.i) && t73.d(this.j, cn4Var.j) && t73.d(this.k, cn4Var.k) && t73.d(this.l, cn4Var.l) && t73.d(this.m, cn4Var.m) && t73.d(this.n, cn4Var.n) && t73.d(this.o, cn4Var.o) && t73.d(this.p, cn4Var.p) && t73.d(this.q, cn4Var.q);
    }

    public final int hashCode() {
        Date date = this.a;
        int iHashCode = (date == null ? 0 : date.hashCode()) * 31;
        Date date2 = this.b;
        int iHashCode2 = (iHashCode + (date2 == null ? 0 : date2.hashCode())) * 31;
        Date date3 = this.c;
        int iHashCode3 = (iHashCode2 + (date3 == null ? 0 : date3.hashCode())) * 31;
        Date date4 = this.d;
        int iHashCode4 = (iHashCode3 + (date4 == null ? 0 : date4.hashCode())) * 31;
        Date date5 = this.e;
        int iHashCode5 = (iHashCode4 + (date5 == null ? 0 : date5.hashCode())) * 31;
        Date date6 = this.f;
        int iHashCode6 = (iHashCode5 + (date6 == null ? 0 : date6.hashCode())) * 31;
        Date date7 = this.g;
        int iHashCode7 = (iHashCode6 + (date7 == null ? 0 : date7.hashCode())) * 31;
        Date date8 = this.h;
        int iHashCode8 = (iHashCode7 + (date8 == null ? 0 : date8.hashCode())) * 31;
        Date date9 = this.i;
        int iHashCode9 = (iHashCode8 + (date9 == null ? 0 : date9.hashCode())) * 31;
        Date date10 = this.j;
        int iHashCode10 = (iHashCode9 + (date10 == null ? 0 : date10.hashCode())) * 31;
        Date date11 = this.k;
        int iHashCode11 = (iHashCode10 + (date11 == null ? 0 : date11.hashCode())) * 31;
        Date date12 = this.l;
        int iHashCode12 = (iHashCode11 + (date12 == null ? 0 : date12.hashCode())) * 31;
        Date date13 = this.m;
        int iHashCode13 = (iHashCode12 + (date13 == null ? 0 : date13.hashCode())) * 31;
        Date date14 = this.n;
        int iHashCode14 = (iHashCode13 + (date14 == null ? 0 : date14.hashCode())) * 31;
        Long l = this.o;
        int iHashCode15 = (iHashCode14 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.p;
        int iHashCode16 = (iHashCode15 + (l2 == null ? 0 : l2.hashCode())) * 31;
        IOException iOException = this.q;
        return iHashCode16 + (iOException != null ? iOException.hashCode() : 0);
    }

    public final String toString() {
        return "PhaseTimings(fetchStart=" + this.a + ", dnsStart=" + this.b + ", dnsEnd=" + this.c + ", connectStart=" + this.d + ", connectEnd=" + this.e + ", secureConnectStart=" + this.f + ", secureConnectEnd=" + this.g + ", requestHeadersStart=" + this.h + ", requestHeadersEnd=" + this.i + ", requestBodyStart=" + this.j + ", requestBodyEnd=" + this.k + ", responseHeadersStart=" + this.l + ", responseHeadersEnd=" + this.m + ", responseBodyEnd=" + this.n + ", requestBodyBytes=" + this.o + ", responseBodyBytes=" + this.p + ", failure=" + this.q + ")";
    }
}
