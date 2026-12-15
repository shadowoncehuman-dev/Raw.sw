package defpackage;

import android.content.Context;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ty4 extends Drawable {
    public final Context a;
    public final int b;
    public final float c;
    public final float d;
    public final float e;
    public s30 f;
    public final Paint g;

    public ty4(Context context, int i, float f, float f2, float f3, float f4, s30 s30Var) {
        this.a = context;
        this.b = i;
        this.c = f;
        this.d = f2;
        this.e = f4;
        this.f = s30Var;
        Paint paint = new Paint();
        paint.setColor(i);
        float fE = ak4.E(f3 * 0.5f);
        float f5 = fE > 0.5f ? (fE - 0.5f) / 0.57735f : 0.0f;
        if (f5 > 0.0f) {
            paint.setMaskFilter(new BlurMaskFilter(f5, BlurMaskFilter.Blur.NORMAL));
        }
        this.g = paint;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0166 */
    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        xo0 xo0Var;
        canvas.getClass();
        float fA = ak4.A(getBounds().width());
        float fA2 = ak4.A(getBounds().height());
        s30 s30Var = this.f;
        if (s30Var != null) {
            xo0 xo0VarC = s30Var.c(getLayoutDirection(), this.a, fA, fA2);
            zu0 zu0Var = xo0VarC.d;
            zu0 zu0Var2 = xo0VarC.c;
            zu0 zu0Var3 = xo0VarC.b;
            zu0 zu0Var4 = xo0VarC.a;
            xo0Var = new xo0(new zu0(ak4.E(zu0Var4.a), ak4.E(zu0Var4.b)), new zu0(ak4.E(zu0Var3.a), ak4.E(zu0Var3.b)), new zu0(ak4.E(zu0Var2.a), ak4.E(zu0Var2.b)), new zu0(ak4.E(zu0Var.a), ak4.E(zu0Var.b)));
        } else {
            xo0Var = null;
        }
        float fE = ak4.E(this.e);
        RectF rectF = new RectF(getBounds());
        float f = -fE;
        rectF.inset(f, f);
        rectF.offset(ak4.E(this.c), ak4.E(this.d));
        int iSave = canvas.save();
        Paint paint = this.g;
        if (xo0Var != null) {
            zu0 zu0Var5 = xo0Var.a;
            if (xo0Var.a()) {
                RectF rectF2 = new RectF(getBounds());
                rectF2.inset(0.4f, 0.4f);
                Path path = new Path();
                float f2 = zu0Var5.a;
                float f3 = zu0Var5.b;
                zu0 zu0Var6 = xo0Var.b;
                float f4 = zu0Var6.a;
                float f5 = zu0Var6.b;
                zu0 zu0Var7 = xo0Var.d;
                float f6 = zu0Var7.a;
                float f7 = zu0Var7.b;
                zu0 zu0Var8 = xo0Var.c;
                float[] fArr = {f2, f3, f4, f5, f6, f7, zu0Var8.a, zu0Var8.b};
                Path.Direction direction = Path.Direction.CW;
                path.addRoundRect(rectF2, fArr, direction);
                lo4.t(canvas, path);
                Path path2 = new Path();
                path2.addRoundRect(rectF, new float[]{lq7.a(zu0Var5.a, fE), lq7.a(zu0Var5.b, fE), lq7.a(zu0Var6.a, fE), lq7.a(zu0Var6.b, fE), lq7.a(zu0Var7.a, fE), lq7.a(zu0Var7.b, fE), lq7.a(zu0Var8.a, fE), lq7.a(zu0Var8.b, fE)}, direction);
                canvas.drawPath(path2, paint);
            } else {
                lo4.u(canvas, getBounds());
                canvas.drawRect(rectF, paint);
            }
        } else {
            lo4.u(canvas, getBounds());
            canvas.drawRect(rectF, paint);
        }
        canvas.restoreToCount(iSave);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        int alpha = this.g.getAlpha();
        if (alpha == 255) {
            return -1;
        }
        return (1 > alpha || alpha >= 255) ? -2 : -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.g.setAlpha(vl8.K((Color.alpha(this.b) / 255.0f) * (i / 255.0f) * 255.0f));
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.g.setColorFilter(colorFilter);
        invalidateSelf();
    }
}
