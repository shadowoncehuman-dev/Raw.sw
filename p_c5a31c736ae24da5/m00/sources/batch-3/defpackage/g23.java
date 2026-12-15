package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class g23 {
    public static final g23 A;
    public static final g23 B;
    public static final /* synthetic */ g23[] C;
    public static final lp1 x;
    public static final g23 y;
    public static final g23 z;

    static {
        g23 g23Var = new g23("AUTO", 0);
        y = g23Var;
        g23 g23Var2 = new g23("RESIZE", 1);
        z = g23Var2;
        g23 g23Var3 = new g23("SCALE", 2);
        A = g23Var3;
        g23 g23Var4 = new g23("NONE", 3);
        B = g23Var4;
        C = new g23[]{g23Var, g23Var2, g23Var3, g23Var4};
        x = new lp1(27);
    }

    public static g23 valueOf(String str) {
        return (g23) Enum.valueOf(g23.class, str);
    }

    public static g23[] values() {
        return (g23[]) C.clone();
    }
}
