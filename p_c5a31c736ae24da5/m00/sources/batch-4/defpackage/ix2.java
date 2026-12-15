package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ix2 {
    public static final ix2 x;
    public static final /* synthetic */ ix2[] y;

    /* JADX INFO: Fake field, exist only in values array */
    ix2 EF0;

    static {
        ix2 ix2Var = new ix2("NUMERIC", 0);
        ix2 ix2Var2 = new ix2("DIGIT2", 1);
        ix2 ix2Var3 = new ix2("UNDEFINED", 2);
        x = ix2Var3;
        y = new ix2[]{ix2Var, ix2Var2, ix2Var3};
    }

    public static ix2 valueOf(String str) {
        return (ix2) Enum.valueOf(ix2.class, str);
    }

    public static ix2[] values() {
        return (ix2[]) y.clone();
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
