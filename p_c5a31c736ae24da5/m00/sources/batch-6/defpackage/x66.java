package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class x66 extends Drawable implements v66 {
    public final int D;
    public final float[] x = new float[8];
    public final float[] y = new float[8];
    public final Paint z = new Paint(1);
    public boolean A = false;
    public final Path B = new Path();
    public final Path C = new Path();
    public final RectF E = new RectF();
    public int F = 255;

    public x66(int i) {
        this.D = 0;
        if (this.D != i) {
            this.D = i;
            invalidateSelf();
        }
    }

    public final void a() {
        Path path = this.B;
        path.reset();
        Path path2 = this.C;
        path2.reset();
        Rect bounds = getBounds();
        RectF rectF = this.E;
        rectF.set(bounds);
        rectF.inset(0.0f, 0.0f);
        int i = 0;
        while (true) {
            float[] fArr = this.y;
            int length = fArr.length;
            float[] fArr2 = this.x;
            if (i >= length) {
                Path.Direction direction = Path.Direction.CW;
                path2.addRoundRect(rectF, fArr, direction);
                rectF.inset(-0.0f, -0.0f);
                rectF.inset(0.0f, 0.0f);
                path.addRoundRect(rectF, fArr2, direction);
                rectF.inset(-0.0f, -0.0f);
                return;
            }
            fArr[i] = (fArr2[i] + 0.0f) - 0.0f;
            i++;
        }
    }

    public final void c() {
        Arrays.fill(this.x, 0.0f);
        a();
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        int iB = j93.B(this.D, this.F);
        Paint paint = this.z;
        paint.setColor(iB);
        paint.setStyle(Paint.Style.FILL);
        paint.setFilterBitmap(this.A);
        canvas.drawPath(this.B, paint);
    }

    public final void f(boolean z) {
        if (this.A != z) {
            this.A = z;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.F;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        int iB = j93.B(this.D, this.F) >>> 24;
        if (iB != 0) {
            return iB != 255 ? -3 : -1;
        }
        return -2;
    }

    public final void i() {
        a();
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        a();
    }

    public final void s(float[] fArr) {
        float[] fArr2 = this.x;
        if (fArr == null) {
            Arrays.fill(fArr2, 0.0f);
        } else {
            q58.t("radii should have exactly 8 values", fArr.length == 8);
            System.arraycopy(fArr, 0, fArr2, 0, 8);
        }
        a();
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        if (i != this.F) {
            this.F = i;
            invalidateSelf();
        }
    }

    public final void b() {
    }

    public final void l() {
    }

    public final void p() {
    }

    public final void r() {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
