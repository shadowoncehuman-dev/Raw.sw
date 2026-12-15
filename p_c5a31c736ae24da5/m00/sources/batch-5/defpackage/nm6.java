package defpackage;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class nm6 extends rm6 {
    public final pm6 c;
    public final float d;
    public final float e;

    public nm6(pm6 pm6Var, float f, float f2) {
        this.c = pm6Var;
        this.d = f;
        this.e = f2;
    }

    public final void a(Matrix matrix, vl6 vl6Var, int i, Canvas canvas) {
        pm6 pm6Var = this.c;
        float f = pm6Var.c;
        float f2 = this.e;
        float f3 = pm6Var.b;
        float f4 = this.d;
        RectF rectF = new RectF(0.0f, 0.0f, (float) Math.hypot(f - f2, f3 - f4), 0.0f);
        Matrix matrix2 = ((rm6) this).a;
        matrix2.set(matrix);
        matrix2.preTranslate(f4, f2);
        matrix2.preRotate(b());
        vl6Var.getClass();
        rectF.bottom += i;
        rectF.offset(0.0f, -i);
        int i2 = vl6Var.c;
        int[] iArr = vl6.i;
        iArr[0] = i2;
        iArr[1] = vl6Var.b;
        iArr[2] = vl6Var.a;
        Paint paint = (Paint) vl6Var.f;
        float f5 = rectF.left;
        paint.setShader(new LinearGradient(f5, rectF.top, f5, rectF.bottom, iArr, vl6.j, Shader.TileMode.CLAMP));
        canvas.save();
        canvas.concat(matrix2);
        canvas.drawRect(rectF, paint);
        canvas.restore();
    }

    public final float b() {
        pm6 pm6Var = this.c;
        return (float) Math.toDegrees(Math.atan((pm6Var.c - this.e) / (pm6Var.b - this.d)));
    }
}
