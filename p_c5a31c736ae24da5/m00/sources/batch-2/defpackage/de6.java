package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class de6 {
    public static final de6 A;
    public static final /* synthetic */ de6[] B;
    public static final de6 x;
    public static final de6 y;
    public static final de6 z;

    static {
        de6 de6Var = new de6("PUSH", 0);
        x = de6Var;
        de6 de6Var2 = new de6("MODAL", 1);
        y = de6Var2;
        de6 de6Var3 = new de6("TRANSPARENT_MODAL", 2);
        z = de6Var3;
        de6 de6Var4 = new de6("FORM_SHEET", 3);
        A = de6Var4;
        B = new de6[]{de6Var, de6Var2, de6Var3, de6Var4};
    }

    public static de6 valueOf(String str) {
        return (de6) Enum.valueOf(de6.class, str);
    }

    public static de6[] values() {
        return (de6[]) B.clone();
    }
}
