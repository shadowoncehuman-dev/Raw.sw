package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class s30 {
    public pq3 a;
    public pq3 b;
    public pq3 c;
    public pq3 d;
    public pq3 e;
    public pq3 f;
    public pq3 g;
    public pq3 h;
    public pq3 i;
    public pq3 j;
    public pq3 k;
    public pq3 l;
    public pq3 m;

    public static xo0 a(zu0 zu0Var, zu0 zu0Var2, zu0 zu0Var3, zu0 zu0Var4, float f, float f2) {
        float f3 = zu0Var.b;
        float f4 = zu0Var3.b;
        float f5 = f3 + f4;
        float f6 = zu0Var.a;
        float f7 = zu0Var2.a;
        float f8 = f6 + f7;
        float f9 = zu0Var2.b;
        float f10 = zu0Var4.b;
        float f11 = f9 + f10;
        float f12 = zu0Var3.a;
        float f13 = zu0Var4.a;
        float f14 = f12 + f13;
        float fMin = f5 > 0.0f ? Math.min(f2 / f5, 1.0f) : 0.0f;
        float fMin2 = f8 > 0.0f ? Math.min(f / f8, 1.0f) : 0.0f;
        float fMin3 = f11 > 0.0f ? Math.min(f2 / f11, 1.0f) : 0.0f;
        float fMin4 = f14 > 0.0f ? Math.min(f / f14, 1.0f) : 0.0f;
        return new xo0(new zu0(Math.min(fMin2, fMin) * f6, Math.min(fMin2, fMin) * f3), new zu0(Math.min(fMin3, fMin2) * f7, Math.min(fMin3, fMin2) * f9), new zu0(Math.min(fMin4, fMin) * f12, Math.min(fMin4, fMin) * f4), new zu0(Math.min(fMin4, fMin3) * f13, Math.min(fMin4, fMin3) * f10));
    }

    public final boolean b() {
        return (this.a == null && this.b == null && this.c == null && this.d == null && this.e == null && this.f == null && this.g == null && this.h == null && this.i == null && this.j == null && this.k == null && this.l == null && this.m == null) ? false : true;
    }

    public final xo0 c(int i, Context context, float f, float f2) {
        context.getClass();
        zu0 zu0Var = new zu0(0.0f, 0.0f);
        if (i == 0) {
            pq3 pq3Var = this.j;
            if (pq3Var == null && (pq3Var = this.f) == null && (pq3Var = this.b) == null) {
                pq3Var = this.a;
            }
            zu0 zu0Var2 = pq3Var != null ? new zu0(pq3Var, f, f2) : zu0Var;
            pq3 pq3Var2 = this.k;
            if (pq3Var2 == null && (pq3Var2 = this.g) == null && (pq3Var2 = this.c) == null) {
                pq3Var2 = this.a;
            }
            zu0 zu0Var3 = pq3Var2 != null ? new zu0(pq3Var2, f, f2) : zu0Var;
            pq3 pq3Var3 = this.l;
            if (pq3Var3 == null && (pq3Var3 = this.h) == null && (pq3Var3 = this.d) == null) {
                pq3Var3 = this.a;
            }
            zu0 zu0Var4 = pq3Var3 != null ? new zu0(pq3Var3, f, f2) : zu0Var;
            pq3 pq3Var4 = this.m;
            if (pq3Var4 == null && (pq3Var4 = this.i) == null && (pq3Var4 = this.e) == null) {
                pq3Var4 = this.a;
            }
            if (pq3Var4 != null) {
                zu0Var = new zu0(pq3Var4, f, f2);
            }
            return a(zu0Var2, zu0Var3, zu0Var4, zu0Var, f, f2);
        }
        if (i != 1) {
            p70.s("Expected?.resolved layout direction");
            return null;
        }
        boolean z = context.getSharedPreferences("com.facebook.react.modules.i18nmanager.I18nUtil", 0).getBoolean("RCTI18nUtil_makeRTLFlipLeftAndRightStyles", true);
        pq3 pq3Var5 = this.k;
        if (z) {
            if (pq3Var5 == null && (pq3Var5 = this.g) == null && (pq3Var5 = this.c) == null) {
                pq3Var5 = this.a;
            }
            zu0 zu0Var5 = pq3Var5 != null ? new zu0(pq3Var5, f, f2) : zu0Var;
            pq3 pq3Var6 = this.j;
            if (pq3Var6 == null && (pq3Var6 = this.f) == null && (pq3Var6 = this.b) == null) {
                pq3Var6 = this.a;
            }
            zu0 zu0Var6 = pq3Var6 != null ? new zu0(pq3Var6, f, f2) : zu0Var;
            pq3 pq3Var7 = this.m;
            if (pq3Var7 == null && (pq3Var7 = this.i) == null && (pq3Var7 = this.e) == null) {
                pq3Var7 = this.a;
            }
            zu0 zu0Var7 = pq3Var7 != null ? new zu0(pq3Var7, f, f2) : zu0Var;
            pq3 pq3Var8 = this.l;
            if (pq3Var8 == null && (pq3Var8 = this.h) == null && (pq3Var8 = this.d) == null) {
                pq3Var8 = this.a;
            }
            if (pq3Var8 != null) {
                zu0Var = new zu0(pq3Var8, f, f2);
            }
            return a(zu0Var5, zu0Var6, zu0Var7, zu0Var, f, f2);
        }
        if (pq3Var5 == null && (pq3Var5 = this.g) == null && (pq3Var5 = this.b) == null) {
            pq3Var5 = this.a;
        }
        zu0 zu0Var8 = pq3Var5 != null ? new zu0(pq3Var5, f, f2) : zu0Var;
        pq3 pq3Var9 = this.j;
        if (pq3Var9 == null && (pq3Var9 = this.f) == null && (pq3Var9 = this.c) == null) {
            pq3Var9 = this.a;
        }
        zu0 zu0Var9 = pq3Var9 != null ? new zu0(pq3Var9, f, f2) : zu0Var;
        pq3 pq3Var10 = this.m;
        if (pq3Var10 == null && (pq3Var10 = this.h) == null && (pq3Var10 = this.d) == null) {
            pq3Var10 = this.a;
        }
        zu0 zu0Var10 = pq3Var10 != null ? new zu0(pq3Var10, f, f2) : zu0Var;
        pq3 pq3Var11 = this.l;
        if (pq3Var11 == null && (pq3Var11 = this.i) == null && (pq3Var11 = this.e) == null) {
            pq3Var11 = this.a;
        }
        if (pq3Var11 != null) {
            zu0Var = new zu0(pq3Var11, f, f2);
        }
        return a(zu0Var8, zu0Var9, zu0Var10, zu0Var, f, f2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s30)) {
            return false;
        }
        s30 s30Var = (s30) obj;
        return t73.d(this.a, s30Var.a) && t73.d(this.b, s30Var.b) && t73.d(this.c, s30Var.c) && t73.d(this.d, s30Var.d) && t73.d(this.e, s30Var.e) && t73.d(this.f, s30Var.f) && t73.d(this.g, s30Var.g) && t73.d(this.h, s30Var.h) && t73.d(this.i, s30Var.i) && t73.d(this.j, s30Var.j) && t73.d(this.k, s30Var.k) && t73.d(this.l, s30Var.l) && t73.d(this.m, s30Var.m);
    }

    public final int hashCode() {
        pq3 pq3Var = this.a;
        int iHashCode = (pq3Var == null ? 0 : pq3Var.hashCode()) * 31;
        pq3 pq3Var2 = this.b;
        int iHashCode2 = (iHashCode + (pq3Var2 == null ? 0 : pq3Var2.hashCode())) * 31;
        pq3 pq3Var3 = this.c;
        int iHashCode3 = (iHashCode2 + (pq3Var3 == null ? 0 : pq3Var3.hashCode())) * 31;
        pq3 pq3Var4 = this.d;
        int iHashCode4 = (iHashCode3 + (pq3Var4 == null ? 0 : pq3Var4.hashCode())) * 31;
        pq3 pq3Var5 = this.e;
        int iHashCode5 = (iHashCode4 + (pq3Var5 == null ? 0 : pq3Var5.hashCode())) * 31;
        pq3 pq3Var6 = this.f;
        int iHashCode6 = (iHashCode5 + (pq3Var6 == null ? 0 : pq3Var6.hashCode())) * 31;
        pq3 pq3Var7 = this.g;
        int iHashCode7 = (iHashCode6 + (pq3Var7 == null ? 0 : pq3Var7.hashCode())) * 31;
        pq3 pq3Var8 = this.h;
        int iHashCode8 = (iHashCode7 + (pq3Var8 == null ? 0 : pq3Var8.hashCode())) * 31;
        pq3 pq3Var9 = this.i;
        int iHashCode9 = (iHashCode8 + (pq3Var9 == null ? 0 : pq3Var9.hashCode())) * 31;
        pq3 pq3Var10 = this.j;
        int iHashCode10 = (iHashCode9 + (pq3Var10 == null ? 0 : pq3Var10.hashCode())) * 31;
        pq3 pq3Var11 = this.k;
        int iHashCode11 = (iHashCode10 + (pq3Var11 == null ? 0 : pq3Var11.hashCode())) * 31;
        pq3 pq3Var12 = this.l;
        int iHashCode12 = (iHashCode11 + (pq3Var12 == null ? 0 : pq3Var12.hashCode())) * 31;
        pq3 pq3Var13 = this.m;
        return iHashCode12 + (pq3Var13 != null ? pq3Var13.hashCode() : 0);
    }

    public final String toString() {
        return "BorderRadiusStyle(uniform=" + this.a + ", topLeft=" + this.b + ", topRight=" + this.c + ", bottomLeft=" + this.d + ", bottomRight=" + this.e + ", topStart=" + this.f + ", topEnd=" + this.g + ", bottomStart=" + this.h + ", bottomEnd=" + this.i + ", startStart=" + this.j + ", startEnd=" + this.k + ", endStart=" + this.l + ", endEnd=" + this.m + ")";
    }
}
