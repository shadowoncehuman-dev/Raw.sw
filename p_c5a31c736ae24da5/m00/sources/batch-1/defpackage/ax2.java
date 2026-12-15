package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ax2 {
    public static final ax2 x;
    public static final /* synthetic */ ax2[] y;

    /* JADX INFO: Fake field, exist only in values array */
    ax2 EF0;

    static {
        ax2 ax2Var = new ax2("NUMERIC", 0);
        ax2 ax2Var2 = new ax2("DIGIT2", 1);
        ax2 ax2Var3 = new ax2("UNDEFINED", 2);
        x = ax2Var3;
        y = new ax2[]{ax2Var, ax2Var2, ax2Var3};
    }

    public static ax2 valueOf(String str) {
        return (ax2) Enum.valueOf(ax2.class, str);
    }

    public static ax2[] values() {
        return (ax2[]) y.clone();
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
