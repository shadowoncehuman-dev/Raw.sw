package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class wx0 {
    public static final wx0 A;
    public static final wx0 B;
    public static final /* synthetic */ wx0[] C;
    public static final wx0 x;
    public static final wx0 y;
    public static final wx0 z;

    static {
        wx0 wx0Var = new wx0("NONE", 0);
        x = wx0Var;
        wx0 wx0Var2 = new wx0("SAMPLING", 1);
        y = wx0Var2;
        wx0 wx0Var3 = new wx0("RESIZE_INSIDE", 2);
        z = wx0Var3;
        wx0 wx0Var4 = new wx0("RESIZE_FIT", 3);
        A = wx0Var4;
        wx0 wx0Var5 = new wx0("RESIZE_EXACT", 4);
        B = wx0Var5;
        C = new wx0[]{wx0Var, wx0Var2, wx0Var3, wx0Var4, wx0Var5};
    }

    public static wx0 valueOf(String str) {
        return (wx0) Enum.valueOf(wx0.class, str);
    }

    public static wx0[] values() {
        return (wx0[]) C.clone();
    }
}
