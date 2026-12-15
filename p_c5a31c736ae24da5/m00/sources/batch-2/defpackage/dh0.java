package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.animation.LinearInterpolator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class dh0 extends Drawable implements Animatable {
    public static final LinearInterpolator D = new LinearInterpolator();
    public static final h22 E = new h22(1);
    public static final int[] F = {-16777216};
    public final ValueAnimator A;
    public float B;
    public boolean C;
    public final ch0 x;
    public float y;
    public final Resources z;

    public dh0(Context context) {
        context.getClass();
        this.z = context.getResources();
        ch0 ch0Var = new ch0();
        this.x = ch0Var;
        ch0Var.i = F;
        ch0Var.a(0);
        ch0Var.h = 2.5f;
        ch0Var.b.setStrokeWidth(2.5f);
        invalidateSelf();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new ah0(this, ch0Var));
        valueAnimatorOfFloat.setRepeatCount(-1);
        valueAnimatorOfFloat.setRepeatMode(1);
        valueAnimatorOfFloat.setInterpolator(D);
        valueAnimatorOfFloat.addListener(new bh0(this, ch0Var));
        this.A = valueAnimatorOfFloat;
    }

    public static void d(float f, ch0 ch0Var) {
        if (f <= 0.75f) {
            ch0Var.u = ch0Var.i[ch0Var.j];
            return;
        }
        float f2 = (f - 0.75f) / 0.25f;
        int[] iArr = ch0Var.i;
        int i = ch0Var.j;
        int i2 = iArr[i];
        int i3 = iArr[(i + 1) % iArr.length];
        int i4 = (i2 >> 24) & 255;
        int i5 = (i2 >> 16) & 255;
        int i6 = (i2 >> 8) & 255;
        int i7 = i2 & 255;
        ch0Var.u = ((i4 + ((int) ((((i3 >> 24) & 255) - i4) * f2))) << 24) | ((i5 + ((int) ((((i3 >> 16) & 255) - i5) * f2))) << 16) | ((i6 + ((int) ((((i3 >> 8) & 255) - i6) * f2))) << 8) | (i7 + ((int) (f2 * ((i3 & 255) - i7))));
    }

    public final void a(float f, ch0 ch0Var, boolean z) {
        float interpolation;
        if (this.C) {
            d(f, ch0Var);
            float fFloor = (float) (Math.floor(ch0Var.m / 0.8f) + 1.0d);
            float f2 = ch0Var.k;
            float f3 = ch0Var.l;
            ch0Var.e = (((f3 - 0.01f) - f2) * f) + f2;
            ch0Var.f = f3;
            float f4 = ch0Var.m;
            ch0Var.g = dr0.a(fFloor, f4, f, f4);
            return;
        }
        if (f != 1.0f || z) {
            float f5 = ch0Var.m;
            float interpolation2 = ch0Var.k;
            h22 h22Var = E;
            if (f < 0.5f) {
                interpolation = (h22Var.getInterpolation(f / 0.5f) * 0.79f) + 0.01f + interpolation2;
            } else {
                float f6 = interpolation2 + 0.79f;
                interpolation2 = f6 - (((1.0f - h22Var.getInterpolation((f - 0.5f) / 0.5f)) * 0.79f) + 0.01f);
                interpolation = f6;
            }
            float f7 = (0.20999998f * f) + f5;
            float f8 = (f + this.B) * 216.0f;
            ch0Var.e = interpolation2;
            ch0Var.f = interpolation;
            ch0Var.g = f7;
            this.y = f8;
        }
    }

    public final void b(float f, float f2, float f3, float f4) {
        float f5 = this.z.getDisplayMetrics().density;
        float f6 = f2 * f5;
        ch0 ch0Var = this.x;
        ch0Var.h = f6;
        ch0Var.b.setStrokeWidth(f6);
        ch0Var.q = f * f5;
        ch0Var.a(0);
        ch0Var.r = (int) (f3 * f5);
        ch0Var.s = (int) (f4 * f5);
    }

    public final void c(int i) {
        if (i == 0) {
            b(11.0f, 3.0f, 12.0f, 6.0f);
        } else {
            b(7.5f, 2.5f, 10.0f, 5.0f);
        }
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Rect bounds = getBounds();
        canvas.save();
        canvas.rotate(this.y, bounds.exactCenterX(), bounds.exactCenterY());
        ch0 ch0Var = this.x;
        Paint paint = ch0Var.b;
        RectF rectF = ch0Var.a;
        float f = ch0Var.q;
        float fMin = (ch0Var.h / 2.0f) + f;
        if (f <= 0.0f) {
            fMin = (Math.min(bounds.width(), bounds.height()) / 2.0f) - Math.max((ch0Var.r * ch0Var.p) / 2.0f, ch0Var.h / 2.0f);
        }
        rectF.set(bounds.centerX() - fMin, bounds.centerY() - fMin, bounds.centerX() + fMin, bounds.centerY() + fMin);
        float f2 = ch0Var.e;
        float f3 = ch0Var.g;
        float f4 = (f2 + f3) * 360.0f;
        float f5 = ((ch0Var.f + f3) * 360.0f) - f4;
        paint.setColor(ch0Var.u);
        paint.setAlpha(ch0Var.t);
        float f6 = ch0Var.h / 2.0f;
        rectF.inset(f6, f6);
        canvas.drawCircle(rectF.centerX(), rectF.centerY(), rectF.width() / 2.0f, ch0Var.d);
        float f7 = -f6;
        rectF.inset(f7, f7);
        canvas.drawArc(rectF, f4, f5, false, paint);
        Paint paint2 = ch0Var.c;
        if (ch0Var.n) {
            Path path = ch0Var.o;
            if (path == null) {
                Path path2 = new Path();
                ch0Var.o = path2;
                path2.setFillType(Path.FillType.EVEN_ODD);
            } else {
                path.reset();
            }
            float fMin2 = Math.min(rectF.width(), rectF.height()) / 2.0f;
            float f8 = (ch0Var.r * ch0Var.p) / 2.0f;
            ch0Var.o.moveTo(0.0f, 0.0f);
            ch0Var.o.lineTo(ch0Var.r * ch0Var.p, 0.0f);
            Path path3 = ch0Var.o;
            float f9 = ch0Var.r;
            float f10 = ch0Var.p;
            path3.lineTo((f9 * f10) / 2.0f, ch0Var.s * f10);
            ch0Var.o.offset((rectF.centerX() + fMin2) - f8, (ch0Var.h / 2.0f) + rectF.centerY());
            ch0Var.o.close();
            paint2.setColor(ch0Var.u);
            paint2.setAlpha(ch0Var.t);
            canvas.save();
            canvas.rotate(f4 + f5, rectF.centerX(), rectF.centerY());
            canvas.drawPath(ch0Var.o, paint2);
            canvas.restore();
        }
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.x.t;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        return this.A.isRunning();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.x.t = i;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.x.b.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        ValueAnimator valueAnimator = this.A;
        valueAnimator.cancel();
        ch0 ch0Var = this.x;
        float f = ch0Var.e;
        ch0Var.k = f;
        float f2 = ch0Var.f;
        ch0Var.l = f2;
        ch0Var.m = ch0Var.g;
        if (f2 != f) {
            this.C = true;
            valueAnimator.setDuration(666L);
            valueAnimator.start();
            return;
        }
        ch0Var.a(0);
        ch0Var.k = 0.0f;
        ch0Var.l = 0.0f;
        ch0Var.m = 0.0f;
        ch0Var.e = 0.0f;
        ch0Var.f = 0.0f;
        ch0Var.g = 0.0f;
        valueAnimator.setDuration(1332L);
        valueAnimator.start();
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        this.A.cancel();
        this.y = 0.0f;
        ch0 ch0Var = this.x;
        if (ch0Var.n) {
            ch0Var.n = false;
        }
        ch0Var.a(0);
        ch0Var.k = 0.0f;
        ch0Var.l = 0.0f;
        ch0Var.m = 0.0f;
        ch0Var.e = 0.0f;
        ch0Var.f = 0.0f;
        ch0Var.g = 0.0f;
        invalidateSelf();
    }
}
