package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class a85 {
    public static final a85 A;
    public static final /* synthetic */ a85[] B;
    public static final a85 x;
    public static final a85 y;
    public static final a85 z;

    static {
        a85 a85Var = new a85("NONE", 0);
        x = a85Var;
        a85 a85Var2 = new a85("BOX_NONE", 1);
        y = a85Var2;
        a85 a85Var3 = new a85("BOX_ONLY", 2);
        z = a85Var3;
        a85 a85Var4 = new a85("AUTO", 3);
        A = a85Var4;
        B = new a85[]{a85Var, a85Var2, a85Var3, a85Var4};
    }

    public static a85 valueOf(String str) {
        return (a85) Enum.valueOf(a85.class, str);
    }

    public static a85[] values() {
        return (a85[]) B.clone();
    }
}
