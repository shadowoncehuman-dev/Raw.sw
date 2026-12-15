package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class rh5 {
    public static final rh5 x;
    public static final rh5 y;
    public static final /* synthetic */ rh5[] z;

    static {
        rh5 rh5Var = new rh5("MAIN", 0);
        x = rh5Var;
        rh5 rh5Var2 = new rh5("DEFAULT", 1);
        y = rh5Var2;
        z = new rh5[]{rh5Var, rh5Var2};
    }

    public static rh5 valueOf(String str) {
        return (rh5) Enum.valueOf(rh5.class, str);
    }

    public static rh5[] values() {
        return (rh5[]) z.clone();
    }
}
