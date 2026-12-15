package defpackage;

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class nm4 {
    public static final SparseArray x;
    public static final /* synthetic */ nm4[] y;

    /* JADX INFO: Fake field, exist only in values array */
    nm4 EF1;

    static {
        nm4 nm4Var = new nm4("MOBILE", 0);
        nm4 nm4Var2 = new nm4("WIFI", 1);
        nm4 nm4Var3 = new nm4("MOBILE_MMS", 2);
        nm4 nm4Var4 = new nm4("MOBILE_SUPL", 3);
        nm4 nm4Var5 = new nm4("MOBILE_DUN", 4);
        nm4 nm4Var6 = new nm4("MOBILE_HIPRI", 5);
        nm4 nm4Var7 = new nm4("WIMAX", 6);
        nm4 nm4Var8 = new nm4("BLUETOOTH", 7);
        nm4 nm4Var9 = new nm4("DUMMY", 8);
        nm4 nm4Var10 = new nm4("ETHERNET", 9);
        nm4 nm4Var11 = new nm4("MOBILE_FOTA", 10);
        nm4 nm4Var12 = new nm4("MOBILE_IMS", 11);
        nm4 nm4Var13 = new nm4("MOBILE_CBS", 12);
        nm4 nm4Var14 = new nm4("WIFI_P2P", 13);
        nm4 nm4Var15 = new nm4("MOBILE_IA", 14);
        nm4 nm4Var16 = new nm4("MOBILE_EMERGENCY", 15);
        nm4 nm4Var17 = new nm4("PROXY", 16);
        nm4 nm4Var18 = new nm4("VPN", 17);
        nm4 nm4Var19 = new nm4("NONE", 18);
        y = new nm4[]{nm4Var, nm4Var2, nm4Var3, nm4Var4, nm4Var5, nm4Var6, nm4Var7, nm4Var8, nm4Var9, nm4Var10, nm4Var11, nm4Var12, nm4Var13, nm4Var14, nm4Var15, nm4Var16, nm4Var17, nm4Var18, nm4Var19};
        SparseArray sparseArray = new SparseArray();
        x = sparseArray;
        sparseArray.put(0, nm4Var);
        sparseArray.put(1, nm4Var2);
        sparseArray.put(2, nm4Var3);
        sparseArray.put(3, nm4Var4);
        sparseArray.put(4, nm4Var5);
        sparseArray.put(5, nm4Var6);
        sparseArray.put(6, nm4Var7);
        sparseArray.put(7, nm4Var8);
        sparseArray.put(8, nm4Var9);
        sparseArray.put(9, nm4Var10);
        sparseArray.put(10, nm4Var11);
        sparseArray.put(11, nm4Var12);
        sparseArray.put(12, nm4Var13);
        sparseArray.put(13, nm4Var14);
        sparseArray.put(14, nm4Var15);
        sparseArray.put(15, nm4Var16);
        sparseArray.put(16, nm4Var17);
        sparseArray.put(17, nm4Var18);
        sparseArray.put(-1, nm4Var19);
    }

    public static nm4 valueOf(String str) {
        return (nm4) Enum.valueOf(nm4.class, str);
    }

    public static nm4[] values() {
        return (nm4[]) y.clone();
    }
}
