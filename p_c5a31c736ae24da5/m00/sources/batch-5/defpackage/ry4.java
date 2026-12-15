package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ry4 extends Drawable {
    public final Context a;
    public s30 b;
    public final float c = 0.8f;
    public float d = 0.0f;
    public sy4 e;
    public int f;
    public float g;
    public final Paint h;
    public xo0 i;
    public final RectF j;
    public final Path k;

    public ry4(Context context, s30 s30Var) {
        this.a = context;
        this.b = s30Var;
        sy4 sy4Var = sy4.y;
        this.e = sy4Var;
        this.f = -16777216;
        this.g = 0.0f;
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(-16777216);
        paint.setStrokeWidth(0.0f);
        paint.setPathEffect(b(sy4Var, 0.0f));
        this.h = paint;
        this.j = new RectF();
        this.k = new Path();
    }

    public static float a(float f, float f2, float f3) {
        if (f == 0.0f) {
            return 0.0f;
        }
        return (f2 * 0.5f) + f + f3;
    }

    public static DashPathEffect b(sy4 sy4Var, float f) {
        int iOrdinal = sy4Var.ordinal();
        if (iOrdinal == 0) {
            return null;
        }
        if (iOrdinal == 1) {
            float f2 = f * 3.0f;
            return new DashPathEffect(new float[]{f2, f2, f2, f2}, 0.0f);
        }
        if (iOrdinal == 2) {
            return new DashPathEffect(new float[]{f, f, f, f}, 0.0f);
        }
        c82.b();
        return null;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        canvas.getClass();
        if (this.g == 0.0f) {
            return;
        }
        Path path = this.k;
        path.reset();
        s30 s30Var = this.b;
        this.i = s30Var != null ? s30Var.c(getLayoutDirection(), this.a, ak4.A(getBounds().width()), ak4.A(getBounds().height())) : null;
        Rect bounds = getBounds();
        RectF rectF = this.j;
        rectF.set(bounds);
        float f = rectF.top;
        float f2 = ((this.g * 0.5f) + this.d) - this.c;
        rectF.top = f - f2;
        rectF.bottom += f2;
        rectF.left -= f2;
        rectF.right = f2 + rectF.right;
        xo0 xo0Var = this.i;
        Paint paint = this.h;
        if (xo0Var == null || !xo0Var.a()) {
            path.addRect(rectF, Path.Direction.CW);
            canvas.drawPath(path, paint);
            return;
        }
        xo0 xo0Var2 = this.i;
        zu0 zu0VarA = xo0Var2 != null ? xo0Var2.a.a() : new zu0(0.0f, 0.0f);
        xo0 xo0Var3 = this.i;
        zu0 zu0VarA2 = xo0Var3 != null ? xo0Var3.b.a() : new zu0(0.0f, 0.0f);
        xo0 xo0Var4 = this.i;
        zu0 zu0VarA3 = xo0Var4 != null ? xo0Var4.c.a() : new zu0(0.0f, 0.0f);
        xo0 xo0Var5 = this.i;
        zu0 zu0VarA4 = xo0Var5 != null ? xo0Var5.d.a() : new zu0(0.0f, 0.0f);
        path.addRoundRect(rectF, new float[]{a(zu0VarA.a, this.g, this.d), a(zu0VarA.b, this.g, this.d), a(zu0VarA2.a, this.g, this.d), a(zu0VarA2.b, this.g, this.d), a(zu0VarA4.a, this.g, this.d), a(zu0VarA4.b, this.g, this.d), a(zu0VarA3.a, this.g, this.d), a(zu0VarA3.b, this.g, this.d)}, Path.Direction.CW);
        canvas.drawPath(path, paint);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        int alpha = this.h.getAlpha();
        if (alpha == 255) {
            return -1;
        }
        return (1 > alpha || alpha >= 255) ? -2 : -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.h.setAlpha(vl8.K((Color.alpha(this.f) / 255.0f) * (i / 255.0f) * 255.0f));
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.h.setColorFilter(colorFilter);
        invalidateSelf();
    }
}
