package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ox2 {
    public static final ox2 A;
    public static final /* synthetic */ ox2[] B;
    public static final ox2 x;
    public static final ox2 y;
    public static final ox2 z;

    static {
        ox2 ox2Var = new ox2("DECIMAL", 0);
        x = ox2Var;
        ox2 ox2Var2 = new ox2("PERCENT", 1);
        y = ox2Var2;
        ox2 ox2Var3 = new ox2("CURRENCY", 2);
        z = ox2Var3;
        ox2 ox2Var4 = new ox2("UNIT", 3);
        A = ox2Var4;
        B = new ox2[]{ox2Var, ox2Var2, ox2Var3, ox2Var4};
    }

    public static ox2 valueOf(String str) {
        return (ox2) Enum.valueOf(ox2.class, str);
    }

    public static ox2[] values() {
        return (ox2[]) B.clone();
    }

    @Override // java.lang.Enum
    public final String toString() {
        int iOrdinal = ordinal();
        if (iOrdinal == 0) {
            return "decimal";
        }
        if (iOrdinal == 1) {
            return "percent";
        }
        if (iOrdinal == 2) {
            return "currency";
        }
        if (iOrdinal == 3) {
            return "unit";
        }
        a66.i();
        return null;
    }
}
