package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class fi {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final gj e;
    public final String f;
    public final String g;
    public final String h;
    public final String i;
    public final String j;
    public final String k;
    public final String l;
    public final String m;
    public final String n;

    public fi(String str, String str2, String str3, String str4, gj gjVar, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = gjVar;
        this.f = str5;
        this.g = str6;
        this.h = str7;
        this.i = str8;
        this.j = str9;
        this.k = str10;
        this.l = str11;
        this.m = str12;
        this.n = str13;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fi)) {
            return false;
        }
        fi fiVar = (fi) obj;
        return t73.d(this.a, fiVar.a) && this.b.equals(fiVar.b) && t73.d(this.c, fiVar.c) && t73.d(this.d, fiVar.d) && t73.d(this.e, fiVar.e) && t73.d(this.f, fiVar.f) && t73.d(this.g, fiVar.g) && t73.d(this.h, fiVar.h) && t73.d(this.i, fiVar.i) && t73.d(this.j, fiVar.j) && t73.d(this.k, fiVar.k) && this.l.equals(fiVar.l) && this.m.equals(fiVar.m) && t73.d(this.n, fiVar.n);
    }

    public final int hashCode() {
        String str = this.a;
        int iC = dr0.c((str == null ? 0 : str.hashCode()) * 31, 31, this.b);
        String str2 = this.c;
        int iHashCode = (iC + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.d;
        int iHashCode2 = (iHashCode + (str3 == null ? 0 : str3.hashCode())) * 31;
        gj gjVar = this.e;
        int iHashCode3 = (iHashCode2 + (gjVar == null ? 0 : gjVar.hashCode())) * 31;
        String str4 = this.f;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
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
        return iC2 + (str10 != null ? str10.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbO = dr0.o("AppMetadata(appName=", this.a, ", appIdentifier=", this.b, ", appVersion=");
        dr0.s(sbO, this.c, ", appBuildNumber=", this.d, ", appUpdatesInfo=");
        sbO.append(this.e);
        sbO.append(", appEasBuildId=");
        sbO.append(this.f);
        sbO.append(", languageTag=");
        dr0.s(sbO, this.g, ", deviceOs=", this.h, ", deviceOsVersion=");
        dr0.s(sbO, this.i, ", deviceModel=", this.j, ", deviceName=");
        dr0.s(sbO, this.k, ", expoSdkVersion=", this.l, ", reactNativeVersion=");
        sbO.append(this.m);
        sbO.append(", clientVersion=");
        sbO.append(this.n);
        sbO.append(")");
        return sbO.toString();
    }
}
