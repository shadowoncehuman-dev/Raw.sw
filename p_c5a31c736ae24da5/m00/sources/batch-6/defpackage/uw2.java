package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class uw2 {
    public static final uw2 A;
    public static final uw2 B;
    public static final /* synthetic */ uw2[] C;
    public static final uw2 x;
    public static final uw2 y;
    public static final uw2 z;

    static {
        uw2 uw2Var = new uw2("BASE", 0);
        x = uw2Var;
        uw2 uw2Var2 = new uw2("ACCENT", 1);
        y = uw2Var2;
        uw2 uw2Var3 = new uw2("CASE", 2);
        z = uw2Var3;
        uw2 uw2Var4 = new uw2("VARIANT", 3);
        A = uw2Var4;
        uw2 uw2Var5 = new uw2("LOCALE", 4);
        B = uw2Var5;
        C = new uw2[]{uw2Var, uw2Var2, uw2Var3, uw2Var4, uw2Var5};
    }

    public static uw2 valueOf(String str) {
        return (uw2) Enum.valueOf(uw2.class, str);
    }

    public static uw2[] values() {
        return (uw2[]) C.clone();
    }

    @Override // java.lang.Enum
    public final String toString() {
        int iOrdinal = ordinal();
        if (iOrdinal == 0) {
            return "base";
        }
        if (iOrdinal == 1) {
            return "accent";
        }
        if (iOrdinal == 2) {
            return "case";
        }
        if (iOrdinal == 3) {
            return "variant";
        }
        if (iOrdinal == 4) {
            return "";
        }
        a66.i();
        return null;
    }
}
