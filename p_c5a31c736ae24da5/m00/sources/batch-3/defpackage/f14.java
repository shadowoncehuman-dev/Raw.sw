package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class f14 {
    public static final f14 A;
    public static final f14 B;
    public static final f14 C;
    public static final f14 D;
    public static final f14 E;
    public static final f14 F;
    public static final /* synthetic */ f14[] G;
    public static final f14 x;
    public static final f14 y;
    public static final f14 z;

    static {
        f14 f14Var = new f14("BOOL", 0);
        x = f14Var;
        f14 f14Var2 = new f14("INT", 1);
        y = f14Var2;
        f14 f14Var3 = new f14("DOUBLE", 2);
        z = f14Var3;
        f14 f14Var4 = new f14("STRING", 3);
        A = f14Var4;
        f14 f14Var5 = new f14("MAP", 4);
        B = f14Var5;
        f14 f14Var6 = new f14("LONG", 5);
        C = f14Var6;
        f14 f14Var7 = new f14("INT_BUFFER", 6);
        D = f14Var7;
        f14 f14Var8 = new f14("DOUBLE_BUFFER", 7);
        E = f14Var8;
        f14 f14Var9 = new f14("MAP_BUFFER_LIST", 8);
        F = f14Var9;
        G = new f14[]{f14Var, f14Var2, f14Var3, f14Var4, f14Var5, f14Var6, f14Var7, f14Var8, f14Var9};
    }

    public static f14 valueOf(String str) {
        return (f14) Enum.valueOf(f14.class, str);
    }

    public static f14[] values() {
        return (f14[]) G.clone();
    }
}
