package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class dx2 {
    public static final dx2 x;
    public static final /* synthetic */ dx2[] y;

    /* JADX INFO: Fake field, exist only in values array */
    dx2 EF0;

    static {
        dx2 dx2Var = new dx2("NUMERIC", 0);
        dx2 dx2Var2 = new dx2("DIGIT2", 1);
        dx2 dx2Var3 = new dx2("LONG", 2);
        dx2 dx2Var4 = new dx2("SHORT", 3);
        dx2 dx2Var5 = new dx2("NARROW", 4);
        dx2 dx2Var6 = new dx2("UNDEFINED", 5);
        x = dx2Var6;
        y = new dx2[]{dx2Var, dx2Var2, dx2Var3, dx2Var4, dx2Var5, dx2Var6};
    }

    public static dx2 valueOf(String str) {
        return (dx2) Enum.valueOf(dx2.class, str);
    }

    public static dx2[] values() {
        return (dx2[]) y.clone();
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
            return "long";
        }
        if (iOrdinal == 3) {
            return "short";
        }
        if (iOrdinal == 4) {
            return "narrow";
        }
        if (iOrdinal == 5) {
            return "";
        }
        a66.i();
        return null;
    }
}
