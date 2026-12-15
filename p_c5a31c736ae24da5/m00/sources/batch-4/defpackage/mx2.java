package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class mx2 {
    public static final /* synthetic */ mx2[] A;
    public static final mx2 x;
    public static final mx2 y;
    public static final mx2 z;

    /* JADX INFO: Fake field, exist only in values array */
    mx2 EF0;

    static {
        mx2 mx2Var = new mx2("STANDARD", 0);
        mx2 mx2Var2 = new mx2("SCIENTIFIC", 1);
        x = mx2Var2;
        mx2 mx2Var3 = new mx2("ENGINEERING", 2);
        y = mx2Var3;
        mx2 mx2Var4 = new mx2("COMPACT", 3);
        z = mx2Var4;
        A = new mx2[]{mx2Var, mx2Var2, mx2Var3, mx2Var4};
    }

    public static mx2 valueOf(String str) {
        return (mx2) Enum.valueOf(mx2.class, str);
    }

    public static mx2[] values() {
        return (mx2[]) A.clone();
    }

    @Override // java.lang.Enum
    public final String toString() {
        int iOrdinal = ordinal();
        if (iOrdinal == 0) {
            return "standard";
        }
        if (iOrdinal == 1) {
            return "scientific";
        }
        if (iOrdinal == 2) {
            return "engineering";
        }
        if (iOrdinal == 3) {
            return "compact";
        }
        a66.i();
        return null;
    }
}
