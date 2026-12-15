package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class r87 {
    public static final r87 A;
    public static final r87 B;
    public static final r87 C;
    public static final /* synthetic */ r87[] D;
    public static final de4 x;
    public static final r87 y;
    public static final r87 z;

    static {
        r87 r87Var = new r87("SOLID", 0);
        y = r87Var;
        r87 r87Var2 = new r87("DOUBLE", 1);
        z = r87Var2;
        r87 r87Var3 = new r87("DOTTED", 2);
        A = r87Var3;
        r87 r87Var4 = new r87("DASHED", 3);
        B = r87Var4;
        r87 r87Var5 = new r87("WAVY", 4);
        C = r87Var5;
        D = new r87[]{r87Var, r87Var2, r87Var3, r87Var4, r87Var5};
        x = new de4(9);
    }

    public static r87 valueOf(String str) {
        return (r87) Enum.valueOf(r87.class, str);
    }

    public static r87[] values() {
        return (r87[]) D.clone();
    }
}
