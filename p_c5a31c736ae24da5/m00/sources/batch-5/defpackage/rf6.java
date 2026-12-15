package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class rf6 {
    public static final rf6 A;
    public static final rf6 B;
    public static final /* synthetic */ rf6[] C;
    public static final rf6 x;
    public static final rf6 y;
    public static final rf6 z;

    static {
        rf6 rf6Var = new rf6("LEFT", 0);
        x = rf6Var;
        rf6 rf6Var2 = new rf6("CENTER", 1);
        y = rf6Var2;
        rf6 rf6Var3 = new rf6("RIGHT", 2);
        z = rf6Var3;
        rf6 rf6Var4 = new rf6("BACK", 3);
        A = rf6Var4;
        rf6 rf6Var5 = new rf6("SEARCH_BAR", 4);
        B = rf6Var5;
        C = new rf6[]{rf6Var, rf6Var2, rf6Var3, rf6Var4, rf6Var5};
    }

    public static rf6 valueOf(String str) {
        return (rf6) Enum.valueOf(rf6.class, str);
    }

    public static rf6[] values() {
        return (rf6[]) C.clone();
    }
}
