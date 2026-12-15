package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class x20 {
    public static final /* synthetic */ x20[] A;
    public static final x20 x;
    public static final x20 y;
    public static final x20 z;

    static {
        x20 x20Var = new x20("UNCONFIGURED", 0);
        x = x20Var;
        x20 x20Var2 = new x20("NONE", 1);
        y = x20Var2;
        x20 x20Var3 = new x20("DIMEZIS", 2);
        z = x20Var3;
        A = new x20[]{x20Var, x20Var2, x20Var3};
    }

    public static x20 valueOf(String str) {
        return (x20) Enum.valueOf(x20.class, str);
    }

    public static x20[] values() {
        return (x20[]) A.clone();
    }
}
