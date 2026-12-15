package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class yn8 {
    public static final yn8 x;
    public static final yn8 y;
    public static final /* synthetic */ yn8[] z;

    static {
        yn8 yn8Var = new yn8("CONSENT", 0);
        x = yn8Var;
        yn8 yn8Var2 = new yn8("LEGITIMATE_INTEREST", 1);
        yn8 yn8Var3 = new yn8("FLEXIBLE_CONSENT", 2);
        yn8 yn8Var4 = new yn8("FLEXIBLE_LEGITIMATE_INTEREST", 3);
        y = yn8Var4;
        z = new yn8[]{yn8Var, yn8Var2, yn8Var3, yn8Var4};
    }

    public static yn8[] values() {
        return (yn8[]) z.clone();
    }
}
