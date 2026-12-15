package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class wi5 {
    public static final /* synthetic */ wi5[] A;
    public static final wi5 x;
    public static final wi5 y;
    public static final wi5 z;

    static {
        wi5 wi5Var = new wi5("UNDECIDED", 0);
        x = wi5Var;
        wi5 wi5Var2 = new wi5("SHOULD_OVERRIDE", 1);
        y = wi5Var2;
        wi5 wi5Var3 = new wi5("DO_NOT_OVERRIDE", 2);
        z = wi5Var3;
        A = new wi5[]{wi5Var, wi5Var2, wi5Var3};
    }

    public static wi5 valueOf(String str) {
        return (wi5) Enum.valueOf(wi5.class, str);
    }

    public static wi5[] values() {
        return (wi5[]) A.clone();
    }
}
