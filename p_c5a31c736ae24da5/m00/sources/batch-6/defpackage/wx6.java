package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class wx6 {
    public static final wx6 x;
    public static final wx6 y;
    public static final /* synthetic */ wx6[] z;

    static {
        wx6 wx6Var = new wx6("DETACHED", 0);
        x = wx6Var;
        wx6 wx6Var2 = new wx6("ATTACHED", 1);
        y = wx6Var2;
        z = new wx6[]{wx6Var, wx6Var2};
    }

    public static wx6 valueOf(String str) {
        return (wx6) Enum.valueOf(wx6.class, str);
    }

    public static wx6[] values() {
        return (wx6[]) z.clone();
    }
}
