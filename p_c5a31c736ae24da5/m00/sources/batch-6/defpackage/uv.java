package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class uv extends Drawable {
    public final Context a;
    public s30 b;
    public k66 c;
    public RectF e;
    public xo0 f;
    public int h;
    public Path j;
    public final Paint k;
    public final float d = 0.8f;
    public boolean g = true;
    public final RectF i = new RectF();

    public uv(Context context, s30 s30Var, k66 k66Var) {
        this.a = context;
        this.b = s30Var;
        this.c = k66Var;
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(this.h);
        this.k = paint;
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00ca */
    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        s30 s30Var;
        boolean z;
        xo0 xo0Var;
        Path path;
        s30 s30Var2;
        xo0 xo0Var2;
        canvas.getClass();
        boolean z2 = this.g;
        RectF rectF = this.i;
        if (z2) {
            this.g = false;
            rectF.set(getBounds());
            k66 k66Var = this.c;
            Context context = this.a;
            RectF rectFU = k66Var != null ? k66Var.u(context, getLayoutDirection()) : null;
            this.e = new RectF(rectFU != null ? ak4.E(rectFU.left) : 0.0f, rectFU != null ? ak4.E(rectFU.top) : 0.0f, rectFU != null ? ak4.E(rectFU.right) : 0.0f, rectFU != null ? ak4.E(rectFU.bottom) : 0.0f);
            s30 s30Var3 = this.b;
            this.f = s30Var3 != null ? s30Var3.c(getLayoutDirection(), context, ak4.A(getBounds().width()), ak4.A(getBounds().height())) : null;
            RectF rectF2 = this.e;
            if (t73.b(0.0f, rectF2 != null ? Float.valueOf(rectF2.left) : null)) {
                RectF rectF3 = this.e;
                if (t73.b(0.0f, rectF3 != null ? Float.valueOf(rectF3.top) : null)) {
                    RectF rectF4 = this.e;
                    if (t73.b(0.0f, rectF4 != null ? Float.valueOf(rectF4.right) : null)) {
                        RectF rectF5 = this.e;
                        if (t73.b(0.0f, rectF5 != null ? Float.valueOf(rectF5.bottom) : null)) {
                            z = false;
                        } else {
                            z = true;
                        }
                    } else {
                        z = true;
                    }
                } else {
                    z = true;
                }
            } else {
                z = true;
            }
            xo0 xo0Var3 = this.f;
            if (xo0Var3 != null && xo0Var3.a() && (xo0Var2 = this.f) != null && !xo0Var2.b()) {
                Path path2 = this.j;
                if (path2 == null) {
                    path2 = new Path();
                }
                this.j = path2;
                path2.reset();
            }
            if (z && (s30Var2 = this.b) != null && s30Var2.b()) {
                float f = rectF.left;
                float f2 = this.d;
                rectF.left = f + f2;
                rectF.top += f2;
                rectF.right -= f2;
                rectF.bottom -= f2;
            }
            s30 s30Var4 = this.b;
            if (s30Var4 != null && s30Var4.b() && (((xo0Var = this.f) == null || !xo0Var.b()) && (path = this.j) != null)) {
                xo0 xo0Var4 = this.f;
                float fE = xo0Var4 != null ? ak4.E(xo0Var4.a.a) : 0.0f;
                xo0 xo0Var5 = this.f;
                float fE2 = xo0Var5 != null ? ak4.E(xo0Var5.a.b) : 0.0f;
                xo0 xo0Var6 = this.f;
                float fE3 = xo0Var6 != null ? ak4.E(xo0Var6.b.a) : 0.0f;
                xo0 xo0Var7 = this.f;
                float fE4 = xo0Var7 != null ? ak4.E(xo0Var7.b.b) : 0.0f;
                xo0 xo0Var8 = this.f;
                float fE5 = xo0Var8 != null ? ak4.E(xo0Var8.d.a) : 0.0f;
                xo0 xo0Var9 = this.f;
                float fE6 = xo0Var9 != null ? ak4.E(xo0Var9.d.b) : 0.0f;
                xo0 xo0Var10 = this.f;
                float fE7 = xo0Var10 != null ? ak4.E(xo0Var10.c.a) : 0.0f;
                xo0 xo0Var11 = this.f;
                path.addRoundRect(rectF, new float[]{fE, fE2, fE3, fE4, fE5, fE6, fE7, xo0Var11 != null ? ak4.E(xo0Var11.c.b) : 0.0f}, Path.Direction.CW);
            }
        }
        canvas.save();
        Paint paint = this.k;
        if (paint.getAlpha() != 0) {
            xo0 xo0Var12 = this.f;
            if (xo0Var12 == null || !xo0Var12.b() || (s30Var = this.b) == null || !s30Var.b()) {
                s30 s30Var5 = this.b;
                if (s30Var5 == null || !s30Var5.b()) {
                    canvas.drawRect(rectF, paint);
                } else {
                    Path path3 = this.j;
                    if (path3 == null) {
                        a66.m("Required value was null.");
                        return;
                    }
                    canvas.drawPath(path3, paint);
                }
            } else {
                xo0 xo0Var13 = this.f;
                float fE8 = xo0Var13 != null ? ak4.E(xo0Var13.a.a) : 0.0f;
                xo0 xo0Var14 = this.f;
                canvas.drawRoundRect(rectF, fE8, xo0Var14 != null ? ak4.E(xo0Var14.a.b) : 0.0f, paint);
            }
        }
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        int alpha = this.k.getAlpha();
        if (alpha == 255) {
            return -1;
        }
        return (1 > alpha || alpha >= 255) ? -2 : -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        this.g = true;
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        rect.getClass();
        super.onBoundsChange(rect);
        this.g = true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.k.setAlpha(vl8.K((Color.alpha(this.h) / 255.0f) * (i / 255.0f) * 255.0f));
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
