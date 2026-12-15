package defpackage;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class jd6 extends af2 {
    public md6 A;
    public int B;
    public int C;
    public Matrix D;
    public final Matrix E;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jd6(Drawable drawable, md6 md6Var) {
        super(drawable);
        md6Var.getClass();
        this.E = new Matrix();
        this.A = md6Var;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        canvas.getClass();
        Drawable drawable = ((af2) this).x;
        if (drawable != null && (this.B != drawable.getIntrinsicWidth() || this.C != drawable.getIntrinsicHeight())) {
            v();
        }
        if (this.D == null) {
            super.draw(canvas);
            return;
        }
        int iSave = canvas.save();
        canvas.clipRect(getBounds());
        canvas.concat(this.D);
        super.draw(canvas);
        canvas.restoreToCount(iSave);
    }

    public final void e(Matrix matrix) {
        matrix.getClass();
        t(matrix);
        Drawable drawable = ((af2) this).x;
        if (drawable != null && (this.B != drawable.getIntrinsicWidth() || this.C != drawable.getIntrinsicHeight())) {
            v();
        }
        Matrix matrix2 = this.D;
        if (matrix2 != null) {
            matrix.preConcat(matrix2);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        rect.getClass();
        v();
    }

    public final Drawable u(Drawable drawable) {
        Drawable drawableU = super.u(drawable);
        v();
        return drawableU;
    }

    public final void v() {
        Drawable drawable = ((af2) this).x;
        if (drawable == null) {
            this.C = 0;
            this.B = 0;
            this.D = null;
            return;
        }
        Rect bounds = getBounds();
        bounds.getClass();
        int iWidth = bounds.width();
        int iHeight = bounds.height();
        int intrinsicWidth = drawable.getIntrinsicWidth();
        this.B = intrinsicWidth;
        int intrinsicHeight = drawable.getIntrinsicHeight();
        this.C = intrinsicHeight;
        if (intrinsicWidth <= 0 || intrinsicHeight <= 0) {
            drawable.setBounds(bounds);
            this.D = null;
            return;
        }
        if (intrinsicWidth == iWidth && intrinsicHeight == iHeight) {
            drawable.setBounds(bounds);
            this.D = null;
        } else {
            if (this.A == kd6.m) {
                drawable.setBounds(bounds);
                this.D = null;
                return;
            }
            drawable.setBounds(0, 0, intrinsicWidth, intrinsicHeight);
            Matrix matrix = this.E;
            matrix.reset();
            this.A.a(matrix, bounds, intrinsicWidth, intrinsicHeight, 0.5f, 0.5f);
            this.D = matrix;
        }
    }
}
