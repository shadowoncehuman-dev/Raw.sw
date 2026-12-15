package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class g92 {
    public static final g92 x;
    public static final g92 y;
    public static final /* synthetic */ g92[] z;

    static {
        g92 g92Var = new g92("GRANTED", 0);
        x = g92Var;
        g92 g92Var2 = new g92("DENIED", 1);
        y = g92Var2;
        z = new g92[]{g92Var, g92Var2};
    }

    public static g92 valueOf(String str) {
        return (g92) Enum.valueOf(g92.class, str);
    }

    public static g92[] values() {
        return (g92[]) z.clone();
    }
}
