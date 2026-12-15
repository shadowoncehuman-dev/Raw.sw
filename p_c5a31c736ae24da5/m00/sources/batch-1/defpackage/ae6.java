package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ae6 {
    public static final /* synthetic */ ae6[] A;
    public static final ae6 x;
    public static final ae6 y;
    public static final ae6 z;

    static {
        ae6 ae6Var = new ae6("INACTIVE", 0);
        x = ae6Var;
        ae6 ae6Var2 = new ae6("TRANSITIONING_OR_BELOW_TOP", 1);
        y = ae6Var2;
        ae6 ae6Var3 = new ae6("ON_TOP", 2);
        z = ae6Var3;
        A = new ae6[]{ae6Var, ae6Var2, ae6Var3};
    }

    public static ae6 valueOf(String str) {
        return (ae6) Enum.valueOf(ae6.class, str);
    }

    public static ae6[] values() {
        return (ae6[]) A.clone();
    }
}
