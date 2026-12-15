package com.google.android.material.chip;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Checkable;
import android.widget.CompoundButton;
import android.widget.TextView;
import defpackage.ek8;
import defpackage.jg0;
import defpackage.l70;
import defpackage.we;
import defpackage.ym6;
import java.lang.ref.WeakReference;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class Chip extends we implements jg0, ym6, Checkable {
    public static final Rect T = new Rect();
    public static final int[] U = {R.attr.state_selected};
    public static final int[] V = {R.attr.state_checkable};
    public kg0 B;
    public InsetDrawable C;
    public RippleDrawable D;
    public View.OnClickListener E;
    public CompoundButton.OnCheckedChangeListener F;
    public boolean G;
    public boolean H;
    public boolean I;
    public boolean J;
    public boolean K;
    public int L;
    public int M;
    public CharSequence N;
    public final ig0 O;
    public boolean P;
    public final Rect Q;
    public final RectF R;
    public final gg0 S;

    public Chip(Context context, AttributeSet attributeSet, int i) {
        int resourceId;
        int resourceId2;
        int resourceId3;
        super(a51.x(context, attributeSet, i, com.testranker.android.R.style.Widget_MaterialComponents_Chip_Action), attributeSet, i);
        this.Q = new Rect();
        this.R = new RectF();
        this.S = new gg0(0, this);
        Context context2 = getContext();
        if (attributeSet != null) {
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "background") != null) {
                Log.w("Chip", "Do not set the background; Chip manages its own background drawable.");
            }
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableLeft") != null) {
                c82.r("Please set left drawable using R.attr#chipIcon.");
                throw null;
            }
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableStart") != null) {
                c82.r("Please set start drawable using R.attr#chipIcon.");
                throw null;
            }
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableEnd") != null) {
                c82.r("Please set end drawable using R.attr#closeIcon.");
                throw null;
            }
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableRight") != null) {
                c82.r("Please set end drawable using R.attr#closeIcon.");
                throw null;
            }
            if (!attributeSet.getAttributeBooleanValue("http://schemas.android.com/apk/res/android", "singleLine", true) || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "lines", 1) != 1 || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "minLines", 1) != 1 || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "maxLines", 1) != 1) {
                c82.r("Chip does not support multi-line text");
                throw null;
            }
            if (attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "gravity", 8388627) != 8388627) {
                Log.w("Chip", "Chip text must be vertically center and start aligned");
            }
        }
        kg0 kg0Var = new kg0(context2, attributeSet, i);
        Context context3 = kg0Var.L0;
        int[] iArr = vh5.g;
        TypedArray typedArrayW = oc8.w(context3, attributeSet, iArr, i, com.testranker.android.R.style.Widget_MaterialComponents_Chip_Action, new int[0]);
        kg0Var.l1 = typedArrayW.hasValue(39);
        Context context4 = kg0Var.L0;
        ColorStateList colorStateListJ = vj8.j(context4, typedArrayW, 25);
        if (kg0Var.e0 != colorStateListJ) {
            kg0Var.e0 = colorStateListJ;
            kg0Var.onStateChange(kg0Var.getState());
        }
        ColorStateList colorStateListJ2 = vj8.j(context4, typedArrayW, 12);
        if (kg0Var.f0 != colorStateListJ2) {
            kg0Var.f0 = colorStateListJ2;
            kg0Var.onStateChange(kg0Var.getState());
        }
        float dimension = typedArrayW.getDimension(20, 0.0f);
        if (kg0Var.g0 != dimension) {
            kg0Var.g0 = dimension;
            kg0Var.invalidateSelf();
            kg0Var.D();
        }
        if (typedArrayW.hasValue(13)) {
            kg0Var.J(typedArrayW.getDimension(13, 0.0f));
        }
        kg0Var.O(vj8.j(context4, typedArrayW, 23));
        kg0Var.P(typedArrayW.getDimension(24, 0.0f));
        kg0Var.Z(vj8.j(context4, typedArrayW, 38));
        String text = typedArrayW.getText(5);
        text = text == null ? "" : text;
        boolean zEquals = TextUtils.equals(kg0Var.l0, text);
        w87 w87Var = kg0Var.R0;
        if (!zEquals) {
            kg0Var.l0 = text;
            w87Var.e = true;
            kg0Var.invalidateSelf();
            kg0Var.D();
        }
        o87 o87Var = (!typedArrayW.hasValue(0) || (resourceId3 = typedArrayW.getResourceId(0, 0)) == 0) ? null : new o87(context4, resourceId3);
        o87Var.l = typedArrayW.getDimension(1, o87Var.l);
        if (Build.VERSION.SDK_INT >= 26) {
            int i2 = typedArrayW.hasValue(34) ? 34 : 7;
            if (typedArrayW.hasValue(i2)) {
                o87Var.c = typedArrayW.getString(i2);
            }
        }
        w87Var.b(o87Var, context4);
        int i3 = typedArrayW.getInt(3, 0);
        if (i3 == 1) {
            kg0Var.i1 = TextUtils.TruncateAt.START;
        } else if (i3 == 2) {
            kg0Var.i1 = TextUtils.TruncateAt.MIDDLE;
        } else if (i3 == 3) {
            kg0Var.i1 = TextUtils.TruncateAt.END;
        }
        kg0Var.N(typedArrayW.getBoolean(19, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconVisible") == null) {
            kg0Var.N(typedArrayW.getBoolean(16, false));
        }
        kg0Var.K(vj8.l(context4, typedArrayW, 15));
        if (typedArrayW.hasValue(18)) {
            kg0Var.M(vj8.j(context4, typedArrayW, 18));
        }
        kg0Var.L(typedArrayW.getDimension(17, -1.0f));
        kg0Var.W(typedArrayW.getBoolean(32, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconVisible") == null) {
            kg0Var.W(typedArrayW.getBoolean(27, false));
        }
        kg0Var.Q(vj8.l(context4, typedArrayW, 26));
        kg0Var.V(vj8.j(context4, typedArrayW, 31));
        kg0Var.S(typedArrayW.getDimension(29, 0.0f));
        kg0Var.F(typedArrayW.getBoolean(6, false));
        kg0Var.I(typedArrayW.getBoolean(11, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconVisible") == null) {
            kg0Var.I(typedArrayW.getBoolean(9, false));
        }
        kg0Var.G(vj8.l(context4, typedArrayW, 8));
        if (typedArrayW.hasValue(10)) {
            kg0Var.H(vj8.j(context4, typedArrayW, 10));
        }
        kg0Var.B0 = (!typedArrayW.hasValue(41) || (resourceId2 = typedArrayW.getResourceId(41, 0)) == 0) ? null : og4.a(context4, resourceId2);
        kg0Var.C0 = (!typedArrayW.hasValue(35) || (resourceId = typedArrayW.getResourceId(35, 0)) == 0) ? null : og4.a(context4, resourceId);
        float dimension2 = typedArrayW.getDimension(22, 0.0f);
        if (kg0Var.D0 != dimension2) {
            kg0Var.D0 = dimension2;
            kg0Var.invalidateSelf();
            kg0Var.D();
        }
        kg0Var.Y(typedArrayW.getDimension(37, 0.0f));
        kg0Var.X(typedArrayW.getDimension(36, 0.0f));
        float dimension3 = typedArrayW.getDimension(43, 0.0f);
        if (kg0Var.G0 != dimension3) {
            kg0Var.G0 = dimension3;
            kg0Var.invalidateSelf();
            kg0Var.D();
        }
        float dimension4 = typedArrayW.getDimension(42, 0.0f);
        if (kg0Var.H0 != dimension4) {
            kg0Var.H0 = dimension4;
            kg0Var.invalidateSelf();
            kg0Var.D();
        }
        kg0Var.T(typedArrayW.getDimension(30, 0.0f));
        kg0Var.R(typedArrayW.getDimension(28, 0.0f));
        float dimension5 = typedArrayW.getDimension(14, 0.0f);
        if (kg0Var.K0 != dimension5) {
            kg0Var.K0 = dimension5;
            kg0Var.invalidateSelf();
            kg0Var.D();
        }
        kg0Var.k1 = typedArrayW.getDimensionPixelSize(4, Integer.MAX_VALUE);
        typedArrayW.recycle();
        oc8.e(context2, attributeSet, i, com.testranker.android.R.style.Widget_MaterialComponents_Chip_Action);
        oc8.g(context2, attributeSet, iArr, i, com.testranker.android.R.style.Widget_MaterialComponents_Chip_Action, new int[0]);
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, iArr, i, com.testranker.android.R.style.Widget_MaterialComponents_Chip_Action);
        this.K = typedArrayObtainStyledAttributes.getBoolean(33, false);
        TypedValue typedValueZ = oc8.z(context2, com.testranker.android.R.attr.minTouchTargetSize);
        this.M = (int) Math.ceil(typedArrayObtainStyledAttributes.getDimension(21, (int) ((typedValueZ == null || typedValueZ.type != 5) ? context2.getResources().getDimension(com.testranker.android.R.dimen.mtrl_min_touch_target_size) : typedValueZ.getDimension(context2.getResources().getDisplayMetrics()))));
        typedArrayObtainStyledAttributes.recycle();
        setChipDrawable(kg0Var);
        kg0Var.p(getElevation());
        oc8.e(context2, attributeSet, i, com.testranker.android.R.style.Widget_MaterialComponents_Chip_Action);
        oc8.g(context2, attributeSet, iArr, i, com.testranker.android.R.style.Widget_MaterialComponents_Chip_Action, new int[0]);
        TypedArray typedArrayObtainStyledAttributes2 = context2.obtainStyledAttributes(attributeSet, iArr, i, com.testranker.android.R.style.Widget_MaterialComponents_Chip_Action);
        boolean zHasValue = typedArrayObtainStyledAttributes2.hasValue(39);
        typedArrayObtainStyledAttributes2.recycle();
        this.O = new ig0(this, this);
        e();
        if (!zHasValue) {
            setOutlineProvider(new hg0(this));
        }
        setChecked(this.G);
        setText(kg0Var.l0);
        setEllipsize(kg0Var.i1);
        h();
        if (!this.B.j1) {
            setLines(1);
            setHorizontallyScrolling(true);
        }
        setGravity(8388627);
        g();
        if (this.K) {
            setMinHeight(this.M);
        }
        this.L = getLayoutDirection();
        super.setOnCheckedChangeListener(new fg0(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public RectF getCloseIconTouchBounds() {
        RectF rectF = this.R;
        rectF.setEmpty();
        if (d() && this.E != null) {
            kg0 kg0Var = this.B;
            Rect bounds = kg0Var.getBounds();
            rectF.setEmpty();
            if (kg0Var.c0()) {
                float f = kg0Var.K0 + kg0Var.J0 + kg0Var.v0 + kg0Var.I0 + kg0Var.H0;
                if (kg0Var.getLayoutDirection() == 0) {
                    float f2 = bounds.right;
                    rectF.right = f2;
                    rectF.left = f2 - f;
                } else {
                    float f3 = bounds.left;
                    rectF.left = f3;
                    rectF.right = f3 + f;
                }
                rectF.top = bounds.top;
                rectF.bottom = bounds.bottom;
            }
        }
        return rectF;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Rect getCloseIconTouchBoundsInt() {
        RectF closeIconTouchBounds = getCloseIconTouchBounds();
        int i = (int) closeIconTouchBounds.left;
        int i2 = (int) closeIconTouchBounds.top;
        int i3 = (int) closeIconTouchBounds.right;
        int i4 = (int) closeIconTouchBounds.bottom;
        Rect rect = this.Q;
        rect.set(i, i2, i3, i4);
        return rect;
    }

    private o87 getTextAppearance() {
        kg0 kg0Var = this.B;
        if (kg0Var != null) {
            return kg0Var.R0.g;
        }
        return null;
    }

    private void setCloseIconHovered(boolean z) {
        if (this.I != z) {
            this.I = z;
            refreshDrawableState();
        }
    }

    private void setCloseIconPressed(boolean z) {
        if (this.H != z) {
            this.H = z;
            refreshDrawableState();
        }
    }

    public final void c(int i) {
        this.M = i;
        if (!this.K) {
            InsetDrawable insetDrawable = this.C;
            if (insetDrawable == null) {
                f();
                return;
            } else {
                if (insetDrawable != null) {
                    this.C = null;
                    setMinWidth(0);
                    setMinHeight((int) getChipMinHeight());
                    f();
                    return;
                }
                return;
            }
        }
        int iMax = Math.max(0, i - ((int) this.B.g0));
        int iMax2 = Math.max(0, i - this.B.getIntrinsicWidth());
        if (iMax2 <= 0 && iMax <= 0) {
            InsetDrawable insetDrawable2 = this.C;
            if (insetDrawable2 == null) {
                f();
                return;
            } else {
                if (insetDrawable2 != null) {
                    this.C = null;
                    setMinWidth(0);
                    setMinHeight((int) getChipMinHeight());
                    f();
                    return;
                }
                return;
            }
        }
        int i2 = iMax2 > 0 ? iMax2 / 2 : 0;
        int i3 = iMax > 0 ? iMax / 2 : 0;
        if (this.C != null) {
            Rect rect = new Rect();
            this.C.getPadding(rect);
            if (rect.top == i3 && rect.bottom == i3 && rect.left == i2 && rect.right == i2) {
                f();
                return;
            }
        }
        if (getMinHeight() != i) {
            setMinHeight(i);
        }
        if (getMinWidth() != i) {
            setMinWidth(i);
        }
        this.C = new InsetDrawable((Drawable) this.B, i2, i3, i2, i3);
        f();
    }

    public final boolean d() {
        kg0 kg0Var = this.B;
        if (kg0Var == null) {
            return false;
        }
        Drawable drawable = kg0Var.s0;
        if (drawable == null) {
            drawable = null;
        }
        return drawable != null;
    }

    @Override // android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        if (this.P) {
            return this.O.l(motionEvent) || super.dispatchHoverEvent(motionEvent);
        }
        return super.dispatchHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (!this.P) {
            return super.dispatchKeyEvent(keyEvent);
        }
        ig0 ig0Var = this.O;
        if (!ig0Var.m(keyEvent) || ig0Var.l == Integer.MIN_VALUE) {
            return super.dispatchKeyEvent(keyEvent);
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [boolean, int] */
    @Override // defpackage.we, android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        kg0 kg0Var = this.B;
        boolean zU = false;
        int i = 0;
        zU = false;
        if (kg0Var != null && kg0.C(kg0Var.s0)) {
            kg0 kg0Var2 = this.B;
            ?? IsEnabled = isEnabled();
            int i2 = IsEnabled;
            if (this.J) {
                i2 = IsEnabled + 1;
            }
            int i3 = i2;
            if (this.I) {
                i3 = i2 + 1;
            }
            int i4 = i3;
            if (this.H) {
                i4 = i3 + 1;
            }
            int i5 = i4;
            if (isChecked()) {
                i5 = i4 + 1;
            }
            int[] iArr = new int[i5];
            if (isEnabled()) {
                iArr[0] = 16842910;
                i = 1;
            }
            if (this.J) {
                iArr[i] = 16842908;
                i++;
            }
            if (this.I) {
                iArr[i] = 16843623;
                i++;
            }
            if (this.H) {
                iArr[i] = 16842919;
                i++;
            }
            if (isChecked()) {
                iArr[i] = 16842913;
            }
            zU = kg0Var2.U(iArr);
        }
        if (zU) {
            invalidate();
        }
    }

    public final void e() {
        kg0 kg0Var;
        if (!d() || (kg0Var = this.B) == null || !kg0Var.r0 || this.E == null) {
            nw7.p(this, null);
            this.P = false;
        } else {
            nw7.p(this, this.O);
            this.P = true;
        }
    }

    public final void f() {
        this.D = new RippleDrawable(x56.b(this.B.k0), getBackgroundDrawable(), null);
        this.B.getClass();
        setBackground(this.D);
        g();
    }

    public final void g() {
        kg0 kg0Var;
        if (TextUtils.isEmpty(getText()) || (kg0Var = this.B) == null) {
            return;
        }
        int iZ = (int) (kg0Var.z() + kg0Var.K0 + kg0Var.H0);
        kg0 kg0Var2 = this.B;
        int iY = (int) (kg0Var2.y() + kg0Var2.D0 + kg0Var2.G0);
        if (this.C != null) {
            Rect rect = new Rect();
            this.C.getPadding(rect);
            iY += rect.left;
            iZ += rect.right;
        }
        setPaddingRelative(iY, getPaddingTop(), iZ, getPaddingBottom());
    }

    @Override // android.widget.CheckBox, android.widget.CompoundButton, android.widget.Button, android.widget.TextView, android.view.View
    public CharSequence getAccessibilityClassName() {
        if (!TextUtils.isEmpty(this.N)) {
            return this.N;
        }
        kg0 kg0Var = this.B;
        if (kg0Var == null || !kg0Var.x0) {
            return isClickable() ? "android.widget.Button" : "android.view.View";
        }
        getParent();
        return "android.widget.Button";
    }

    public Drawable getBackgroundDrawable() {
        InsetDrawable insetDrawable = this.C;
        return insetDrawable == null ? this.B : insetDrawable;
    }

    public Drawable getCheckedIcon() {
        kg0 kg0Var = this.B;
        if (kg0Var != null) {
            return kg0Var.z0;
        }
        return null;
    }

    public ColorStateList getCheckedIconTint() {
        kg0 kg0Var = this.B;
        if (kg0Var != null) {
            return kg0Var.A0;
        }
        return null;
    }

    public ColorStateList getChipBackgroundColor() {
        kg0 kg0Var = this.B;
        if (kg0Var != null) {
            return kg0Var.f0;
        }
        return null;
    }

    public float getChipCornerRadius() {
        kg0 kg0Var = this.B;
        if (kg0Var != null) {
            return Math.max(0.0f, kg0Var.A());
        }
        return 0.0f;
    }

    public Drawable getChipDrawable() {
        return this.B;
    }

    public float getChipEndPadding() {
        kg0 kg0Var = this.B;
        if (kg0Var != null) {
            return kg0Var.K0;
        }
        return 0.0f;
    }

    public Drawable getChipIcon() {
        Drawable drawable;
        kg0 kg0Var = this.B;
        if (kg0Var == null || (drawable = kg0Var.n0) == null) {
            return null;
        }
        return drawable;
    }

    public float getChipIconSize() {
        kg0 kg0Var = this.B;
        if (kg0Var != null) {
            return kg0Var.p0;
        }
        return 0.0f;
    }

    public ColorStateList getChipIconTint() {
        kg0 kg0Var = this.B;
        if (kg0Var != null) {
            return kg0Var.o0;
        }
        return null;
    }

    public float getChipMinHeight() {
        kg0 kg0Var = this.B;
        if (kg0Var != null) {
            return kg0Var.g0;
        }
        return 0.0f;
    }

    public float getChipStartPadding() {
        kg0 kg0Var = this.B;
        if (kg0Var != null) {
            return kg0Var.D0;
        }
        return 0.0f;
    }

    public ColorStateList getChipStrokeColor() {
        kg0 kg0Var = this.B;
        if (kg0Var != null) {
            return kg0Var.i0;
        }
        return null;
    }

    public float getChipStrokeWidth() {
        kg0 kg0Var = this.B;
        if (kg0Var != null) {
            return kg0Var.j0;
        }
        return 0.0f;
    }

    @Deprecated
    public CharSequence getChipText() {
        return getText();
    }

    public Drawable getCloseIcon() {
        Drawable drawable;
        kg0 kg0Var = this.B;
        if (kg0Var == null || (drawable = kg0Var.s0) == null) {
            return null;
        }
        return drawable;
    }

    public CharSequence getCloseIconContentDescription() {
        kg0 kg0Var = this.B;
        if (kg0Var != null) {
            return kg0Var.w0;
        }
        return null;
    }

    public float getCloseIconEndPadding() {
        kg0 kg0Var = this.B;
        if (kg0Var != null) {
            return kg0Var.J0;
        }
        return 0.0f;
    }

    public float getCloseIconSize() {
        kg0 kg0Var = this.B;
        if (kg0Var != null) {
            return kg0Var.v0;
        }
        return 0.0f;
    }

    public float getCloseIconStartPadding() {
        kg0 kg0Var = this.B;
        if (kg0Var != null) {
            return kg0Var.I0;
        }
        return 0.0f;
    }

    public ColorStateList getCloseIconTint() {
        kg0 kg0Var = this.B;
        if (kg0Var != null) {
            return kg0Var.u0;
        }
        return null;
    }

    @Override // android.widget.TextView
    public TextUtils.TruncateAt getEllipsize() {
        kg0 kg0Var = this.B;
        if (kg0Var != null) {
            return kg0Var.i1;
        }
        return null;
    }

    @Override // android.widget.TextView, android.view.View
    public final void getFocusedRect(Rect rect) {
        if (this.P) {
            ig0 ig0Var = this.O;
            if (ig0Var.l == 1 || ig0Var.k == 1) {
                rect.set(getCloseIconTouchBoundsInt());
                return;
            }
        }
        super.getFocusedRect(rect);
    }

    @Override // android.widget.TextView
    public String getFontVariationSettings() {
        kg0 kg0Var = this.B;
        if (kg0Var == null) {
            return super.getFontVariationSettings();
        }
        o87 o87Var = kg0Var.R0.g;
        if (o87Var == null || Build.VERSION.SDK_INT < 26) {
            return null;
        }
        return o87Var.c;
    }

    public og4 getHideMotionSpec() {
        kg0 kg0Var = this.B;
        if (kg0Var != null) {
            return kg0Var.C0;
        }
        return null;
    }

    public float getIconEndPadding() {
        kg0 kg0Var = this.B;
        if (kg0Var != null) {
            return kg0Var.F0;
        }
        return 0.0f;
    }

    public float getIconStartPadding() {
        kg0 kg0Var = this.B;
        if (kg0Var != null) {
            return kg0Var.E0;
        }
        return 0.0f;
    }

    public ColorStateList getRippleColor() {
        kg0 kg0Var = this.B;
        if (kg0Var != null) {
            return kg0Var.k0;
        }
        return null;
    }

    public am6 getShapeAppearanceModel() {
        return this.B.i();
    }

    public og4 getShowMotionSpec() {
        kg0 kg0Var = this.B;
        if (kg0Var != null) {
            return kg0Var.B0;
        }
        return null;
    }

    public float getTextEndPadding() {
        kg0 kg0Var = this.B;
        if (kg0Var != null) {
            return kg0Var.H0;
        }
        return 0.0f;
    }

    public float getTextStartPadding() {
        kg0 kg0Var = this.B;
        if (kg0Var != null) {
            return kg0Var.G0;
        }
        return 0.0f;
    }

    public final void h() {
        TextPaint paint = getPaint();
        kg0 kg0Var = this.B;
        if (kg0Var != null) {
            paint.drawableState = kg0Var.getState();
        }
        o87 textAppearance = getTextAppearance();
        if (textAppearance != null) {
            textAppearance.d(getContext(), paint, this.S);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ek8.J(this, this.B);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i + 2);
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, U);
        }
        kg0 kg0Var = this.B;
        if (kg0Var != null && kg0Var.x0) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, V);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        super.onFocusChanged(z, i, rect);
        if (this.P) {
            this.O.r(z, i, rect);
        }
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 7) {
            setCloseIconHovered(getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY()));
        } else if (actionMasked == 10) {
            setCloseIconHovered(false);
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(getAccessibilityClassName());
        kg0 kg0Var = this.B;
        accessibilityNodeInfo.setCheckable(kg0Var != null && kg0Var.x0);
        accessibilityNodeInfo.setClickable(isClickable());
        getParent();
    }

    @Override // android.widget.Button, android.widget.TextView, android.view.View
    public final PointerIcon onResolvePointerIcon(MotionEvent motionEvent, int i) {
        return (getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY()) && isEnabled()) ? PointerIcon.getSystemIcon(getContext(), 1002) : super.onResolvePointerIcon(motionEvent, i);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onRtlPropertiesChanged(int i) {
        super.onRtlPropertiesChanged(i);
        if (this.L != i) {
            this.L = i;
            g();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        int actionMasked = motionEvent.getActionMasked();
        boolean zContains = getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY());
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked != 3) {
                    }
                } else if (this.H) {
                    if (!zContains) {
                        setCloseIconPressed(false);
                    }
                    z = true;
                }
                z = false;
            } else {
                if (this.H) {
                    playSoundEffect(0);
                    View.OnClickListener onClickListener = this.E;
                    if (onClickListener != null) {
                        onClickListener.onClick(this);
                    }
                    if (this.P) {
                        this.O.x(1, 1);
                    }
                    z = true;
                }
                setCloseIconPressed(false);
            }
            z = false;
            setCloseIconPressed(false);
        } else if (zContains) {
            setCloseIconPressed(true);
            z = true;
        } else {
            z = false;
        }
        return z || super.onTouchEvent(motionEvent);
    }

    public void setAccessibilityClassName(CharSequence charSequence) {
        this.N = charSequence;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        if (drawable == getBackgroundDrawable() || drawable == this.D) {
            super.setBackground(drawable);
        } else {
            Log.w("Chip", "Do not set the background; Chip manages its own background drawable.");
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        Log.w("Chip", "Do not set the background color; Chip manages its own background drawable.");
    }

    @Override // defpackage.we, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (drawable == getBackgroundDrawable() || drawable == this.D) {
            super.setBackgroundDrawable(drawable);
        } else {
            Log.w("Chip", "Do not set the background drawable; Chip manages its own background drawable.");
        }
    }

    @Override // defpackage.we, android.view.View
    public void setBackgroundResource(int i) {
        Log.w("Chip", "Do not set the background resource; Chip manages its own background drawable.");
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        Log.w("Chip", "Do not set the background tint list; Chip manages its own background drawable.");
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        Log.w("Chip", "Do not set the background tint mode; Chip manages its own background drawable.");
    }

    public void setCheckable(boolean z) {
        kg0 kg0Var = this.B;
        if (kg0Var != null) {
            kg0Var.F(z);
        }
    }

    public void setCheckableResource(int i) {
        kg0 kg0Var = this.B;
        if (kg0Var != null) {
            kg0Var.F(kg0Var.L0.getResources().getBoolean(i));
        }
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z) {
        kg0 kg0Var = this.B;
        if (kg0Var == null) {
            this.G = z;
        } else if (kg0Var.x0) {
            super.setChecked(z);
        }
    }

    public void setCheckedIcon(Drawable drawable) {
        kg0 kg0Var = this.B;
        if (kg0Var != null) {
            kg0Var.G(drawable);
        }
    }

    @Deprecated
    public void setCheckedIconEnabled(boolean z) {
        setCheckedIconVisible(z);
    }

    @Deprecated
    public void setCheckedIconEnabledResource(int i) {
        setCheckedIconVisible(i);
    }

    public void setCheckedIconResource(int i) {
        kg0 kg0Var = this.B;
        if (kg0Var != null) {
            kg0Var.G(l70.o(kg0Var.L0, i));
        }
    }

    public void setCheckedIconTint(ColorStateList colorStateList) {
        kg0 kg0Var = this.B;
        if (kg0Var != null) {
            kg0Var.H(colorStateList);
        }
    }

    public void setCheckedIconTintResource(int i) {
        kg0 kg0Var = this.B;
        if (kg0Var != null) {
            kg0Var.H(lq7.y(kg0Var.L0, i));
        }
    }

    public void setCheckedIconVisible(int i) {
        kg0 kg0Var = this.B;
        if (kg0Var != null) {
            kg0Var.I(kg0Var.L0.getResources().getBoolean(i));
        }
    }

    public void setChipBackgroundColor(ColorStateList colorStateList) {
        kg0 kg0Var = this.B;
        if (kg0Var == null || kg0Var.f0 == colorStateList) {
            return;
        }
        kg0Var.f0 = colorStateList;
        kg0Var.onStateChange(kg0Var.getState());
    }

    public void setChipBackgroundColorResource(int i) {
        ColorStateList colorStateListY;
        kg0 kg0Var = this.B;
        if (kg0Var == null || kg0Var.f0 == (colorStateListY = lq7.y(kg0Var.L0, i))) {
            return;
        }
        kg0Var.f0 = colorStateListY;
        kg0Var.onStateChange(kg0Var.getState());
    }

    @Deprecated
    public void setChipCornerRadius(float f) {
        kg0 kg0Var = this.B;
        if (kg0Var != null) {
            kg0Var.J(f);
        }
    }

    @Deprecated
    public void setChipCornerRadiusResource(int i) {
        kg0 kg0Var = this.B;
        if (kg0Var != null) {
            kg0Var.J(kg0Var.L0.getResources().getDimension(i));
        }
    }

    public void setChipDrawable(kg0 kg0Var) {
        kg0 kg0Var2 = this.B;
        if (kg0Var2 != kg0Var) {
            if (kg0Var2 != null) {
                kg0Var2.h1 = new WeakReference(null);
            }
            this.B = kg0Var;
            kg0Var.j1 = false;
            kg0Var.h1 = new WeakReference(this);
            c(this.M);
        }
    }

    public void setChipEndPadding(float f) {
        kg0 kg0Var = this.B;
        if (kg0Var == null || kg0Var.K0 == f) {
            return;
        }
        kg0Var.K0 = f;
        kg0Var.invalidateSelf();
        kg0Var.D();
    }

    public void setChipEndPaddingResource(int i) {
        kg0 kg0Var = this.B;
        if (kg0Var != null) {
            float dimension = kg0Var.L0.getResources().getDimension(i);
            if (kg0Var.K0 != dimension) {
                kg0Var.K0 = dimension;
                kg0Var.invalidateSelf();
                kg0Var.D();
            }
        }
    }

    public void setChipIcon(Drawable drawable) {
        kg0 kg0Var = this.B;
        if (kg0Var != null) {
            kg0Var.K(drawable);
        }
    }

    @Deprecated
    public void setChipIconEnabled(boolean z) {
        setChipIconVisible(z);
    }

    @Deprecated
    public void setChipIconEnabledResource(int i) {
        setChipIconVisible(i);
    }

    public void setChipIconResource(int i) {
        kg0 kg0Var = this.B;
        if (kg0Var != null) {
            kg0Var.K(l70.o(kg0Var.L0, i));
        }
    }

    public void setChipIconSize(float f) {
        kg0 kg0Var = this.B;
        if (kg0Var != null) {
            kg0Var.L(f);
        }
    }

    public void setChipIconSizeResource(int i) {
        kg0 kg0Var = this.B;
        if (kg0Var != null) {
            kg0Var.L(kg0Var.L0.getResources().getDimension(i));
        }
    }

    public void setChipIconTint(ColorStateList colorStateList) {
        kg0 kg0Var = this.B;
        if (kg0Var != null) {
            kg0Var.M(colorStateList);
        }
    }

    public void setChipIconTintResource(int i) {
        kg0 kg0Var = this.B;
        if (kg0Var != null) {
            kg0Var.M(lq7.y(kg0Var.L0, i));
        }
    }

    public void setChipIconVisible(int i) {
        kg0 kg0Var = this.B;
        if (kg0Var != null) {
            kg0Var.N(kg0Var.L0.getResources().getBoolean(i));
        }
    }

    public void setChipMinHeight(float f) {
        kg0 kg0Var = this.B;
        if (kg0Var == null || kg0Var.g0 == f) {
            return;
        }
        kg0Var.g0 = f;
        kg0Var.invalidateSelf();
        kg0Var.D();
    }

    public void setChipMinHeightResource(int i) {
        kg0 kg0Var = this.B;
        if (kg0Var != null) {
            float dimension = kg0Var.L0.getResources().getDimension(i);
            if (kg0Var.g0 != dimension) {
                kg0Var.g0 = dimension;
                kg0Var.invalidateSelf();
                kg0Var.D();
            }
        }
    }

    public void setChipStartPadding(float f) {
        kg0 kg0Var = this.B;
        if (kg0Var == null || kg0Var.D0 == f) {
            return;
        }
        kg0Var.D0 = f;
        kg0Var.invalidateSelf();
        kg0Var.D();
    }

    public void setChipStartPaddingResource(int i) {
        kg0 kg0Var = this.B;
        if (kg0Var != null) {
            float dimension = kg0Var.L0.getResources().getDimension(i);
            if (kg0Var.D0 != dimension) {
                kg0Var.D0 = dimension;
                kg0Var.invalidateSelf();
                kg0Var.D();
            }
        }
    }

    public void setChipStrokeColor(ColorStateList colorStateList) {
        kg0 kg0Var = this.B;
        if (kg0Var != null) {
            kg0Var.O(colorStateList);
        }
    }

    public void setChipStrokeColorResource(int i) {
        kg0 kg0Var = this.B;
        if (kg0Var != null) {
            kg0Var.O(lq7.y(kg0Var.L0, i));
        }
    }

    public void setChipStrokeWidth(float f) {
        kg0 kg0Var = this.B;
        if (kg0Var != null) {
            kg0Var.P(f);
        }
    }

    public void setChipStrokeWidthResource(int i) {
        kg0 kg0Var = this.B;
        if (kg0Var != null) {
            kg0Var.P(kg0Var.L0.getResources().getDimension(i));
        }
    }

    @Deprecated
    public void setChipText(CharSequence charSequence) {
        setText(charSequence);
    }

    @Deprecated
    public void setChipTextResource(int i) {
        setText(getResources().getString(i));
    }

    public void setCloseIcon(Drawable drawable) {
        kg0 kg0Var = this.B;
        if (kg0Var != null) {
            kg0Var.Q(drawable);
        }
        e();
    }

    public void setCloseIconContentDescription(CharSequence charSequence) {
        kg0 kg0Var = this.B;
        if (kg0Var == null || kg0Var.w0 == charSequence) {
            return;
        }
        String str = rz.b;
        rz rzVar = TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1 ? rz.e : rz.d;
        rzVar.getClass();
        b40 b40Var = u87.a;
        kg0Var.w0 = rzVar.c(charSequence);
        kg0Var.invalidateSelf();
    }

    @Deprecated
    public void setCloseIconEnabled(boolean z) {
        setCloseIconVisible(z);
    }

    @Deprecated
    public void setCloseIconEnabledResource(int i) {
        setCloseIconVisible(i);
    }

    public void setCloseIconEndPadding(float f) {
        kg0 kg0Var = this.B;
        if (kg0Var != null) {
            kg0Var.R(f);
        }
    }

    public void setCloseIconEndPaddingResource(int i) {
        kg0 kg0Var = this.B;
        if (kg0Var != null) {
            kg0Var.R(kg0Var.L0.getResources().getDimension(i));
        }
    }

    public void setCloseIconResource(int i) {
        kg0 kg0Var = this.B;
        if (kg0Var != null) {
            kg0Var.Q(l70.o(kg0Var.L0, i));
        }
        e();
    }

    public void setCloseIconSize(float f) {
        kg0 kg0Var = this.B;
        if (kg0Var != null) {
            kg0Var.S(f);
        }
    }

    public void setCloseIconSizeResource(int i) {
        kg0 kg0Var = this.B;
        if (kg0Var != null) {
            kg0Var.S(kg0Var.L0.getResources().getDimension(i));
        }
    }

    public void setCloseIconStartPadding(float f) {
        kg0 kg0Var = this.B;
        if (kg0Var != null) {
            kg0Var.T(f);
        }
    }

    public void setCloseIconStartPaddingResource(int i) {
        kg0 kg0Var = this.B;
        if (kg0Var != null) {
            kg0Var.T(kg0Var.L0.getResources().getDimension(i));
        }
    }

    public void setCloseIconTint(ColorStateList colorStateList) {
        kg0 kg0Var = this.B;
        if (kg0Var != null) {
            kg0Var.V(colorStateList);
        }
    }

    public void setCloseIconTintResource(int i) {
        kg0 kg0Var = this.B;
        if (kg0Var != null) {
            kg0Var.V(lq7.y(kg0Var.L0, i));
        }
    }

    public void setCloseIconVisible(int i) {
        setCloseIconVisible(getResources().getBoolean(i));
    }

    @Override // defpackage.we, android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            c82.r("Please set start drawable using R.attr#chipIcon.");
        } else if (drawable3 == null) {
            super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        } else {
            c82.r("Please set end drawable using R.attr#closeIcon.");
        }
    }

    @Override // defpackage.we, android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            c82.r("Please set start drawable using R.attr#chipIcon.");
        } else if (drawable3 == null) {
            super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        } else {
            c82.r("Please set end drawable using R.attr#closeIcon.");
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(int i, int i2, int i3, int i4) {
        if (i != 0) {
            c82.r("Please set start drawable using R.attr#chipIcon.");
        } else if (i3 == 0) {
            super.setCompoundDrawablesRelativeWithIntrinsicBounds(i, i2, i3, i4);
        } else {
            c82.r("Please set end drawable using R.attr#closeIcon.");
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(int i, int i2, int i3, int i4) {
        if (i != 0) {
            c82.r("Please set start drawable using R.attr#chipIcon.");
        } else if (i3 == 0) {
            super.setCompoundDrawablesWithIntrinsicBounds(i, i2, i3, i4);
        } else {
            c82.r("Please set end drawable using R.attr#closeIcon.");
        }
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        kg0 kg0Var = this.B;
        if (kg0Var != null) {
            kg0Var.p(f);
        }
    }

    @Override // android.widget.TextView
    public void setEllipsize(TextUtils.TruncateAt truncateAt) {
        if (this.B == null) {
            return;
        }
        if (truncateAt == TextUtils.TruncateAt.MARQUEE) {
            c82.r("Text within a chip are not allowed to scroll.");
            return;
        }
        super.setEllipsize(truncateAt);
        kg0 kg0Var = this.B;
        if (kg0Var != null) {
            kg0Var.i1 = truncateAt;
        }
    }

    public void setEnsureMinTouchTargetSize(boolean z) {
        this.K = z;
        c(this.M);
    }

    @Override // android.widget.TextView
    public final boolean setFontVariationSettings(String str) {
        super.setFontVariationSettings(str);
        kg0 kg0Var = this.B;
        if (kg0Var == null) {
            return false;
        }
        o87 o87Var = kg0Var.R0.g;
        if (o87Var != null && Build.VERSION.SDK_INT >= 26) {
            o87Var.c = str;
        }
        h();
        return true;
    }

    @Override // android.widget.TextView
    public void setGravity(int i) {
        if (i != 8388627) {
            Log.w("Chip", "Chip text must be vertically center and start aligned");
        } else {
            super.setGravity(i);
        }
    }

    public void setHideMotionSpec(og4 og4Var) {
        kg0 kg0Var = this.B;
        if (kg0Var != null) {
            kg0Var.C0 = og4Var;
        }
    }

    public void setHideMotionSpecResource(int i) {
        kg0 kg0Var = this.B;
        if (kg0Var != null) {
            kg0Var.C0 = og4.a(kg0Var.L0, i);
        }
    }

    public void setIconEndPadding(float f) {
        kg0 kg0Var = this.B;
        if (kg0Var != null) {
            kg0Var.X(f);
        }
    }

    public void setIconEndPaddingResource(int i) {
        kg0 kg0Var = this.B;
        if (kg0Var != null) {
            kg0Var.X(kg0Var.L0.getResources().getDimension(i));
        }
    }

    public void setIconStartPadding(float f) {
        kg0 kg0Var = this.B;
        if (kg0Var != null) {
            kg0Var.Y(f);
        }
    }

    public void setIconStartPaddingResource(int i) {
        kg0 kg0Var = this.B;
        if (kg0Var != null) {
            kg0Var.Y(kg0Var.L0.getResources().getDimension(i));
        }
    }

    @Override // android.view.View
    public void setLayoutDirection(int i) {
        if (this.B == null) {
            return;
        }
        super.setLayoutDirection(i);
    }

    @Override // android.widget.TextView
    public void setLines(int i) {
        if (i <= 1) {
            super.setLines(i);
        } else {
            c82.r("Chip does not support multi-line text");
        }
    }

    @Override // android.widget.TextView
    public void setMaxLines(int i) {
        if (i <= 1) {
            super.setMaxLines(i);
        } else {
            c82.r("Chip does not support multi-line text");
        }
    }

    @Override // android.widget.TextView
    public void setMaxWidth(int i) {
        super.setMaxWidth(i);
        kg0 kg0Var = this.B;
        if (kg0Var != null) {
            kg0Var.k1 = i;
        }
    }

    @Override // android.widget.TextView
    public void setMinLines(int i) {
        if (i <= 1) {
            super.setMinLines(i);
        } else {
            c82.r("Chip does not support multi-line text");
        }
    }

    @Override // android.widget.CompoundButton
    public void setOnCheckedChangeListener(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.F = onCheckedChangeListener;
    }

    public void setOnCloseIconClickListener(View.OnClickListener onClickListener) {
        this.E = onClickListener;
        e();
    }

    public void setRippleColor(ColorStateList colorStateList) {
        kg0 kg0Var = this.B;
        if (kg0Var != null) {
            kg0Var.Z(colorStateList);
        }
        this.B.getClass();
        f();
    }

    public void setRippleColorResource(int i) {
        kg0 kg0Var = this.B;
        if (kg0Var != null) {
            kg0Var.Z(lq7.y(kg0Var.L0, i));
            this.B.getClass();
            f();
        }
    }

    @Override // defpackage.ym6
    public void setShapeAppearanceModel(am6 am6Var) {
        this.B.setShapeAppearanceModel(am6Var);
    }

    public void setShowMotionSpec(og4 og4Var) {
        kg0 kg0Var = this.B;
        if (kg0Var != null) {
            kg0Var.B0 = og4Var;
        }
    }

    public void setShowMotionSpecResource(int i) {
        kg0 kg0Var = this.B;
        if (kg0Var != null) {
            kg0Var.B0 = og4.a(kg0Var.L0, i);
        }
    }

    @Override // android.widget.TextView
    public void setSingleLine(boolean z) {
        if (z) {
            super.setSingleLine(z);
        } else {
            c82.r("Chip does not support multi-line text");
        }
    }

    @Override // android.widget.TextView
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        kg0 kg0Var = this.B;
        if (kg0Var == null) {
            return;
        }
        if (charSequence == null) {
            charSequence = "";
        }
        super.setText(kg0Var.j1 ? null : charSequence, bufferType);
        kg0 kg0Var2 = this.B;
        if (kg0Var2 == null || TextUtils.equals(kg0Var2.l0, charSequence)) {
            return;
        }
        kg0Var2.l0 = charSequence;
        kg0Var2.R0.e = true;
        kg0Var2.invalidateSelf();
        kg0Var2.D();
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        kg0 kg0Var = this.B;
        if (kg0Var != null) {
            Context context2 = kg0Var.L0;
            kg0Var.R0.b(new o87(context2, i), context2);
        }
        h();
    }

    public void setTextAppearanceResource(int i) {
        setTextAppearance(getContext(), i);
    }

    public void setTextEndPadding(float f) {
        kg0 kg0Var = this.B;
        if (kg0Var == null || kg0Var.H0 == f) {
            return;
        }
        kg0Var.H0 = f;
        kg0Var.invalidateSelf();
        kg0Var.D();
    }

    public void setTextEndPaddingResource(int i) {
        kg0 kg0Var = this.B;
        if (kg0Var != null) {
            float dimension = kg0Var.L0.getResources().getDimension(i);
            if (kg0Var.H0 != dimension) {
                kg0Var.H0 = dimension;
                kg0Var.invalidateSelf();
                kg0Var.D();
            }
        }
    }

    @Override // android.widget.TextView
    public final void setTextSize(int i, float f) {
        super.setTextSize(i, f);
        kg0 kg0Var = this.B;
        if (kg0Var != null) {
            float fApplyDimension = TypedValue.applyDimension(i, f, getResources().getDisplayMetrics());
            w87 w87Var = kg0Var.R0;
            o87 o87Var = w87Var.g;
            if (o87Var != null) {
                o87Var.l = fApplyDimension;
                w87Var.a.setTextSize(fApplyDimension);
                kg0Var.a();
            }
        }
        h();
    }

    public void setTextStartPadding(float f) {
        kg0 kg0Var = this.B;
        if (kg0Var == null || kg0Var.G0 == f) {
            return;
        }
        kg0Var.G0 = f;
        kg0Var.invalidateSelf();
        kg0Var.D();
    }

    public void setTextStartPaddingResource(int i) {
        kg0 kg0Var = this.B;
        if (kg0Var != null) {
            float dimension = kg0Var.L0.getResources().getDimension(i);
            if (kg0Var.G0 != dimension) {
                kg0Var.G0 = dimension;
                kg0Var.invalidateSelf();
                kg0Var.D();
            }
        }
    }

    public void setCloseIconVisible(boolean z) {
        kg0 kg0Var = this.B;
        if (kg0Var != null) {
            kg0Var.W(z);
        }
        e();
    }

    public void setCheckedIconVisible(boolean z) {
        kg0 kg0Var = this.B;
        if (kg0Var != null) {
            kg0Var.I(z);
        }
    }

    public void setChipIconVisible(boolean z) {
        kg0 kg0Var = this.B;
        if (kg0Var != null) {
            kg0Var.N(z);
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            c82.r("Please set start drawable using R.attr#chipIcon.");
        } else if (drawable3 == null) {
            super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        } else {
            c82.r("Please set end drawable using R.attr#closeIcon.");
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            c82.r("Please set left drawable using R.attr#chipIcon.");
        } else if (drawable3 == null) {
            super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        } else {
            c82.r("Please set right drawable using R.attr#closeIcon.");
        }
    }

    public void setTextAppearance(o87 o87Var) {
        kg0 kg0Var = this.B;
        if (kg0Var != null) {
            kg0Var.R0.b(o87Var, kg0Var.L0);
        }
        h();
    }

    public void setInternalOnCheckedChangeListener(g34 g34Var) {
    }

    @Override // android.widget.TextView
    public void setTextAppearance(int i) {
        super.setTextAppearance(i);
        kg0 kg0Var = this.B;
        if (kg0Var != null) {
            Context context = kg0Var.L0;
            kg0Var.R0.b(new o87(context, i), context);
        }
        h();
    }

    public Chip(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.testranker.android.R.attr.chipStyle);
    }

    public Chip(Context context) {
        this(context, null);
    }
}
