package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class be6 {
    public static final be6 x;
    public static final be6 y;
    public static final /* synthetic */ be6[] z;

    static {
        be6 be6Var = new be6("PUSH", 0);
        x = be6Var;
        be6 be6Var2 = new be6("POP", 1);
        y = be6Var2;
        z = new be6[]{be6Var, be6Var2};
    }

    public static be6 valueOf(String str) {
        return (be6) Enum.valueOf(be6.class, str);
    }

    public static be6[] values() {
        return (be6[]) z.clone();
    }
}
