package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ww2 {
    public static final ww2 x;
    public static final /* synthetic */ ww2[] y;

    /* JADX INFO: Fake field, exist only in values array */
    ww2 EF0;

    static {
        ww2 ww2Var = new ww2("FULL", 0);
        ww2 ww2Var2 = new ww2("LONG", 1);
        ww2 ww2Var3 = new ww2("MEDIUM", 2);
        ww2 ww2Var4 = new ww2("SHORT", 3);
        ww2 ww2Var5 = new ww2("UNDEFINED", 4);
        x = ww2Var5;
        y = new ww2[]{ww2Var, ww2Var2, ww2Var3, ww2Var4, ww2Var5};
    }

    public static ww2 valueOf(String str) {
        return (ww2) Enum.valueOf(ww2.class, str);
    }

    public static ww2[] values() {
        return (ww2[]) y.clone();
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
