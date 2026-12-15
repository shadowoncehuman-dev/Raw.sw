package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class fu3 {
    public static final fu3 x;
    public static final fu3 y;
    public static final /* synthetic */ fu3[] z;

    static {
        fu3 fu3Var = new fu3("FINISHED", 0);
        x = fu3Var;
        fu3 fu3Var2 = new fu3("ALREADY_EXISTS", 1);
        y = fu3Var2;
        z = new fu3[]{fu3Var, fu3Var2, new fu3("ERRORED", 2)};
    }

    public static fu3 valueOf(String str) {
        return (fu3) Enum.valueOf(fu3.class, str);
    }

    public static fu3[] values() {
        return (fu3[]) z.clone();
    }
}
