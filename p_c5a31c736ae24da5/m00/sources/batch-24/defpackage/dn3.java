package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class dn3 {
    public static final dn3 A;
    public static final /* synthetic */ dn3[] B;
    public static final dn3 x;
    public static final dn3 y;
    public static final dn3 z;

    static {
        dn3 dn3Var = new dn3("LANGUAGE_VERSION", 0);
        x = dn3Var;
        dn3 dn3Var2 = new dn3("COMPILER_VERSION", 1);
        y = dn3Var2;
        dn3 dn3Var3 = new dn3("API_VERSION", 2);
        z = dn3Var3;
        dn3 dn3Var4 = new dn3("UNKNOWN", 3);
        A = dn3Var4;
        B = new dn3[]{dn3Var, dn3Var2, dn3Var3, dn3Var4};
    }

    public static dn3 valueOf(String str) {
        return (dn3) Enum.valueOf(dn3.class, str);
    }

    public static dn3[] values() {
        return (dn3[]) B.clone();
    }
}
