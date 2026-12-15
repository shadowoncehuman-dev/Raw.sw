package defpackage;

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class mm4 {
    public static final SparseArray x;
    public static final /* synthetic */ mm4[] y;

    /* JADX INFO: Fake field, exist only in values array */
    mm4 EF1;

    static {
        mm4 mm4Var = new mm4("UNKNOWN_MOBILE_SUBTYPE", 0);
        mm4 mm4Var2 = new mm4("GPRS", 1);
        mm4 mm4Var3 = new mm4("EDGE", 2);
        mm4 mm4Var4 = new mm4("UMTS", 3);
        mm4 mm4Var5 = new mm4("CDMA", 4);
        mm4 mm4Var6 = new mm4("EVDO_0", 5);
        mm4 mm4Var7 = new mm4("EVDO_A", 6);
        mm4 mm4Var8 = new mm4("RTT", 7);
        mm4 mm4Var9 = new mm4("HSDPA", 8);
        mm4 mm4Var10 = new mm4("HSUPA", 9);
        mm4 mm4Var11 = new mm4("HSPA", 10);
        mm4 mm4Var12 = new mm4("IDEN", 11);
        mm4 mm4Var13 = new mm4("EVDO_B", 12);
        mm4 mm4Var14 = new mm4("LTE", 13);
        mm4 mm4Var15 = new mm4("EHRPD", 14);
        mm4 mm4Var16 = new mm4("HSPAP", 15);
        mm4 mm4Var17 = new mm4("GSM", 16);
        mm4 mm4Var18 = new mm4("TD_SCDMA", 17);
        mm4 mm4Var19 = new mm4("IWLAN", 18);
        mm4 mm4Var20 = new mm4("LTE_CA", 19);
        y = new mm4[]{mm4Var, mm4Var2, mm4Var3, mm4Var4, mm4Var5, mm4Var6, mm4Var7, mm4Var8, mm4Var9, mm4Var10, mm4Var11, mm4Var12, mm4Var13, mm4Var14, mm4Var15, mm4Var16, mm4Var17, mm4Var18, mm4Var19, mm4Var20, new mm4("COMBINED", 20)};
        SparseArray sparseArray = new SparseArray();
        x = sparseArray;
        sparseArray.put(0, mm4Var);
        sparseArray.put(1, mm4Var2);
        sparseArray.put(2, mm4Var3);
        sparseArray.put(3, mm4Var4);
        sparseArray.put(4, mm4Var5);
        sparseArray.put(5, mm4Var6);
        sparseArray.put(6, mm4Var7);
        sparseArray.put(7, mm4Var8);
        sparseArray.put(8, mm4Var9);
        sparseArray.put(9, mm4Var10);
        sparseArray.put(10, mm4Var11);
        sparseArray.put(11, mm4Var12);
        sparseArray.put(12, mm4Var13);
        sparseArray.put(13, mm4Var14);
        sparseArray.put(14, mm4Var15);
        sparseArray.put(15, mm4Var16);
        sparseArray.put(16, mm4Var17);
        sparseArray.put(17, mm4Var18);
        sparseArray.put(18, mm4Var19);
        sparseArray.put(19, mm4Var20);
    }

    public static mm4 valueOf(String str) {
        return (mm4) Enum.valueOf(mm4.class, str);
    }

    public static mm4[] values() {
        return (mm4[]) y.clone();
    }
}
