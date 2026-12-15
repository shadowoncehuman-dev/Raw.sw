package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class wg6 {
    public static final wg6 A;
    public static final /* synthetic */ wg6[] B;
    public static final wg6 x;
    public static final wg6 y;
    public static final wg6 z;

    static {
        wg6 wg6Var = new wg6("NONE", 0);
        x = wg6Var;
        wg6 wg6Var2 = new wg6("WORDS", 1);
        y = wg6Var2;
        wg6 wg6Var3 = new wg6("SENTENCES", 2);
        z = wg6Var3;
        wg6 wg6Var4 = new wg6("CHARACTERS", 3);
        A = wg6Var4;
        B = new wg6[]{wg6Var, wg6Var2, wg6Var3, wg6Var4};
    }

    public static wg6 valueOf(String str) {
        return (wg6) Enum.valueOf(wg6.class, str);
    }

    public static wg6[] values() {
        return (wg6[]) B.clone();
    }
}
