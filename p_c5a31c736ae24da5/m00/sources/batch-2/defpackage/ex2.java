package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ex2 {
    public static final ex2 x;
    public static final /* synthetic */ ex2[] y;

    /* JADX INFO: Fake field, exist only in values array */
    ex2 EF0;

    static {
        ex2 ex2Var = new ex2("NUMERIC", 0);
        ex2 ex2Var2 = new ex2("DIGIT2", 1);
        ex2 ex2Var3 = new ex2("UNDEFINED", 2);
        x = ex2Var3;
        y = new ex2[]{ex2Var, ex2Var2, ex2Var3};
    }

    public static ex2 valueOf(String str) {
        return (ex2) Enum.valueOf(ex2.class, str);
    }

    public static ex2[] values() {
        return (ex2[]) y.clone();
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
