package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ge6 {
    public static final ge6 x;
    public static final ge6 y;
    public static final /* synthetic */ ge6[] z;

    static {
        ge6 ge6Var = new ge6("ENTER", 0);
        x = ge6Var;
        ge6 ge6Var2 = new ge6("EXIT", 1);
        y = ge6Var2;
        z = new ge6[]{ge6Var, ge6Var2};
    }

    public static ge6 valueOf(String str) {
        return (ge6) Enum.valueOf(ge6.class, str);
    }

    public static ge6[] values() {
        return (ge6[]) z.clone();
    }
}
