package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class av3 {
    public static final /* synthetic */ av3[] A;
    public static final av3 x;
    public static final av3 y;
    public static final av3 z;

    static {
        av3 av3Var = new av3("ERROR", 0);
        x = av3Var;
        av3 av3Var2 = new av3("NO_UPDATE_AVAILABLE", 1);
        y = av3Var2;
        av3 av3Var3 = new av3("UPDATE_AVAILABLE", 2);
        z = av3Var3;
        A = new av3[]{av3Var, av3Var2, av3Var3};
    }

    public static av3 valueOf(String str) {
        return (av3) Enum.valueOf(av3.class, str);
    }

    public static av3[] values() {
        return (av3[]) A.clone();
    }
}
