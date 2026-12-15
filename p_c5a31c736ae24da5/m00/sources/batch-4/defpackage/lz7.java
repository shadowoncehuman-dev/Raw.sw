package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class lz7 {
    public static final /* synthetic */ lz7[] A;
    public static final lz7 x;
    public static final lz7 y;
    public static final lz7 z;

    static {
        lz7 lz7Var = new lz7("Unknown", 0);
        x = lz7Var;
        lz7 lz7Var2 = new lz7("Rendered", 1);
        y = lz7Var2;
        lz7 lz7Var3 = new lz7("None", 2);
        z = lz7Var3;
        A = new lz7[]{lz7Var, lz7Var2, lz7Var3};
    }

    public static lz7 valueOf(String str) {
        return (lz7) Enum.valueOf(lz7.class, str);
    }

    public static lz7[] values() {
        return (lz7[]) A.clone();
    }
}
