package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class fj5 {
    public static final fj5 A;
    public static final fj5 B;
    public static final fj5 C;
    public static final fj5 D;
    public static final /* synthetic */ fj5[] E;
    public static final fj5 x;
    public static final fj5 y;
    public static final fj5 z;

    static {
        fj5 fj5Var = new fj5("Press", 0);
        x = fj5Var;
        fj5 fj5Var2 = new fj5("PressIn", 1);
        y = fj5Var2;
        fj5 fj5Var3 = new fj5("PressOut", 2);
        z = fj5Var3;
        fj5 fj5Var4 = new fj5("LongPress", 3);
        A = fj5Var4;
        fj5 fj5Var5 = new fj5("HoverIn", 4);
        B = fj5Var5;
        fj5 fj5Var6 = new fj5("HoverOut", 5);
        C = fj5Var6;
        fj5 fj5Var7 = new fj5("InteractionFinished", 6);
        D = fj5Var7;
        E = new fj5[]{fj5Var, fj5Var2, fj5Var3, fj5Var4, fj5Var5, fj5Var6, fj5Var7};
    }

    public static fj5 valueOf(String str) {
        return (fj5) Enum.valueOf(fj5.class, str);
    }

    public static fj5[] values() {
        return (fj5[]) E.clone();
    }
}
