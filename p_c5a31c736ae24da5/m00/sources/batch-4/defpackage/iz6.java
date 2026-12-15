package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class iz6 {
    public static final /* synthetic */ iz6[] A;
    public static final iz6 x;
    public static final iz6 y;
    public static final iz6 z;

    static {
        iz6 iz6Var = new iz6("LAUNCHING", 0);
        x = iz6Var;
        iz6 iz6Var2 = new iz6("LAUNCHED", 1);
        y = iz6Var2;
        iz6 iz6Var3 = new iz6("INTERRUPTED", 2);
        z = iz6Var3;
        A = new iz6[]{iz6Var, iz6Var2, iz6Var3};
    }

    public static iz6 valueOf(String str) {
        return (iz6) Enum.valueOf(iz6.class, str);
    }

    public static iz6[] values() {
        return (iz6[]) A.clone();
    }
}
