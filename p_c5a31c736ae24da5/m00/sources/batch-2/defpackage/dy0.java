package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class dy0 {
    public static final dy0 A;
    public static final dy0 B;
    public static final dy0 C;
    public static final dy0 D;
    public static final dy0 E;
    public static final dy0 F;
    public static final /* synthetic */ dy0[] G;
    public static final dy0 x;
    public static final dy0 y;
    public static final dy0 z;

    static {
        dy0 dy0Var = new dy0("TOP_LEFT", 0);
        x = dy0Var;
        dy0 dy0Var2 = new dy0("TOP_RIGHT", 1);
        y = dy0Var2;
        dy0 dy0Var3 = new dy0("BOTTOM_LEFT", 2);
        z = dy0Var3;
        dy0 dy0Var4 = new dy0("BOTTOM_RIGHT", 3);
        A = dy0Var4;
        dy0 dy0Var5 = new dy0("LEFT", 4);
        B = dy0Var5;
        dy0 dy0Var6 = new dy0("TOP", 5);
        C = dy0Var6;
        dy0 dy0Var7 = new dy0("RIGHT", 6);
        D = dy0Var7;
        dy0 dy0Var8 = new dy0("BOTTOM", 7);
        E = dy0Var8;
        dy0 dy0Var9 = new dy0("CENTER", 8);
        F = dy0Var9;
        G = new dy0[]{dy0Var, dy0Var2, dy0Var3, dy0Var4, dy0Var5, dy0Var6, dy0Var7, dy0Var8, dy0Var9};
    }

    public static dy0 valueOf(String str) {
        return (dy0) Enum.valueOf(dy0.class, str);
    }

    public static dy0[] values() {
        return (dy0[]) G.clone();
    }
}
