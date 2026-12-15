package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class uy4 {
    public static final uy4 A;
    public static final /* synthetic */ uy4[] B;
    public static final kl4 x;
    public static final uy4 y;
    public static final uy4 z;

    static {
        uy4 uy4Var = new uy4("VISIBLE", 0);
        y = uy4Var;
        uy4 uy4Var2 = new uy4("HIDDEN", 1);
        z = uy4Var2;
        uy4 uy4Var3 = new uy4("SCROLL", 2);
        A = uy4Var3;
        B = new uy4[]{uy4Var, uy4Var2, uy4Var3};
        x = new kl4(1);
    }

    public static uy4 valueOf(String str) {
        return (uy4) Enum.valueOf(uy4.class, str);
    }

    public static uy4[] values() {
        return (uy4[]) B.clone();
    }
}
