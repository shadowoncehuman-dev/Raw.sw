package com.google.android.material.button;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Parcelable;
import android.text.Layout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.StateSet;
import android.util.TypedValue;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.Checkable;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import defpackage.ek8;
import defpackage.l70;
import defpackage.ue;
import defpackage.w24;
import defpackage.ym6;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class MaterialButton extends ue implements Checkable, ym6 {
    public static final int[] n0 = {R.attr.state_checkable};
    public static final int[] o0 = {R.attr.state_checked};
    public static final r24 p0 = new r24();
    public final x24 A;
    public final LinkedHashSet B;
    public s24 C;
    public PorterDuff.Mode D;
    public ColorStateList E;
    public Drawable F;
    public PorterDuff.Mode G;
    public ColorStateList H;
    public Drawable I;
    public boolean J;
    public String K;
    public int L;
    public int M;
    public int N;
    public int O;
    public int P;
    public int Q;
    public boolean R;
    public boolean S;
    public int T;
    public int U;
    public int V;
    public float W;
    public int a0;
    public int b0;
    public LinearLayout.LayoutParams c0;
    public boolean d0;
    public int e0;
    public boolean f0;
    public int g0;
    public uz6 h0;
    public int i0;
    public u24 j0;
    public float k0;
    public float l0;
    public nv6 m0;

    public MaterialButton(Context context, AttributeSet attributeSet, int i) {
        super(a51.w(i, com.testranker.android.R.style.Widget_MaterialComponents_Button, context, attributeSet, new int[]{com.testranker.android.R.attr.materialSizeOverlay}), attributeSet, i);
        this.B = new LinkedHashSet();
        this.R = false;
        this.S = false;
        this.V = Integer.MIN_VALUE;
        this.W = -2.1474836E9f;
        this.a0 = Integer.MIN_VALUE;
        this.b0 = Integer.MIN_VALUE;
        this.g0 = Integer.MIN_VALUE;
        this.j0 = u24.A;
        Context context2 = getContext();
        TypedArray typedArrayW = oc8.w(context2, attributeSet, vh5.p, i, com.testranker.android.R.style.Widget_MaterialComponents_Button, new int[0]);
        this.O = typedArrayW.getDimensionPixelSize(13, 0);
        int i2 = typedArrayW.getInt(16, -1);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        this.D = ml6.F(i2, mode);
        this.E = vj8.j(getContext(), typedArrayW, 15);
        this.F = vj8.l(getContext(), typedArrayW, 11);
        this.T = typedArrayW.getInteger(12, 1);
        this.L = typedArrayW.getDimensionPixelSize(14, 0);
        this.G = ml6.F(typedArrayW.getInt(22, -1), mode);
        this.H = vj8.j(getContext(), typedArrayW, 21);
        this.U = typedArrayW.getInteger(20, 3);
        Drawable drawableL = vj8.l(getContext(), typedArrayW, 19);
        this.I = drawableL;
        this.J = drawableL == null;
        yl6 yl6VarF = sz6.f(context2, typedArrayW, 23);
        yl6VarF = yl6VarF == null ? am6.g(context2, attributeSet, i, com.testranker.android.R.style.Widget_MaterialComponents_Button).a() : yl6VarF;
        boolean z = typedArrayW.getBoolean(17, false);
        x24 x24Var = new x24(this, yl6VarF);
        this.A = x24Var;
        x24Var.e = typedArrayW.getDimensionPixelOffset(2, 0);
        x24Var.f = typedArrayW.getDimensionPixelOffset(3, 0);
        x24Var.g = typedArrayW.getDimensionPixelOffset(4, 0);
        x24Var.h = typedArrayW.getDimensionPixelOffset(5, 0);
        if (typedArrayW.hasValue(9)) {
            int dimensionPixelSize = typedArrayW.getDimensionPixelSize(9, -1);
            x24Var.i = dimensionPixelSize;
            x24Var.b = x24Var.b.a(dimensionPixelSize);
            x24Var.d();
            x24Var.r = true;
        }
        x24Var.j = typedArrayW.getDimensionPixelSize(26, 0);
        x24Var.k = ml6.F(typedArrayW.getInt(8, -1), mode);
        x24Var.l = vj8.j(getContext(), typedArrayW, 7);
        x24Var.m = vj8.j(getContext(), typedArrayW, 25);
        x24Var.n = vj8.j(getContext(), typedArrayW, 18);
        x24Var.s = typedArrayW.getBoolean(6, false);
        x24Var.v = typedArrayW.getDimensionPixelSize(10, 0);
        x24Var.t = typedArrayW.getBoolean(27, true);
        int paddingStart = getPaddingStart();
        int paddingTop = getPaddingTop();
        int paddingEnd = getPaddingEnd();
        int paddingBottom = getPaddingBottom();
        if (typedArrayW.hasValue(0)) {
            x24Var.q = true;
            setSupportBackgroundTintList(x24Var.l);
            setSupportBackgroundTintMode(x24Var.k);
        } else {
            x24Var.c();
        }
        setPaddingRelative(paddingStart + x24Var.e, paddingTop + x24Var.g, paddingEnd + x24Var.f, paddingBottom + x24Var.h);
        setCheckedInternal(typedArrayW.getBoolean(1, false));
        if (yl6VarF instanceof sz6) {
            x24Var.c = f();
            if (x24Var.b instanceof sz6) {
                x24Var.d();
            }
        }
        setOpticalCenterEnabled(z);
        typedArrayW.recycle();
        setCompoundDrawablePadding(this.O);
        u(this.F != null);
        x(this.I != null);
    }

    public static /* synthetic */ void a(MaterialButton materialButton) {
        materialButton.e0 = materialButton.getOpticalCenterShift();
        materialButton.w();
        materialButton.invalidate();
    }

    private Layout.Alignment getActualTextAlignment() {
        int textAlignment = getTextAlignment();
        if (textAlignment == 1) {
            return getGravityTextAlignment();
        }
        if (textAlignment == 6 || textAlignment == 3) {
            return Layout.Alignment.ALIGN_OPPOSITE;
        }
        return textAlignment != 4 ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_CENTER;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getDisplayedWidthIncrease() {
        return this.k0;
    }

    private Layout.Alignment getGravityTextAlignment() {
        int gravity = getGravity() & 8388615;
        if (gravity != 1) {
            return (gravity == 5 || gravity == 8388613) ? Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL;
        }
        return Layout.Alignment.ALIGN_CENTER;
    }

    private int getOpticalCenterShift() {
        m34 m34VarA;
        if (this.d0 && this.f0 && (m34VarA = this.A.a(false)) != null) {
            return (int) (m34VarA.h() * 0.11f);
        }
        return 0;
    }

    private int getTextHeight() {
        if (getLineCount() > 1) {
            return getLayout().getHeight();
        }
        TextPaint paint = getPaint();
        String string = getText().toString();
        if (getTransformationMethod() != null) {
            string = getTransformationMethod().getTransformation(string, this).toString();
        }
        Rect rect = new Rect();
        paint.getTextBounds(string, 0, string.length(), rect);
        return Math.min(rect.height(), getLayout().getHeight());
    }

    private int getTextLayoutWidth() {
        int lineCount = getLineCount();
        float fMax = 0.0f;
        for (int i = 0; i < lineCount; i++) {
            fMax = Math.max(fMax, getLayout().getLineWidth(i));
        }
        return (int) Math.ceil(fMax);
    }

    private void setCheckedInternal(boolean z) {
        if (!k() || this.R == z) {
            return;
        }
        this.R = z;
        refreshDrawableState();
        if (getParent() instanceof MaterialButtonToggleGroup) {
            MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) getParent();
            boolean z2 = this.R;
            if (!materialButtonToggleGroup.K) {
                materialButtonToggleGroup.l(getId(), z2);
            }
        }
        if (this.S) {
            return;
        }
        this.S = true;
        Iterator it = this.B.iterator();
        if (it.hasNext()) {
            throw pa3.f(it);
        }
        this.S = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDisplayedWidthIncrease(float f) {
        if (this.k0 != f) {
            this.k0 = f;
            w();
            invalidate();
            if (getParent() instanceof w24) {
                w24 w24Var = (w24) getParent();
                int i = (int) this.k0;
                int iIndexOfChild = w24Var.indexOfChild(this);
                if (iIndexOfChild < 0) {
                    return;
                }
                MaterialButton materialButtonH = w24Var.h(iIndexOfChild);
                MaterialButton materialButtonG = w24Var.g(iIndexOfChild);
                if (materialButtonH == null && materialButtonG == null) {
                    return;
                }
                if (materialButtonH == null) {
                    materialButtonG.setDisplayedWidthDecrease(i);
                }
                if (materialButtonG == null) {
                    materialButtonH.setDisplayedWidthDecrease(i);
                }
                if (materialButtonH == null || materialButtonG == null) {
                    return;
                }
                materialButtonH.setDisplayedWidthDecrease(i / 2);
                materialButtonG.setDisplayedWidthDecrease((i + 1) / 2);
            }
        }
    }

    public final boolean d() {
        if (m() && p()) {
            return true;
        }
        if (l() && o()) {
            return true;
        }
        return n() && q();
    }

    public final boolean e(int i) {
        Layout.Alignment actualTextAlignment = getActualTextAlignment();
        return i == 1 || i == 3 || (i == 2 && actualTextAlignment == Layout.Alignment.ALIGN_NORMAL) || (i == 4 && actualTextAlignment == Layout.Alignment.ALIGN_OPPOSITE);
    }

    public final ov6 f() {
        Context context = getContext();
        TypedValue typedValueZ = oc8.z(context, com.testranker.android.R.attr.motionSpringFastSpatial);
        int[] iArr = vh5.z;
        TypedArray typedArrayObtainStyledAttributes = typedValueZ == null ? context.obtainStyledAttributes(null, iArr, 0, com.testranker.android.R.style.Motion_Material3_Spring_Standard_Fast_Spatial) : context.obtainStyledAttributes(typedValueZ.resourceId, iArr);
        ov6 ov6Var = new ov6();
        try {
            float f = typedArrayObtainStyledAttributes.getFloat(1, Float.MIN_VALUE);
            if (f == Float.MIN_VALUE) {
                throw new IllegalArgumentException("A MaterialSpring style must have stiffness value.");
            }
            float f2 = typedArrayObtainStyledAttributes.getFloat(0, Float.MIN_VALUE);
            if (f2 == Float.MIN_VALUE) {
                throw new IllegalArgumentException("A MaterialSpring style must have a damping value.");
            }
            ov6Var.b(f);
            ov6Var.a(f2);
            typedArrayObtainStyledAttributes.recycle();
            return ov6Var;
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    public final int g(int i, int i2) {
        int intrinsicWidth;
        int intrinsicWidth2;
        Drawable drawable = this.F;
        if (drawable != null) {
            intrinsicWidth = this.L;
            if (intrinsicWidth == 0) {
                intrinsicWidth = drawable.getIntrinsicWidth();
            }
        } else {
            intrinsicWidth = 0;
        }
        Drawable drawable2 = this.I;
        if (drawable2 != null) {
            intrinsicWidth2 = this.L;
            if (intrinsicWidth2 == 0) {
                intrinsicWidth2 = drawable2.getIntrinsicWidth();
            }
        } else {
            intrinsicWidth2 = 0;
        }
        int textLayoutWidth = (((((i - getTextLayoutWidth()) - getPaddingEnd()) - intrinsicWidth) - intrinsicWidth2) - this.O) - getPaddingStart();
        if (getActualTextAlignment() == Layout.Alignment.ALIGN_CENTER) {
            textLayoutWidth /= 2;
        }
        return (getLayoutDirection() == 1) != (i2 == 4) ? -textLayoutWidth : textLayoutWidth;
    }

    public String getA11yClassName() {
        if (TextUtils.isEmpty(this.K)) {
            return (k() ? CompoundButton.class : Button.class).getName();
        }
        return this.K;
    }

    public int getAllowedWidthDecrease() {
        return this.g0;
    }

    @Override // android.view.View
    public ColorStateList getBackgroundTintList() {
        return getSupportBackgroundTintList();
    }

    @Override // android.view.View
    public PorterDuff.Mode getBackgroundTintMode() {
        return getSupportBackgroundTintMode();
    }

    public int getCornerRadius() {
        if (r()) {
            return this.A.i;
        }
        return 0;
    }

    public ov6 getCornerSpringForce() {
        return this.A.c;
    }

    public Drawable getIcon() {
        return this.F;
    }

    public int getIconGravity() {
        return this.T;
    }

    public int getIconPadding() {
        return this.O;
    }

    public int getIconSize() {
        return this.L;
    }

    public ColorStateList getIconTint() {
        return this.E;
    }

    public PorterDuff.Mode getIconTintMode() {
        return this.D;
    }

    public int getInsetBottom() {
        return this.A.h;
    }

    public int getInsetTop() {
        return this.A.g;
    }

    public ColorStateList getRippleColor() {
        if (r()) {
            return this.A.n;
        }
        return null;
    }

    public Drawable getSecondaryIcon() {
        return this.I;
    }

    public int getSecondaryIconGravity() {
        return this.U;
    }

    public ColorStateList getSecondaryIconTint() {
        return this.H;
    }

    public PorterDuff.Mode getSecondaryIconTintMode() {
        return this.G;
    }

    public yl6 getShapeAppearance() {
        if (r()) {
            return this.A.b;
        }
        a66.m("Attempted to get ShapeAppearance from a MaterialButton which has an overwritten background.");
        return null;
    }

    public am6 getShapeAppearanceModel() {
        if (r()) {
            return this.A.b.c();
        }
        a66.m("Attempted to get ShapeAppearanceModel from a MaterialButton which has an overwritten background.");
        return null;
    }

    public ColorStateList getStrokeColor() {
        if (r()) {
            return this.A.m;
        }
        return null;
    }

    public int getStrokeWidth() {
        if (r()) {
            return this.A.j;
        }
        return 0;
    }

    @Override // defpackage.ue
    public ColorStateList getSupportBackgroundTintList() {
        return r() ? this.A.l : super.getSupportBackgroundTintList();
    }

    @Override // defpackage.ue
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        return r() ? this.A.k : super.getSupportBackgroundTintMode();
    }

    public final int h(int i, int i2) {
        return Math.max(0, (((((i - getTextHeight()) - getPaddingTop()) - i2) - this.O) - getPaddingBottom()) / 2);
    }

    public final Drawable i(int i) {
        if (i == 0) {
            if (this.I == null || !p()) {
                return null;
            }
            return this.I;
        }
        if (i == 1) {
            if (this.I == null || !q()) {
                return null;
            }
            return this.I;
        }
        if (i == 2 && this.I != null && o()) {
            return this.I;
        }
        return null;
    }

    @Override // android.widget.Checkable
    public final boolean isChecked() {
        return this.R;
    }

    public final Drawable j(int i) {
        if (i == 0) {
            if (this.F == null || !m()) {
                return null;
            }
            return this.F;
        }
        if (i == 1) {
            if (this.F == null || !l()) {
                return null;
            }
            return this.F;
        }
        if (i == 2 && this.F != null && l()) {
            return this.F;
        }
        return null;
    }

    public final boolean k() {
        x24 x24Var = this.A;
        return x24Var != null && x24Var.s;
    }

    public final boolean l() {
        int i = this.T;
        return i == 3 || i == 4;
    }

    public final boolean m() {
        int i = this.T;
        return i == 1 || i == 2;
    }

    public final boolean n() {
        int i = this.T;
        return i == 16 || i == 32;
    }

    public final boolean o() {
        int i = this.U;
        return i == 3 || i == 4;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (r()) {
            ek8.J(this, this.A.a(false));
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i + 2);
        if (k()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, n0);
        }
        if (this.R) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, o0);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // defpackage.ue, android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(getA11yClassName());
        accessibilityEvent.setChecked(this.R);
    }

    @Override // defpackage.ue, android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(getA11yClassName());
        accessibilityNodeInfo.setCheckable(k());
        accessibilityNodeInfo.setChecked(this.R);
        accessibilityNodeInfo.setClickable(isClickable());
    }

    @Override // defpackage.ue, android.widget.TextView, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        super.onLayout(z, i, i2, i3, i4);
        v(getMeasuredWidth(), getMeasuredHeight());
        y(getMeasuredWidth(), getMeasuredHeight());
        int i6 = getResources().getConfiguration().orientation;
        if (this.V != i6) {
            this.V = i6;
            this.W = -2.1474836E9f;
        }
        if (this.W == -2.1474836E9f) {
            this.W = getMeasuredWidth();
            if (this.c0 == null && (getParent() instanceof w24) && ((w24) getParent()).getButtonSizeChange() != null) {
                this.c0 = (LinearLayout.LayoutParams) getLayoutParams();
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(this.c0);
                layoutParams.width = (int) this.W;
                setLayoutParams(layoutParams);
            }
        }
        boolean z2 = false;
        if (this.g0 == Integer.MIN_VALUE) {
            if (this.F == null) {
                i5 = 0;
            } else {
                int iconPadding = getIconPadding();
                int intrinsicWidth = this.L;
                if (intrinsicWidth == 0) {
                    intrinsicWidth = this.F.getIntrinsicWidth();
                }
                i5 = iconPadding + intrinsicWidth;
            }
            this.g0 = (getMeasuredWidth() - getTextLayoutWidth()) - i5;
        }
        if (this.a0 == Integer.MIN_VALUE) {
            this.a0 = getPaddingStart();
        }
        if (this.b0 == Integer.MIN_VALUE) {
            this.b0 = getPaddingEnd();
        }
        if ((getParent() instanceof w24) && ((w24) getParent()).getOrientation() == 0) {
            z2 = true;
        }
        this.f0 = z2;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof t24)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        t24 t24Var = (t24) parcelable;
        super.onRestoreInstanceState(t24Var.x);
        setChecked(t24Var.z);
    }

    @Override // android.widget.TextView, android.view.View
    public final Parcelable onSaveInstanceState() {
        t24 t24Var = new t24(super.onSaveInstanceState());
        t24Var.z = this.R;
        return t24Var;
    }

    @Override // defpackage.ue, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        v(getMeasuredWidth(), getMeasuredHeight());
        y(getMeasuredWidth(), getMeasuredHeight());
    }

    public final boolean p() {
        int i = this.U;
        return i == 1 || i == 2;
    }

    @Override // android.view.View
    public final boolean performClick() {
        boolean z;
        if (isEnabled() && this.A.t) {
            toggle();
            z = true;
        } else {
            z = false;
        }
        boolean zPerformClick = super.performClick();
        if (z && !zPerformClick) {
            playSoundEffect(0);
        }
        return zPerformClick;
    }

    public final boolean q() {
        int i = this.U;
        return i == 16 || i == 32;
    }

    public final boolean r() {
        x24 x24Var = this.A;
        return (x24Var == null || x24Var.q) ? false : true;
    }

    @Override // android.view.View
    public final void refreshDrawableState() {
        super.refreshDrawableState();
        if (this.F != null) {
            if (this.F.setState(getDrawableState())) {
                invalidate();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:46:0x0093 */
    /* JADX WARN: Code duplicated, block: B:53:? */
    public final void s(boolean z) {
        int i;
        if (this.h0 == null) {
            return;
        }
        if (this.m0 == null) {
            nv6 nv6Var = new nv6(this, p0);
            this.m0 = nv6Var;
            nv6Var.m = f();
        }
        if (this.f0) {
            int iOrdinal = this.j0.ordinal();
            int i2 = 0;
            int i3 = (iOrdinal == 1 || iOrdinal == 2) ? this.i0 / 2 : iOrdinal != 3 ? 0 : this.i0;
            uz6 uz6Var = this.h0;
            int[] drawableState = getDrawableState();
            int[][] iArr = uz6Var.c;
            int i4 = 0;
            while (true) {
                i = -1;
                if (i4 >= uz6Var.a) {
                    i4 = -1;
                    break;
                } else if (StateSet.stateSetMatches(iArr[i4], drawableState)) {
                    break;
                } else {
                    i4++;
                }
            }
            if (i4 < 0) {
                int[] iArr2 = StateSet.WILD_CARD;
                int[][] iArr3 = uz6Var.c;
                for (int i5 = 0; i5 < uz6Var.a; i5++) {
                    if (StateSet.stateSetMatches(iArr3[i5], iArr2)) {
                        i = i5;
                        break;
                    }
                }
                i4 = i;
            }
            tz6 tz6Var = (tz6) (i4 < 0 ? uz6Var.b : uz6Var.d[i4]).x;
            int width = getWidth();
            float f = tz6Var.b;
            int i6 = tz6Var.a;
            if (i6 != 1) {
                if (i6 == 2) {
                }
                this.m0.a(Math.min(i3, i2));
                if (z) {
                    this.m0.d();
                }
            }
            f *= width;
            i2 = (int) f;
            this.m0.a(Math.min(i3, i2));
            if (z) {
                this.m0.d();
            }
        }
    }

    public void setA11yClassName(String str) {
        this.K = str;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        if (!r()) {
            super.setBackgroundColor(i);
            return;
        }
        x24 x24Var = this.A;
        if (x24Var.a(false) != null) {
            x24Var.a(false).setTint(i);
        }
    }

    @Override // defpackage.ue, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (!r()) {
            super.setBackgroundDrawable(drawable);
            return;
        }
        if (drawable == getBackground()) {
            getBackground().setState(drawable.getState());
            return;
        }
        Log.w("MaterialButton", "MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled");
        x24 x24Var = this.A;
        x24Var.q = true;
        MaterialButton materialButton = x24Var.a;
        materialButton.setSupportBackgroundTintList(x24Var.l);
        materialButton.setSupportBackgroundTintMode(x24Var.k);
        super.setBackgroundDrawable(drawable);
    }

    @Override // defpackage.ue, android.view.View
    public void setBackgroundResource(int i) {
        setBackgroundDrawable(i != 0 ? l70.o(getContext(), i) : null);
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        setSupportBackgroundTintList(colorStateList);
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        setSupportBackgroundTintMode(mode);
    }

    public void setCheckable(boolean z) {
        if (r()) {
            this.A.s = z;
        }
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z) {
        setCheckedInternal(z);
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablePadding(int i) {
        if (getCompoundDrawablePadding() != i) {
            this.W = -2.1474836E9f;
        }
        super.setCompoundDrawablePadding(i);
    }

    public void setCornerRadius(int i) {
        if (r()) {
            x24 x24Var = this.A;
            if (x24Var.r && x24Var.i == i) {
                return;
            }
            x24Var.i = i;
            x24Var.r = true;
            x24Var.b = x24Var.b.a(i);
            x24Var.d();
        }
    }

    public void setCornerRadiusResource(int i) {
        if (r()) {
            setCornerRadius(getResources().getDimensionPixelSize(i));
        }
    }

    public void setCornerSpringForce(ov6 ov6Var) {
        x24 x24Var = this.A;
        x24Var.c = ov6Var;
        if (x24Var.b instanceof sz6) {
            x24Var.d();
        }
    }

    public void setDisplayedWidthDecrease(int i) {
        this.l0 = Math.min(i, this.g0);
        w();
        invalidate();
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        if (r()) {
            this.A.a(false).p(f);
        }
    }

    public void setIcon(Drawable drawable) {
        if (this.F == drawable || t(new q24(this, drawable, 1))) {
            return;
        }
        this.W = -2.1474836E9f;
        this.F = drawable;
        u(true);
        v(getMeasuredWidth(), getMeasuredHeight());
    }

    public void setIconGravity(int i) {
        if (this.T != i) {
            if (this.F != null && this.I != null && d()) {
                p70.s("iconGravity cannot have the same alignment as secondaryIconGravity");
            } else {
                this.T = i;
                v(getMeasuredWidth(), getMeasuredHeight());
            }
        }
    }

    public void setIconPadding(int i) {
        if (this.O != i) {
            this.O = i;
            setCompoundDrawablePadding(i);
        }
    }

    public void setIconResource(int i) {
        setIcon(i != 0 ? l70.o(getContext(), i) : null);
    }

    public void setIconSize(int i) {
        if (i < 0) {
            p70.s("iconSize cannot be less than 0");
            return;
        }
        if (this.L == i || t(new po(i, 4, this))) {
            return;
        }
        this.W = -2.1474836E9f;
        this.L = i;
        u(true);
        x(true);
    }

    public void setIconTint(ColorStateList colorStateList) {
        if (this.E != colorStateList) {
            this.E = colorStateList;
            u(false);
        }
    }

    public void setIconTintMode(PorterDuff.Mode mode) {
        if (this.D != mode) {
            this.D = mode;
            u(false);
        }
    }

    public void setIconTintResource(int i) {
        setIconTint(lq7.y(getContext(), i));
    }

    public void setInsetBottom(int i) {
        x24 x24Var = this.A;
        x24Var.b(x24Var.g, i);
    }

    public void setInsetTop(int i) {
        x24 x24Var = this.A;
        x24Var.b(i, x24Var.h);
    }

    public void setInternalBackground(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
    }

    public void setOnPressedChangeListenerInternal(s24 s24Var) {
        this.C = s24Var;
    }

    public void setOpticalCenterEnabled(boolean z) {
        if (this.d0 != z) {
            this.d0 = z;
            x24 x24Var = this.A;
            if (z) {
                js jsVar = new js(26, this);
                x24Var.d = jsVar;
                m34 m34VarA = x24Var.a(false);
                if (m34VarA != null) {
                    m34VarA.b0 = jsVar;
                }
            } else {
                x24Var.d = null;
                m34 m34VarA2 = x24Var.a(false);
                if (m34VarA2 != null) {
                    m34VarA2.b0 = null;
                }
            }
            post(new lt1(21, this));
        }
    }

    @Override // android.view.View
    public void setPressed(boolean z) {
        s24 s24Var = this.C;
        if (s24Var != null) {
            ((MaterialButtonToggleGroup) ((j18) s24Var).y).invalidate();
        }
        super.setPressed(z);
        s(false);
    }

    public void setRippleColor(ColorStateList colorStateList) {
        if (r()) {
            x24 x24Var = this.A;
            MaterialButton materialButton = x24Var.a;
            if (x24Var.n != colorStateList) {
                x24Var.n = colorStateList;
                if (materialButton.getBackground() instanceof RippleDrawable) {
                    ((RippleDrawable) materialButton.getBackground()).setColor(x56.b(colorStateList));
                }
            }
        }
    }

    public void setRippleColorResource(int i) {
        if (r()) {
            setRippleColor(lq7.y(getContext(), i));
        }
    }

    public void setSecondaryIcon(Drawable drawable) {
        if (this.I == drawable || t(new q24(this, drawable, 0))) {
            return;
        }
        this.W = -2.1474836E9f;
        this.I = drawable;
        this.J = false;
        x(true);
        y(getMeasuredWidth(), getMeasuredHeight());
    }

    public void setSecondaryIconGravity(int i) {
        if (this.U != i) {
            if (this.I != null && this.F != null && d()) {
                p70.s("secondaryIconGravity cannot have the same alignment as iconGravity");
            } else {
                this.U = i;
                y(getMeasuredWidth(), getMeasuredHeight());
            }
        }
    }

    public void setSecondaryIconResource(int i) {
        setSecondaryIcon(i != 0 ? l70.o(getContext(), i) : null);
    }

    public void setSecondaryIconTint(ColorStateList colorStateList) {
        if (this.H != colorStateList) {
            this.H = colorStateList;
            x(false);
        }
    }

    public void setSecondaryIconTintMode(PorterDuff.Mode mode) {
        if (this.G != mode) {
            this.G = mode;
            x(false);
        }
    }

    public void setSecondaryIconTintResource(int i) {
        setSecondaryIconTint(lq7.y(getContext(), i));
    }

    public void setShapeAppearance(yl6 yl6Var) {
        if (!r()) {
            a66.m("Attempted to set ShapeAppearance on a MaterialButton which has an overwritten background.");
            return;
        }
        x24 x24Var = this.A;
        if (x24Var.c == null && yl6Var.m()) {
            x24Var.c = f();
            if (x24Var.b instanceof sz6) {
                x24Var.d();
            }
        }
        x24Var.b = yl6Var;
        x24Var.d();
    }

    @Override // defpackage.ym6
    public void setShapeAppearanceModel(am6 am6Var) {
        if (!r()) {
            a66.m("Attempted to set ShapeAppearanceModel on a MaterialButton which has an overwritten background.");
            return;
        }
        x24 x24Var = this.A;
        x24Var.b = am6Var;
        x24Var.d();
    }

    public void setShouldDrawSurfaceColorStroke(boolean z) {
        if (r()) {
            x24 x24Var = this.A;
            x24Var.p = z;
            x24Var.e();
        }
    }

    public void setSizeChange(uz6 uz6Var) {
        if (this.h0 != uz6Var) {
            this.h0 = uz6Var;
            s(true);
        }
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        if (r()) {
            x24 x24Var = this.A;
            if (x24Var.m != colorStateList) {
                x24Var.m = colorStateList;
                x24Var.e();
            }
        }
    }

    public void setStrokeColorResource(int i) {
        if (r()) {
            setStrokeColor(lq7.y(getContext(), i));
        }
    }

    public void setStrokeWidth(int i) {
        if (r()) {
            x24 x24Var = this.A;
            if (x24Var.j != i) {
                x24Var.j = i;
                x24Var.e();
            }
        }
    }

    public void setStrokeWidthResource(int i) {
        if (r()) {
            setStrokeWidth(getResources().getDimensionPixelSize(i));
        }
    }

    @Override // defpackage.ue
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        if (!r()) {
            super.setSupportBackgroundTintList(colorStateList);
            return;
        }
        x24 x24Var = this.A;
        if (x24Var.l != colorStateList) {
            x24Var.l = colorStateList;
            if (x24Var.a(false) != null) {
                x24Var.a(false).setTintList(x24Var.l);
            }
        }
    }

    @Override // defpackage.ue
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        if (!r()) {
            super.setSupportBackgroundTintMode(mode);
            return;
        }
        x24 x24Var = this.A;
        if (x24Var.k != mode) {
            x24Var.k = mode;
            if (x24Var.a(false) == null || x24Var.k == null) {
                return;
            }
            x24Var.a(false).setTintMode(x24Var.k);
        }
    }

    @Override // android.widget.TextView
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        this.W = -2.1474836E9f;
        super.setText(charSequence, bufferType);
    }

    @Override // android.view.View
    public void setTextAlignment(int i) {
        super.setTextAlignment(i);
        v(getMeasuredWidth(), getMeasuredHeight());
        y(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // defpackage.ue, android.widget.TextView
    public final void setTextAppearance(Context context, int i) {
        this.W = -2.1474836E9f;
        super.setTextAppearance(context, i);
    }

    @Override // defpackage.ue, android.widget.TextView
    public final void setTextSize(int i, float f) {
        this.W = -2.1474836E9f;
        super.setTextSize(i, f);
    }

    public void setToggleCheckedStateOnClick(boolean z) {
        this.A.t = z;
    }

    @Override // android.widget.TextView
    public void setWidth(int i) {
        this.W = -2.1474836E9f;
        super.setWidth(i);
    }

    public void setWidthChangeDirection(u24 u24Var) {
        if (this.j0 != u24Var) {
            this.j0 = u24Var;
            s(true);
        }
    }

    public void setWidthChangeMax(int i) {
        if (this.i0 != i) {
            this.i0 = i;
            s(true);
        }
    }

    public final boolean t(Runnable runnable) {
        nv6 nv6Var = this.m0;
        if (nv6Var == null || !nv6Var.f) {
            return false;
        }
        post(new j03(this, 3, runnable));
        return true;
    }

    @Override // android.widget.Checkable
    public final void toggle() {
        setChecked(!this.R);
    }

    public final void u(boolean z) {
        Drawable drawable = this.F;
        if (drawable != null) {
            Drawable drawableMutate = drawable.mutate();
            this.F = drawableMutate;
            drawableMutate.setTintList(this.E);
            PorterDuff.Mode mode = this.D;
            if (mode != null) {
                this.F.setTintMode(mode);
            }
            int intrinsicWidth = this.L;
            if (intrinsicWidth == 0) {
                intrinsicWidth = this.F.getIntrinsicWidth();
            }
            int intrinsicHeight = this.L;
            if (intrinsicHeight == 0) {
                intrinsicHeight = this.F.getIntrinsicHeight();
            }
            Drawable drawable2 = this.F;
            int i = this.M;
            int i2 = this.N;
            drawable2.setBounds(i, i2, intrinsicWidth + i, intrinsicHeight + i2);
            this.F.setVisible(true, z);
        }
        if (this.F != null && this.I != null && d()) {
            p70.s("iconGravity cannot have the same alignment as secondaryIconGravity");
            return;
        }
        if (this.F == null && this.I != null && d()) {
            return;
        }
        Drawable[] compoundDrawablesRelative = getCompoundDrawablesRelative();
        boolean z2 = (m() && compoundDrawablesRelative[0] != this.F) || (l() && compoundDrawablesRelative[2] != this.F) || (n() && compoundDrawablesRelative[1] != this.F);
        if (z || z2) {
            if (m()) {
                setCompoundDrawablesRelative(this.F, i(1), i(2), null);
            } else if (l()) {
                setCompoundDrawablesRelative(i(0), i(1), this.F, null);
            } else if (n()) {
                setCompoundDrawablesRelative(i(0), this.F, i(2), null);
            }
        }
    }

    public final void v(int i, int i2) {
        if (this.F == null || getLayout() == null) {
            return;
        }
        if (m() || l()) {
            this.N = 0;
            if (e(this.T)) {
                this.M = 0;
                u(false);
                return;
            }
            int iG = g(i, this.T);
            if (this.M != iG) {
                this.M = iG;
                u(false);
                return;
            }
            return;
        }
        if (n()) {
            this.M = 0;
            if (this.T == 16) {
                this.N = 0;
                u(false);
                return;
            }
            int intrinsicHeight = this.L;
            if (intrinsicHeight == 0) {
                intrinsicHeight = this.F.getIntrinsicHeight();
            }
            int iH = h(i2, intrinsicHeight);
            if (this.N != iH) {
                this.N = iH;
                u(false);
            }
        }
    }

    public final void w() {
        int i = (int) (this.k0 - this.l0);
        int i2 = (i / 2) + this.e0;
        getLayoutParams().width = (int) (this.W + i);
        setPaddingRelative(this.a0 + i2, getPaddingTop(), (this.b0 + i) - i2, getPaddingBottom());
    }

    public final void x(boolean z) {
        Drawable drawable = this.I;
        if (drawable != null) {
            Drawable drawableMutate = drawable.mutate();
            this.I = drawableMutate;
            drawableMutate.setTintList(this.H);
            PorterDuff.Mode mode = this.G;
            if (mode != null) {
                this.I.setTintMode(mode);
            }
            int intrinsicWidth = this.L;
            if (intrinsicWidth == 0) {
                intrinsicWidth = this.I.getIntrinsicWidth();
            }
            int intrinsicHeight = this.L;
            if (intrinsicHeight == 0) {
                intrinsicHeight = this.I.getIntrinsicHeight();
            }
            Drawable drawable2 = this.I;
            int i = this.P;
            int i2 = this.Q;
            drawable2.setBounds(i, i2, intrinsicWidth + i, intrinsicHeight + i2);
            this.I.setVisible(true, z);
        }
        if (this.I != null && this.F != null && d()) {
            p70.s("secondaryIconGravity cannot have the same alignment as iconGravity");
            return;
        }
        if (this.I == null) {
            if (this.J) {
                return;
            }
            if (this.F != null && d()) {
                return;
            }
        }
        Drawable[] compoundDrawablesRelative = getCompoundDrawablesRelative();
        boolean z2 = (p() && compoundDrawablesRelative[0] != this.I) || (o() && compoundDrawablesRelative[2] != this.I) || (q() && compoundDrawablesRelative[1] != this.I);
        if (z || z2) {
            if (p()) {
                setCompoundDrawablesRelative(this.I, j(1), j(2), null);
            } else if (o()) {
                setCompoundDrawablesRelative(j(0), j(1), this.I, null);
            } else if (q()) {
                setCompoundDrawablesRelative(j(0), this.I, j(2), null);
            }
        }
    }

    public final void y(int i, int i2) {
        if (this.I == null || getLayout() == null) {
            return;
        }
        if (p() || o()) {
            this.Q = 0;
            if (e(this.U)) {
                this.P = 0;
                x(false);
                return;
            }
            int iG = g(i, this.U);
            if (this.P != iG) {
                this.P = iG;
                x(false);
                return;
            }
            return;
        }
        if (q()) {
            this.P = 0;
            if (this.U == 16) {
                this.Q = 0;
                x(false);
                return;
            }
            int intrinsicHeight = this.L;
            if (intrinsicHeight == 0) {
                intrinsicHeight = this.I.getIntrinsicHeight();
            }
            int iH = h(i2, intrinsicHeight);
            if (this.Q != iH) {
                this.Q = iH;
                x(false);
            }
        }
    }

    public MaterialButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.testranker.android.R.attr.materialButtonStyle);
    }

    public MaterialButton(Context context) {
        this(context, null);
    }
}
