package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@xj6
public final class ik6 {
    public static final hk6 Companion = new hk6();
    public final String a;
    public final String b;
    public final String c;
    public final boolean d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public final String i;
    public final String j;
    public final String k;
    public final String l;
    public final String m;
    public final String n;
    public final String o;
    public final String p;
    public final String q;
    public final String r;
    public final String s;
    public final String t;
    public final String u;

    public /* synthetic */ ik6(int i, String str, String str2, String str3, boolean z, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, String str20) {
        if (3 != (i & 3)) {
            f66.C(i, 3, gk6.a.d());
            throw null;
        }
        this.a = str;
        this.b = str2;
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = str3;
        }
        if ((i & 8) == 0) {
            this.d = true;
        } else {
            this.d = z;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = str4;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = str5;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = str6;
        }
        if ((i & 128) == 0) {
            this.h = null;
        } else {
            this.h = str7;
        }
        if ((i & 256) == 0) {
            this.i = null;
        } else {
            this.i = str8;
        }
        if ((i & 512) == 0) {
            this.j = null;
        } else {
            this.j = str9;
        }
        if ((i & 1024) == 0) {
            this.k = null;
        } else {
            this.k = str10;
        }
        if ((i & 2048) == 0) {
            this.l = null;
        } else {
            this.l = str11;
        }
        if ((i & 4096) == 0) {
            this.m = null;
        } else {
            this.m = str12;
        }
        if ((i & 8192) == 0) {
            this.n = null;
        } else {
            this.n = str13;
        }
        if ((i & 16384) == 0) {
            this.o = null;
        } else {
            this.o = str14;
        }
        if ((32768 & i) == 0) {
            this.p = null;
        } else {
            this.p = str15;
        }
        if ((65536 & i) == 0) {
            this.q = null;
        } else {
            this.q = str16;
        }
        if ((131072 & i) == 0) {
            this.r = null;
        } else {
            this.r = str17;
        }
        if ((262144 & i) == 0) {
            this.s = null;
        } else {
            this.s = str18;
        }
        if ((524288 & i) == 0) {
            this.t = null;
        } else {
            this.t = str19;
        }
        if ((i & 1048576) == 0) {
            this.u = null;
        } else {
            this.u = str20;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ik6)) {
            return false;
        }
        ik6 ik6Var = (ik6) obj;
        return t73.d(this.a, ik6Var.a) && t73.d(this.b, ik6Var.b) && t73.d(this.c, ik6Var.c) && this.d == ik6Var.d && t73.d(this.e, ik6Var.e) && t73.d(this.f, ik6Var.f) && t73.d(this.g, ik6Var.g) && t73.d(this.h, ik6Var.h) && t73.d(this.i, ik6Var.i) && t73.d(this.j, ik6Var.j) && t73.d(this.k, ik6Var.k) && t73.d(this.l, ik6Var.l) && t73.d(this.m, ik6Var.m) && t73.d(this.n, ik6Var.n) && t73.d(this.o, ik6Var.o) && t73.d(this.p, ik6Var.p) && t73.d(this.q, ik6Var.q) && t73.d(this.r, ik6Var.r) && t73.d(this.s, ik6Var.s) && t73.d(this.t, ik6Var.t) && t73.d(this.u, ik6Var.u);
    }

    public final int hashCode() {
        int iC = dr0.c(this.a.hashCode() * 31, 31, this.b);
        String str = this.c;
        int iC2 = bv0.c((iC + (str == null ? 0 : str.hashCode())) * 31, 31, this.d);
        String str2 = this.e;
        int iHashCode = (iC2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f;
        int iHashCode2 = (iHashCode + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.g;
        int iHashCode3 = (iHashCode2 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.h;
        int iHashCode4 = (iHashCode3 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.i;
        int iHashCode5 = (iHashCode4 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.j;
        int iHashCode6 = (iHashCode5 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.k;
        int iHashCode7 = (iHashCode6 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.l;
        int iHashCode8 = (iHashCode7 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.m;
        int iHashCode9 = (iHashCode8 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.n;
        int iHashCode10 = (iHashCode9 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.o;
        int iHashCode11 = (iHashCode10 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.p;
        int iHashCode12 = (iHashCode11 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.q;
        int iHashCode13 = (iHashCode12 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.r;
        int iHashCode14 = (iHashCode13 + (str15 == null ? 0 : str15.hashCode())) * 31;
        String str16 = this.s;
        int iHashCode15 = (iHashCode14 + (str16 == null ? 0 : str16.hashCode())) * 31;
        String str17 = this.t;
        int iHashCode16 = (iHashCode15 + (str17 == null ? 0 : str17.hashCode())) * 31;
        String str18 = this.u;
        return iHashCode16 + (str18 != null ? str18.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbO = dr0.o("Session(id=", this.a, ", startTimestamp=", this.b, ", endTimestamp=");
        sbO.append(this.c);
        sbO.append(", isActive=");
        sbO.append(this.d);
        sbO.append(", environment=");
        dr0.s(sbO, this.e, ", appName=", this.f, ", appIdentifier=");
        dr0.s(sbO, this.g, ", appVersion=", this.h, ", appBuildNumber=");
        dr0.s(sbO, this.i, ", appUpdateId=", this.j, ", appUpdateRuntimeVersion=");
        dr0.s(sbO, this.k, ", appUpdateRequestHeaders=", this.l, ", appEasBuildId=");
        dr0.s(sbO, this.m, ", deviceOs=", this.n, ", deviceOsVersion=");
        dr0.s(sbO, this.o, ", deviceModel=", this.p, ", deviceName=");
        dr0.s(sbO, this.q, ", expoSdkVersion=", this.r, ", reactNativeVersion=");
        dr0.s(sbO, this.s, ", clientVersion=", this.t, ", languageTag=");
        return bv0.j(sbO, this.u, ")");
    }

    public ik6(String str, String str2, String str3, boolean z, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, String str20) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = z;
        this.e = str4;
        this.f = str5;
        this.g = str6;
        this.h = str7;
        this.i = str8;
        this.j = str9;
        this.k = str10;
        this.l = str11;
        this.m = str12;
        this.n = str13;
        this.o = str14;
        this.p = str15;
        this.q = str16;
        this.r = str17;
        this.s = str18;
        this.t = str19;
        this.u = str20;
    }
}
