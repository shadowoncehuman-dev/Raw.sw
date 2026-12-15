package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class hx2 {
    public static final hx2 x;
    public static final /* synthetic */ hx2[] y;

    /* JADX INFO: Fake field, exist only in values array */
    hx2 EF0;

    static {
        hx2 hx2Var = new hx2("LONG", 0);
        hx2 hx2Var2 = new hx2("SHORT", 1);
        hx2 hx2Var3 = new hx2("NARROW", 2);
        hx2 hx2Var4 = new hx2("UNDEFINED", 3);
        x = hx2Var4;
        y = new hx2[]{hx2Var, hx2Var2, hx2Var3, hx2Var4};
    }

    public static hx2 valueOf(String str) {
        return (hx2) Enum.valueOf(hx2.class, str);
    }

    public static hx2[] values() {
        return (hx2[]) y.clone();
    }

    @Override // java.lang.Enum
    public final String toString() {
        int iOrdinal = ordinal();
        if (iOrdinal == 0) {
            return "long";
        }
        if (iOrdinal == 1) {
            return "short";
        }
        if (iOrdinal == 2) {
            return "narrow";
        }
        if (iOrdinal == 3) {
            return "";
        }
        a66.i();
        return null;
    }
}
