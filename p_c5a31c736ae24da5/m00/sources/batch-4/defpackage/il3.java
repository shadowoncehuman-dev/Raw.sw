package defpackage;

import android.graphics.Matrix;
import android.graphics.PointF;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import android.view.animation.PathInterpolator;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class il3 {
    public static rt6 b;
    public static final LinearInterpolator a = new LinearInterpolator();
    public static final s58 c = s58.n(new String[]{"t", "s", "e", "o", "i", "h", "to", "ti"});
    public static final s58 d = s58.n(new String[]{"x", "y"});

    public static Interpolator a(PointF pointF, PointF pointF2) {
        WeakReference weakReference;
        Interpolator pathInterpolator;
        pointF.x = le4.b(pointF.x, -1.0f, 1.0f);
        pointF.y = le4.b(pointF.y, -100.0f, 100.0f);
        pointF2.x = le4.b(pointF2.x, -1.0f, 1.0f);
        float fB = le4.b(pointF2.y, -100.0f, 100.0f);
        pointF2.y = fB;
        float f = pointF.x;
        float f2 = pointF.y;
        float f3 = pointF2.x;
        Matrix matrix = cr7.a;
        int i = f != 0.0f ? (int) (527.0f * f) : 17;
        if (f2 != 0.0f) {
            i = (int) (i * 31 * f2);
        }
        if (f3 != 0.0f) {
            i = (int) (i * 31 * f3);
        }
        if (fB != 0.0f) {
            i = (int) (i * 31 * fB);
        }
        synchronized (il3.class) {
            if (b == null) {
                b = new rt6(0);
            }
            weakReference = (WeakReference) b.b(i);
        }
        Interpolator interpolator = weakReference != null ? (Interpolator) weakReference.get() : null;
        if (weakReference != null && interpolator != null) {
            return interpolator;
        }
        try {
            pathInterpolator = new PathInterpolator(pointF.x, pointF.y, pointF2.x, pointF2.y);
        } catch (IllegalArgumentException e) {
            pathInterpolator = "The Path cannot loop back on itself.".equals(e.getMessage()) ? new PathInterpolator(Math.min(pointF.x, 1.0f), pointF.y, Math.max(pointF2.x, 0.0f), pointF2.y) : new LinearInterpolator();
        }
        try {
            WeakReference weakReference2 = new WeakReference(pathInterpolator);
            synchronized (il3.class) {
                b.c(i, weakReference2);
            }
        } catch (ArrayIndexOutOfBoundsException unused) {
        }
        return pathInterpolator;
    }

    /* JADX WARN: Code duplicated, block: B:99:0x01f6 */
    /* JADX WARN: Failed to find 'out' block for switch in B:9:0x002d. Please report as an issue. */
    public static gl3 b(se3 se3Var, zy3 zy3Var, float f, cs7 cs7Var, boolean z, boolean z2) {
        Object obj;
        Interpolator interpolatorA;
        Interpolator interpolatorA2;
        Interpolator interpolatorA3;
        Object obj2;
        gl3 gl3Var;
        s58 s58Var;
        s58 s58Var2;
        PointF pointF;
        s58 s58Var3 = c;
        LinearInterpolator linearInterpolator = a;
        if (!z || !z2) {
            s58 s58Var4 = s58Var3;
            if (!z) {
                return new gl3(cs7Var.A0(se3Var, f));
            }
            se3Var.l();
            PointF pointFB = null;
            PointF pointFB2 = null;
            PointF pointFB3 = null;
            PointF pointFB4 = null;
            boolean z3 = false;
            Object objA0 = null;
            float fNextDouble = 0.0f;
            Object objA1 = null;
            while (se3Var.hasNext()) {
                switch (se3Var.w(s58Var4)) {
                    case 0:
                        fNextDouble = (float) se3Var.nextDouble();
                        continue;
                    case 1:
                        objA0 = cs7Var.A0(se3Var, f);
                        break;
                    case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                        objA1 = cs7Var.A0(se3Var, f);
                        break;
                    case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                        pointFB4 = bf3.b(se3Var, 1.0f);
                        break;
                    case ma5.LONG_FIELD_NUMBER /* 4 */:
                        pointFB = bf3.b(se3Var, 1.0f);
                        break;
                    case ma5.STRING_FIELD_NUMBER /* 5 */:
                        z3 = se3Var.nextInt() == 1;
                        break;
                    case ma5.STRING_SET_FIELD_NUMBER /* 6 */:
                        pointFB2 = bf3.b(se3Var, f);
                        break;
                    case ma5.DOUBLE_FIELD_NUMBER /* 7 */:
                        pointFB3 = bf3.b(se3Var, f);
                        break;
                    default:
                        se3Var.x();
                        break;
                }
            }
            se3Var.j();
            if (!z3) {
                if (pointFB4 == null || pointFB == null) {
                    obj = objA1;
                } else {
                    interpolatorA = a(pointFB4, pointFB);
                    obj = objA1;
                }
                gl3 gl3Var2 = new gl3(zy3Var, objA0, obj, interpolatorA, fNextDouble, null);
                gl3Var2.o = pointFB2;
                gl3Var2.p = pointFB3;
                return gl3Var2;
            }
            obj = objA0;
            interpolatorA = linearInterpolator;
            gl3 gl3Var3 = new gl3(zy3Var, objA0, obj, interpolatorA, fNextDouble, null);
            gl3Var3.o = pointFB2;
            gl3Var3.p = pointFB3;
            return gl3Var3;
        }
        se3Var.l();
        PointF pointF2 = null;
        PointF pointFB5 = null;
        PointF pointFB6 = null;
        boolean z4 = false;
        PointF pointFB7 = null;
        PointF pointFB8 = null;
        PointF pointF3 = null;
        Object objA2 = null;
        PointF pointF4 = null;
        PointF pointF5 = null;
        float fNextDouble2 = 0.0f;
        Object objA3 = null;
        while (se3Var.hasNext()) {
            int iW = se3Var.w(s58Var3);
            s58 s58Var5 = d;
            LinearInterpolator linearInterpolator2 = linearInterpolator;
            switch (iW) {
                case 0:
                    s58Var = s58Var3;
                    fNextDouble2 = (float) se3Var.nextDouble();
                    s58Var3 = s58Var;
                    break;
                case 1:
                    s58Var = s58Var3;
                    objA2 = cs7Var.A0(se3Var, f);
                    s58Var3 = s58Var;
                    break;
                case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                    s58Var = s58Var3;
                    objA3 = cs7Var.A0(se3Var, f);
                    s58Var3 = s58Var;
                    break;
                case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                    s58Var = s58Var3;
                    boolean z5 = z4;
                    Object obj3 = objA2;
                    PointF pointF6 = pointF4;
                    if (se3Var.p() == 3) {
                        se3Var.l();
                        float fNextDouble3 = 0.0f;
                        float fNextDouble4 = 0.0f;
                        float fNextDouble5 = 0.0f;
                        float fNextDouble6 = 0.0f;
                        while (se3Var.hasNext()) {
                            int iW2 = se3Var.w(s58Var5);
                            if (iW2 != 0) {
                                if (iW2 != 1) {
                                    se3Var.x();
                                } else if (se3Var.p() == 7) {
                                    fNextDouble6 = (float) se3Var.nextDouble();
                                    fNextDouble4 = fNextDouble6;
                                } else {
                                    se3Var.t0();
                                    fNextDouble4 = (float) se3Var.nextDouble();
                                    fNextDouble6 = se3Var.p() == 7 ? (float) se3Var.nextDouble() : fNextDouble4;
                                    se3Var.n0();
                                }
                            } else if (se3Var.p() == 7) {
                                fNextDouble5 = (float) se3Var.nextDouble();
                                fNextDouble3 = fNextDouble5;
                            } else {
                                se3Var.t0();
                                fNextDouble3 = (float) se3Var.nextDouble();
                                fNextDouble5 = se3Var.p() == 7 ? (float) se3Var.nextDouble() : fNextDouble3;
                                se3Var.n0();
                            }
                        }
                        PointF pointF7 = new PointF(fNextDouble3, fNextDouble4);
                        pointF4 = new PointF(fNextDouble5, fNextDouble6);
                        se3Var.j();
                        pointF3 = pointF7;
                    } else {
                        pointFB7 = bf3.b(se3Var, f);
                        pointF4 = pointF6;
                    }
                    z4 = z5;
                    objA2 = obj3;
                    s58Var3 = s58Var;
                    break;
                case ma5.LONG_FIELD_NUMBER /* 4 */:
                    boolean z6 = z4;
                    if (se3Var.p() == 3) {
                        se3Var.l();
                        float fNextDouble7 = 0.0f;
                        float fNextDouble8 = 0.0f;
                        float fNextDouble9 = 0.0f;
                        float fNextDouble10 = 0.0f;
                        while (se3Var.hasNext()) {
                            Object obj4 = objA2;
                            int iW3 = se3Var.w(s58Var5);
                            if (iW3 != 0) {
                                s58Var2 = s58Var3;
                                if (iW3 != 1) {
                                    se3Var.x();
                                } else if (se3Var.p() == 7) {
                                    fNextDouble10 = (float) se3Var.nextDouble();
                                    pointF4 = pointF4;
                                    fNextDouble8 = fNextDouble10;
                                } else {
                                    pointF = pointF4;
                                    se3Var.t0();
                                    fNextDouble8 = (float) se3Var.nextDouble();
                                    fNextDouble10 = se3Var.p() == 7 ? (float) se3Var.nextDouble() : fNextDouble8;
                                    se3Var.n0();
                                    pointF4 = pointF;
                                }
                            } else {
                                s58Var2 = s58Var3;
                                pointF = pointF4;
                                if (se3Var.p() == 7) {
                                    fNextDouble9 = (float) se3Var.nextDouble();
                                    pointF4 = pointF;
                                    fNextDouble7 = fNextDouble9;
                                } else {
                                    se3Var.t0();
                                    fNextDouble7 = (float) se3Var.nextDouble();
                                    fNextDouble9 = se3Var.p() == 7 ? (float) se3Var.nextDouble() : fNextDouble7;
                                    se3Var.n0();
                                    pointF4 = pointF;
                                }
                            }
                            objA2 = obj4;
                            s58Var3 = s58Var2;
                        }
                        s58Var = s58Var3;
                        PointF pointF8 = new PointF(fNextDouble7, fNextDouble8);
                        pointF2 = new PointF(fNextDouble9, fNextDouble10);
                        se3Var.j();
                        pointF5 = pointF8;
                    } else {
                        s58Var = s58Var3;
                        pointFB8 = bf3.b(se3Var, f);
                    }
                    z4 = z6;
                    s58Var3 = s58Var;
                    break;
                case ma5.STRING_FIELD_NUMBER /* 5 */:
                    z4 = se3Var.nextInt() == 1;
                    linearInterpolator = linearInterpolator2;
                    break;
                case ma5.STRING_SET_FIELD_NUMBER /* 6 */:
                    pointFB5 = bf3.b(se3Var, f);
                    linearInterpolator = linearInterpolator2;
                    break;
                case ma5.DOUBLE_FIELD_NUMBER /* 7 */:
                    pointFB6 = bf3.b(se3Var, f);
                    linearInterpolator = linearInterpolator2;
                    break;
                default:
                    se3Var.x();
                    linearInterpolator = linearInterpolator2;
                    break;
            }
        }
        Interpolator interpolatorA4 = linearInterpolator;
        boolean z7 = z4;
        Object obj5 = objA2;
        PointF pointF9 = pointF4;
        se3Var.j();
        if (z7) {
            obj2 = obj5;
        } else {
            if (pointFB7 == null || pointFB8 == null) {
                if (pointF3 != null && pointF9 != null && pointF5 != null && pointF2 != null) {
                    interpolatorA2 = a(pointF3, pointF5);
                    interpolatorA3 = a(pointF9, pointF2);
                    obj2 = objA3;
                    interpolatorA4 = null;
                }
                if (interpolatorA2 != null || interpolatorA3 == null) {
                    gl3Var = new gl3(zy3Var, obj5, obj2, interpolatorA4, fNextDouble2, null);
                } else {
                    gl3Var = new gl3(zy3Var, obj5, obj2, interpolatorA2, interpolatorA3, fNextDouble2);
                }
                gl3Var.o = pointFB5;
                gl3Var.p = pointFB6;
                return gl3Var;
            }
            interpolatorA4 = a(pointFB7, pointFB8);
            obj2 = objA3;
        }
        interpolatorA2 = null;
        interpolatorA3 = null;
        if (interpolatorA2 != null) {
            gl3Var = new gl3(zy3Var, obj5, obj2, interpolatorA4, fNextDouble2, null);
        } else {
            gl3Var = new gl3(zy3Var, obj5, obj2, interpolatorA4, fNextDouble2, null);
        }
        gl3Var.o = pointFB5;
        gl3Var.p = pointFB6;
        return gl3Var;
    }
}
