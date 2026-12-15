package defpackage;

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class lh5 {
    public static final lh5 x;
    public static final /* synthetic */ lh5[] y;

    static {
        lh5 lh5Var = new lh5("DEFAULT", 0);
        x = lh5Var;
        lh5 lh5Var2 = new lh5("UNMETERED_ONLY", 1);
        lh5 lh5Var3 = new lh5("UNMETERED_OR_DAILY", 2);
        lh5 lh5Var4 = new lh5("FAST_IF_RADIO_AWAKE", 3);
        lh5 lh5Var5 = new lh5("NEVER", 4);
        lh5 lh5Var6 = new lh5("UNRECOGNIZED", 5);
        y = new lh5[]{lh5Var, lh5Var2, lh5Var3, lh5Var4, lh5Var5, lh5Var6};
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, lh5Var);
        sparseArray.put(1, lh5Var2);
        sparseArray.put(2, lh5Var3);
        sparseArray.put(3, lh5Var4);
        sparseArray.put(4, lh5Var5);
        sparseArray.put(-1, lh5Var6);
    }

    public static lh5 valueOf(String str) {
        return (lh5) Enum.valueOf(lh5.class, str);
    }

    public static lh5[] values() {
        return (lh5[]) y.clone();
    }
}
