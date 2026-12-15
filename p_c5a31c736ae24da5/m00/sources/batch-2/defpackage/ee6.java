package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ee6 {
    public static final ee6 A;
    public static final /* synthetic */ ee6[] B;
    public static final ee6 x;
    public static final ee6 y;
    public static final ee6 z;

    static {
        ee6 ee6Var = new ee6("ORIENTATION", 0);
        x = ee6Var;
        ee6 ee6Var2 = new ee6("STYLE", 1);
        y = ee6Var2;
        ee6 ee6Var3 = new ee6("HIDDEN", 2);
        z = ee6Var3;
        ee6 ee6Var4 = new ee6("ANIMATED", 3);
        ee6 ee6Var5 = new ee6("NAVIGATION_BAR_HIDDEN", 4);
        A = ee6Var5;
        B = new ee6[]{ee6Var, ee6Var2, ee6Var3, ee6Var4, ee6Var5};
    }

    public static ee6 valueOf(String str) {
        return (ee6) Enum.valueOf(ee6.class, str);
    }

    public static ee6[] values() {
        return (ee6[]) B.clone();
    }
}
