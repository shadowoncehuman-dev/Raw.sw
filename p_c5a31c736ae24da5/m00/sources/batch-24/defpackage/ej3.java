package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ej3 {
    public static final /* synthetic */ ej3[] A;
    public static final ej3 x;
    public static final ej3 y;
    public static final ej3 z;

    static {
        ej3 ej3Var = new ej3("INSTANCE", 0);
        x = ej3Var;
        ej3 ej3Var2 = new ej3("CONTEXT", 1);
        ej3 ej3Var3 = new ej3("EXTENSION_RECEIVER", 2);
        y = ej3Var3;
        ej3 ej3Var4 = new ej3("VALUE", 3);
        z = ej3Var4;
        A = new ej3[]{ej3Var, ej3Var2, ej3Var3, ej3Var4};
    }

    public static ej3 valueOf(String str) {
        return (ej3) Enum.valueOf(ej3.class, str);
    }

    public static ej3[] values() {
        return (ej3[]) A.clone();
    }
}
