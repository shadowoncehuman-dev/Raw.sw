package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class lt6 {
    public static final /* synthetic */ lt6[] A;
    public static final lt6 x;
    public static final lt6 y;
    public static final lt6 z;

    static {
        lt6 lt6Var = new lt6("DELETE_AND_CONTINUE", 0);
        x = lt6Var;
        lt6 lt6Var2 = new lt6("KEEP_AND_STOP", 1);
        y = lt6Var2;
        lt6 lt6Var3 = new lt6("HALVE_AND_RETRY", 2);
        z = lt6Var3;
        A = new lt6[]{lt6Var, lt6Var2, lt6Var3};
    }

    public static lt6 valueOf(String str) {
        return (lt6) Enum.valueOf(lt6.class, str);
    }

    public static lt6[] values() {
        return (lt6[]) A.clone();
    }
}
