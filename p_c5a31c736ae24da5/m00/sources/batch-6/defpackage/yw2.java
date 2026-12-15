package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class yw2 {
    public static final yw2 x;
    public static final /* synthetic */ yw2[] y;

    /* JADX INFO: Fake field, exist only in values array */
    yw2 EF0;

    static {
        yw2 yw2Var = new yw2("LONG", 0);
        yw2 yw2Var2 = new yw2("SHORT", 1);
        yw2 yw2Var3 = new yw2("NARROW", 2);
        yw2 yw2Var4 = new yw2("UNDEFINED", 3);
        x = yw2Var4;
        y = new yw2[]{yw2Var, yw2Var2, yw2Var3, yw2Var4};
    }

    public static yw2 valueOf(String str) {
        return (yw2) Enum.valueOf(yw2.class, str);
    }

    public static yw2[] values() {
        return (yw2[]) y.clone();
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
