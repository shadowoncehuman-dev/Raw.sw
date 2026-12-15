package defpackage;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ss6 extends ux {
    public final RectF D;
    public final eo3 E;
    public final float[] F;
    public final Path G;
    public final mo3 H;
    public nr7 I;
    public nr7 J;

    public ss6(oz3 oz3Var, mo3 mo3Var) {
        super(oz3Var, mo3Var);
        this.D = new RectF();
        eo3 eo3Var = new eo3();
        this.E = eo3Var;
        this.F = new float[8];
        this.G = new Path();
        this.H = mo3Var;
        eo3Var.setAlpha(0);
        eo3Var.setStyle(Paint.Style.FILL);
        eo3Var.setColor(mo3Var.l);
    }

    public final void d(RectF rectF, Matrix matrix, boolean z) {
        super.d(rectF, matrix, z);
        mo3 mo3Var = this.H;
        float f = mo3Var.j;
        float f2 = mo3Var.k;
        RectF rectF2 = this.D;
        rectF2.set(0.0f, 0.0f, f, f2);
        ((ux) this).n.mapRect(rectF2);
        rectF.set(rectF2);
    }

    public final void f(s58 s58Var, Object obj) {
        super.f(s58Var, obj);
        if (obj == uz3.I) {
            this.I = new nr7(s58Var, null);
        } else if (obj == 1) {
            this.J = new nr7(s58Var, null);
        }
    }

    public final void k(Canvas canvas, Matrix matrix, int i, jn1 jn1Var) {
        mo3 mo3Var = this.H;
        int iAlpha = Color.alpha(mo3Var.l);
        if (iAlpha == 0) {
            return;
        }
        nr7 nr7Var = this.J;
        Integer num = nr7Var == null ? null : (Integer) nr7Var.e();
        eo3 eo3Var = this.E;
        if (num != null) {
            eo3Var.setColor(num.intValue());
        } else {
            eo3Var.setColor(mo3Var.l);
        }
        tx txVar = ((ux) this).w.p;
        int iIntValue = (int) ((((iAlpha / 255.0f) * (txVar == null ? 100 : ((Integer) txVar.e()).intValue())) / 100.0f) * (i / 255.0f) * 255.0f);
        eo3Var.setAlpha(iIntValue);
        if (jn1Var == null || Color.alpha(jn1Var.d) <= 0) {
            eo3Var.clearShadowLayer();
        } else {
            eo3Var.setShadowLayer(Math.max(jn1Var.a, Float.MIN_VALUE), jn1Var.b, jn1Var.c, jn1Var.d);
        }
        nr7 nr7Var2 = this.I;
        if (nr7Var2 != null) {
            eo3Var.setColorFilter((ColorFilter) nr7Var2.e());
        }
        if (iIntValue > 0) {
            float[] fArr = this.F;
            fArr[0] = 0.0f;
            fArr[1] = 0.0f;
            float f = mo3Var.j;
            fArr[2] = f;
            fArr[3] = 0.0f;
            fArr[4] = f;
            float f2 = mo3Var.k;
            fArr[5] = f2;
            fArr[6] = 0.0f;
            fArr[7] = f2;
            matrix.mapPoints(fArr);
            Path path = this.G;
            path.reset();
            path.moveTo(fArr[0], fArr[1]);
            path.lineTo(fArr[2], fArr[3]);
            path.lineTo(fArr[4], fArr[5]);
            path.lineTo(fArr[6], fArr[7]);
            path.lineTo(fArr[0], fArr[1]);
            path.close();
            canvas.drawPath(path, eo3Var);
        }
    }
}
