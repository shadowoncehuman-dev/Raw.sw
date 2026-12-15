package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class pg5 {
    public static final pg5 x;
    public static final /* synthetic */ pg5[] y;

    static {
        pg5 pg5Var = new pg5("DEFAULT", 0);
        x = pg5Var;
        y = new pg5[]{pg5Var, new pg5("SIGNED", 1), new pg5("FIXED", 2)};
    }

    public static pg5 valueOf(String str) {
        return (pg5) Enum.valueOf(pg5.class, str);
    }

    public static pg5[] values() {
        return (pg5[]) y.clone();
    }
}
