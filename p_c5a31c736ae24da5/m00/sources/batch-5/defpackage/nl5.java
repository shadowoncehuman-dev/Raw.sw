package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class nl5 {
    public static final /* synthetic */ nl5[] A;
    public static final kl4 x;
    public static final nl5 y;
    public static final nl5 z;

    static {
        nl5 nl5Var = new nl5("CIRCLE", 0);
        y = nl5Var;
        nl5 nl5Var2 = new nl5("ELLIPSE", 1);
        z = nl5Var2;
        A = new nl5[]{nl5Var, nl5Var2};
        x = new kl4(3);
    }

    public static nl5 valueOf(String str) {
        return (nl5) Enum.valueOf(nl5.class, str);
    }

    public static nl5[] values() {
        return (nl5[]) A.clone();
    }
}
