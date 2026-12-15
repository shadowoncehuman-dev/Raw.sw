package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class gb5 {
    public static final gb5 A;
    public static final /* synthetic */ gb5[] B;
    public static final ra4 x;
    public static final gb5 y;
    public static final gb5 z;

    static {
        gb5 gb5Var = new gb5("LOW", 0);
        y = gb5Var;
        gb5 gb5Var2 = new gb5("MEDIUM", 1);
        z = gb5Var2;
        gb5 gb5Var3 = new gb5("HIGH", 2);
        A = gb5Var3;
        B = new gb5[]{gb5Var, gb5Var2, gb5Var3};
        x = new ra4(3);
    }

    public static gb5 valueOf(String str) {
        return (gb5) Enum.valueOf(gb5.class, str);
    }

    public static gb5[] values() {
        return (gb5[]) B.clone();
    }
}
