package defpackage;

import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class kc3 {
    public static final f33 a;

    static {
        f33 f33Var = new f33(4);
        Collections.addAll(f33Var, 2, 7, 4, 5);
        a = f33Var;
    }

    public static final int a(u66 u66Var, or1 or1Var) {
        or1Var.getClass();
        or1Var.m0();
        Integer numValueOf = Integer.valueOf(or1Var.A);
        f33 f33Var = a;
        int iIndexOf = f33Var.indexOf(numValueOf);
        int i = 0;
        if (iIndexOf < 0) {
            p70.s("Only accepts inverted exif orientations");
            return 0;
        }
        int i2 = u66Var.a;
        if (i2 != -1) {
            if (i2 == -1) {
                a66.m("Rotation is set to use EXIF");
                return 0;
            }
            i = i2;
        }
        Object obj = f33Var.get(((i / 90) + iIndexOf) % f33Var.size());
        obj.getClass();
        return ((Number) obj).intValue();
    }

    public static final int b(u66 u66Var, or1 or1Var) {
        int i;
        u66Var.getClass();
        or1Var.getClass();
        int i2 = u66Var.a;
        if (i2 != -2) {
            or1Var.m0();
            int i3 = or1Var.z;
            if (i3 == 90 || i3 == 180 || i3 == 270) {
                or1Var.m0();
                i = or1Var.z;
            } else {
                i = 0;
            }
            if (i2 == -1) {
                return i;
            }
            if (i2 != -1) {
                return (i2 + i) % 360;
            }
            a66.m("Rotation is set to use EXIF");
        }
        return 0;
    }

    public static final int c(u66 u66Var, k36 k36Var, or1 or1Var, boolean z) {
        int i;
        int i2;
        or1Var.getClass();
        if (z && k36Var != null) {
            int iB = b(u66Var, or1Var);
            or1Var.m0();
            int iA = a.contains(Integer.valueOf(or1Var.A)) ? a(u66Var, or1Var) : 0;
            boolean z2 = iB == 90 || iB == 270 || iA == 5 || iA == 7;
            if (z2) {
                or1Var.m0();
                i = or1Var.C;
            } else {
                or1Var.m0();
                i = or1Var.B;
            }
            if (z2) {
                or1Var.m0();
                i2 = or1Var.B;
            } else {
                or1Var.m0();
                i2 = or1Var.C;
            }
            float f = i;
            float f2 = i2;
            float fMax = Math.max(k36Var.a / f, k36Var.b / f2);
            if (f * fMax > 2048.0f) {
                fMax = 2048.0f / f;
            }
            if (f2 * fMax > 2048.0f) {
                fMax = 2048.0f / f2;
            }
            int i3 = (int) ((fMax * 8.0f) + 0.6666667f);
            if (i3 <= 8) {
                if (i3 < 1) {
                    return 1;
                }
                return i3;
            }
        }
        return 8;
    }
}
