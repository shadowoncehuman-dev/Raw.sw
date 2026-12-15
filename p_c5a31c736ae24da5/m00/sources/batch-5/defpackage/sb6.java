package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class sb6 {
    public static final sb6 x;
    public static final sb6 y;
    public static final /* synthetic */ sb6[] z;

    static {
        sb6 sb6Var = new sb6("OFF", 0);
        x = sb6Var;
        sb6 sb6Var2 = new sb6("ADDITIVE", 1);
        y = sb6Var2;
        z = new sb6[]{sb6Var, sb6Var2, new sb6("MAXIMUM", 2)};
    }

    public static sb6 valueOf(String str) {
        return (sb6) Enum.valueOf(sb6.class, str);
    }

    public static sb6[] values() {
        return (sb6[]) z.clone();
    }
}
