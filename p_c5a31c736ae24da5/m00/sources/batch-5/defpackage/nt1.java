package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class nt1 {
    public static final /* synthetic */ nt1[] A;
    public static final nt1 x;
    public static final nt1 y;
    public static final nt1 z;

    static {
        nt1 nt1Var = new nt1("IDLE", 0);
        x = nt1Var;
        nt1 nt1Var2 = new nt1("NEW_UPDATE_LOADING", 1);
        y = nt1Var2;
        nt1 nt1Var3 = new nt1("NEW_UPDATE_LOADED", 2);
        z = nt1Var3;
        A = new nt1[]{nt1Var, nt1Var2, nt1Var3};
    }

    public static nt1 valueOf(String str) {
        return (nt1) Enum.valueOf(nt1.class, str);
    }

    public static nt1[] values() {
        return (nt1[]) A.clone();
    }
}
