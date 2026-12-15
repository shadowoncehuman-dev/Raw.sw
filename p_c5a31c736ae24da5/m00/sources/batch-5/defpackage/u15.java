package defpackage;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class u15 extends hl3 {
    public final PointF i;
    public final float[] j;
    public final float[] k;
    public final PathMeasure l;
    public t15 m;

    public u15(ArrayList arrayList) {
        super(arrayList);
        this.i = new PointF();
        this.j = new float[2];
        this.k = new float[2];
        this.l = new PathMeasure();
    }

    public final Object f(gl3 gl3Var, float f) {
        float f2;
        t15 t15Var = (t15) gl3Var;
        Path path = t15Var.q;
        s58 s58Var = ((tx) this).e;
        if (s58Var == null || gl3Var.h == null) {
            f2 = f;
        } else {
            f2 = f;
            PointF pointF = (PointF) s58Var.k(((gl3) t15Var).g, ((gl3) t15Var).h.floatValue(), (PointF) ((gl3) t15Var).b, (PointF) ((gl3) t15Var).c, d(), f2, ((tx) this).d);
            if (pointF != null) {
                return pointF;
            }
        }
        if (path == null) {
            return (PointF) gl3Var.b;
        }
        t15 t15Var2 = this.m;
        PathMeasure pathMeasure = this.l;
        if (t15Var2 != t15Var) {
            pathMeasure.setPath(path, false);
            this.m = t15Var;
        }
        float length = pathMeasure.getLength();
        float f3 = f2 * length;
        float[] fArr = this.j;
        float[] fArr2 = this.k;
        pathMeasure.getPosTan(f3, fArr, fArr2);
        float f4 = fArr[0];
        float f5 = fArr[1];
        PointF pointF2 = this.i;
        pointF2.set(f4, f5);
        if (f3 < 0.0f) {
            pointF2.offset(fArr2[0] * f3, fArr2[1] * f3);
            return pointF2;
        }
        if (f3 > length) {
            float f6 = f3 - length;
            pointF2.offset(fArr2[0] * f6, fArr2[1] * f6);
        }
        return pointF2;
    }
}
