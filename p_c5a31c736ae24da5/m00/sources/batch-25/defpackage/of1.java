package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class of1 {
    public static final of1 x;
    public static final of1 y;
    public static final /* synthetic */ of1[] z;

    static {
        of1 of1Var = new of1("STABLE", 0);
        x = of1Var;
        of1 of1Var2 = new of1("UNSTABLE", 1);
        y = of1Var2;
        z = new of1[]{of1Var, of1Var2};
    }

    public static of1 valueOf(String str) {
        return (of1) Enum.valueOf(of1.class, str);
    }

    public static of1[] values() {
        return (of1[]) z.clone();
    }
}
