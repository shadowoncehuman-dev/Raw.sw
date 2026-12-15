package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class tn4 {
    public static final tn4 A;
    public static final tn4 B;
    public static final /* synthetic */ tn4[] C;
    public static final tn4 x;
    public static final tn4 y;
    public static final tn4 z;

    static {
        tn4 tn4Var = new tn4("WIFI", 0);
        x = tn4Var;
        tn4 tn4Var2 = new tn4("CELLULAR", 1);
        y = tn4Var2;
        tn4 tn4Var3 = new tn4("ETHERNET", 2);
        z = tn4Var3;
        tn4 tn4Var4 = new tn4("OTHER", 3);
        A = tn4Var4;
        tn4 tn4Var5 = new tn4("NONE", 4);
        B = tn4Var5;
        C = new tn4[]{tn4Var, tn4Var2, tn4Var3, tn4Var4, tn4Var5};
    }

    public static tn4 valueOf(String str) {
        return (tn4) Enum.valueOf(tn4.class, str);
    }

    public static tn4[] values() {
        return (tn4[]) C.clone();
    }
}
