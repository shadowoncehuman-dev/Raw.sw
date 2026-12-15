package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class b23 {
    public static final /* synthetic */ b23[] A;
    public static final b23 x;
    public static final b23 y;
    public static final b23 z;

    static {
        b23 b23Var = new b23("SMALL", 0);
        x = b23Var;
        b23 b23Var2 = new b23("DEFAULT", 1);
        y = b23Var2;
        b23 b23Var3 = new b23("DYNAMIC", 2);
        z = b23Var3;
        A = new b23[]{b23Var, b23Var2, b23Var3};
    }

    public static b23 valueOf(String str) {
        return (b23) Enum.valueOf(b23.class, str);
    }

    public static b23[] values() {
        return (b23[]) A.clone();
    }
}
