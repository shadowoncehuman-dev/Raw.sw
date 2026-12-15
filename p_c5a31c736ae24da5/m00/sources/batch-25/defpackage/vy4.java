package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class vy4 {
    public static final vy4 x;
    public static final vy4 y;
    public static final /* synthetic */ vy4[] z;

    static {
        vy4 vy4Var = new vy4("RENDER_OVERRIDE", 0);
        x = vy4Var;
        vy4 vy4Var2 = new vy4("RENDER_OPEN", 1);
        y = vy4Var2;
        z = new vy4[]{vy4Var, vy4Var2, new vy4("RENDER_OPEN_OVERRIDE", 2)};
    }

    public static vy4 valueOf(String str) {
        return (vy4) Enum.valueOf(vy4.class, str);
    }

    public static vy4[] values() {
        return (vy4[]) z.clone();
    }
}
