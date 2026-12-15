package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@xj6
public final class id4 {
    public static final ed4 Companion = new ed4();
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final dd4 f;
    public final String g;
    public final String h;
    public final String i;
    public final String j;
    public final String k;
    public final String l;
    public final String m;
    public final String n;
    public final String o;

    public /* synthetic */ id4(int i, String str, String str2, String str3, String str4, String str5, dd4 dd4Var, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14) {
        if (16383 != (i & 16383)) {
            f66.C(i, 16383, ad4.a.d());
            throw null;
        }
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = dd4Var;
        this.g = str6;
        this.h = str7;
        this.i = str8;
        this.j = str9;
        this.k = str10;
        this.l = str11;
        this.m = str12;
        this.n = str13;
        if ((i & 16384) == 0) {
            this.o = null;
        } else {
            this.o = str14;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof id4)) {
            return false;
        }
        id4 id4Var = (id4) obj;
        return t73.d(this.a, id4Var.a) && t73.d(this.b, id4Var.b) && t73.d(this.c, id4Var.c) && t73.d(this.d, id4Var.d) && t73.d(this.e, id4Var.e) && t73.d(this.f, id4Var.f) && t73.d(this.g, id4Var.g) && t73.d(this.h, id4Var.h) && t73.d(this.i, id4Var.i) && t73.d(this.j, id4Var.j) && t73.d(this.k, id4Var.k) && t73.d(this.l, id4Var.l) && t73.d(this.m, id4Var.m) && t73.d(this.n, id4Var.n) && t73.d(this.o, id4Var.o);
    }

    public final int hashCode() {
        String str = this.a;
        int iC = dr0.c((str == null ? 0 : str.hashCode()) * 31, 31, this.b);
        String str2 = this.c;
        int iHashCode = (iC + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.d;
        int iHashCode2 = (iHashCode + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.e;
        int iHashCode3 = (iHashCode2 + (str4 == null ? 0 : str4.hashCode())) * 31;
        dd4 dd4Var = this.f;
        int iHashCode4 = (iHashCode3 + (dd4Var == null ? 0 : dd4Var.hashCode())) * 31;
        String str5 = this.g;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.h;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.i;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.j;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.k;
        int iC2 = dr0.c(dr0.c((iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31, 31, this.l), 31, this.m);
        String str10 = this.n;
        int iHashCode9 = (iC2 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.o;
        return iHashCode9 + (str11 != null ? str11.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbO = dr0.o("Metadata(appName=", this.a, ", appIdentifier=", this.b, ", appVersion=");
        dr0.s(sbO, this.c, ", appBuildNumber=", this.d, ", appEasBuildId=");
        sbO.append(this.e);
        sbO.append(", appUpdatesInfo=");
        sbO.append(this.f);
        sbO.append(", languageTag=");
        dr0.s(sbO, this.g, ", deviceOs=", this.h, ", deviceOsVersion=");
        dr0.s(sbO, this.i, ", deviceModel=", this.j, ", deviceName=");
        dr0.s(sbO, this.k, ", expoSdkVersion=", this.l, ", reactNativeVersion=");
        dr0.s(sbO, this.m, ", clientVersion=", this.n, ", environment=");
        return bv0.j(sbO, this.o, ")");
    }

    public id4(String str, String str2, String str3, String str4, String str5, dd4 dd4Var, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = dd4Var;
        this.g = str6;
        this.h = str7;
        this.i = str8;
        this.j = str9;
        this.k = str10;
        this.l = str11;
        this.m = str12;
        this.n = str13;
        this.o = str14;
    }
}
