package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class a77 {
    public static final a77 A;
    public static final /* synthetic */ a77[] B;
    public static final kl4 x;
    public static final a77 y;
    public static final a77 z;

    static {
        a77 a77Var = new a77("DEFAULT", 0);
        y = a77Var;
        a77 a77Var2 = new a77("TINTED", 1);
        z = a77Var2;
        a77 a77Var3 = new a77("ORIGINAL", 2);
        A = a77Var3;
        B = new a77[]{a77Var, a77Var2, a77Var3};
        x = new kl4(8);
    }

    public static a77 valueOf(String str) {
        return (a77) Enum.valueOf(a77.class, str);
    }

    public static a77[] values() {
        return (a77[]) B.clone();
    }
}
