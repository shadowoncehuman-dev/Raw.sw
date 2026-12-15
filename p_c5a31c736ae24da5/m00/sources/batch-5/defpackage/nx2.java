package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class nx2 {
    public static final nx2 x;
    public static final /* synthetic */ nx2[] y;

    static {
        nx2 nx2Var = new nx2("AUTO", 0);
        x = nx2Var;
        y = new nx2[]{nx2Var, new nx2("ALWAYS", 1), new nx2("NEVER", 2), new nx2("EXCEPTZERO", 3)};
    }

    public static nx2 valueOf(String str) {
        return (nx2) Enum.valueOf(nx2.class, str);
    }

    public static nx2[] values() {
        return (nx2[]) y.clone();
    }

    @Override // java.lang.Enum
    public final String toString() {
        int iOrdinal = ordinal();
        if (iOrdinal == 0) {
            return "auto";
        }
        if (iOrdinal == 1) {
            return "always";
        }
        if (iOrdinal == 2) {
            return "never";
        }
        if (iOrdinal == 3) {
            return "exceptZero";
        }
        a66.i();
        return null;
    }
}
