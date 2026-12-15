package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class do7 {
    public static final do7 A;
    public static final /* synthetic */ do7[] B;
    public static final do7 x;
    public static final do7 y;
    public static final do7 z;

    static {
        do7 do7Var = new do7("VALID", 0);
        x = do7Var;
        do7 do7Var2 = new do7("INVALID_NOT_ENABLED", 1);
        y = do7Var2;
        do7 do7Var3 = new do7("INVALID_MISSING_URL", 2);
        z = do7Var3;
        do7 do7Var4 = new do7("INVALID_MISSING_RUNTIME_VERSION", 3);
        A = do7Var4;
        B = new do7[]{do7Var, do7Var2, do7Var3, do7Var4};
    }

    public static do7 valueOf(String str) {
        return (do7) Enum.valueOf(do7.class, str);
    }

    public static do7[] values() {
        return (do7[]) B.clone();
    }
}
