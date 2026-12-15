package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class be7 {
    public static final be7 x;
    public static final be7 y;
    public static final /* synthetic */ be7[] z;

    static {
        be7 be7Var = new be7("DEFERRED", 0);
        x = be7Var;
        be7 be7Var2 = new be7("IMMEDIATE", 1);
        y = be7Var2;
        z = new be7[]{be7Var, be7Var2, new be7("EXCLUSIVE", 2)};
    }

    public static be7 valueOf(String str) {
        return (be7) Enum.valueOf(be7.class, str);
    }

    public static be7[] values() {
        return (be7[]) z.clone();
    }
}
