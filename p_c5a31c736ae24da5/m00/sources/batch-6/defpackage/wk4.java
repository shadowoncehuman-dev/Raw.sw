package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class wk4 {
    public static final /* synthetic */ wk4[] A;
    public static final wk4 x;
    public static final wk4 y;
    public static final wk4 z;

    static {
        wk4 wk4Var = new wk4("UP", 0);
        x = wk4Var;
        wk4 wk4Var2 = new wk4("DOWN", 1);
        y = wk4Var2;
        wk4 wk4Var3 = new wk4("NONE", 2);
        z = wk4Var3;
        A = new wk4[]{wk4Var, wk4Var2, wk4Var3};
    }

    public static wk4 valueOf(String str) {
        return (wk4) Enum.valueOf(wk4.class, str);
    }

    public static wk4[] values() {
        return (wk4[]) A.clone();
    }
}
