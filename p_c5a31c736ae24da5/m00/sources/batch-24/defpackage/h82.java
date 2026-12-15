package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class h82 {
    public static final h82 x;
    public static final h82 y;
    public static final /* synthetic */ h82[] z;

    static {
        h82 h82Var = new h82("TOP_DOWN", 0);
        x = h82Var;
        h82 h82Var2 = new h82("BOTTOM_UP", 1);
        y = h82Var2;
        z = new h82[]{h82Var, h82Var2};
    }

    public static h82 valueOf(String str) {
        return (h82) Enum.valueOf(h82.class, str);
    }

    public static h82[] values() {
        return (h82[]) z.clone();
    }
}
