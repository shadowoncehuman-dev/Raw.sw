package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class fu6 {
    public static final /* synthetic */ fu6[] A;
    public static final fu6 x;
    public static final fu6 y;
    public static final fu6 z;

    static {
        fu6 fu6Var = new fu6("PENDING", 0);
        x = fu6Var;
        fu6 fu6Var2 = new fu6("READY", 1);
        y = fu6Var2;
        fu6 fu6Var3 = new fu6("FAILED", 2);
        z = fu6Var3;
        A = new fu6[]{fu6Var, fu6Var2, fu6Var3};
    }

    public static fu6 valueOf(String str) {
        return (fu6) Enum.valueOf(fu6.class, str);
    }

    public static fu6[] values() {
        return (fu6[]) A.clone();
    }
}
