package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class h92 {
    public static final h92 A;
    public static final /* synthetic */ h92[] B;
    public static final h92 x;
    public static final h92 y;
    public static final h92 z;

    static {
        h92 h92Var = new h92("AD_STORAGE", 0);
        x = h92Var;
        h92 h92Var2 = new h92("ANALYTICS_STORAGE", 1);
        y = h92Var2;
        h92 h92Var3 = new h92("AD_USER_DATA", 2);
        z = h92Var3;
        h92 h92Var4 = new h92("AD_PERSONALIZATION", 3);
        A = h92Var4;
        B = new h92[]{h92Var, h92Var2, h92Var3, h92Var4};
    }

    public static h92 valueOf(String str) {
        return (h92) Enum.valueOf(h92.class, str);
    }

    public static h92[] values() {
        return (h92[]) B.clone();
    }
}
