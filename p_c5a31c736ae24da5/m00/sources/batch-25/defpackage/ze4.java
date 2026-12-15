package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ze4 {
    public static final ze4 A;
    public static final ze4 B;
    public static final /* synthetic */ ze4[] C;
    public static final xe4 x;
    public static final ze4 y;
    public static final ze4 z;

    static {
        ze4 ze4Var = new ze4("FINAL", 0);
        y = ze4Var;
        ze4 ze4Var2 = new ze4("SEALED", 1);
        z = ze4Var2;
        ze4 ze4Var3 = new ze4("OPEN", 2);
        A = ze4Var3;
        ze4 ze4Var4 = new ze4("ABSTRACT", 3);
        B = ze4Var4;
        C = new ze4[]{ze4Var, ze4Var2, ze4Var3, ze4Var4};
        x = new xe4(0);
    }

    public static ze4 valueOf(String str) {
        return (ze4) Enum.valueOf(ze4.class, str);
    }

    public static ze4[] values() {
        return (ze4[]) C.clone();
    }
}
