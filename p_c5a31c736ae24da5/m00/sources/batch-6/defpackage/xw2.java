package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class xw2 {
    public static final xw2 x;
    public static final /* synthetic */ xw2[] y;

    /* JADX INFO: Fake field, exist only in values array */
    xw2 EF0;

    static {
        xw2 xw2Var = new xw2("NUMERIC", 0);
        xw2 xw2Var2 = new xw2("DIGIT2", 1);
        xw2 xw2Var3 = new xw2("UNDEFINED", 2);
        x = xw2Var3;
        y = new xw2[]{xw2Var, xw2Var2, xw2Var3};
    }

    public static xw2 valueOf(String str) {
        return (xw2) Enum.valueOf(xw2.class, str);
    }

    public static xw2[] values() {
        return (xw2[]) y.clone();
    }

    @Override // java.lang.Enum
    public final String toString() {
        int iOrdinal = ordinal();
        if (iOrdinal == 0) {
            return "numeric";
        }
        if (iOrdinal == 1) {
            return "2-digit";
        }
        if (iOrdinal == 2) {
            return "";
        }
        a66.i();
        return null;
    }
}
