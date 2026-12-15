package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class kx2 {
    public static final kx2 x;
    public static final kx2 y;
    public static final /* synthetic */ kx2[] z;

    static {
        kx2 kx2Var = new kx2("SYMBOL", 0);
        x = kx2Var;
        kx2 kx2Var2 = new kx2("NARROWSYMBOL", 1);
        kx2 kx2Var3 = new kx2("CODE", 2);
        y = kx2Var3;
        z = new kx2[]{kx2Var, kx2Var2, kx2Var3, new kx2("NAME", 3)};
    }

    public static kx2 valueOf(String str) {
        return (kx2) Enum.valueOf(kx2.class, str);
    }

    public static kx2[] values() {
        return (kx2[]) z.clone();
    }

    @Override // java.lang.Enum
    public final String toString() {
        int iOrdinal = ordinal();
        if (iOrdinal == 0) {
            return "symbol";
        }
        if (iOrdinal == 1) {
            return "narrowSymbol";
        }
        if (iOrdinal == 2) {
            return "code";
        }
        if (iOrdinal == 3) {
            return "name";
        }
        a66.i();
        return null;
    }
}
