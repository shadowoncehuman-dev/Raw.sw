package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class cx2 {
    public static final cx2 x;
    public static final /* synthetic */ cx2[] y;

    /* JADX INFO: Fake field, exist only in values array */
    cx2 EF0;

    static {
        cx2 cx2Var = new cx2("NUMERIC", 0);
        cx2 cx2Var2 = new cx2("DIGIT2", 1);
        cx2 cx2Var3 = new cx2("UNDEFINED", 2);
        x = cx2Var3;
        y = new cx2[]{cx2Var, cx2Var2, cx2Var3};
    }

    public static cx2 valueOf(String str) {
        return (cx2) Enum.valueOf(cx2.class, str);
    }

    public static cx2[] values() {
        return (cx2[]) y.clone();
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
