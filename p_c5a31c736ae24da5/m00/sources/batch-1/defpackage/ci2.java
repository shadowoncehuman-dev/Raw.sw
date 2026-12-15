package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ci2 {
    public static final /* synthetic */ ci2[] A;
    public static final ci2 x;
    public static final ci2 y;
    public static final ci2 z;

    static {
        ci2 ci2Var = new ci2("SUCCESS", 0);
        x = ci2Var;
        ci2 ci2Var2 = new ci2("NEAREST", 1);
        y = ci2Var2;
        ci2 ci2Var3 = new ci2("MISSING", 2);
        z = ci2Var3;
        A = new ci2[]{ci2Var, ci2Var2, ci2Var3};
    }

    public static ci2 valueOf(String str) {
        return (ci2) Enum.valueOf(ci2.class, str);
    }

    public static ci2[] values() {
        return (ci2[]) A.clone();
    }
}
