package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class sy4 {
    public static final sy4 A;
    public static final /* synthetic */ sy4[] B;
    public static final yk4 x;
    public static final sy4 y;
    public static final sy4 z;

    static {
        sy4 sy4Var = new sy4("SOLID", 0);
        y = sy4Var;
        sy4 sy4Var2 = new sy4("DASHED", 1);
        z = sy4Var2;
        sy4 sy4Var3 = new sy4("DOTTED", 2);
        A = sy4Var3;
        B = new sy4[]{sy4Var, sy4Var2, sy4Var3};
        x = new yk4(1);
    }

    public static sy4 valueOf(String str) {
        return (sy4) Enum.valueOf(sy4.class, str);
    }

    public static sy4[] values() {
        return (sy4[]) B.clone();
    }
}
