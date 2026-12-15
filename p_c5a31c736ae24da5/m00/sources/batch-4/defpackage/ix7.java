package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ix7 {
    public static final ix7 x;
    public static final ix7 y;
    public static final /* synthetic */ ix7[] z;

    static {
        ix7 ix7Var = new ix7("SIMPLE", 0);
        x = ix7Var;
        ix7 ix7Var2 = new ix7("GROUP", 1);
        y = ix7Var2;
        z = new ix7[]{ix7Var, ix7Var2};
    }

    public static ix7 valueOf(String str) {
        return (ix7) Enum.valueOf(ix7.class, str);
    }

    public static ix7[] values() {
        return (ix7[]) z.clone();
    }
}
