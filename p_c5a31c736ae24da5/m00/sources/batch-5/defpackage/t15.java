package defpackage;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class t15 extends gl3 {
    public Path q;
    public final gl3 r;

    public t15(zy3 zy3Var, gl3 gl3Var) {
        super(zy3Var, (PointF) gl3Var.b, (PointF) gl3Var.c, gl3Var.d, gl3Var.e, gl3Var.f, gl3Var.g, gl3Var.h);
        this.r = gl3Var;
        d();
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0019 */
    public final void d() {
        boolean z;
        Object obj;
        Object obj2 = ((gl3) this).c;
        Object obj3 = ((gl3) this).b;
        if (obj2 == null || obj3 == null) {
            z = false;
        } else {
            PointF pointF = (PointF) obj2;
            if (((PointF) obj3).equals(pointF.x, pointF.y)) {
                z = true;
            } else {
                z = false;
            }
        }
        if (obj3 == null || (obj = ((gl3) this).c) == null || z) {
            return;
        }
        PointF pointF2 = (PointF) obj3;
        PointF pointF3 = (PointF) obj;
        gl3 gl3Var = this.r;
        PointF pointF4 = gl3Var.o;
        PointF pointF5 = gl3Var.p;
        Matrix matrix = cr7.a;
        Path path = new Path();
        path.moveTo(pointF2.x, pointF2.y);
        if (pointF4 == null || pointF5 == null || (pointF4.length() == 0.0f && pointF5.length() == 0.0f)) {
            path.lineTo(pointF3.x, pointF3.y);
        } else {
            float f = pointF4.x + pointF2.x;
            float f2 = pointF2.y + pointF4.y;
            float f3 = pointF3.x;
            float f4 = f3 + pointF5.x;
            float f5 = pointF3.y;
            path.cubicTo(f, f2, f4, f5 + pointF5.y, f3, f5);
        }
        this.q = path;
    }
}
