package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ib5 {
    public static final ib5 A;
    public static final /* synthetic */ ib5[] B;
    public static final ib5 x;
    public static final ib5 y;
    public static final ib5 z;

    static {
        ib5 ib5Var = new ib5("IMMEDIATE", 0);
        x = ib5Var;
        ib5 ib5Var2 = new ib5("HIGH", 1);
        y = ib5Var2;
        ib5 ib5Var3 = new ib5("NORMAL", 2);
        z = ib5Var3;
        ib5 ib5Var4 = new ib5("LOW", 3);
        A = ib5Var4;
        B = new ib5[]{ib5Var, ib5Var2, ib5Var3, ib5Var4};
    }

    public static ib5 valueOf(String str) {
        return (ib5) Enum.valueOf(ib5.class, str);
    }

    public static ib5[] values() {
        return (ib5[]) B.clone();
    }
}
