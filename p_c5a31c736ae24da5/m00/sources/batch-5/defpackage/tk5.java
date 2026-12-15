package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class tk5 {
    public static ArrayList d;
    public static int e;
    public static u75 f;
    public static u75 g;
    public static u75 h;
    public static u75 i;
    public final int a;
    public final u75 b;
    public final double c;

    public tk5(int i2, u75 u75Var, double d2) {
        this.a = i2;
        this.b = u75Var;
        this.c = d2;
    }

    public static double a(int i2) {
        u75 u75Var = h;
        double dAtan2 = Math.atan2(u75Var.b, u75Var.a) * 57.29577951308232d;
        u75 u75Var2 = i;
        double dAtan3 = Math.atan2(u75Var2.b, u75Var2.a) * 57.29577951308232d;
        int iY = bv0.y(i2);
        if (iY == 0) {
            return dAtan3;
        }
        if (iY != 1) {
            if (iY != 2) {
                return 0.0d;
            }
            return dAtan2;
        }
        if (Math.abs(dAtan2 - dAtan3) > 180.0d) {
            dAtan2 += 360.0d;
        }
        return (dAtan2 + dAtan3) / 2.0d;
    }

    public static boolean b(u75 u75Var) {
        return u75Var.a == 0.0d && u75Var.b == 0.0d;
    }

    public static u75 c(u75 u75Var, u75 u75Var2) {
        return new u75(u75Var2.a - u75Var.a, u75Var2.b - u75Var.b);
    }
}
