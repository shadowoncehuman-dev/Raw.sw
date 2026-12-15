package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class sa5 {
    public static final sa5 A;
    public static final sa5 B;
    public static final sa5 C;
    public static final sa5 D;
    public static final sa5 E;
    public static final sa5 F;
    public static final sa5 G;
    public static final /* synthetic */ sa5[] H;
    public static final sa5 x;
    public static final sa5 y;
    public static final sa5 z;

    static {
        sa5 sa5Var = new sa5("none", 0);
        x = sa5Var;
        sa5 sa5Var2 = new sa5("xMinYMin", 1);
        y = sa5Var2;
        sa5 sa5Var3 = new sa5("xMidYMin", 2);
        z = sa5Var3;
        sa5 sa5Var4 = new sa5("xMaxYMin", 3);
        A = sa5Var4;
        sa5 sa5Var5 = new sa5("xMinYMid", 4);
        B = sa5Var5;
        sa5 sa5Var6 = new sa5("xMidYMid", 5);
        C = sa5Var6;
        sa5 sa5Var7 = new sa5("xMaxYMid", 6);
        D = sa5Var7;
        sa5 sa5Var8 = new sa5("xMinYMax", 7);
        E = sa5Var8;
        sa5 sa5Var9 = new sa5("xMidYMax", 8);
        F = sa5Var9;
        sa5 sa5Var10 = new sa5("xMaxYMax", 9);
        G = sa5Var10;
        H = new sa5[]{sa5Var, sa5Var2, sa5Var3, sa5Var4, sa5Var5, sa5Var6, sa5Var7, sa5Var8, sa5Var9, sa5Var10};
    }

    public static sa5 valueOf(String str) {
        return (sa5) Enum.valueOf(sa5.class, str);
    }

    public static sa5[] values() {
        return (sa5[]) H.clone();
    }
}
