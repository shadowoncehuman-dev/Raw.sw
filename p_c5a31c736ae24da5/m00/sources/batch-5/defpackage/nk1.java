package defpackage;

import android.graphics.PointF;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class nk1 implements cs7 {
    public static final nk1 x = new nk1();
    public static final s58 y = s58.n(new String[]{"t", "f", "s", "j", "tr", "lh", "ls", "fc", "sc", "sw", "of", "ps", "sz"});

    public final Object A0(se3 se3Var, float f) {
        se3Var.l();
        String strNextString = null;
        float fNextDouble = 0.0f;
        float fNextDouble2 = 0.0f;
        float fNextDouble3 = 0.0f;
        float fNextDouble4 = 0.0f;
        int iNextInt = 0;
        int iA = 0;
        int iA2 = 0;
        boolean zI = true;
        int i = 3;
        String strNextString2 = null;
        PointF pointF = null;
        PointF pointF2 = null;
        while (se3Var.hasNext()) {
            switch (se3Var.w(y)) {
                case 0:
                    strNextString = se3Var.nextString();
                    break;
                case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                    strNextString2 = se3Var.nextString();
                    break;
                case 2:
                    fNextDouble = (float) se3Var.nextDouble();
                    break;
                case 3:
                    int iNextInt2 = se3Var.nextInt();
                    i = (iNextInt2 <= 2 && iNextInt2 >= 0) ? bv0.A(3)[iNextInt2] : 3;
                    break;
                case 4:
                    iNextInt = se3Var.nextInt();
                    break;
                case 5:
                    fNextDouble2 = (float) se3Var.nextDouble();
                    break;
                case 6:
                    fNextDouble3 = (float) se3Var.nextDouble();
                    break;
                case 7:
                    iA = bf3.a(se3Var);
                    break;
                case 8:
                    iA2 = bf3.a(se3Var);
                    break;
                case 9:
                    fNextDouble4 = (float) se3Var.nextDouble();
                    break;
                case 10:
                    zI = se3Var.i();
                    break;
                case 11:
                    se3Var.t0();
                    pointF = new PointF(((float) se3Var.nextDouble()) * f, ((float) se3Var.nextDouble()) * f);
                    se3Var.n0();
                    break;
                case 12:
                    se3Var.t0();
                    pointF = pointF;
                    pointF2 = new PointF(((float) se3Var.nextDouble()) * f, ((float) se3Var.nextDouble()) * f);
                    se3Var.n0();
                    break;
                default:
                    se3Var.B();
                    se3Var.x();
                    break;
            }
        }
        se3Var.j();
        mk1 mk1Var = new mk1();
        mk1Var.a = strNextString;
        mk1Var.b = strNextString2;
        mk1Var.c = fNextDouble;
        mk1Var.d = i;
        mk1Var.e = iNextInt;
        mk1Var.f = fNextDouble2;
        mk1Var.g = fNextDouble3;
        mk1Var.h = iA;
        mk1Var.i = iA2;
        mk1Var.j = fNextDouble4;
        mk1Var.k = zI;
        mk1Var.l = pointF;
        mk1Var.m = pointF2;
        return mk1Var;
    }
}
