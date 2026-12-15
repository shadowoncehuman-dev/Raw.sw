package defpackage;

import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ox6 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final boolean f;
    public final boolean g;
    public final qx6 h;
    public final Drawable i;
    public final Integer j;
    public final Integer k;
    public final Integer l;
    public final Integer m;
    public final String n;
    public final rx6 o;
    public final boolean p;

    public ox6(String str, String str2, String str3, String str4, String str5, boolean z, boolean z2, qx6 qx6Var, Drawable drawable, Integer num, Integer num2, Integer num3, Integer num4, String str6, rx6 rx6Var, boolean z3) {
        qx6Var.getClass();
        rx6Var.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = z;
        this.g = z2;
        this.h = qx6Var;
        this.i = drawable;
        this.j = num;
        this.k = num2;
        this.l = num3;
        this.m = num4;
        this.n = str6;
        this.o = rx6Var;
        this.p = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ox6)) {
            return false;
        }
        ox6 ox6Var = (ox6) obj;
        return this.a.equals(ox6Var.a) && t73.d(this.b, ox6Var.b) && t73.d(this.c, ox6Var.c) && t73.d(this.d, ox6Var.d) && t73.d(this.e, ox6Var.e) && this.f == ox6Var.f && this.g == ox6Var.g && this.h == ox6Var.h && t73.d(this.i, ox6Var.i) && t73.d(this.j, ox6Var.j) && t73.d(this.k, ox6Var.k) && t73.d(this.l, ox6Var.l) && t73.d(this.m, ox6Var.m) && t73.d(this.n, ox6Var.n) && this.o == ox6Var.o && this.p == ox6Var.p;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.d;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.e;
        int iHashCode5 = (this.h.hashCode() + bv0.c(bv0.c((iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31, 31, this.f), 31, this.g)) * 31;
        Drawable drawable = this.i;
        int iHashCode6 = (iHashCode5 + (drawable == null ? 0 : drawable.hashCode())) * 31;
        Integer num = this.j;
        int iHashCode7 = (iHashCode6 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.k;
        int iHashCode8 = (iHashCode7 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.l;
        int iHashCode9 = (iHashCode8 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.m;
        int iHashCode10 = (iHashCode9 + (num4 == null ? 0 : num4.hashCode())) * 31;
        String str5 = this.n;
        int iHashCode11 = str5 != null ? str5.hashCode() : 0;
        return Boolean.hashCode(this.p) + ((this.o.hashCode() + ((iHashCode10 + iHashCode11) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sbO = dr0.o("StackHeaderToolbarMenuItemConfig(id=", this.a, ", title=", this.b, ", titleCondensed=");
        dr0.s(sbO, this.c, ", tooltipText=", this.d, ", accessibilityLabel=");
        sbO.append(this.e);
        sbO.append(", hidden=");
        sbO.append(this.f);
        sbO.append(", disabled=");
        sbO.append(this.g);
        sbO.append(", showAsAction=");
        sbO.append(this.h);
        sbO.append(", icon=");
        sbO.append(this.i);
        sbO.append(", iconTintColorNormal=");
        sbO.append(this.j);
        sbO.append(", iconTintColorPressed=");
        sbO.append(this.k);
        sbO.append(", iconTintColorFocused=");
        sbO.append(this.l);
        sbO.append(", iconTintColorDisabled=");
        sbO.append(this.m);
        sbO.append(", groupId=");
        sbO.append(this.n);
        sbO.append(", itemType=");
        sbO.append(this.o);
        sbO.append(", initialToggleState=");
        sbO.append(this.p);
        sbO.append(")");
        return sbO.toString();
    }
}
