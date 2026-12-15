package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class tn3 {
    public static final /* synthetic */ tn3[] A;
    public static final tn3 x;
    public static final tn3 y;
    public static final tn3 z;

    static {
        tn3 tn3Var = new tn3("RUNTIME", 0);
        x = tn3Var;
        tn3 tn3Var2 = new tn3("BINARY", 1);
        y = tn3Var2;
        tn3 tn3Var3 = new tn3("SOURCE", 2);
        z = tn3Var3;
        A = new tn3[]{tn3Var, tn3Var2, tn3Var3};
    }

    public static tn3 valueOf(String str) {
        return (tn3) Enum.valueOf(tn3.class, str);
    }

    public static tn3[] values() {
        return (tn3[]) A.clone();
    }
}
