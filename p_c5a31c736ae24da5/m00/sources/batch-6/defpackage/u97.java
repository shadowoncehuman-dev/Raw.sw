package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class u97 {
    public static final u97 A;
    public static final u97 B;
    public static final u97 C;
    public static final /* synthetic */ u97[] D;
    public static final xe4 x;
    public static final u97 y;
    public static final u97 z;

    static {
        u97 u97Var = new u97("NONE", 0);
        y = u97Var;
        u97 u97Var2 = new u97("UPPERCASE", 1);
        z = u97Var2;
        u97 u97Var3 = new u97("LOWERCASE", 2);
        A = u97Var3;
        u97 u97Var4 = new u97("CAPITALIZE", 3);
        B = u97Var4;
        u97 u97Var5 = new u97("UNSET", 4);
        C = u97Var5;
        D = new u97[]{u97Var, u97Var2, u97Var3, u97Var4, u97Var5};
        x = new xe4(9);
    }

    public static u97 valueOf(String str) {
        return (u97) Enum.valueOf(u97.class, str);
    }

    public static u97[] values() {
        return (u97[]) D.clone();
    }
}
