package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class he1 {
    public static final he1 x;
    public static final /* synthetic */ he1[] y;

    /* JADX INFO: Fake field, exist only in values array */
    he1 EF0;

    static {
        he1 he1Var = new he1("WARNING", 0);
        he1 he1Var2 = new he1("ERROR", 1);
        x = he1Var2;
        y = new he1[]{he1Var, he1Var2, new he1("HIDDEN", 2)};
    }

    public static he1 valueOf(String str) {
        return (he1) Enum.valueOf(he1.class, str);
    }

    public static he1[] values() {
        return (he1[]) y.clone();
    }
}
