package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class qq3 {
    public static final qq3 x;
    public static final qq3 y;
    public static final /* synthetic */ qq3[] z;

    static {
        qq3 qq3Var = new qq3("POINT", 0);
        x = qq3Var;
        qq3 qq3Var2 = new qq3("PERCENT", 1);
        y = qq3Var2;
        z = new qq3[]{qq3Var, qq3Var2};
    }

    public static qq3 valueOf(String str) {
        return (qq3) Enum.valueOf(qq3.class, str);
    }

    public static qq3[] values() {
        return (qq3[]) z.clone();
    }
}
