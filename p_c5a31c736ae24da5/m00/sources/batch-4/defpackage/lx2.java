package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class lx2 {
    public static final lx2 x;
    public static final lx2 y;
    public static final /* synthetic */ lx2[] z;

    static {
        lx2 lx2Var = new lx2("STANDARD", 0);
        x = lx2Var;
        lx2 lx2Var2 = new lx2("ACCOUNTING", 1);
        y = lx2Var2;
        z = new lx2[]{lx2Var, lx2Var2};
    }

    public static lx2 valueOf(String str) {
        return (lx2) Enum.valueOf(lx2.class, str);
    }

    public static lx2[] values() {
        return (lx2[]) z.clone();
    }

    @Override // java.lang.Enum
    public final String toString() {
        int iOrdinal = ordinal();
        if (iOrdinal == 0) {
            return "standard";
        }
        if (iOrdinal == 1) {
            return "accounting";
        }
        a66.i();
        return null;
    }
}
