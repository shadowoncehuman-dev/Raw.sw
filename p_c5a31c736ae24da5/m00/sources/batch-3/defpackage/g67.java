package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class g67 {
    public final Integer a;
    public final Integer b;
    public final String c;
    public final z83 d;
    public final z83 e;
    public final z83 f;
    public final z83 g;
    public final Float h;
    public final Integer i;
    public final Boolean j;
    public final Float k;
    public final Float l;
    public final String m;
    public final Float n;
    public final Float o;
    public final String p;
    public final String q;
    public final Integer r;
    public final Integer s;

    public g67(Integer num, Integer num2, String str, z83 z83Var, z83 z83Var2, z83 z83Var3, z83 z83Var4, Float f, Integer num3, Boolean bool, Float f2, Float f3, String str2, Float f4, Float f5, String str3, String str4, Integer num4, Integer num5) {
        this.a = num;
        this.b = num2;
        this.c = str;
        this.d = z83Var;
        this.e = z83Var2;
        this.f = z83Var3;
        this.g = z83Var4;
        this.h = f;
        this.i = num3;
        this.j = bool;
        this.k = f2;
        this.l = f3;
        this.m = str2;
        this.n = f4;
        this.o = f5;
        this.p = str3;
        this.q = str4;
        this.r = num4;
        this.s = num5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g67)) {
            return false;
        }
        g67 g67Var = (g67) obj;
        return t73.d(this.a, g67Var.a) && t73.d(this.b, g67Var.b) && t73.d(this.c, g67Var.c) && t73.d(this.d, g67Var.d) && t73.d(this.e, g67Var.e) && t73.d(this.f, g67Var.f) && t73.d(this.g, g67Var.g) && t73.d(this.h, g67Var.h) && t73.d(this.i, g67Var.i) && t73.d(this.j, g67Var.j) && t73.d(this.k, g67Var.k) && t73.d(this.l, g67Var.l) && t73.d(this.m, g67Var.m) && t73.d(this.n, g67Var.n) && t73.d(this.o, g67Var.o) && t73.d(this.p, g67Var.p) && t73.d(this.q, g67Var.q) && t73.d(this.r, g67Var.r) && t73.d(this.s, g67Var.s);
    }

    public final int hashCode() {
        Integer num = this.a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.b;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.c;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        z83 z83Var = this.d;
        int iHashCode4 = (iHashCode3 + (z83Var == null ? 0 : z83Var.hashCode())) * 31;
        z83 z83Var2 = this.e;
        int iHashCode5 = (iHashCode4 + (z83Var2 == null ? 0 : z83Var2.hashCode())) * 31;
        z83 z83Var3 = this.f;
        int iHashCode6 = (iHashCode5 + (z83Var3 == null ? 0 : z83Var3.hashCode())) * 31;
        z83 z83Var4 = this.g;
        int iHashCode7 = (iHashCode6 + (z83Var4 == null ? 0 : z83Var4.hashCode())) * 31;
        Float f = this.h;
        int iHashCode8 = (iHashCode7 + (f == null ? 0 : f.hashCode())) * 31;
        Integer num3 = this.i;
        int iHashCode9 = (iHashCode8 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Boolean bool = this.j;
        int iHashCode10 = (iHashCode9 + (bool == null ? 0 : bool.hashCode())) * 31;
        Float f2 = this.k;
        int iHashCode11 = (iHashCode10 + (f2 == null ? 0 : f2.hashCode())) * 31;
        Float f3 = this.l;
        int iHashCode12 = (iHashCode11 + (f3 == null ? 0 : f3.hashCode())) * 31;
        String str2 = this.m;
        int iHashCode13 = (iHashCode12 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Float f4 = this.n;
        int iHashCode14 = (iHashCode13 + (f4 == null ? 0 : f4.hashCode())) * 31;
        Float f5 = this.o;
        int iHashCode15 = (iHashCode14 + (f5 == null ? 0 : f5.hashCode())) * 31;
        String str3 = this.p;
        int iHashCode16 = (iHashCode15 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.q;
        int iHashCode17 = (iHashCode16 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num4 = this.r;
        int iHashCode18 = (iHashCode17 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.s;
        return iHashCode18 + (num5 != null ? num5.hashCode() : 0);
    }

    public final String toString() {
        return "TabsAppearance(tabBarBackgroundColor=" + this.a + ", tabBarItemRippleColor=" + this.b + ", tabBarItemLabelVisibilityMode=" + this.c + ", normal=" + this.d + ", selected=" + this.e + ", focused=" + this.f + ", disabled=" + this.g + ", tabBarItemIconSize=" + this.h + ", tabBarItemActiveIndicatorColor=" + this.i + ", tabBarItemActiveIndicatorEnabled=" + this.j + ", tabBarItemActiveIndicatorWidth=" + this.k + ", tabBarItemActiveIndicatorHeight=" + this.l + ", tabBarItemTitleFontFamily=" + this.m + ", tabBarItemTitleSmallLabelFontSize=" + this.n + ", tabBarItemTitleLargeLabelFontSize=" + this.o + ", tabBarItemTitleFontWeight=" + this.p + ", tabBarItemTitleFontStyle=" + this.q + ", tabBarItemBadgeBackgroundColor=" + this.r + ", tabBarItemBadgeTextColor=" + this.s + ")";
    }
}
