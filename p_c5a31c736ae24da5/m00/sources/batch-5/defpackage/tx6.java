package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class tx6 {
    public static final /* synthetic */ tx6[] A;
    public static final tx6 x;
    public static final tx6 y;
    public static final tx6 z;

    static {
        tx6 tx6Var = new tx6("SMALL", 0);
        x = tx6Var;
        tx6 tx6Var2 = new tx6("MEDIUM", 1);
        y = tx6Var2;
        tx6 tx6Var3 = new tx6("LARGE", 2);
        z = tx6Var3;
        A = new tx6[]{tx6Var, tx6Var2, tx6Var3};
    }

    public static tx6 valueOf(String str) {
        return (tx6) Enum.valueOf(tx6.class, str);
    }

    public static tx6[] values() {
        return (tx6[]) A.clone();
    }
}
