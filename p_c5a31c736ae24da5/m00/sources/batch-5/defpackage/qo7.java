package defpackage;

import java.util.Date;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class qo7 {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final int f;
    public final Map g;
    public final Map h;
    public final po7 i;
    public final Map j;
    public final Map k;
    public final double l;
    public final Date m;
    public final int n;
    public final Date o;
    public final Date p;

    public qo7(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, int i, LinkedHashMap linkedHashMap, LinkedHashMap linkedHashMap2, po7 po7Var, Map map, Map map2, double d, Date date, int i2, Date date2, Date date3) {
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = z4;
        this.e = z5;
        this.f = i;
        this.g = linkedHashMap;
        this.h = linkedHashMap2;
        this.i = po7Var;
        this.j = map;
        this.k = map2;
        this.l = d;
        this.m = date;
        this.n = i2;
        this.o = date2;
        this.p = date3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qo7)) {
            return false;
        }
        qo7 qo7Var = (qo7) obj;
        return this.a == qo7Var.a && this.b == qo7Var.b && this.c == qo7Var.c && this.d == qo7Var.d && this.e == qo7Var.e && this.f == qo7Var.f && t73.d(this.g, qo7Var.g) && t73.d(this.h, qo7Var.h) && t73.d(this.i, qo7Var.i) && t73.d(this.j, qo7Var.j) && t73.d(this.k, qo7Var.k) && Double.compare(this.l, qo7Var.l) == 0 && t73.d(this.m, qo7Var.m) && this.n == qo7Var.n && t73.d(this.o, qo7Var.o) && t73.d(this.p, qo7Var.p);
    }

    public final int hashCode() {
        int iD = d37.d(this.f, bv0.c(bv0.c(bv0.c(bv0.c(Boolean.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31);
        Map map = this.g;
        int iHashCode = (iD + (map == null ? 0 : map.hashCode())) * 31;
        Map map2 = this.h;
        int iHashCode2 = (iHashCode + (map2 == null ? 0 : map2.hashCode())) * 31;
        po7 po7Var = this.i;
        int iHashCode3 = (iHashCode2 + (po7Var == null ? 0 : po7Var.a.hashCode())) * 31;
        Map map3 = this.j;
        int iHashCode4 = (iHashCode3 + (map3 == null ? 0 : map3.hashCode())) * 31;
        Map map4 = this.k;
        int iHashCode5 = (Double.hashCode(this.l) + ((iHashCode4 + (map4 == null ? 0 : map4.hashCode())) * 31)) * 31;
        Date date = this.m;
        int iD2 = d37.d(this.n, (iHashCode5 + (date == null ? 0 : date.hashCode())) * 31, 31);
        Date date2 = this.o;
        int iHashCode6 = (iD2 + (date2 == null ? 0 : date2.hashCode())) * 31;
        Date date3 = this.p;
        return iHashCode6 + (date3 != null ? date3.hashCode() : 0);
    }

    public final String toString() {
        return "UpdatesNativeInterfaceStateContext(isUpdateAvailable=" + this.a + ", isUpdatePending=" + this.b + ", isChecking=" + this.c + ", isDownloading=" + this.d + ", isRestarting=" + this.e + ", restartCount=" + this.f + ", latestManifest=" + this.g + ", downloadedManifest=" + this.h + ", rollback=" + this.i + ", checkError=" + this.j + ", downloadError=" + this.k + ", downloadProgress=" + this.l + ", lastCheckForUpdateTime=" + this.m + ", sequenceNumber=" + this.n + ", downloadStartTime=" + this.o + ", downloadFinishTime=" + this.p + ")";
    }
}
