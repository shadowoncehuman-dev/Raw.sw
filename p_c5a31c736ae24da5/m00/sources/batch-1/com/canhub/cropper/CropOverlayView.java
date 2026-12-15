package com.canhub.cropper;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.os.Build;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ScaleGestureDetector;
import android.view.View;
import defpackage.a66;
import defpackage.ay0;
import defpackage.c20;
import defpackage.c82;
import defpackage.yx0;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class CropOverlayView extends View {
    public ScaleGestureDetector A;
    public boolean B;
    public boolean C;
    public final cy0 D;
    public yx0 E;
    public final RectF F;
    public Paint G;
    public Paint H;
    public Paint I;
    public Paint J;
    public Paint K;
    public Integer L;
    public final Path M;
    public final float[] N;
    public final RectF O;
    public int P;
    public int Q;
    public float R;
    public float S;
    public float T;
    public float U;
    public float V;
    public ey0 W;
    public boolean a0;
    public int b0;
    public int c0;
    public float d0;
    public qx0 e0;
    public px0 f0;
    public nx0 g0;
    public boolean h0;
    public String i0;
    public float j0;
    public int k0;
    public final Rect l0;
    public boolean m0;
    public final float n0;
    public float x;
    public Integer y;
    public mx0 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CropOverlayView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.C = true;
        this.D = new cy0();
        this.F = new RectF();
        this.M = new Path();
        this.N = new float[8];
        this.O = new RectF();
        this.d0 = this.b0 / this.c0;
        this.i0 = "";
        this.j0 = 20.0f;
        this.k0 = -1;
        this.l0 = new Rect();
        this.n0 = TypedValue.applyDimension(1, 200.0f, Resources.getSystem().getDisplayMetrics());
    }

    public final boolean a(RectF rectF) {
        float f;
        float f2;
        Rect rect = c20.a;
        float[] fArr = this.N;
        float fN = c20.n(fArr);
        float fP = c20.p(fArr);
        float fO = c20.o(fArr);
        float fL = c20.l(fArr);
        float f3 = fArr[0];
        float f4 = fArr[6];
        RectF rectF2 = this.O;
        if (f3 == f4 || fArr[1] == fArr[7]) {
            rectF2.set(fN, fP, fO, fL);
            return false;
        }
        float f5 = fArr[0];
        float f6 = fArr[1];
        float f7 = fArr[4];
        float f8 = fArr[5];
        float f9 = fArr[6];
        float f10 = fArr[7];
        if (f10 < f6) {
            float f11 = fArr[3];
            if (f6 < f11) {
                float f12 = fArr[2];
                f = f10;
                f10 = f11;
                f2 = f9;
                f6 = f8;
                f9 = f12;
                f5 = f7;
            } else {
                f9 = f5;
                f10 = f6;
                f6 = f11;
                f5 = fArr[2];
                f2 = f7;
                f = f8;
            }
        } else {
            f = fArr[3];
            if (f6 > f) {
                f2 = fArr[2];
            } else {
                f2 = f5;
                f5 = f9;
                f = f6;
                f6 = f10;
                f9 = f7;
                f10 = f8;
            }
        }
        float f13 = (f6 - f) / (f5 - f2);
        float f14 = (-1.0f) / f13;
        float f15 = f - (f13 * f2);
        float f16 = f - (f2 * f14);
        float f17 = f10 - (f13 * f9);
        float f18 = f10 - (f9 * f14);
        float fCenterY = rectF.centerY() - rectF.top;
        float fCenterX = rectF.centerX();
        float f19 = rectF.left;
        float f20 = fCenterY / (fCenterX - f19);
        float f21 = -f20;
        float f22 = rectF.top;
        float f23 = f22 - (f19 * f20);
        float f24 = rectF.right;
        float f25 = f22 - (f21 * f24);
        float f26 = f13 - f20;
        float f27 = (f23 - f15) / f26;
        float fMax = Math.max(fN, f27 < f24 ? f27 : fN);
        float f28 = (f23 - f16) / (f14 - f20);
        if (f28 >= rectF.right) {
            f28 = fMax;
        }
        float fMax2 = Math.max(fMax, f28);
        float f29 = f14 - f21;
        float f30 = (f25 - f18) / f29;
        float fMax3 = Math.max(fMax2, f30 < rectF.right ? f30 : fMax2);
        float f31 = (f25 - f16) / f29;
        if (f31 <= rectF.left) {
            f31 = fO;
        }
        float fMin = Math.min(fO, f31);
        float f32 = (f25 - f17) / (f13 - f21);
        if (f32 <= rectF.left) {
            f32 = fMin;
        }
        float fMin2 = Math.min(fMin, f32);
        float f33 = (f23 - f17) / f26;
        if (f33 <= rectF.left) {
            f33 = fMin2;
        }
        float fMin3 = Math.min(fMin2, f33);
        float fMax4 = Math.max(fP, Math.max((f13 * fMax3) + f15, (f14 * fMin3) + f16));
        float fMin4 = Math.min(fL, Math.min((f14 * fMax3) + f18, (f13 * fMin3) + f17));
        rectF2.left = fMax3;
        rectF2.top = fMax4;
        rectF2.right = fMin3;
        rectF2.bottom = fMin4;
        return true;
    }

    public final void b(Canvas canvas, RectF rectF, float f, float f2) {
        px0 px0Var = this.f0;
        int i = px0Var == null ? -1 : ay0.a[px0Var.ordinal()];
        if (i == 1) {
            float f3 = this.x;
            nx0 nx0Var = this.g0;
            int i2 = nx0Var == null ? -1 : ay0.b[nx0Var.ordinal()];
            if (i2 != -1) {
                if (i2 != 1) {
                    if (i2 == 2) {
                        d(canvas, rectF, f, f2);
                        return;
                    } else {
                        c82.b();
                        return;
                    }
                }
                float f4 = rectF.left - f;
                float f5 = rectF.top - f;
                Paint paint = this.H;
                paint.getClass();
                canvas.drawCircle(f4, f5, f3, paint);
                float f6 = rectF.right + f;
                float f7 = rectF.top - f;
                Paint paint2 = this.H;
                paint2.getClass();
                canvas.drawCircle(f6, f7, f3, paint2);
                float f8 = rectF.left - f;
                float f9 = rectF.bottom + f;
                Paint paint3 = this.H;
                paint3.getClass();
                canvas.drawCircle(f8, f9, f3, paint3);
                float f10 = rectF.right + f;
                float f11 = rectF.bottom + f;
                Paint paint4 = this.H;
                paint4.getClass();
                canvas.drawCircle(f10, f11, f3, paint4);
                return;
            }
            return;
        }
        if (i == 2) {
            float fCenterX = rectF.centerX() - this.S;
            float f12 = rectF.top - f;
            float fCenterX2 = this.S + rectF.centerX();
            float f13 = rectF.top - f;
            Paint paint5 = this.H;
            paint5.getClass();
            canvas.drawLine(fCenterX, f12, fCenterX2, f13, paint5);
            float fCenterX3 = rectF.centerX() - this.S;
            float f14 = rectF.bottom + f;
            float fCenterX4 = rectF.centerX() + this.S;
            float f15 = rectF.bottom + f;
            Paint paint6 = this.H;
            paint6.getClass();
            canvas.drawLine(fCenterX3, f14, fCenterX4, f15, paint6);
            return;
        }
        if (i != 3) {
            if (i == 4) {
                d(canvas, rectF, f, f2);
                return;
            } else {
                a66.m("Unrecognized crop shape");
                return;
            }
        }
        float f16 = rectF.left - f;
        float fCenterY = rectF.centerY() - this.S;
        float f17 = rectF.left - f;
        float fCenterY2 = this.S + rectF.centerY();
        Paint paint7 = this.H;
        paint7.getClass();
        canvas.drawLine(f16, fCenterY, f17, fCenterY2, paint7);
        float f18 = rectF.right + f;
        float fCenterY3 = rectF.centerY() - this.S;
        float f19 = rectF.right + f;
        float fCenterY4 = rectF.centerY() + this.S;
        Paint paint8 = this.H;
        paint8.getClass();
        canvas.drawLine(f18, fCenterY3, f19, fCenterY4, paint8);
    }

    public final void c(Canvas canvas) {
        if (this.I != null) {
            Paint paint = this.G;
            float strokeWidth = paint != null ? paint.getStrokeWidth() : 0.0f;
            RectF rectFG = this.D.g();
            rectFG.inset(strokeWidth, strokeWidth);
            float fWidth = rectFG.width() / 3.0f;
            float fHeight = rectFG.height() / 3.0f;
            px0 px0Var = this.f0;
            int i = px0Var == null ? -1 : ay0.a[px0Var.ordinal()];
            if (i == 1 || i == 2 || i == 3) {
                float f = rectFG.left + fWidth;
                float f2 = rectFG.right - fWidth;
                float f3 = rectFG.top;
                float f4 = rectFG.bottom;
                Paint paint2 = this.I;
                paint2.getClass();
                canvas.drawLine(f, f3, f, f4, paint2);
                float f5 = rectFG.top;
                float f6 = rectFG.bottom;
                Paint paint3 = this.I;
                paint3.getClass();
                canvas.drawLine(f2, f5, f2, f6, paint3);
                float f7 = rectFG.top + fHeight;
                float f8 = rectFG.bottom - fHeight;
                float f9 = rectFG.left;
                float f10 = rectFG.right;
                Paint paint4 = this.I;
                paint4.getClass();
                canvas.drawLine(f9, f7, f10, f7, paint4);
                float f11 = rectFG.left;
                float f12 = rectFG.right;
                Paint paint5 = this.I;
                paint5.getClass();
                canvas.drawLine(f11, f8, f12, f8, paint5);
                return;
            }
            if (i != 4) {
                a66.m("Unrecognized crop shape");
                return;
            }
            float fWidth2 = (rectFG.width() / 2.0f) - strokeWidth;
            float fHeight2 = (rectFG.height() / 2.0f) - strokeWidth;
            float f13 = rectFG.left + fWidth;
            float f14 = rectFG.right - fWidth;
            float fSin = (float) (Math.sin(Math.acos((fWidth2 - fWidth) / fWidth2)) * ((double) fHeight2));
            float f15 = (rectFG.top + fHeight2) - fSin;
            float f16 = (rectFG.bottom - fHeight2) + fSin;
            Paint paint6 = this.I;
            paint6.getClass();
            canvas.drawLine(f13, f15, f13, f16, paint6);
            float f17 = (rectFG.top + fHeight2) - fSin;
            float f18 = (rectFG.bottom - fHeight2) + fSin;
            Paint paint7 = this.I;
            paint7.getClass();
            canvas.drawLine(f14, f17, f14, f18, paint7);
            float f19 = rectFG.top + fHeight;
            float f20 = rectFG.bottom - fHeight;
            float fCos = (float) (Math.cos(Math.asin((fHeight2 - fHeight) / fHeight2)) * ((double) fWidth2));
            float f21 = (rectFG.left + fWidth2) - fCos;
            float f22 = (rectFG.right - fWidth2) + fCos;
            Paint paint8 = this.I;
            paint8.getClass();
            canvas.drawLine(f21, f19, f22, f19, paint8);
            float f23 = (rectFG.left + fWidth2) - fCos;
            float f24 = (rectFG.right - fWidth2) + fCos;
            Paint paint9 = this.I;
            paint9.getClass();
            canvas.drawLine(f23, f20, f24, f20, paint9);
        }
    }

    public final void d(Canvas canvas, RectF rectF, float f, float f2) {
        float f3 = rectF.left - f;
        float f4 = rectF.top;
        float f5 = f4 + this.S;
        Paint paint = this.H;
        paint.getClass();
        canvas.drawLine(f3, f4 - f2, f3, f5, paint);
        float f6 = rectF.left;
        float f7 = rectF.top - f;
        float f8 = f6 + this.S;
        Paint paint2 = this.H;
        paint2.getClass();
        canvas.drawLine(f6 - f2, f7, f8, f7, paint2);
        float f9 = rectF.right + f;
        float f10 = rectF.top;
        float f11 = f10 + this.S;
        Paint paint3 = this.H;
        paint3.getClass();
        canvas.drawLine(f9, f10 - f2, f9, f11, paint3);
        float f12 = rectF.right;
        float f13 = rectF.top - f;
        float f14 = f12 - this.S;
        Paint paint4 = this.H;
        paint4.getClass();
        canvas.drawLine(f12 + f2, f13, f14, f13, paint4);
        float f15 = rectF.left - f;
        float f16 = rectF.bottom;
        float f17 = f16 - this.S;
        Paint paint5 = this.H;
        paint5.getClass();
        canvas.drawLine(f15, f16 + f2, f15, f17, paint5);
        float f18 = rectF.left;
        float f19 = rectF.bottom + f;
        float f20 = f18 + this.S;
        Paint paint6 = this.H;
        paint6.getClass();
        canvas.drawLine(f18 - f2, f19, f20, f19, paint6);
        float f21 = rectF.right + f;
        float f22 = rectF.bottom;
        float f23 = f22 - this.S;
        Paint paint7 = this.H;
        paint7.getClass();
        canvas.drawLine(f21, f22 + f2, f21, f23, paint7);
        float f24 = rectF.right;
        float f25 = rectF.bottom + f;
        float f26 = f24 - this.S;
        Paint paint8 = this.H;
        paint8.getClass();
        canvas.drawLine(f24 + f2, f25, f26, f25, paint8);
    }

    public final void e(RectF rectF) {
        float fWidth = rectF.width();
        cy0 cy0Var = this.D;
        if (fWidth < cy0Var.e()) {
            float fE = (cy0Var.e() - rectF.width()) / 2.0f;
            rectF.left -= fE;
            rectF.right += fE;
        }
        if (rectF.height() < cy0Var.d()) {
            float fD = (cy0Var.d() - rectF.height()) / 2.0f;
            rectF.top -= fD;
            rectF.bottom += fD;
        }
        if (rectF.width() > cy0Var.c()) {
            float fWidth2 = (rectF.width() - cy0Var.c()) / 2.0f;
            rectF.left += fWidth2;
            rectF.right -= fWidth2;
        }
        if (rectF.height() > cy0Var.b()) {
            float fHeight = (rectF.height() - cy0Var.b()) / 2.0f;
            rectF.top += fHeight;
            rectF.bottom -= fHeight;
        }
        a(rectF);
        RectF rectF2 = this.O;
        if (rectF2.width() > 0.0f && rectF2.height() > 0.0f) {
            float fMax = Math.max(rectF2.left, 0.0f);
            float fMax2 = Math.max(rectF2.top, 0.0f);
            float fMin = Math.min(rectF2.right, getWidth());
            float fMin2 = Math.min(rectF2.bottom, getHeight());
            if (rectF.left < fMax) {
                rectF.left = fMax;
            }
            if (rectF.top < fMax2) {
                rectF.top = fMax2;
            }
            if (rectF.right > fMin) {
                rectF.right = fMin;
            }
            if (rectF.bottom > fMin2) {
                rectF.bottom = fMin2;
            }
        }
        if (!this.a0 || Math.abs(rectF.width() - (rectF.height() * this.d0)) <= 0.1d) {
            return;
        }
        if (rectF.width() > rectF.height() * this.d0) {
            float fAbs = Math.abs((rectF.height() * this.d0) - rectF.width()) / 2.0f;
            rectF.left += fAbs;
            rectF.right -= fAbs;
        } else {
            float fAbs2 = Math.abs((rectF.width() / this.d0) - rectF.height()) / 2.0f;
            rectF.top += fAbs2;
            rectF.bottom -= fAbs2;
        }
    }

    public final void f() {
        Rect rect = c20.a;
        float[] fArr = this.N;
        float fMax = Math.max(c20.n(fArr), 0.0f);
        float fMax2 = Math.max(c20.p(fArr), 0.0f);
        float fMin = Math.min(c20.o(fArr), getWidth());
        float fMin2 = Math.min(c20.l(fArr), getHeight());
        if (fMin <= fMax || fMin2 <= fMax2) {
            return;
        }
        RectF rectF = new RectF();
        this.m0 = true;
        float f = this.T;
        float f2 = fMin - fMax;
        float f3 = f * f2;
        float f4 = fMin2 - fMax2;
        float f5 = f * f4;
        Rect rect2 = this.l0;
        int iWidth = rect2.width();
        cy0 cy0Var = this.D;
        if (iWidth > 0 && rect2.height() > 0) {
            float f6 = (rect2.left / cy0Var.k) + fMax;
            rectF.left = f6;
            rectF.top = (rect2.top / cy0Var.l) + fMax2;
            rectF.right = (rect2.width() / cy0Var.k) + f6;
            rectF.bottom = (rect2.height() / cy0Var.l) + rectF.top;
            rectF.left = Math.max(fMax, rectF.left);
            rectF.top = Math.max(fMax2, rectF.top);
            rectF.right = Math.min(fMin, rectF.right);
            rectF.bottom = Math.min(fMin2, rectF.bottom);
        } else if (!this.a0 || fMin <= fMax || fMin2 <= fMax2) {
            rectF.left = fMax + f3;
            rectF.top = fMax2 + f5;
            rectF.right = fMin - f3;
            rectF.bottom = fMin2 - f5;
        } else if (f2 / f4 > this.d0) {
            rectF.top = fMax2 + f5;
            rectF.bottom = fMin2 - f5;
            float width = getWidth() / 2.0f;
            this.d0 = this.b0 / this.c0;
            float fMax3 = Math.max(cy0Var.e(), rectF.height() * this.d0) / 2.0f;
            rectF.left = width - fMax3;
            rectF.right = width + fMax3;
        } else {
            rectF.left = fMax + f3;
            rectF.right = fMin - f3;
            float height = getHeight() / 2.0f;
            float fMax4 = Math.max(cy0Var.d(), rectF.width() / this.d0) / 2.0f;
            rectF.top = height - fMax4;
            rectF.bottom = height + fMax4;
        }
        e(rectF);
        cy0Var.getClass();
        cy0Var.a.set(rectF);
    }

    public final void g() {
        if (this.m0) {
            setCropWindowRect(c20.b);
            f();
            invalidate();
        }
    }

    public final int getAspectRatioX() {
        return this.b0;
    }

    public final int getAspectRatioY() {
        return this.c0;
    }

    public final nx0 getCornerShape() {
        return this.g0;
    }

    public final px0 getCropShape() {
        return this.f0;
    }

    public final RectF getCropWindowRect() {
        return this.D.g();
    }

    public final qx0 getGuidelines() {
        return this.e0;
    }

    public final Rect getInitialCropWindowRect() {
        return this.l0;
    }

    public final void h(int i, int i2, float[] fArr) {
        float[] fArr2 = this.N;
        if (fArr == null || !Arrays.equals(fArr2, fArr)) {
            if (fArr == null) {
                Arrays.fill(fArr2, 0.0f);
            } else {
                System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
            }
            this.P = i;
            this.Q = i2;
            RectF rectFG = this.D.g();
            if (rectFG.width() == 0.0f || rectFG.height() == 0.0f) {
                f();
            }
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        int i2;
        Canvas canvas2;
        Paint paint;
        canvas.getClass();
        super.onDraw(canvas);
        cy0 cy0Var = this.D;
        RectF rectFG = cy0Var.g();
        Rect rect = c20.a;
        float[] fArr = this.N;
        float fMax = Math.max(c20.n(fArr), 0.0f);
        float fMax2 = Math.max(c20.p(fArr), 0.0f);
        float fMin = Math.min(c20.o(fArr), getWidth());
        float fMin2 = Math.min(c20.l(fArr), getHeight());
        px0 px0Var = this.f0;
        int i3 = px0Var == null ? -1 : ay0.a[px0Var.ordinal()];
        Path path = this.M;
        if (i3 == 1 || i3 == 2 || i3 == 3) {
            i = 3;
            i2 = 4;
            if (fArr[0] == fArr[6] || fArr[1] == fArr[7]) {
                float f = rectFG.top;
                Paint paint2 = this.J;
                paint2.getClass();
                canvas2 = canvas;
                canvas2.drawRect(fMax, fMax2, fMin, f, paint2);
                float f2 = rectFG.bottom;
                Paint paint3 = this.J;
                paint3.getClass();
                canvas2.drawRect(fMax, f2, fMin, fMin2, paint3);
                float f3 = rectFG.top;
                float f4 = rectFG.left;
                float f5 = rectFG.bottom;
                Paint paint4 = this.J;
                paint4.getClass();
                canvas2.drawRect(fMax, f3, f4, f5, paint4);
                float f6 = rectFG.right;
                float f7 = rectFG.top;
                float f8 = rectFG.bottom;
                Paint paint5 = this.J;
                paint5.getClass();
                canvas2.drawRect(f6, f7, fMin, f8, paint5);
            } else {
                path.reset();
                path.moveTo(fArr[0], fArr[1]);
                path.lineTo(fArr[2], fArr[3]);
                path.lineTo(fArr[4], fArr[5]);
                path.lineTo(fArr[6], fArr[7]);
                path.close();
                canvas.save();
                if (Build.VERSION.SDK_INT >= 26) {
                    yx.z(canvas, path);
                } else {
                    canvas.clipPath(path, Region.Op.INTERSECT);
                }
                Paint paint6 = this.J;
                paint6.getClass();
                canvas2 = canvas;
                canvas2.drawRect(fMax, fMax2, fMin, fMin2, paint6);
                canvas2.restore();
            }
        } else {
            if (i3 != 4) {
                a66.m("Unrecognized crop shape");
                return;
            }
            path.reset();
            float f9 = rectFG.left;
            float f10 = rectFG.top;
            i2 = 4;
            float f11 = rectFG.right;
            float f12 = rectFG.bottom;
            i = 3;
            RectF rectF = this.F;
            rectF.set(f9, f10, f11, f12);
            path.addOval(rectF, Path.Direction.CW);
            canvas.save();
            if (Build.VERSION.SDK_INT >= 26) {
                yx.z(canvas, path);
            } else {
                canvas.clipPath(path, Region.Op.XOR);
            }
            Paint paint7 = this.J;
            paint7.getClass();
            canvas.drawRect(fMax, fMax2, fMin, fMin2, paint7);
            canvas.restore();
            canvas2 = canvas;
        }
        RectF rectF2 = cy0Var.a;
        if (rectF2.width() >= 100.0f && rectF2.height() >= 100.0f) {
            qx0 qx0Var = this.e0;
            if (qx0Var == qx0.y) {
                c(canvas);
            } else if (qx0Var == qx0.x && this.W != null) {
                c(canvas);
            }
        }
        mx0 mx0Var = this.z;
        this.H = v05.Q(mx0Var != null ? mx0Var.V : 0.0f, mx0Var != null ? mx0Var.Y : -1);
        if (this.h0) {
            RectF rectFG2 = cy0Var.g();
            float f13 = (rectFG2.left + rectFG2.right) / 2.0f;
            float f14 = rectFG2.top - 50.0f;
            Paint paint8 = this.K;
            if (paint8 != null) {
                paint8.setTextSize(this.j0);
                paint8.setColor(this.k0);
            }
            String str = this.i0;
            Paint paint9 = this.K;
            paint9.getClass();
            canvas2.drawText(str, f13, f14, paint9);
            canvas2.save();
        }
        Paint paint10 = this.G;
        if (paint10 != null) {
            float strokeWidth = paint10.getStrokeWidth();
            RectF rectFG3 = cy0Var.g();
            float f15 = strokeWidth / 2.0f;
            rectFG3.inset(f15, f15);
            px0 px0Var2 = this.f0;
            int i4 = px0Var2 == null ? -1 : ay0.a[px0Var2.ordinal()];
            if (i4 == 1 || i4 == 2 || i4 == i) {
                Paint paint11 = this.G;
                paint11.getClass();
                canvas2.drawRect(rectFG3, paint11);
            } else if (i4 != i2) {
                a66.m("Unrecognized crop shape");
                return;
            } else {
                Paint paint12 = this.G;
                paint12.getClass();
                canvas2.drawOval(rectFG3, paint12);
            }
        }
        if (this.H != null) {
            Paint paint13 = this.G;
            float strokeWidth2 = paint13 != null ? paint13.getStrokeWidth() : 0.0f;
            Paint paint14 = this.H;
            paint14.getClass();
            float strokeWidth3 = paint14.getStrokeWidth();
            float f16 = (strokeWidth3 - strokeWidth2) / 2.0f;
            float f17 = strokeWidth3 / 2.0f;
            float f18 = f17 + f16;
            px0 px0Var3 = this.f0;
            int i5 = px0Var3 == null ? -1 : ay0.a[px0Var3.ordinal()];
            if (i5 == 1 || i5 == 2 || i5 == 3) {
                f17 += this.R;
            } else if (i5 != 4) {
                a66.m("Unrecognized crop shape");
                return;
            }
            RectF rectFG4 = cy0Var.g();
            rectFG4.inset(f17, f17);
            b(canvas2, rectFG4, f16, f18);
            if (this.g0 == nx0.y) {
                Integer num = this.y;
                if (num != null) {
                    int iIntValue = num.intValue();
                    paint = new Paint();
                    paint.setColor(iIntValue);
                    paint.setStyle(Paint.Style.FILL);
                    paint.setAntiAlias(true);
                } else {
                    paint = null;
                }
                this.H = paint;
                b(canvas2, rectFG4, f16, f18);
            }
        }
        if (Build.VERSION.SDK_INT >= 29) {
            RectF rectFG5 = cy0Var.g();
            List listJ = e20.j(this);
            listJ.getClass();
            Rect rect2 = (Rect) (listJ.size() > 0 ? listJ.get(0) : new Rect());
            List listJ2 = e20.j(this);
            listJ2.getClass();
            Rect rect3 = (Rect) (1 < listJ2.size() ? listJ2.get(1) : new Rect());
            List listJ3 = e20.j(this);
            listJ3.getClass();
            Rect rect4 = (Rect) (2 < listJ3.size() ? listJ3.get(2) : new Rect());
            float f19 = rectFG5.left;
            float f20 = this.U;
            int i6 = (int) (f19 - f20);
            rect2.left = i6;
            int i7 = (int) (rectFG5.right + f20);
            rect2.right = i7;
            float f21 = rectFG5.top;
            int i8 = (int) (f21 - f20);
            rect2.top = i8;
            float f22 = this.n0;
            float f23 = 0.3f * f22;
            rect2.bottom = (int) (i8 + f23);
            rect3.left = i6;
            rect3.right = i7;
            float f24 = rectFG5.bottom;
            int i9 = (int) (((f21 + f24) / 2.0f) - (0.2f * f22));
            rect3.top = i9;
            rect3.bottom = (int) ((f22 * 0.4f) + i9);
            rect4.left = rect2.left;
            rect4.right = rect2.right;
            int i10 = (int) (f24 + f20);
            rect4.bottom = i10;
            rect4.top = (int) (i10 - f23);
            e20.n(this, hl0.T(new Rect[]{rect2, rect3, rect4}));
        }
    }

    /* JADX WARN: Code duplicated, block: B:122:0x0381 */
    /* JADX WARN: Code duplicated, block: B:125:0x0393 */
    /* JADX WARN: Code duplicated, block: B:135:0x03c3 */
    /* JADX WARN: Code duplicated, block: B:138:0x03d5 */
    /* JADX WARN: Code duplicated, block: B:169:0x0461 */
    /* JADX WARN: Code duplicated, block: B:208:0x04f1 */
    /* JADX WARN: Code duplicated, block: B:38:0x00ae */
    /* JADX WARN: Code duplicated, block: B:47:0x00d1 */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x002b, code lost:
    
        if (r2 != 3) goto L14;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean onTouchEvent(android.view.MotionEvent r24) {
        /*
            Method dump skipped, instruction units count: 1332
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.canhub.cropper.CropOverlayView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void setAspectRatioX(int i) {
        if (i <= 0) {
            p70.s("Cannot set aspect ratio value to a number less than or equal to 0.");
            return;
        }
        if (this.b0 != i) {
            this.b0 = i;
            this.d0 = i / this.c0;
            if (this.m0) {
                f();
                invalidate();
            }
        }
    }

    public final void setAspectRatioY(int i) {
        if (i <= 0) {
            p70.s("Cannot set aspect ratio value to a number less than or equal to 0.");
            return;
        }
        if (this.c0 != i) {
            this.c0 = i;
            this.d0 = this.b0 / i;
            if (this.m0) {
                f();
                invalidate();
            }
        }
    }

    public final void setCropCornerRadius(float f) {
        this.x = f;
    }

    public final void setCropCornerShape(nx0 nx0Var) {
        nx0Var.getClass();
        if (this.g0 != nx0Var) {
            this.g0 = nx0Var;
            invalidate();
        }
    }

    public final void setCropLabelText(String str) {
        if (str != null) {
            this.i0 = str;
        }
    }

    public final void setCropLabelTextColor(int i) {
        this.k0 = i;
        invalidate();
    }

    public final void setCropLabelTextSize(float f) {
        this.j0 = f;
        invalidate();
    }

    public final void setCropShape(px0 px0Var) {
        px0Var.getClass();
        if (this.f0 != px0Var) {
            this.f0 = px0Var;
            invalidate();
        }
    }

    public final void setCropWindowChangeListener(yx0 yx0Var) {
        this.E = yx0Var;
    }

    public final void setCropWindowRect(RectF rectF) {
        rectF.getClass();
        cy0 cy0Var = this.D;
        cy0Var.getClass();
        cy0Var.a.set(rectF);
    }

    public final void setCropperTextLabelVisibility(boolean z) {
        this.h0 = z;
        invalidate();
    }

    public final void setFixedAspectRatio(boolean z) {
        if (this.a0 != z) {
            this.a0 = z;
            if (this.m0) {
                f();
                invalidate();
            }
        }
    }

    public final void setGuidelines(qx0 qx0Var) {
        qx0Var.getClass();
        if (this.e0 != qx0Var) {
            this.e0 = qx0Var;
            if (this.m0) {
                invalidate();
            }
        }
    }

    public final void setInitialAttributeValues(mx0 mx0Var) {
        yx0 yx0Var;
        mx0Var.getClass();
        float f = mx0Var.H0;
        int i = mx0Var.I0;
        int i2 = mx0Var.i0;
        int i3 = mx0Var.h0;
        int i4 = mx0Var.g0;
        int i5 = mx0Var.f0;
        boolean zD = t73.d(this.z, mx0Var);
        mx0 mx0Var2 = this.z;
        boolean z = (mx0Var2 != null && mx0Var.Q == mx0Var2.Q && mx0Var.R == mx0Var2.R && mx0Var.S == mx0Var2.S) ? false : true;
        this.z = mx0Var;
        float f2 = i5;
        cy0 cy0Var = this.D;
        cy0Var.g = f2;
        float f3 = i4;
        cy0Var.h = f3;
        float f4 = i3;
        cy0Var.i = f4;
        float f5 = i2;
        cy0Var.j = f5;
        if (zD) {
            return;
        }
        cy0Var.c = mx0Var.d0;
        cy0Var.d = mx0Var.e0;
        cy0Var.g = f2;
        cy0Var.h = f3;
        cy0Var.i = f4;
        cy0Var.j = f5;
        this.k0 = i;
        this.j0 = f;
        String str = mx0Var.J0;
        if (str == null) {
            str = "";
        }
        this.i0 = str;
        this.h0 = mx0Var.H;
        this.x = mx0Var.B;
        this.g0 = mx0Var.A;
        this.f0 = mx0Var.z;
        this.V = mx0Var.C;
        setEnabled(mx0Var.N);
        this.e0 = mx0Var.E;
        this.a0 = mx0Var.Q;
        setAspectRatioX(mx0Var.R);
        setAspectRatioY(mx0Var.S);
        boolean z2 = mx0Var.L;
        this.B = z2;
        if (z2 && this.A == null) {
            this.A = new ScaleGestureDetector(getContext(), new zx0(this));
        }
        this.C = mx0Var.M;
        this.U = mx0Var.D;
        this.T = mx0Var.P;
        this.G = v05.Q(mx0Var.T, mx0Var.U);
        this.R = mx0Var.W;
        this.S = mx0Var.X;
        this.y = Integer.valueOf(mx0Var.Z);
        this.H = v05.Q(mx0Var.V, mx0Var.Y);
        this.I = v05.Q(mx0Var.a0, mx0Var.b0);
        int i6 = mx0Var.c0;
        Paint paint = new Paint();
        paint.setColor(i6);
        this.J = paint;
        Paint paint2 = new Paint();
        paint2.setStrokeWidth(1.0f);
        paint2.setTextSize(f);
        paint2.setStyle(Paint.Style.FILL);
        paint2.setTextAlign(Paint.Align.CENTER);
        paint2.setColor(i);
        this.K = paint2;
        if (z) {
            f();
        }
        invalidate();
        if (!z || (yx0Var = this.E) == null) {
            return;
        }
        ((CropImageView) yx0Var).d(false, true);
    }

    public final void setInitialCropWindowRect(Rect rect) {
        if (rect == null) {
            rect = c20.a;
        }
        this.l0.set(rect);
        if (this.m0) {
            f();
            invalidate();
            yx0 yx0Var = this.E;
            if (yx0Var != null) {
                ((CropImageView) yx0Var).d(false, true);
            }
        }
    }

    public final void setSnapRadius(float f) {
        this.V = f;
    }

    public /* synthetic */ CropOverlayView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CropOverlayView(Context context) {
        this(context, null, 2, null);
        context.getClass();
    }
}
