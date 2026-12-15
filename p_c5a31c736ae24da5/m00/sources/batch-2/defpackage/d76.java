package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class d76 extends af2 implements v66 {
    public final int A;
    public final RectF B;
    public final float[] C;
    public final float[] D;
    public final Paint E;
    public int F;
    public boolean G;
    public final Path H;
    public final Path I;
    public final RectF J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d76(Drawable drawable) {
        super(drawable);
        q58.v(drawable, "Drawable cannot be null");
        this.A = 1;
        this.B = new RectF();
        this.C = new float[8];
        this.D = new float[8];
        this.E = new Paint(1);
        this.F = 0;
        this.G = false;
        this.H = new Path();
        this.I = new Path();
        this.J = new RectF();
    }

    @Override // defpackage.v66
    public final void b() {
        v();
        invalidateSelf();
    }

    @Override // defpackage.v66
    public final void c() {
        Arrays.fill(this.C, 0.0f);
        v();
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        this.B.set(getBounds());
        int iY = bv0.y(this.A);
        Path path = this.H;
        if (iY != 0) {
            if (iY != 1) {
                return;
            }
            int iSave = canvas.save();
            canvas.clipPath(path);
            super.draw(canvas);
            canvas.restoreToCount(iSave);
            return;
        }
        super.draw(canvas);
        Paint.Style style = Paint.Style.FILL;
        Paint paint = this.E;
        paint.setStyle(style);
        paint.setColor(this.F);
        paint.setStrokeWidth(0.0f);
        paint.setFilterBitmap(this.G);
        path.setFillType(Path.FillType.EVEN_ODD);
        canvas.drawPath(path, paint);
    }

    @Override // defpackage.v66
    public final void f(boolean z) {
        if (this.G != z) {
            this.G = z;
            invalidateSelf();
        }
    }

    @Override // defpackage.v66
    public final void i() {
        v();
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        v();
    }

    @Override // defpackage.v66
    public final void p() {
        v();
        invalidateSelf();
    }

    @Override // defpackage.v66
    public final void r() {
        v();
        invalidateSelf();
    }

    @Override // defpackage.v66
    public final void s(float[] fArr) {
        float[] fArr2 = this.C;
        if (fArr == null) {
            Arrays.fill(fArr2, 0.0f);
        } else {
            q58.t("radii should have exactly 8 values", fArr.length == 8);
            System.arraycopy(fArr, 0, fArr2, 0, 8);
        }
        v();
        invalidateSelf();
    }

    public final void v() {
        Path path = this.H;
        path.reset();
        Path path2 = this.I;
        path2.reset();
        Rect bounds = getBounds();
        RectF rectF = this.J;
        rectF.set(bounds);
        rectF.inset(0.0f, 0.0f);
        if (this.A == 1) {
            path.addRect(rectF, Path.Direction.CW);
        }
        Path.Direction direction = Path.Direction.CW;
        float[] fArr = this.C;
        path.addRoundRect(rectF, fArr, direction);
        rectF.inset(-0.0f, -0.0f);
        rectF.inset(0.0f, 0.0f);
        int i = 0;
        while (true) {
            float[] fArr2 = this.D;
            if (i >= fArr2.length) {
                path2.addRoundRect(rectF, fArr2, Path.Direction.CW);
                rectF.inset(-0.0f, -0.0f);
                return;
            } else {
                fArr2[i] = (fArr[i] + 0.0f) - 0.0f;
                i++;
            }
        }
    }

    @Override // defpackage.v66
    public final void l() {
    }
}
