package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class hb5 {
    public static final /* synthetic */ hb5[] A;
    public static final hb5 x;
    public static final hb5 y;
    public static final hb5 z;

    static {
        hb5 hb5Var = new hb5("DEFAULT", 0);
        x = hb5Var;
        hb5 hb5Var2 = new hb5("VERY_LOW", 1);
        y = hb5Var2;
        hb5 hb5Var3 = new hb5("HIGHEST", 2);
        z = hb5Var3;
        A = new hb5[]{hb5Var, hb5Var2, hb5Var3};
    }

    public static hb5 valueOf(String str) {
        return (hb5) Enum.valueOf(hb5.class, str);
    }

    public static hb5[] values() {
        return (hb5[]) A.clone();
    }
}
