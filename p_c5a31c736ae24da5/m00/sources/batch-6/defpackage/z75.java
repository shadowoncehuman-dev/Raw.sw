package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class z75 {
    public static final z75 A;
    public static final z75 B;
    public static final /* synthetic */ z75[] C;
    public static final yk4 x;
    public static final z75 y;
    public static final z75 z;

    static {
        z75 z75Var = new z75("NONE", 0);
        y = z75Var;
        z75 z75Var2 = new z75("BOX_NONE", 1);
        z = z75Var2;
        z75 z75Var3 = new z75("BOX_ONLY", 2);
        A = z75Var3;
        z75 z75Var4 = new z75("AUTO", 3);
        B = z75Var4;
        C = new z75[]{z75Var, z75Var2, z75Var3, z75Var4};
        x = new yk4(2);
    }

    public static z75 valueOf(String str) {
        return (z75) Enum.valueOf(z75.class, str);
    }

    public static z75[] values() {
        return (z75[]) C.clone();
    }
}
