package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class nc5 {
    public static final /* synthetic */ nc5[] A;
    public static final nc5 x;
    public static final nc5 y;
    public static final nc5 z;

    static {
        nc5 nc5Var = new nc5("PASS_THROUGH", 0);
        x = nc5Var;
        nc5 nc5Var2 = new nc5("DISCARD_AFTER_NEXT_SAMPLE_METADATA", 1);
        y = nc5Var2;
        nc5 nc5Var3 = new nc5("DISCARDING", 2);
        z = nc5Var3;
        A = new nc5[]{nc5Var, nc5Var2, nc5Var3};
    }

    public static nc5 valueOf(String str) {
        return (nc5) Enum.valueOf(nc5.class, str);
    }

    public static nc5[] values() {
        return (nc5[]) A.clone();
    }
}
