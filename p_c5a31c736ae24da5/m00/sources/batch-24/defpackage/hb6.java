package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class hb6 {
    public static final /* synthetic */ hb6[] A;
    public static final hb6 x;
    public static final hb6 y;
    public static final hb6 z;

    static {
        hb6 hb6Var = new hb6("ATTRIBUTE", 0);
        x = hb6Var;
        hb6 hb6Var2 = new hb6("STYLE_BODY", 1);
        y = hb6Var2;
        hb6 hb6Var3 = new hb6("CDATA_STYLE_BODY", 2);
        z = hb6Var3;
        A = new hb6[]{hb6Var, hb6Var2, hb6Var3};
    }

    public static hb6 valueOf(String str) {
        return (hb6) Enum.valueOf(hb6.class, str);
    }

    public static hb6[] values() {
        return (hb6[]) A.clone();
    }
}
