package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class f76 extends Drawable implements v66, je7 {
    public ke7 Q;
    public final Drawable x;
    public boolean y = false;
    public final Path z = new Path();
    public boolean A = true;
    public final Path B = new Path();
    public final float[] C = new float[8];
    public final float[] D = new float[8];
    public final RectF E = new RectF();
    public final RectF F = new RectF();
    public final RectF G = new RectF();
    public final RectF H = new RectF();
    public final Matrix I = new Matrix();
    public final Matrix J = new Matrix();
    public final Matrix K = new Matrix();
    public final Matrix L = new Matrix();
    public final Matrix M = new Matrix();
    public final Matrix N = new Matrix();
    public boolean O = false;
    public boolean P = true;

    public f76(Drawable drawable) {
        this.x = drawable;
    }

    public final void a() {
        if (!this.P) {
            return;
        }
        Path path = this.B;
        path.reset();
        RectF rectF = this.E;
        rectF.inset(0.0f, 0.0f);
        int i = 0;
        while (true) {
            float[] fArr = this.D;
            int length = fArr.length;
            float[] fArr2 = this.C;
            if (i >= length) {
                Path.Direction direction = Path.Direction.CW;
                path.addRoundRect(rectF, fArr, direction);
                rectF.inset(-0.0f, -0.0f);
                Path path2 = this.z;
                path2.reset();
                rectF.inset(0.0f, 0.0f);
                path2.addRoundRect(rectF, fArr2, direction);
                rectF.inset(-0.0f, -0.0f);
                path2.setFillType(Path.FillType.WINDING);
                this.P = false;
                return;
            }
            fArr[i] = (fArr2[i] + 0.0f) - 0.0f;
            i++;
        }
    }

    public final void c() {
        Arrays.fill(this.C, 0.0f);
        this.y = false;
        this.P = true;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void clearColorFilter() {
        this.x.clearColorFilter();
    }

    public void d() {
        ke7 ke7Var = this.Q;
        RectF rectF = this.E;
        Matrix matrix = this.K;
        if (ke7Var != null) {
            ke7Var.e(matrix);
            this.Q.m(rectF);
        } else {
            matrix.reset();
            rectF.set(getBounds());
        }
        Drawable drawable = this.x;
        float intrinsicWidth = drawable.getIntrinsicWidth();
        float intrinsicHeight = drawable.getIntrinsicHeight();
        RectF rectF2 = this.G;
        rectF2.set(0.0f, 0.0f, intrinsicWidth, intrinsicHeight);
        Rect bounds = drawable.getBounds();
        RectF rectF3 = this.H;
        rectF3.set(bounds);
        Matrix.ScaleToFit scaleToFit = Matrix.ScaleToFit.FILL;
        Matrix matrix2 = this.I;
        matrix2.setRectToRect(rectF2, rectF3, scaleToFit);
        Matrix matrix3 = this.L;
        boolean zEquals = matrix.equals(matrix3);
        Matrix matrix4 = this.J;
        if (!zEquals || !matrix2.equals(matrix4)) {
            this.A = true;
            matrix.invert(this.M);
            Matrix matrix5 = this.N;
            matrix5.set(matrix);
            matrix5.preConcat(matrix2);
            matrix3.set(matrix);
            matrix4.set(matrix2);
        }
        RectF rectF4 = this.F;
        if (rectF.equals(rectF4)) {
            return;
        }
        this.P = true;
        rectF4.set(rectF);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        ej2.z();
        this.x.draw(canvas);
        ej2.z();
    }

    public final void f(boolean z) {
        if (this.O != z) {
            this.O = z;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.x.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public final ColorFilter getColorFilter() {
        return this.x.getColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.x.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.x.getIntrinsicWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return this.x.getOpacity();
    }

    public final void i() {
        this.P = true;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        this.x.setBounds(rect);
    }

    public final void q(ke7 ke7Var) {
        this.Q = ke7Var;
    }

    public final void s(float[] fArr) {
        float[] fArr2 = this.C;
        if (fArr == null) {
            Arrays.fill(fArr2, 0.0f);
            this.y = false;
        } else {
            q58.t("radii should have exactly 8 values", fArr.length == 8);
            System.arraycopy(fArr, 0, fArr2, 0, 8);
            this.y = false;
            int i = 0;
            while (i < 8) {
                this.y |= fArr[i] > 0.0f;
                i++;
            }
        }
        this.P = true;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.x.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(int i, PorterDuff.Mode mode) {
        this.x.setColorFilter(i, mode);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.x.setColorFilter(colorFilter);
    }

    public final void b() {
    }

    public void l() {
    }

    public final void p() {
    }

    public final void r() {
    }
}
