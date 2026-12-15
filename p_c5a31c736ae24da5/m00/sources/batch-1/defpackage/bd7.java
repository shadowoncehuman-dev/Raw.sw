package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class bd7 {
    public static final bd7 x;
    public static final bd7 y;
    public static final /* synthetic */ bd7[] z;

    static {
        bd7 bd7Var = new bd7("SELF", 0);
        x = bd7Var;
        bd7 bd7Var2 = new bd7("CHILD", 1);
        y = bd7Var2;
        z = new bd7[]{bd7Var, bd7Var2};
    }

    public static bd7 valueOf(String str) {
        return (bd7) Enum.valueOf(bd7.class, str);
    }

    public static bd7[] values() {
        return (bd7[]) z.clone();
    }
}
