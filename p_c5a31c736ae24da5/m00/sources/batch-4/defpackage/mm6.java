package defpackage;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class mm6 extends rm6 {
    public final om6 c;

    public mm6(om6 om6Var) {
        this.c = om6Var;
    }

    @Override // defpackage.rm6
    public final void a(Matrix matrix, vl6 vl6Var, int i, Canvas canvas) {
        om6 om6Var = this.c;
        float f = om6Var.f;
        float f2 = om6Var.g;
        RectF rectF = new RectF(om6Var.b, om6Var.c, om6Var.d, om6Var.e);
        Paint paint = (Paint) vl6Var.e;
        boolean z = f2 < 0.0f;
        Path path = (Path) vl6Var.h;
        int[] iArr = vl6.k;
        if (z) {
            iArr[0] = 0;
            iArr[1] = vl6Var.c;
            iArr[2] = vl6Var.b;
            iArr[3] = vl6Var.a;
        } else {
            path.rewind();
            path.moveTo(rectF.centerX(), rectF.centerY());
            path.arcTo(rectF, f, f2);
            path.close();
            float f3 = -i;
            rectF.inset(f3, f3);
            iArr[0] = 0;
            iArr[1] = vl6Var.a;
            iArr[2] = vl6Var.b;
            iArr[3] = vl6Var.c;
        }
        float fWidth = rectF.width() / 2.0f;
        if (fWidth <= 0.0f) {
            return;
        }
        float f4 = 1.0f - (i / fWidth);
        float[] fArr = vl6.l;
        fArr[1] = f4;
        fArr[2] = ((1.0f - f4) / 2.0f) + f4;
        paint.setShader(new RadialGradient(rectF.centerX(), rectF.centerY(), fWidth, iArr, fArr, Shader.TileMode.CLAMP));
        canvas.save();
        canvas.concat(matrix);
        canvas.scale(1.0f, rectF.height() / rectF.width());
        if (!z) {
            canvas.clipPath(path, Region.Op.DIFFERENCE);
            canvas.drawPath(path, (Paint) vl6Var.g);
        }
        canvas.drawArc(rectF, f, f2, true, paint);
        canvas.restore();
    }
}
