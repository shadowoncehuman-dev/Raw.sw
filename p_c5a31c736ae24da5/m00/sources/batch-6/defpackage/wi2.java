package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class wi2 {
    public static final wi2 A;
    public static final wi2 B;
    public static final /* synthetic */ wi2[] C;
    public static final wi2 x;
    public static final wi2 y;
    public static final wi2 z;

    static {
        wi2 wi2Var = new wi2("ON_CONFIGURE", 0);
        x = wi2Var;
        wi2 wi2Var2 = new wi2("ON_CREATE", 1);
        y = wi2Var2;
        wi2 wi2Var3 = new wi2("ON_UPGRADE", 2);
        z = wi2Var3;
        wi2 wi2Var4 = new wi2("ON_DOWNGRADE", 3);
        A = wi2Var4;
        wi2 wi2Var5 = new wi2("ON_OPEN", 4);
        B = wi2Var5;
        C = new wi2[]{wi2Var, wi2Var2, wi2Var3, wi2Var4, wi2Var5};
    }

    public static wi2 valueOf(String str) {
        return (wi2) Enum.valueOf(wi2.class, str);
    }

    public static wi2[] values() {
        return (wi2[]) C.clone();
    }
}
