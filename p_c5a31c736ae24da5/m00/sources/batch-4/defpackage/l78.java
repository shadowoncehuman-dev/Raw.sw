package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class l78 {
    public static final /* synthetic */ l78[] A;
    public static final l78 x;
    public static final l78 y;
    public static final l78 z;

    static {
        l78 l78Var = new l78("UNDEFINED", 0);
        x = l78Var;
        l78 l78Var2 = new l78("EXACTLY", 1);
        y = l78Var2;
        l78 l78Var3 = new l78("AT_MOST", 2);
        z = l78Var3;
        A = new l78[]{l78Var, l78Var2, l78Var3};
    }

    public static l78 valueOf(String str) {
        return (l78) Enum.valueOf(l78.class, str);
    }

    public static l78[] values() {
        return (l78[]) A.clone();
    }
}
