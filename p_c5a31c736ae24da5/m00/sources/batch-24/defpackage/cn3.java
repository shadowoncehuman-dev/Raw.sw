package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class cn3 {
    public static final /* synthetic */ cn3[] A;
    public static final cn3 x;
    public static final cn3 y;
    public static final cn3 z;

    static {
        cn3 cn3Var = new cn3("WARNING", 0);
        x = cn3Var;
        cn3 cn3Var2 = new cn3("ERROR", 1);
        y = cn3Var2;
        cn3 cn3Var3 = new cn3("HIDDEN", 2);
        z = cn3Var3;
        A = new cn3[]{cn3Var, cn3Var2, cn3Var3};
    }

    public static cn3 valueOf(String str) {
        return (cn3) Enum.valueOf(cn3.class, str);
    }

    public static cn3[] values() {
        return (cn3[]) A.clone();
    }
}
