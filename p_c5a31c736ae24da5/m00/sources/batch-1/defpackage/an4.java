package defpackage;

import java.util.List;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class an4 {
    public final UUID a;
    public final String b;
    public final String c;
    public final Integer d;
    public final String e;
    public final Long f;
    public final Long g;
    public final zm4 h;
    public final xm4 i;
    public final String j;
    public final boolean k;
    public final String l;
    public final List m;

    public an4(UUID uuid, String str, String str2, Integer num, String str3, Long l, Long l2, zm4 zm4Var, xm4 xm4Var, String str4, boolean z, String str5, List list) {
        str2.getClass();
        this.a = uuid;
        this.b = str;
        this.c = str2;
        this.d = num;
        this.e = str3;
        this.f = l;
        this.g = l2;
        this.h = zm4Var;
        this.i = xm4Var;
        this.j = str4;
        this.k = z;
        this.l = str5;
        this.m = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof an4)) {
            return false;
        }
        an4 an4Var = (an4) obj;
        return this.a.equals(an4Var.a) && this.b.equals(an4Var.b) && t73.d(this.c, an4Var.c) && t73.d(this.d, an4Var.d) && t73.d(this.e, an4Var.e) && t73.d(this.f, an4Var.f) && t73.d(this.g, an4Var.g) && this.h.equals(an4Var.h) && this.i == an4Var.i && t73.d(this.j, an4Var.j) && this.k == an4Var.k && t73.d(this.l, an4Var.l) && this.m.equals(an4Var.m);
    }

    public final int hashCode() {
        int iC = dr0.c(dr0.c(this.a.hashCode() * 31, 31, this.b), 31, this.c);
        Integer num = this.d;
        int iHashCode = (iC + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.e;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Long l = this.f;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.g;
        int iHashCode4 = (this.h.hashCode() + ((iHashCode3 + (l2 == null ? 0 : l2.hashCode())) * 31)) * 31;
        xm4 xm4Var = this.i;
        int iHashCode5 = (iHashCode4 + (xm4Var == null ? 0 : xm4Var.hashCode())) * 31;
        String str2 = this.j;
        int iC2 = bv0.c((iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.k);
        String str3 = this.l;
        return this.m.hashCode() + ((iC2 + (str3 != null ? str3.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "NetworkRequest(id=" + this.a + ", url=" + this.b + ", method=" + this.c + ", statusCode=" + this.d + ", networkProtocol=" + this.e + ", requestBytesSent=" + this.f + ", responseBytesReceived=" + this.g + ", timings=" + this.h + ", fetchType=" + this.i + ", errorDescription=" + this.j + ", canceled=" + this.k + ", errorType=" + this.l + ", redirects=" + this.m + ")";
    }
}
