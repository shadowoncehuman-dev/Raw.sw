package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class j04 {
    public static final j04 A;
    public static final j04 B;
    public static final /* synthetic */ j04[] C;
    public static final j04 x;
    public static final j04 y;
    public static final j04 z;

    static {
        j04 j04Var = new j04("LevelDebug", 0);
        x = j04Var;
        j04 j04Var2 = new j04("LevelInfo", 1);
        y = j04Var2;
        j04 j04Var3 = new j04("LevelWarning", 2);
        z = j04Var3;
        j04 j04Var4 = new j04("LevelError", 3);
        A = j04Var4;
        j04 j04Var5 = new j04("LevelNone", 4);
        B = j04Var5;
        C = new j04[]{j04Var, j04Var2, j04Var3, j04Var4, j04Var5};
    }

    public static j04 valueOf(String str) {
        return (j04) Enum.valueOf(j04.class, str);
    }

    public static j04[] values() {
        return (j04[]) C.clone();
    }
}
