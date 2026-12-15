package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class jx6 {
    public final ex6 a;
    public final ex6 b;
    public final ex6 c;
    public final ex6 d;
    public final Boolean e;
    public final Boolean f;
    public final qx6 g;
    public final ex6 h;
    public final ex6 i;
    public final ex6 j;
    public final ex6 k;
    public final ex6 l;
    public final Boolean m;
    public final ex6 n;

    public jx6(ex6 ex6Var, ex6 ex6Var2, ex6 ex6Var3, ex6 ex6Var4, Boolean bool, Boolean bool2, qx6 qx6Var, ex6 ex6Var5, ex6 ex6Var6, ex6 ex6Var7, ex6 ex6Var8, ex6 ex6Var9, Boolean bool3, ex6 ex6Var10) {
        this.a = ex6Var;
        this.b = ex6Var2;
        this.c = ex6Var3;
        this.d = ex6Var4;
        this.e = bool;
        this.f = bool2;
        this.g = qx6Var;
        this.h = ex6Var5;
        this.i = ex6Var6;
        this.j = ex6Var7;
        this.k = ex6Var8;
        this.l = ex6Var9;
        this.m = bool3;
        this.n = ex6Var10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jx6)) {
            return false;
        }
        jx6 jx6Var = (jx6) obj;
        return t73.d(this.a, jx6Var.a) && t73.d(this.b, jx6Var.b) && t73.d(this.c, jx6Var.c) && t73.d(this.d, jx6Var.d) && t73.d(this.e, jx6Var.e) && t73.d(this.f, jx6Var.f) && this.g == jx6Var.g && t73.d(this.h, jx6Var.h) && t73.d(this.i, jx6Var.i) && t73.d(this.j, jx6Var.j) && t73.d(this.k, jx6Var.k) && t73.d(this.l, jx6Var.l) && t73.d(this.m, jx6Var.m) && t73.d(this.n, jx6Var.n);
    }

    public final int hashCode() {
        ex6 ex6Var = this.a;
        int iHashCode = (ex6Var == null ? 0 : ex6Var.hashCode()) * 31;
        ex6 ex6Var2 = this.b;
        int iHashCode2 = (iHashCode + (ex6Var2 == null ? 0 : ex6Var2.hashCode())) * 31;
        ex6 ex6Var3 = this.c;
        int iHashCode3 = (iHashCode2 + (ex6Var3 == null ? 0 : ex6Var3.hashCode())) * 31;
        ex6 ex6Var4 = this.d;
        int iHashCode4 = (iHashCode3 + (ex6Var4 == null ? 0 : ex6Var4.hashCode())) * 31;
        Boolean bool = this.e;
        int iHashCode5 = (iHashCode4 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.f;
        int iHashCode6 = (iHashCode5 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        qx6 qx6Var = this.g;
        int iHashCode7 = (iHashCode6 + (qx6Var == null ? 0 : qx6Var.hashCode())) * 31;
        ex6 ex6Var5 = this.h;
        int iHashCode8 = (iHashCode7 + (ex6Var5 == null ? 0 : ex6Var5.hashCode())) * 31;
        ex6 ex6Var6 = this.i;
        int iHashCode9 = (iHashCode8 + (ex6Var6 == null ? 0 : ex6Var6.hashCode())) * 31;
        ex6 ex6Var7 = this.j;
        int iHashCode10 = (iHashCode9 + (ex6Var7 == null ? 0 : ex6Var7.hashCode())) * 31;
        ex6 ex6Var8 = this.k;
        int iHashCode11 = (iHashCode10 + (ex6Var8 == null ? 0 : ex6Var8.hashCode())) * 31;
        ex6 ex6Var9 = this.l;
        int iHashCode12 = (iHashCode11 + (ex6Var9 == null ? 0 : ex6Var9.hashCode())) * 31;
        Boolean bool3 = this.m;
        int iHashCode13 = (iHashCode12 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        ex6 ex6Var10 = this.n;
        return iHashCode13 + (ex6Var10 != null ? ex6Var10.hashCode() : 0);
    }

    public final String toString() {
        return "StackHeaderToolbarMenuElementOptions(title=" + this.a + ", titleCondensed=" + this.b + ", tooltipText=" + this.c + ", accessibilityLabel=" + this.d + ", hidden=" + this.e + ", disabled=" + this.f + ", showAsAction=" + this.g + ", icon=" + this.h + ", iconTintColorNormal=" + this.i + ", iconTintColorPressed=" + this.j + ", iconTintColorFocused=" + this.k + ", iconTintColorDisabled=" + this.l + ", checked=" + this.m + ", menuTitle=" + this.n + ")";
    }
}
