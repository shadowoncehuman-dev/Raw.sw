package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class xt6 {
    public static final /* synthetic */ xt6[] A;
    public static final xt6 x;
    public static final xt6 y;
    public static final xt6 z;

    static {
        xt6 xt6Var = new xt6("ONE_COLLECTION_PARAMETER", 0);
        x = xt6Var;
        xt6 xt6Var2 = new xt6("OBJECT_PARAMETER_NON_GENERIC", 1);
        y = xt6Var2;
        xt6 xt6Var3 = new xt6("OBJECT_PARAMETER_GENERIC", 2);
        z = xt6Var3;
        A = new xt6[]{xt6Var, xt6Var2, xt6Var3};
    }

    public static xt6 valueOf(String str) {
        return (xt6) Enum.valueOf(xt6.class, str);
    }

    public static xt6[] values() {
        return (xt6[]) A.clone();
    }
}
