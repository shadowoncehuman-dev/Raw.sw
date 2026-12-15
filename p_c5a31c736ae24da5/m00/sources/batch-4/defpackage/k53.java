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
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class k53 extends Drawable {
    public final Context a;
    public final int b;
    public final float c;
    public final float d;
    public final float e;
    public final float f;
    public k66 g;
    public s30 h;
    public final Paint i;

    public k53(Context context, int i, float f, float f2, float f3, float f4, k66 k66Var, s30 s30Var) {
        this.a = context;
        this.b = i;
        this.c = f;
        this.d = f2;
        this.e = f3;
        this.f = f4;
        this.g = k66Var;
        this.h = s30Var;
        Paint paint = new Paint();
        paint.setColor(i);
        float fE = ak4.E(f3 * 0.5f);
        float f5 = fE > 0.5f ? (fE - 0.5f) / 0.57735f : 0.0f;
        if (f5 > 0.0f) {
            paint.setMaskFilter(new BlurMaskFilter(f5, BlurMaskFilter.Blur.NORMAL));
        }
        this.i = paint;
    }

    public static float a(float f, Float f2) {
        float fFloatValue = f - (f2 != null ? f2.floatValue() : 0.0f);
        if (fFloatValue < 0.0f) {
            return 0.0f;
        }
        return fFloatValue;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x008e */
    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        xo0 xo0Var;
        RectF rectF;
        float[] fArr;
        Canvas canvas2;
        float[] fArr2 = vj8.c;
        canvas.getClass();
        s30 s30Var = this.h;
        Context context = this.a;
        xo0 xo0VarC = s30Var != null ? s30Var.c(getLayoutDirection(), context, ak4.A(getBounds().width()), ak4.A(getBounds().height())) : null;
        if (xo0VarC != null) {
            zu0 zu0Var = xo0VarC.a;
            if (xo0VarC.a()) {
                zu0 zu0Var2 = xo0VarC.d;
                zu0 zu0Var3 = xo0VarC.c;
                zu0 zu0Var4 = xo0VarC.b;
                xo0Var = new xo0(new zu0(ak4.E(zu0Var.a), ak4.E(zu0Var.b)), new zu0(ak4.E(zu0Var4.a), ak4.E(zu0Var4.b)), new zu0(ak4.E(zu0Var3.a), ak4.E(zu0Var3.b)), new zu0(ak4.E(zu0Var2.a), ak4.E(zu0Var2.b)));
            } else {
                xo0Var = null;
            }
        } else {
            xo0Var = null;
        }
        k66 k66Var = this.g;
        if (k66Var != null) {
            RectF rectFU = k66Var.u(context, getLayoutDirection());
            rectF = new RectF(ak4.E(rectFU.left), ak4.E(rectFU.top), ak4.E(rectFU.right), ak4.E(rectFU.bottom));
        } else {
            rectF = null;
        }
        RectF rectF2 = new RectF(getBounds().left + (rectF != null ? rectF.left : 0.0f), getBounds().top + (rectF != null ? rectF.top : 0.0f), getBounds().right - (rectF != null ? rectF.right : 0.0f), getBounds().bottom - (rectF != null ? rectF.bottom : 0.0f));
        int i = 0;
        if (xo0Var != null) {
            zu0 zu0Var5 = xo0Var.c;
            zu0 zu0Var6 = xo0Var.d;
            zu0 zu0Var7 = xo0Var.b;
            zu0 zu0Var8 = xo0Var.a;
            fArr = new float[]{a(zu0Var8.a, rectF != null ? Float.valueOf(rectF.left) : null), a(zu0Var8.b, rectF != null ? Float.valueOf(rectF.top) : null), a(zu0Var7.a, rectF != null ? Float.valueOf(rectF.right) : null), a(zu0Var7.b, rectF != null ? Float.valueOf(rectF.top) : null), a(zu0Var6.a, rectF != null ? Float.valueOf(rectF.right) : null), a(zu0Var6.b, rectF != null ? Float.valueOf(rectF.bottom) : null), a(zu0Var5.a, rectF != null ? Float.valueOf(rectF.left) : null), a(zu0Var5.b, rectF != null ? Float.valueOf(rectF.bottom) : null)};
        } else {
            fArr = null;
        }
        float fE = ak4.E(this.c);
        float fE2 = ak4.E(this.d);
        float fE3 = ak4.E(this.f);
        RectF rectF3 = new RectF(rectF2);
        if (2.0f * fE3 > rectF2.width()) {
            rectF3.setEmpty();
        } else {
            rectF3.inset(fE3, fE3);
        }
        rectF3.offset(fE, fE2);
        float fE4 = ak4.E(this.e);
        float f = fE4 > 0.5f ? (fE4 - 0.5f) / 0.57735f : 0.0f;
        RectF rectF4 = new RectF(rectF3);
        rectF4.set(rectF2);
        float f2 = -f;
        rectF4.inset(f2, f2);
        rectF4.union(new RectF(rectF3));
        int iSave = canvas.save();
        Paint paint = this.i;
        if (fArr != null) {
            Path path = new Path();
            path.addRoundRect(rectF2, fArr, Path.Direction.CW);
            canvas.clipPath(path);
            ArrayList arrayList = new ArrayList(fArr.length);
            for (float f3 : fArr) {
                arrayList.add(Float.valueOf(lq7.a(f3, -fE3)));
            }
            float[] fArr3 = new float[arrayList.size()];
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                fArr3[i] = ((Number) it.next()).floatValue();
                i++;
            }
            canvas2 = canvas;
            canvas2.drawDoubleRoundRect(rectF4, fArr2, rectF3, fArr3, paint);
        } else {
            canvas2 = canvas;
            canvas2.clipRect(rectF2);
            canvas2.drawDoubleRoundRect(rectF4, fArr2, rectF3, fArr2, paint);
        }
        canvas2.restoreToCount(iSave);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        int alpha = this.i.getAlpha();
        if (alpha == 255) {
            return -1;
        }
        return (1 > alpha || alpha >= 255) ? -2 : -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.i.setAlpha(vl8.K((Color.alpha(this.b) / 255.0f) * (i / 255.0f) * 255.0f));
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.i.setColorFilter(colorFilter);
        invalidateSelf();
    }
}
