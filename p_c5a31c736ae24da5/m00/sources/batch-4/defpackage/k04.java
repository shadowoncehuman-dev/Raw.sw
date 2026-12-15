package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class k04 {
    public static final k04 x;
    public static final k04 y;
    public static final /* synthetic */ k04[] z;

    static {
        k04 k04Var = new k04("OnErrorDiscard", 0);
        x = k04Var;
        k04 k04Var2 = new k04("OnErrorRecover", 1);
        y = k04Var2;
        z = new k04[]{k04Var, k04Var2};
    }

    public static k04 valueOf(String str) {
        return (k04) Enum.valueOf(k04.class, str);
    }

    public static k04[] values() {
        return (k04[]) z.clone();
    }
}
