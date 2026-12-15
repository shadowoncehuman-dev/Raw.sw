package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class fx2 {
    public static final fx2 x;
    public static final /* synthetic */ fx2[] y;

    /* JADX INFO: Fake field, exist only in values array */
    fx2 EF0;

    static {
        fx2 fx2Var = new fx2("FULL", 0);
        fx2 fx2Var2 = new fx2("LONG", 1);
        fx2 fx2Var3 = new fx2("MEDIUM", 2);
        fx2 fx2Var4 = new fx2("SHORT", 3);
        fx2 fx2Var5 = new fx2("UNDEFINED", 4);
        x = fx2Var5;
        y = new fx2[]{fx2Var, fx2Var2, fx2Var3, fx2Var4, fx2Var5};
    }

    public static fx2 valueOf(String str) {
        return (fx2) Enum.valueOf(fx2.class, str);
    }

    public static fx2[] values() {
        return (fx2[]) y.clone();
    }

    @Override // java.lang.Enum
    public final String toString() {
        int iOrdinal = ordinal();
        if (iOrdinal == 0) {
            return "full";
        }
        if (iOrdinal == 1) {
            return "long";
        }
        if (iOrdinal == 2) {
            return "medium";
        }
        if (iOrdinal == 3) {
            return "short";
        }
        if (iOrdinal == 4) {
            return "";
        }
        a66.i();
        return null;
    }
}
