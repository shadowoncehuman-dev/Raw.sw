package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class u24 {
    public static final u24 A;
    public static final /* synthetic */ u24[] B;
    public static final u24 x;
    public static final u24 y;
    public static final u24 z;

    static {
        u24 u24Var = new u24("NONE", 0);
        x = u24Var;
        u24 u24Var2 = new u24("START", 1);
        y = u24Var2;
        u24 u24Var3 = new u24("END", 2);
        z = u24Var3;
        u24 u24Var4 = new u24("BOTH", 3);
        A = u24Var4;
        B = new u24[]{u24Var, u24Var2, u24Var3, u24Var4};
    }

    public static u24 valueOf(String str) {
        return (u24) Enum.valueOf(u24.class, str);
    }

    public static u24[] values() {
        return (u24[]) B.clone();
    }
}
