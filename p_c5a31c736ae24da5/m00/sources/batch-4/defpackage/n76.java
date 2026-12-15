package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class n76 {
    public w28 a;
    public ArrayList b;

    public static long a(ee1 ee1Var, long j) {
        w28 w28Var = ee1Var.d;
        ArrayList arrayList = ee1Var.k;
        if (w28Var instanceof yr2) {
            return j;
        }
        int size = arrayList.size();
        long jMin = j;
        for (int i = 0; i < size; i++) {
            yd1 yd1Var = (yd1) arrayList.get(i);
            if (yd1Var instanceof ee1) {
                ee1 ee1Var2 = (ee1) yd1Var;
                if (ee1Var2.d != w28Var) {
                    jMin = Math.min(jMin, a(ee1Var2, ((long) ee1Var2.f) + j));
                }
            }
        }
        ee1 ee1Var3 = w28Var.i;
        ee1 ee1Var4 = w28Var.h;
        if (ee1Var != ee1Var3) {
            return jMin;
        }
        long j2 = j - w28Var.j();
        return Math.min(Math.min(jMin, a(ee1Var4, j2)), j2 - ((long) ee1Var4.f));
    }

    public static long b(ee1 ee1Var, long j) {
        w28 w28Var = ee1Var.d;
        ArrayList arrayList = ee1Var.k;
        if (w28Var instanceof yr2) {
            return j;
        }
        int size = arrayList.size();
        long jMax = j;
        for (int i = 0; i < size; i++) {
            yd1 yd1Var = (yd1) arrayList.get(i);
            if (yd1Var instanceof ee1) {
                ee1 ee1Var2 = (ee1) yd1Var;
                if (ee1Var2.d != w28Var) {
                    jMax = Math.max(jMax, b(ee1Var2, ((long) ee1Var2.f) + j));
                }
            }
        }
        ee1 ee1Var3 = w28Var.h;
        ee1 ee1Var4 = w28Var.i;
        if (ee1Var != ee1Var3) {
            return jMax;
        }
        long j2 = w28Var.j() + j;
        return Math.max(Math.max(jMax, b(ee1Var4, j2)), j2 - ((long) ee1Var4.f));
    }
}
