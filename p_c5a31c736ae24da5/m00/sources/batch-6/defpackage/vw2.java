package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class vw2 {
    public static final vw2 x;
    public static final vw2 y;
    public static final /* synthetic */ vw2[] z;

    static {
        vw2 vw2Var = new vw2("SORT", 0);
        x = vw2Var;
        vw2 vw2Var2 = new vw2("SEARCH", 1);
        y = vw2Var2;
        z = new vw2[]{vw2Var, vw2Var2};
    }

    public static vw2 valueOf(String str) {
        return (vw2) Enum.valueOf(vw2.class, str);
    }

    public static vw2[] values() {
        return (vw2[]) z.clone();
    }

    @Override // java.lang.Enum
    public final String toString() {
        int iOrdinal = ordinal();
        if (iOrdinal == 0) {
            return "sort";
        }
        if (iOrdinal == 1) {
            return "search";
        }
        a66.i();
        return null;
    }
}
