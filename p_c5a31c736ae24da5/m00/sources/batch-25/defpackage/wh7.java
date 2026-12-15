package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class wh7 {
    public static final th7 A;
    public static final /* synthetic */ wh7[] B;
    public static final uh7 x;
    public static final sh7 y;
    public static final vh7 z;

    static {
        uh7 uh7Var = new uh7();
        x = uh7Var;
        sh7 sh7Var = new sh7();
        y = sh7Var;
        vh7 vh7Var = new vh7();
        z = vh7Var;
        th7 th7Var = new th7();
        A = th7Var;
        B = new wh7[]{uh7Var, sh7Var, vh7Var, th7Var};
    }

    public static wh7 b(ln7 ln7Var) {
        ln7Var.getClass();
        if (ln7Var.N()) {
            return y;
        }
        return yh7.v(so4.J.I0(), f66.v(ln7Var), bh7.h) ? A : z;
    }

    public static wh7 valueOf(String str) {
        return (wh7) Enum.valueOf(wh7.class, str);
    }

    public static wh7[] values() {
        return (wh7[]) B.clone();
    }

    public abstract wh7 a(ln7 ln7Var);
}
