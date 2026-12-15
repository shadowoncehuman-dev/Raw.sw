package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class mi7 {
    public static final mi7 x;
    public static final mi7 y;
    public static final /* synthetic */ mi7[] z;

    static {
        mi7 mi7Var = new mi7("SUPERTYPE", 0);
        x = mi7Var;
        mi7 mi7Var2 = new mi7("COMMON", 1);
        y = mi7Var2;
        z = new mi7[]{mi7Var, mi7Var2};
    }

    public static mi7 valueOf(String str) {
        return (mi7) Enum.valueOf(mi7.class, str);
    }

    public static mi7[] values() {
        return (mi7[]) z.clone();
    }
}
