package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.TypedValue;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class ur3 extends View {
    public float[] A;
    public float[] B;
    public float[] C;
    public int[] D;
    public int[] E;
    public float[] F;
    public final Paint x;
    public Path y;
    public RectF z;

    public ur3(Context context) {
        super(context);
        this.x = new Paint(5);
        this.B = new float[]{0.5f, 0.0f};
        this.C = new float[]{0.5f, 1.0f};
        this.E = new int[]{0, 0};
        this.F = new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f};
    }

    public final void a() {
        int[] iArr = this.D;
        if (iArr != null) {
            float[] fArr = this.A;
            if (fArr == null || iArr.length == fArr.length) {
                float[] fArr2 = this.B;
                float f = fArr2[0];
                int[] iArr2 = this.E;
                int i = iArr2[0];
                float f2 = fArr2[1];
                int i2 = iArr2[1];
                float[] fArr3 = this.C;
                this.x.setShader(new LinearGradient(f * i, f2 * i2, i * fArr3[0], fArr3[1] * i2, this.D, this.A, Shader.TileMode.CLAMP));
                invalidate();
            }
        }
    }

    public final void b() {
        if (this.y == null) {
            this.y = new Path();
            this.z = new RectF();
        }
        this.y.reset();
        RectF rectF = this.z;
        int[] iArr = this.E;
        rectF.set(0.0f, 0.0f, iArr[0], iArr[1]);
        this.y.addRoundRect(this.z, this.F, Path.Direction.CW);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        Path path = this.y;
        Paint paint = this.x;
        if (path == null) {
            canvas.drawPaint(paint);
        } else {
            canvas.drawPath(path, paint);
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        this.E = new int[]{i, i2};
        b();
        a();
    }

    public void setBorderRadii(float[] fArr) {
        for (int i = 0; i < fArr.length; i++) {
            fArr[i] = TypedValue.applyDimension(1, fArr[i], getContext().getResources().getDisplayMetrics());
        }
        this.F = fArr;
        b();
        a();
    }

    public void setColors(int[] iArr) {
        this.D = iArr;
        a();
    }

    public void setDither(boolean z) {
        this.x.setDither(z);
        a();
    }

    public void setLocations(float[] fArr) {
        this.A = fArr;
        a();
    }
}
