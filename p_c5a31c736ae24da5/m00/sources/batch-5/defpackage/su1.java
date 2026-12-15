package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class su1 {
    public static final /* synthetic */ su1[] A;
    public static final su1 x;
    public static final su1 y;
    public static final su1 z;

    static {
        su1 su1Var = new su1("ForJS", 0);
        x = su1Var;
        su1 su1Var2 = new su1("ForReanimated", 1);
        y = su1Var2;
        su1 su1Var3 = new su1("ForAnimated", 2);
        z = su1Var3;
        A = new su1[]{su1Var, su1Var2, su1Var3};
    }

    public static su1 valueOf(String str) {
        return (su1) Enum.valueOf(su1.class, str);
    }

    public static su1[] values() {
        return (su1[]) A.clone();
    }
}
