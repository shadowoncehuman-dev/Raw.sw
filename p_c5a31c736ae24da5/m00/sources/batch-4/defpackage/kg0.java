package defpackage;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import com.google.android.material.chip.Chip;
import java.lang.ref.WeakReference;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class kg0 extends m34 implements Drawable.Callback, v87 {
    public static final int[] m1 = {R.attr.state_enabled};
    public static final ShapeDrawable n1 = new ShapeDrawable(new OvalShape());
    public ColorStateList A0;
    public og4 B0;
    public og4 C0;
    public float D0;
    public float E0;
    public float F0;
    public float G0;
    public float H0;
    public float I0;
    public float J0;
    public float K0;
    public final Context L0;
    public final Paint M0;
    public final Paint.FontMetrics N0;
    public final RectF O0;
    public final PointF P0;
    public final Path Q0;
    public final w87 R0;
    public int S0;
    public int T0;
    public int U0;
    public int V0;
    public int W0;
    public int X0;
    public boolean Y0;
    public int Z0;
    public int a1;
    public ColorFilter b1;
    public PorterDuffColorFilter c1;
    public ColorStateList d1;
    public ColorStateList e0;
    public PorterDuff.Mode e1;
    public ColorStateList f0;
    public int[] f1;
    public float g0;
    public ColorStateList g1;
    public float h0;
    public WeakReference h1;
    public ColorStateList i0;
    public TextUtils.TruncateAt i1;
    public float j0;
    public boolean j1;
    public ColorStateList k0;
    public int k1;
    public CharSequence l0;
    public boolean l1;
    public boolean m0;
    public Drawable n0;
    public ColorStateList o0;
    public float p0;
    public boolean q0;
    public boolean r0;
    public Drawable s0;
    public RippleDrawable t0;
    public ColorStateList u0;
    public float v0;
    public SpannableStringBuilder w0;
    public boolean x0;
    public boolean y0;
    public Drawable z0;

    public kg0(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i, com.testranker.android.R.style.Widget_MaterialComponents_Chip_Action);
        this.h0 = -1.0f;
        this.M0 = new Paint(1);
        this.N0 = new Paint.FontMetrics();
        this.O0 = new RectF();
        this.P0 = new PointF();
        this.Q0 = new Path();
        this.a1 = 255;
        this.e1 = PorterDuff.Mode.SRC_IN;
        this.h1 = new WeakReference(null);
        m(context);
        this.L0 = context;
        w87 w87Var = new w87(this);
        this.R0 = w87Var;
        this.l0 = "";
        w87Var.a.density = context.getResources().getDisplayMetrics().density;
        int[] iArr = m1;
        setState(iArr);
        U(iArr);
        this.j1 = true;
        n1.setTint(-1);
    }

    public static boolean B(ColorStateList colorStateList) {
        return colorStateList != null && colorStateList.isStateful();
    }

    public static boolean C(Drawable drawable) {
        return drawable != null && drawable.isStateful();
    }

    public static void d0(Drawable drawable) {
        if (drawable != null) {
            drawable.setCallback(null);
        }
    }

    public final float A() {
        if (!this.l1) {
            return this.h0;
        }
        float[] fArr = this.Z;
        return fArr != null ? fArr[3] : this.y.a.c().e.a(g());
    }

    public final void D() {
        jg0 jg0Var = (jg0) this.h1.get();
        if (jg0Var != null) {
            Chip chip = (Chip) jg0Var;
            chip.c(chip.M);
            chip.requestLayout();
            chip.invalidateOutline();
        }
    }

    /* JADX WARN: Code duplicated, block: B:54:0x00a0 */
    public final boolean E(int[] iArr, int[] iArr2) {
        int colorForState;
        boolean z;
        boolean z2;
        ColorStateList colorStateList;
        boolean zOnStateChange = super.onStateChange(iArr);
        ColorStateList colorStateList2 = this.e0;
        int iC = c(colorStateList2 != null ? colorStateList2.getColorForState(iArr, this.S0) : 0);
        boolean state = true;
        if (this.S0 != iC) {
            this.S0 = iC;
            zOnStateChange = true;
        }
        ColorStateList colorStateList3 = this.f0;
        int iC2 = c(colorStateList3 != null ? colorStateList3.getColorForState(iArr, this.T0) : 0);
        if (this.T0 != iC2) {
            this.T0 = iC2;
            zOnStateChange = true;
        }
        int iC3 = dm0.c(iC2, iC);
        if ((this.U0 != iC3) | (this.y.c == null)) {
            this.U0 = iC3;
            q(ColorStateList.valueOf(iC3));
            zOnStateChange = true;
        }
        ColorStateList colorStateList4 = this.i0;
        int colorForState2 = colorStateList4 != null ? colorStateList4.getColorForState(iArr, this.V0) : 0;
        if (this.V0 != colorForState2) {
            this.V0 = colorForState2;
            zOnStateChange = true;
        }
        if (this.g1 != null) {
            int[] iArr3 = x56.a;
            boolean z3 = false;
            boolean z4 = false;
            for (int i : iArr) {
                if (i == 16842910) {
                    z3 = true;
                } else if (i == 16842908 || i == 16842919 || i == 16843623) {
                    z4 = true;
                }
            }
            if (z3 && z4) {
                colorForState = this.g1.getColorForState(iArr, this.W0);
            } else {
                colorForState = 0;
            }
        } else {
            colorForState = 0;
        }
        if (this.W0 != colorForState) {
            this.W0 = colorForState;
        }
        o87 o87Var = this.R0.g;
        int colorForState3 = (o87Var == null || (colorStateList = o87Var.k) == null) ? 0 : colorStateList.getColorForState(iArr, this.X0);
        if (this.X0 != colorForState3) {
            this.X0 = colorForState3;
            zOnStateChange = true;
        }
        int[] state2 = getState();
        if (state2 == null) {
            z = false;
            break;
        }
        int length = state2.length;
        int i2 = 0;
        while (true) {
            if (i2 < length) {
                if (state2[i2] == 16842912) {
                    if (this.x0) {
                        z = true;
                        break;
                    }
                } else {
                    i2++;
                }
            }
            z = false;
            break;
        }
        if (this.Y0 == z || this.z0 == null) {
            z2 = false;
        } else {
            float fY = y();
            this.Y0 = z;
            if (fY != y()) {
                zOnStateChange = true;
                z2 = true;
            } else {
                z2 = false;
                zOnStateChange = true;
            }
        }
        ColorStateList colorStateList5 = this.d1;
        int colorForState4 = colorStateList5 != null ? colorStateList5.getColorForState(iArr, this.Z0) : 0;
        if (this.Z0 != colorForState4) {
            this.Z0 = colorForState4;
            ColorStateList colorStateList6 = this.d1;
            PorterDuff.Mode mode = this.e1;
            this.c1 = (colorStateList6 == null || mode == null) ? null : new PorterDuffColorFilter(colorStateList6.getColorForState(getState(), 0), mode);
        } else {
            state = zOnStateChange;
        }
        if (C(this.n0)) {
            state |= this.n0.setState(iArr);
        }
        if (C(this.z0)) {
            state |= this.z0.setState(iArr);
        }
        if (C(this.s0)) {
            int[] iArr4 = new int[iArr.length + iArr2.length];
            System.arraycopy(iArr, 0, iArr4, 0, iArr.length);
            System.arraycopy(iArr2, 0, iArr4, iArr.length, iArr2.length);
            state |= this.s0.setState(iArr4);
        }
        if (C(this.t0)) {
            state |= this.t0.setState(iArr2);
        }
        if (state) {
            invalidateSelf();
        }
        if (z2) {
            D();
        }
        return state;
    }

    public final void F(boolean z) {
        if (this.x0 != z) {
            this.x0 = z;
            float fY = y();
            if (!z && this.Y0) {
                this.Y0 = false;
            }
            float fY2 = y();
            invalidateSelf();
            if (fY != fY2) {
                D();
            }
        }
    }

    public final void G(Drawable drawable) {
        if (this.z0 != drawable) {
            float fY = y();
            this.z0 = drawable;
            float fY2 = y();
            d0(this.z0);
            w(this.z0);
            invalidateSelf();
            if (fY != fY2) {
                D();
            }
        }
    }

    public final void H(ColorStateList colorStateList) {
        Drawable drawable;
        if (this.A0 != colorStateList) {
            this.A0 = colorStateList;
            if (this.y0 && (drawable = this.z0) != null && this.x0) {
                drawable.setTintList(colorStateList);
            }
            onStateChange(getState());
        }
    }

    public final void I(boolean z) {
        if (this.y0 != z) {
            boolean zA0 = a0();
            this.y0 = z;
            boolean zA1 = a0();
            if (zA0 != zA1) {
                Drawable drawable = this.z0;
                if (zA1) {
                    w(drawable);
                } else {
                    d0(drawable);
                }
                invalidateSelf();
                D();
            }
        }
    }

    public final void J(float f) {
        if (this.h0 != f) {
            this.h0 = f;
            setShapeAppearanceModel(i().a(f));
        }
    }

    public final void K(Drawable drawable) {
        Drawable drawable2 = this.n0;
        if (drawable2 == null) {
            drawable2 = null;
        }
        if (drawable2 != drawable) {
            float fY = y();
            this.n0 = drawable != null ? drawable.mutate() : null;
            float fY2 = y();
            d0(drawable2);
            if (b0()) {
                w(this.n0);
            }
            invalidateSelf();
            if (fY != fY2) {
                D();
            }
        }
    }

    public final void L(float f) {
        if (this.p0 != f) {
            float fY = y();
            this.p0 = f;
            float fY2 = y();
            invalidateSelf();
            if (fY != fY2) {
                D();
            }
        }
    }

    public final void M(ColorStateList colorStateList) {
        this.q0 = true;
        if (this.o0 != colorStateList) {
            this.o0 = colorStateList;
            if (b0()) {
                this.n0.setTintList(colorStateList);
            }
            onStateChange(getState());
        }
    }

    public final void N(boolean z) {
        if (this.m0 != z) {
            boolean zB0 = b0();
            this.m0 = z;
            boolean zB1 = b0();
            if (zB0 != zB1) {
                Drawable drawable = this.n0;
                if (zB1) {
                    w(drawable);
                } else {
                    d0(drawable);
                }
                invalidateSelf();
                D();
            }
        }
    }

    public final void O(ColorStateList colorStateList) {
        if (this.i0 != colorStateList) {
            this.i0 = colorStateList;
            if (this.l1) {
                k34 k34Var = this.y;
                if (k34Var.d != colorStateList) {
                    k34Var.d = colorStateList;
                    onStateChange(getState());
                }
            }
            onStateChange(getState());
        }
    }

    public final void P(float f) {
        if (this.j0 != f) {
            this.j0 = f;
            this.M0.setStrokeWidth(f);
            if (this.l1) {
                this.y.j = f;
                invalidateSelf();
            }
            invalidateSelf();
        }
    }

    public final void Q(Drawable drawable) {
        Drawable drawable2 = this.s0;
        if (drawable2 == null) {
            drawable2 = null;
        }
        if (drawable2 != drawable) {
            float fZ = z();
            this.s0 = drawable != null ? drawable.mutate() : null;
            this.t0 = new RippleDrawable(x56.b(this.k0), this.s0, n1);
            float fZ2 = z();
            d0(drawable2);
            if (c0()) {
                w(this.s0);
            }
            invalidateSelf();
            if (fZ != fZ2) {
                D();
            }
        }
    }

    public final void R(float f) {
        if (this.J0 != f) {
            this.J0 = f;
            invalidateSelf();
            if (c0()) {
                D();
            }
        }
    }

    public final void S(float f) {
        if (this.v0 != f) {
            this.v0 = f;
            invalidateSelf();
            if (c0()) {
                D();
            }
        }
    }

    public final void T(float f) {
        if (this.I0 != f) {
            this.I0 = f;
            invalidateSelf();
            if (c0()) {
                D();
            }
        }
    }

    public final boolean U(int[] iArr) {
        if (Arrays.equals(this.f1, iArr)) {
            return false;
        }
        this.f1 = iArr;
        if (c0()) {
            return E(getState(), iArr);
        }
        return false;
    }

    public final void V(ColorStateList colorStateList) {
        if (this.u0 != colorStateList) {
            this.u0 = colorStateList;
            if (c0()) {
                this.s0.setTintList(colorStateList);
            }
            onStateChange(getState());
        }
    }

    public final void W(boolean z) {
        if (this.r0 != z) {
            boolean zC0 = c0();
            this.r0 = z;
            boolean zC1 = c0();
            if (zC0 != zC1) {
                Drawable drawable = this.s0;
                if (zC1) {
                    w(drawable);
                } else {
                    d0(drawable);
                }
                invalidateSelf();
                D();
            }
        }
    }

    public final void X(float f) {
        if (this.F0 != f) {
            float fY = y();
            this.F0 = f;
            float fY2 = y();
            invalidateSelf();
            if (fY != fY2) {
                D();
            }
        }
    }

    public final void Y(float f) {
        if (this.E0 != f) {
            float fY = y();
            this.E0 = f;
            float fY2 = y();
            invalidateSelf();
            if (fY != fY2) {
                D();
            }
        }
    }

    public final void Z(ColorStateList colorStateList) {
        if (this.k0 != colorStateList) {
            this.k0 = colorStateList;
            this.g1 = null;
            onStateChange(getState());
        }
    }

    @Override // defpackage.v87
    public final void a() {
        D();
        invalidateSelf();
    }

    public final boolean a0() {
        return this.y0 && this.z0 != null && this.Y0;
    }

    public final boolean b0() {
        return this.m0 && this.n0 != null;
    }

    public final boolean c0() {
        return this.r0 && this.s0 != null;
    }

    @Override // defpackage.m34, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        int i;
        Canvas canvas2;
        int iSaveLayerAlpha;
        float f;
        int i2;
        Rect bounds = getBounds();
        if (bounds.isEmpty() || (i = this.a1) == 0) {
            return;
        }
        if (i < 255) {
            canvas2 = canvas;
            iSaveLayerAlpha = canvas2.saveLayerAlpha(bounds.left, bounds.top, bounds.right, bounds.bottom, i);
        } else {
            canvas2 = canvas;
            iSaveLayerAlpha = 0;
        }
        boolean z = this.l1;
        Paint paint = this.M0;
        RectF rectF = this.O0;
        if (!z) {
            paint.setColor(this.S0);
            paint.setStyle(Paint.Style.FILL);
            rectF.set(bounds);
            canvas2.drawRoundRect(rectF, A(), A(), paint);
        }
        if (!this.l1) {
            paint.setColor(this.T0);
            paint.setStyle(Paint.Style.FILL);
            ColorFilter colorFilter = this.b1;
            if (colorFilter == null) {
                colorFilter = this.c1;
            }
            paint.setColorFilter(colorFilter);
            rectF.set(bounds);
            canvas2.drawRoundRect(rectF, A(), A(), paint);
        }
        if (this.l1) {
            super.draw(canvas);
        }
        if (this.j0 > 0.0f && !this.l1) {
            paint.setColor(this.V0);
            paint.setStyle(Paint.Style.STROKE);
            if (!this.l1) {
                ColorFilter colorFilter2 = this.b1;
                if (colorFilter2 == null) {
                    colorFilter2 = this.c1;
                }
                paint.setColorFilter(colorFilter2);
            }
            float f2 = bounds.left;
            float f3 = this.j0 / 2.0f;
            rectF.set(f2 + f3, bounds.top + f3, bounds.right - f3, bounds.bottom - f3);
            float f4 = this.h0 - (this.j0 / 2.0f);
            canvas2.drawRoundRect(rectF, f4, f4, paint);
        }
        paint.setColor(this.W0);
        paint.setStyle(Paint.Style.FILL);
        rectF.set(bounds);
        if (this.l1) {
            RectF rectF2 = new RectF(bounds);
            am6 am6VarC = this.y.a.c();
            float[] fArr = this.Z;
            float f5 = this.y.i;
            no2 no2Var = this.O;
            q94 q94Var = this.P;
            Path path = this.Q0;
            q94Var.b(am6VarC, fArr, f5, rectF2, no2Var, path);
            e(canvas2, paint, path, this.y.a.c(), this.Z, g());
        } else {
            canvas2.drawRoundRect(rectF, A(), A(), paint);
        }
        if (b0()) {
            x(bounds, rectF);
            float f6 = rectF.left;
            float f7 = rectF.top;
            canvas2.translate(f6, f7);
            this.n0.setBounds(0, 0, (int) rectF.width(), (int) rectF.height());
            this.n0.draw(canvas2);
            canvas2.translate(-f6, -f7);
        }
        if (a0()) {
            x(bounds, rectF);
            float f8 = rectF.left;
            float f9 = rectF.top;
            canvas2.translate(f8, f9);
            this.z0.setBounds(0, 0, (int) rectF.width(), (int) rectF.height());
            this.z0.draw(canvas2);
            canvas2.translate(-f8, -f9);
        }
        if (this.j1 && this.l0 != null) {
            PointF pointF = this.P0;
            pointF.set(0.0f, 0.0f);
            Paint.Align align = Paint.Align.LEFT;
            CharSequence charSequence = this.l0;
            w87 w87Var = this.R0;
            if (charSequence != null) {
                float fY = y() + this.D0 + this.G0;
                if (getLayoutDirection() == 0) {
                    pointF.x = bounds.left + fY;
                } else {
                    pointF.x = bounds.right - fY;
                    align = Paint.Align.RIGHT;
                }
                float fCenterY = bounds.centerY();
                TextPaint textPaint = w87Var.a;
                Paint.FontMetrics fontMetrics = this.N0;
                textPaint.getFontMetrics(fontMetrics);
                pointF.y = fCenterY - ((fontMetrics.descent + fontMetrics.ascent) / 2.0f);
            }
            rectF.setEmpty();
            if (this.l0 != null) {
                float fY2 = y() + this.D0 + this.G0;
                float fZ = z() + this.K0 + this.H0;
                int layoutDirection = getLayoutDirection();
                int i3 = bounds.left;
                if (layoutDirection == 0) {
                    rectF.left = i3 + fY2;
                    rectF.right = bounds.right - fZ;
                } else {
                    rectF.left = i3 + fZ;
                    rectF.right = bounds.right - fY2;
                }
                rectF.top = bounds.top;
                rectF.bottom = bounds.bottom;
            }
            o87 o87Var = w87Var.g;
            TextPaint textPaint2 = w87Var.a;
            if (o87Var != null) {
                textPaint2.drawableState = getState();
                w87Var.g.d(this.L0, textPaint2, w87Var.b);
            }
            textPaint2.setTextAlign(align);
            String string = this.l0.toString();
            if (w87Var.e) {
                w87Var.a(string);
                f = w87Var.c;
            } else {
                f = w87Var.c;
            }
            boolean z2 = Math.round(f) > Math.round(rectF.width());
            if (z2) {
                int iSave = canvas2.save();
                canvas2.clipRect(rectF);
                i2 = iSave;
            } else {
                i2 = 0;
            }
            CharSequence charSequenceEllipsize = this.l0;
            if (z2 && this.i1 != null) {
                charSequenceEllipsize = TextUtils.ellipsize(charSequenceEllipsize, textPaint2, rectF.width(), this.i1);
            }
            canvas.drawText(charSequenceEllipsize, 0, charSequenceEllipsize.length(), pointF.x, pointF.y, textPaint2);
            canvas2 = canvas;
            if (z2) {
                canvas2.restoreToCount(i2);
            }
        }
        if (c0()) {
            rectF.setEmpty();
            if (c0()) {
                float f10 = this.K0 + this.J0;
                if (getLayoutDirection() == 0) {
                    float f11 = bounds.right - f10;
                    rectF.right = f11;
                    rectF.left = f11 - this.v0;
                } else {
                    float f12 = bounds.left + f10;
                    rectF.left = f12;
                    rectF.right = f12 + this.v0;
                }
                float fExactCenterY = bounds.exactCenterY();
                float f13 = this.v0;
                float f14 = fExactCenterY - (f13 / 2.0f);
                rectF.top = f14;
                rectF.bottom = f14 + f13;
            }
            float f15 = rectF.left;
            float f16 = rectF.top;
            canvas2.translate(f15, f16);
            this.s0.setBounds(0, 0, (int) rectF.width(), (int) rectF.height());
            this.t0.setBounds(this.s0.getBounds());
            this.t0.jumpToCurrentState();
            this.t0.draw(canvas2);
            canvas2.translate(-f15, -f16);
        }
        if (this.a1 < 255) {
            canvas2.restoreToCount(iSaveLayerAlpha);
        }
    }

    @Override // defpackage.m34, android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.a1;
    }

    @Override // android.graphics.drawable.Drawable
    public final ColorFilter getColorFilter() {
        return this.b1;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return (int) this.g0;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        float fY = y() + this.D0 + this.G0;
        String string = this.l0.toString();
        w87 w87Var = this.R0;
        if (w87Var.e) {
            w87Var.a(string);
        }
        return Math.min(Math.round(z() + w87Var.c + fY + this.H0 + this.K0), this.k1);
    }

    @Override // defpackage.m34, android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // defpackage.m34, android.graphics.drawable.Drawable
    public final void getOutline(Outline outline) {
        Outline outline2;
        if (this.l1) {
            super.getOutline(outline);
            return;
        }
        Rect bounds = getBounds();
        if (bounds.isEmpty()) {
            outline2 = outline;
            outline2.setRoundRect(0, 0, getIntrinsicWidth(), (int) this.g0, this.h0);
        } else {
            outline.setRoundRect(bounds, this.h0);
            outline2 = outline;
        }
        outline2.setAlpha(this.a1 / 255.0f);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // defpackage.m34, android.graphics.drawable.Drawable
    public final boolean isStateful() {
        ColorStateList colorStateList;
        if (B(this.e0) || B(this.f0) || B(this.i0)) {
            return true;
        }
        o87 o87Var = this.R0.g;
        if (o87Var == null || (colorStateList = o87Var.k) == null || !colorStateList.isStateful()) {
            return (this.y0 && this.z0 != null && this.x0) || C(this.n0) || C(this.z0) || B(this.d1);
        }
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLayoutDirectionChanged(int i) {
        boolean zOnLayoutDirectionChanged = super.onLayoutDirectionChanged(i);
        if (b0()) {
            zOnLayoutDirectionChanged |= this.n0.setLayoutDirection(i);
        }
        if (a0()) {
            zOnLayoutDirectionChanged |= this.z0.setLayoutDirection(i);
        }
        if (c0()) {
            zOnLayoutDirectionChanged |= this.s0.setLayoutDirection(i);
        }
        if (!zOnLayoutDirectionChanged) {
            return true;
        }
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLevelChange(int i) {
        boolean zOnLevelChange = super.onLevelChange(i);
        if (b0()) {
            zOnLevelChange |= this.n0.setLevel(i);
        }
        if (a0()) {
            zOnLevelChange |= this.z0.setLevel(i);
        }
        if (c0()) {
            zOnLevelChange |= this.s0.setLevel(i);
        }
        if (zOnLevelChange) {
            invalidateSelf();
        }
        return zOnLevelChange;
    }

    @Override // defpackage.m34, android.graphics.drawable.Drawable, defpackage.v87
    public final boolean onStateChange(int[] iArr) {
        if (this.l1) {
            super.onStateChange(iArr);
        }
        return E(iArr, this.f1);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.scheduleDrawable(this, runnable, j);
        }
    }

    @Override // defpackage.m34, android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        if (this.a1 != i) {
            this.a1 = i;
            invalidateSelf();
        }
    }

    @Override // defpackage.m34, android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        if (this.b1 != colorFilter) {
            this.b1 = colorFilter;
            invalidateSelf();
        }
    }

    @Override // defpackage.m34, android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        if (this.d1 != colorStateList) {
            this.d1 = colorStateList;
            onStateChange(getState());
        }
    }

    @Override // defpackage.m34, android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        if (this.e1 != mode) {
            this.e1 = mode;
            ColorStateList colorStateList = this.d1;
            this.c1 = (colorStateList == null || mode == null) ? null : new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z, boolean z2) {
        boolean visible = super.setVisible(z, z2);
        if (b0()) {
            visible |= this.n0.setVisible(z, z2);
        }
        if (a0()) {
            visible |= this.z0.setVisible(z, z2);
        }
        if (c0()) {
            visible |= this.s0.setVisible(z, z2);
        }
        if (visible) {
            invalidateSelf();
        }
        return visible;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.unscheduleDrawable(this, runnable);
        }
    }

    public final void w(Drawable drawable) {
        if (drawable == null) {
            return;
        }
        drawable.setCallback(this);
        drawable.setLayoutDirection(getLayoutDirection());
        drawable.setLevel(getLevel());
        drawable.setVisible(isVisible(), false);
        if (drawable == this.s0) {
            drawable.setTintList(this.u0);
            if (drawable.isStateful()) {
                drawable.setState(this.f1);
                return;
            }
            return;
        }
        Drawable drawable2 = this.n0;
        if (drawable == drawable2 && this.q0) {
            drawable2.setTintList(this.o0);
        }
        if (drawable.isStateful()) {
            drawable.setState(getState());
        }
    }

    public final void x(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (b0() || a0()) {
            float f = this.D0 + this.E0;
            Drawable drawable = this.Y0 ? this.z0 : this.n0;
            float intrinsicWidth = this.p0;
            if (intrinsicWidth <= 0.0f && drawable != null) {
                intrinsicWidth = drawable.getIntrinsicWidth();
            }
            if (getLayoutDirection() == 0) {
                float f2 = rect.left + f;
                rectF.left = f2;
                rectF.right = f2 + intrinsicWidth;
            } else {
                float f3 = rect.right - f;
                rectF.right = f3;
                rectF.left = f3 - intrinsicWidth;
            }
            Drawable drawable2 = this.Y0 ? this.z0 : this.n0;
            float fCeil = this.p0;
            if (fCeil <= 0.0f && drawable2 != null) {
                fCeil = (float) Math.ceil(TypedValue.applyDimension(1, 24.0f, this.L0.getResources().getDisplayMetrics()));
                if (drawable2.getIntrinsicHeight() <= fCeil) {
                    fCeil = drawable2.getIntrinsicHeight();
                }
            }
            float fExactCenterY = rect.exactCenterY() - (fCeil / 2.0f);
            rectF.top = fExactCenterY;
            rectF.bottom = fExactCenterY + fCeil;
        }
    }

    public final float y() {
        if (!b0() && !a0()) {
            return 0.0f;
        }
        float f = this.E0;
        Drawable drawable = this.Y0 ? this.z0 : this.n0;
        float intrinsicWidth = this.p0;
        if (intrinsicWidth <= 0.0f && drawable != null) {
            intrinsicWidth = drawable.getIntrinsicWidth();
        }
        return intrinsicWidth + f + this.F0;
    }

    public final float z() {
        if (c0()) {
            return this.I0 + this.v0 + this.J0;
        }
        return 0.0f;
    }
}
