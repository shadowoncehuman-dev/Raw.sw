package defpackage;

import android.os.Bundle;
import java.util.EnumMap;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class gc8 {
    public static final gc8 f = new gc8((Boolean) null, 100, (Boolean) null, (String) null);
    public final int a;
    public final String b;
    public final Boolean c;
    public final String d;
    public final EnumMap e;

    public gc8(Boolean bool, int i, Boolean bool2, String str) {
        EnumMap enumMap = new EnumMap(sj8.class);
        this.e = enumMap;
        enumMap.put(sj8.A, bool == null ? pj8.y : bool.booleanValue() ? pj8.B : pj8.A);
        this.a = i;
        this.b = d();
        this.c = bool2;
        this.d = str;
    }

    public static gc8 b(String str) {
        if (str == null || str.length() <= 0) {
            return f;
        }
        String[] strArrSplit = str.split(":");
        int i = Integer.parseInt(strArrSplit[0]);
        EnumMap enumMap = new EnumMap(sj8.class);
        sj8[] sj8VarArr = rj8.z.x;
        int length = sj8VarArr.length;
        int i2 = 1;
        int i3 = 0;
        while (i3 < length) {
            enumMap.put(sj8VarArr[i3], uj8.e(strArrSplit[i2].charAt(0)));
            i3++;
            i2++;
        }
        return new gc8(enumMap, i, (Boolean) null, (String) null);
    }

    public static gc8 c(int i, Bundle bundle) {
        if (bundle == null) {
            return new gc8((Boolean) null, i, (Boolean) null, (String) null);
        }
        EnumMap enumMap = new EnumMap(sj8.class);
        for (sj8 sj8Var : rj8.z.x) {
            enumMap.put(sj8Var, uj8.d(bundle.getString(sj8Var.x)));
        }
        return new gc8(enumMap, i, bundle.containsKey("is_dma_region") ? Boolean.valueOf(bundle.getString("is_dma_region")) : null, bundle.getString("cps_display_str"));
    }

    public final pj8 a() {
        pj8 pj8Var = (pj8) this.e.get(sj8.A);
        return pj8Var == null ? pj8.y : pj8Var;
    }

    public final String d() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.a);
        for (sj8 sj8Var : rj8.z.x) {
            sb.append(":");
            sb.append(uj8.h((pj8) this.e.get(sj8Var)));
        }
        return sb.toString();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof gc8)) {
            return false;
        }
        gc8 gc8Var = (gc8) obj;
        if (this.b.equalsIgnoreCase(gc8Var.b) && Objects.equals(this.c, gc8Var.c)) {
            return Objects.equals(this.d, gc8Var.d);
        }
        return false;
    }

    public final int hashCode() {
        int i;
        Boolean bool = this.c;
        if (bool == null) {
            i = 3;
        } else {
            i = true != bool.booleanValue() ? 13 : 7;
        }
        String str = this.d;
        return ((str == null ? 17 : str.hashCode()) * 137) + this.b.hashCode() + (i * 29);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("source=");
        sb.append(uj8.a(this.a));
        for (sj8 sj8Var : rj8.z.x) {
            sb.append(",");
            sb.append(sj8Var.x);
            sb.append("=");
            pj8 pj8Var = (pj8) this.e.get(sj8Var);
            if (pj8Var == null) {
                sb.append("uninitialized");
            } else {
                int iOrdinal = pj8Var.ordinal();
                if (iOrdinal == 0) {
                    sb.append("uninitialized");
                } else if (iOrdinal == 1) {
                    sb.append("eu_consent_policy");
                } else if (iOrdinal == 2) {
                    sb.append("denied");
                } else if (iOrdinal == 3) {
                    sb.append("granted");
                }
            }
        }
        Boolean bool = this.c;
        if (bool != null) {
            sb.append(",isDmaRegion=");
            sb.append(bool);
        }
        String str = this.d;
        if (str != null) {
            sb.append(",cpsDisplayStr=");
            sb.append(str);
        }
        return sb.toString();
    }

    public gc8(EnumMap enumMap, int i, Boolean bool, String str) {
        EnumMap enumMap2 = new EnumMap(sj8.class);
        this.e = enumMap2;
        enumMap2.putAll(enumMap);
        this.a = i;
        this.b = d();
        this.c = bool;
        this.d = str;
    }
}
