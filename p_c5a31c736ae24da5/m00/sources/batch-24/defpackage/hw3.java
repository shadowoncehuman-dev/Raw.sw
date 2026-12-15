package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class hw3 {
    public static final /* synthetic */ hw3[] A;
    public static final hw3 x;
    public static final hw3 y;
    public static final hw3 z;

    static {
        hw3 hw3Var = new hw3("NOT_COMPUTED", 0);
        x = hw3Var;
        hw3 hw3Var2 = new hw3("COMPUTING", 1);
        y = hw3Var2;
        hw3 hw3Var3 = new hw3("RECURSION_WAS_DETECTED", 2);
        z = hw3Var3;
        A = new hw3[]{hw3Var, hw3Var2, hw3Var3};
    }

    public static hw3 valueOf(String str) {
        return (hw3) Enum.valueOf(hw3.class, str);
    }

    public static hw3[] values() {
        return (hw3[]) A.clone();
    }
}
