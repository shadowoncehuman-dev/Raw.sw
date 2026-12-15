package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class he6 {
    public static final /* synthetic */ he6[] A;
    public static final he6 x;
    public static final he6 y;
    public static final he6 z;

    static {
        he6 he6Var = new he6("INITIALIZED", 0);
        x = he6Var;
        he6 he6Var2 = new he6("START_DISPATCHED", 1);
        y = he6Var2;
        he6 he6Var3 = new he6("END_DISPATCHED", 2);
        z = he6Var3;
        A = new he6[]{he6Var, he6Var2, he6Var3};
    }

    public static he6 valueOf(String str) {
        return (he6) Enum.valueOf(he6.class, str);
    }

    public static he6[] values() {
        return (he6[]) A.clone();
    }
}
