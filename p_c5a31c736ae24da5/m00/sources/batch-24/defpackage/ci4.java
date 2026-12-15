package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ci4 {
    public static final ci4 x;
    public static final ci4 y;
    public static final /* synthetic */ ci4[] z;

    static {
        ci4 ci4Var = new ci4("READ_ONLY", 0);
        x = ci4Var;
        ci4 ci4Var2 = new ci4("MUTABLE", 1);
        y = ci4Var2;
        z = new ci4[]{ci4Var, ci4Var2};
    }

    public static ci4 valueOf(String str) {
        return (ci4) Enum.valueOf(ci4.class, str);
    }

    public static ci4[] values() {
        return (ci4[]) z.clone();
    }
}
