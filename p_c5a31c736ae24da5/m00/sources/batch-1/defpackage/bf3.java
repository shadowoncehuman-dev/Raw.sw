package defpackage;

import android.graphics.Color;
import android.graphics.PointF;
import com.facebook.imageutils.JfifUtil;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class bf3 {
    public static final s58 a = s58.n(new String[]{"x", "y"});

    public static int a(se3 se3Var) {
        se3Var.t0();
        int iNextDouble = (int) (se3Var.nextDouble() * 255.0d);
        int iNextDouble2 = (int) (se3Var.nextDouble() * 255.0d);
        int iNextDouble3 = (int) (se3Var.nextDouble() * 255.0d);
        while (se3Var.hasNext()) {
            se3Var.x();
        }
        se3Var.n0();
        return Color.argb(JfifUtil.MARKER_FIRST_BYTE, iNextDouble, iNextDouble2, iNextDouble3);
    }

    public static PointF b(se3 se3Var, float f) {
        int iY = bv0.y(se3Var.p());
        if (iY == 0) {
            se3Var.t0();
            float fNextDouble = (float) se3Var.nextDouble();
            float fNextDouble2 = (float) se3Var.nextDouble();
            while (se3Var.p() != 2) {
                se3Var.x();
            }
            se3Var.n0();
            return new PointF(fNextDouble * f, fNextDouble2 * f);
        }
        if (iY != 2) {
            if (iY != 6) {
                p70.s("Unknown point starts with ".concat(pa3.p(se3Var.p())));
                return null;
            }
            float fNextDouble3 = (float) se3Var.nextDouble();
            float fNextDouble4 = (float) se3Var.nextDouble();
            while (se3Var.hasNext()) {
                se3Var.x();
            }
            return new PointF(fNextDouble3 * f, fNextDouble4 * f);
        }
        se3Var.l();
        float fD = 0.0f;
        float fD2 = 0.0f;
        while (se3Var.hasNext()) {
            int iW = se3Var.w(a);
            if (iW == 0) {
                fD = d(se3Var);
            } else if (iW != 1) {
                se3Var.B();
                se3Var.x();
            } else {
                fD2 = d(se3Var);
            }
        }
        se3Var.j();
        return new PointF(fD * f, fD2 * f);
    }

    public static ArrayList c(se3 se3Var, float f) {
        ArrayList arrayList = new ArrayList();
        se3Var.t0();
        while (se3Var.p() == 1) {
            se3Var.t0();
            arrayList.add(b(se3Var, f));
            se3Var.n0();
        }
        se3Var.n0();
        return arrayList;
    }

    public static float d(se3 se3Var) {
        int iP = se3Var.p();
        int iY = bv0.y(iP);
        if (iY != 0) {
            if (iY == 6) {
                return (float) se3Var.nextDouble();
            }
            p70.s("Unknown value for token of type ".concat(pa3.p(iP)));
            return 0.0f;
        }
        se3Var.t0();
        float fNextDouble = (float) se3Var.nextDouble();
        while (se3Var.hasNext()) {
            se3Var.x();
        }
        se3Var.n0();
        return fNextDouble;
    }
}
