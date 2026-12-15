package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class fv1 {
    public static final fv1 A;
    public static final fv1 B;
    public static final fv1 C;
    public static final fv1 D;
    public static final fv1 E;
    public static final /* synthetic */ fv1[] F;
    public static final fv1 x;
    public static final fv1 y;
    public static final fv1 z;

    static {
        fv1 fv1Var = new fv1("MODULE_CREATE", 0);
        x = fv1Var;
        fv1 fv1Var2 = new fv1("MODULE_DESTROY", 1);
        y = fv1Var2;
        fv1 fv1Var3 = new fv1("ACTIVITY_ENTERS_FOREGROUND", 2);
        z = fv1Var3;
        fv1 fv1Var4 = new fv1("ACTIVITY_ENTERS_BACKGROUND", 3);
        A = fv1Var4;
        fv1 fv1Var5 = new fv1("ACTIVITY_DESTROYS", 4);
        B = fv1Var5;
        fv1 fv1Var6 = new fv1("ON_NEW_INTENT", 5);
        C = fv1Var6;
        fv1 fv1Var7 = new fv1("ON_ACTIVITY_RESULT", 6);
        D = fv1Var7;
        fv1 fv1Var8 = new fv1("ON_USER_LEAVES_ACTIVITY", 7);
        E = fv1Var8;
        F = new fv1[]{fv1Var, fv1Var2, fv1Var3, fv1Var4, fv1Var5, fv1Var6, fv1Var7, fv1Var8};
    }

    public static fv1 valueOf(String str) {
        return (fv1) Enum.valueOf(fv1.class, str);
    }

    public static fv1[] values() {
        return (fv1[]) F.clone();
    }
}
