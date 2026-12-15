package com.google.android.material.textfield;

import android.R;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Parcelable;
import android.text.Editable;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStructure;
import android.view.ViewTreeObserver;
import android.view.animation.LinearInterpolator;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.material.internal.CheckableImageButton;
import defpackage.d97;
import defpackage.df7;
import defpackage.dm0;
import defpackage.dr0;
import defpackage.e97;
import defpackage.ek8;
import defpackage.eo7;
import defpackage.es1;
import defpackage.l70;
import io.sentry.a2;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class TextInputLayout extends LinearLayout implements ViewTreeObserver.OnGlobalLayoutListener {
    public static final int[][] a1 = {new int[]{R.attr.state_pressed}, new int[0]};
    public final int A;
    public ColorDrawable A0;
    public EditText B;
    public int B0;
    public CharSequence C;
    public final LinkedHashSet C0;
    public int D;
    public ColorDrawable D0;
    public int E;
    public int E0;
    public int F;
    public Drawable F0;
    public int G;
    public ColorStateList G0;
    public final q43 H;
    public ColorStateList H0;
    public boolean I;
    public int I0;
    public int J;
    public int J0;
    public boolean K;
    public int K0;
    public f97 L;
    public ColorStateList L0;
    public bh M;
    public int M0;
    public int N;
    public int N0;
    public int O;
    public int O0;
    public CharSequence P;
    public int P0;
    public boolean Q;
    public int Q0;
    public bh R;
    public int R0;
    public ColorStateList S;
    public boolean S0;
    public int T;
    public final yk0 T0;
    public s12 U;
    public boolean U0;
    public s12 V;
    public boolean V0;
    public ColorStateList W;
    public ValueAnimator W0;
    public boolean X0;
    public boolean Y0;
    public boolean Z0;
    public ColorStateList a0;
    public ColorStateList b0;
    public ColorStateList c0;
    public boolean d0;
    public CharSequence e0;
    public boolean f0;
    public m34 g0;
    public m34 h0;
    public StateListDrawable i0;
    public boolean j0;
    public m34 k0;
    public m34 l0;
    public am6 m0;
    public boolean n0;
    public final int o0;
    public int p0;
    public int q0;
    public int r0;
    public int s0;
    public int t0;
    public int u0;
    public int v0;
    public final Rect w0;
    public final FrameLayout x;
    public final Rect x0;
    public final az6 y;
    public final RectF y0;
    public final fs1 z;
    public Typeface z0;

    public TextInputLayout(Context context, AttributeSet attributeSet, int i) {
        super(a51.x(context, attributeSet, i, com.testranker.android.R.style.Widget_Design_TextInputLayout), attributeSet, i);
        this.D = -1;
        this.E = -1;
        this.F = -1;
        this.G = -1;
        this.H = new q43(this);
        this.L = new a66(18);
        this.w0 = new Rect();
        this.x0 = new Rect();
        this.y0 = new RectF();
        this.C0 = new LinkedHashSet();
        yk0 yk0Var = new yk0(this);
        this.T0 = yk0Var;
        this.Z0 = false;
        Context context2 = getContext();
        setOrientation(1);
        setWillNotDraw(false);
        setAddStatesFromChildren(true);
        FrameLayout frameLayout = new FrameLayout(context2);
        this.x = frameLayout;
        frameLayout.setAddStatesFromChildren(true);
        LinearInterpolator linearInterpolator = ic.a;
        yk0Var.X = linearInterpolator;
        yk0Var.l(false);
        yk0Var.W = linearInterpolator;
        yk0Var.l(false);
        yk0Var.s(8388659);
        zu4 zu4VarX = oc8.x(context2, attributeSet, vh5.M, i, com.testranker.android.R.style.Widget_Design_TextInputLayout, new int[]{22, 20, 40, 45, 50});
        az6 az6Var = new az6(this, zu4VarX);
        this.y = az6Var;
        TypedArray typedArray = (TypedArray) zu4VarX.z;
        this.d0 = typedArray.getBoolean(48, true);
        setHint(typedArray.getText(4));
        this.V0 = typedArray.getBoolean(47, true);
        this.U0 = typedArray.getBoolean(42, true);
        if (typedArray.hasValue(6)) {
            setMinEms(typedArray.getInt(6, -1));
        } else if (typedArray.hasValue(3)) {
            setMinWidth(typedArray.getDimensionPixelSize(3, -1));
        }
        if (typedArray.hasValue(5)) {
            setMaxEms(typedArray.getInt(5, -1));
        } else if (typedArray.hasValue(2)) {
            setMaxWidth(typedArray.getDimensionPixelSize(2, -1));
        }
        this.m0 = am6.g(context2, attributeSet, i, com.testranker.android.R.style.Widget_Design_TextInputLayout).a();
        this.o0 = context2.getResources().getDimensionPixelOffset(com.testranker.android.R.dimen.mtrl_textinput_box_label_cutout_padding);
        this.q0 = typedArray.getDimensionPixelOffset(9, 0);
        this.A = getResources().getDimensionPixelSize(com.testranker.android.R.dimen.m3_multiline_hint_filled_text_extra_space);
        this.s0 = typedArray.getDimensionPixelSize(16, context2.getResources().getDimensionPixelSize(com.testranker.android.R.dimen.mtrl_textinput_box_stroke_width_default));
        this.t0 = typedArray.getDimensionPixelSize(17, context2.getResources().getDimensionPixelSize(com.testranker.android.R.dimen.mtrl_textinput_box_stroke_width_focused));
        this.r0 = this.s0;
        float dimension = typedArray.getDimension(13, -1.0f);
        float dimension2 = typedArray.getDimension(12, -1.0f);
        float dimension3 = typedArray.getDimension(10, -1.0f);
        float dimension4 = typedArray.getDimension(11, -1.0f);
        zl6 zl6VarJ = this.m0.j();
        if (dimension >= 0.0f) {
            zl6VarJ.e = new b1(dimension);
        }
        if (dimension2 >= 0.0f) {
            zl6VarJ.f = new b1(dimension2);
        }
        if (dimension3 >= 0.0f) {
            zl6VarJ.g = new b1(dimension3);
        }
        if (dimension4 >= 0.0f) {
            zl6VarJ.h = new b1(dimension4);
        }
        this.m0 = zl6VarJ.a();
        ColorStateList colorStateListI = vj8.i(context2, zu4VarX, 7);
        if (colorStateListI != null) {
            int defaultColor = colorStateListI.getDefaultColor();
            this.M0 = defaultColor;
            this.v0 = defaultColor;
            if (colorStateListI.isStateful()) {
                this.N0 = colorStateListI.getColorForState(new int[]{-16842910}, -1);
                this.O0 = colorStateListI.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
                this.P0 = colorStateListI.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
            } else {
                this.O0 = this.M0;
                ColorStateList colorStateListY = lq7.y(context2, com.testranker.android.R.color.mtrl_filled_background_color);
                this.N0 = colorStateListY.getColorForState(new int[]{-16842910}, -1);
                this.P0 = colorStateListY.getColorForState(new int[]{R.attr.state_hovered}, -1);
            }
        } else {
            this.v0 = 0;
            this.M0 = 0;
            this.N0 = 0;
            this.O0 = 0;
            this.P0 = 0;
        }
        if (typedArray.hasValue(1)) {
            ColorStateList colorStateListD = zu4VarX.d(1);
            this.H0 = colorStateListD;
            this.G0 = colorStateListD;
        }
        ColorStateList colorStateListI2 = vj8.i(context2, zu4VarX, 14);
        this.K0 = typedArray.getColor(14, 0);
        this.I0 = context2.getColor(com.testranker.android.R.color.mtrl_textinput_default_box_stroke_color);
        this.Q0 = context2.getColor(com.testranker.android.R.color.mtrl_textinput_disabled_color);
        this.J0 = context2.getColor(com.testranker.android.R.color.mtrl_textinput_hovered_box_stroke_color);
        if (colorStateListI2 != null) {
            setBoxStrokeColorStateList(colorStateListI2);
        }
        if (typedArray.hasValue(15)) {
            setBoxStrokeErrorColor(vj8.i(context2, zu4VarX, 15));
        }
        if (typedArray.getResourceId(50, -1) != -1) {
            setHintTextAppearance(typedArray.getResourceId(50, 0));
        }
        this.b0 = zu4VarX.d(24);
        this.c0 = zu4VarX.d(25);
        int resourceId = typedArray.getResourceId(40, 0);
        CharSequence text = typedArray.getText(35);
        int i2 = typedArray.getInt(34, 1);
        boolean z = typedArray.getBoolean(36, false);
        int resourceId2 = typedArray.getResourceId(45, 0);
        boolean z2 = typedArray.getBoolean(44, false);
        CharSequence text2 = typedArray.getText(43);
        int resourceId3 = typedArray.getResourceId(58, 0);
        CharSequence text3 = typedArray.getText(57);
        boolean z3 = typedArray.getBoolean(18, false);
        setCounterMaxLength(typedArray.getInt(19, -1));
        this.O = typedArray.getResourceId(22, 0);
        this.N = typedArray.getResourceId(20, 0);
        setBoxBackgroundMode(typedArray.getInt(8, 0));
        setErrorContentDescription(text);
        setErrorAccessibilityLiveRegion(i2);
        setCounterOverflowTextAppearance(this.N);
        setHelperTextTextAppearance(resourceId2);
        setErrorTextAppearance(resourceId);
        setCounterTextAppearance(this.O);
        setPlaceholderText(text3);
        setPlaceholderTextAppearance(resourceId3);
        if (typedArray.hasValue(41)) {
            setErrorTextColor(zu4VarX.d(41));
        }
        if (typedArray.hasValue(46)) {
            setHelperTextColor(zu4VarX.d(46));
        }
        if (typedArray.hasValue(51)) {
            setHintTextColor(zu4VarX.d(51));
        }
        if (typedArray.hasValue(23)) {
            setCounterTextColor(zu4VarX.d(23));
        }
        if (typedArray.hasValue(21)) {
            setCounterOverflowTextColor(zu4VarX.d(21));
        }
        if (typedArray.hasValue(59)) {
            setPlaceholderTextColor(zu4VarX.d(59));
        }
        fs1 fs1Var = new fs1(this, zu4VarX);
        this.z = fs1Var;
        boolean z4 = typedArray.getBoolean(0, true);
        setHintMaxLines(typedArray.getInt(49, 1));
        zu4VarX.l();
        setImportantForAccessibility(2);
        if (Build.VERSION.SDK_INT >= 26) {
            gu5.x(this);
        }
        frameLayout.addView(az6Var);
        frameLayout.addView(fs1Var);
        addView(frameLayout);
        setEnabled(z4);
        setHelperTextEnabled(z2);
        setErrorEnabled(z);
        setCounterEnabled(z3);
        setHelperText(text2);
    }

    private Drawable getEditTextBoxBackground() {
        EditText editText = this.B;
        if (!(editText instanceof AutoCompleteTextView) || editText.getInputType() != 0) {
            return this.g0;
        }
        EditText editText2 = this.B;
        int iW = qj8.w(editText2.getContext(), oc8.C(editText2, com.testranker.android.R.attr.colorControlHighlight));
        int i = this.p0;
        int[][] iArr = a1;
        if (i != 2) {
            if (i != 1) {
                return null;
            }
            m34 m34Var = this.g0;
            int i2 = this.v0;
            return new RippleDrawable(new ColorStateList(iArr, new int[]{qj8.r(0.1f, iW, i2), i2}), m34Var, m34Var);
        }
        Context context = getContext();
        m34 m34Var2 = this.g0;
        int iW2 = qj8.w(context, oc8.B(com.testranker.android.R.attr.colorSurface, context, "TextInputLayout"));
        m34 m34Var3 = new m34(m34Var2.i());
        int iR = qj8.r(0.1f, iW, iW2);
        m34Var3.q(new ColorStateList(iArr, new int[]{iR, 0}));
        m34Var3.setTint(iW2);
        ColorStateList colorStateList = new ColorStateList(iArr, new int[]{iR, iW2});
        m34 m34Var4 = new m34(m34Var2.i());
        m34Var4.setTint(-1);
        return new LayerDrawable(new Drawable[]{new RippleDrawable(colorStateList, m34Var3, m34Var4), m34Var2});
    }

    private Drawable getOrCreateFilledDropDownMenuBackground() {
        if (this.i0 == null) {
            StateListDrawable stateListDrawable = new StateListDrawable();
            this.i0 = stateListDrawable;
            stateListDrawable.addState(new int[]{R.attr.state_above_anchor}, getOrCreateOutlinedDropDownMenuBackground());
            this.i0.addState(new int[0], h(false));
        }
        return this.i0;
    }

    private Drawable getOrCreateOutlinedDropDownMenuBackground() {
        if (this.h0 == null) {
            this.h0 = h(true);
        }
        return this.h0;
    }

    public static void m(ViewGroup viewGroup, boolean z) {
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            childAt.setEnabled(z);
            if (childAt instanceof ViewGroup) {
                m((ViewGroup) childAt, z);
            }
        }
    }

    private void setEditText(EditText editText) {
        if (this.B != null) {
            p70.s("We already have an EditText, can only have one");
            return;
        }
        if (getEndIconMode() != 3 && !(editText instanceof TextInputEditText)) {
            Log.i("TextInputLayout", "EditText added is not a TextInputEditText. Please switch to using that class instead.");
        }
        this.B = editText;
        int i = this.D;
        if (i != -1) {
            setMinEms(i);
        } else {
            setMinWidth(this.F);
        }
        int i2 = this.E;
        if (i2 != -1) {
            setMaxEms(i2);
        } else {
            setMaxWidth(this.G);
        }
        this.j0 = false;
        k();
        setTextInputAccessibilityDelegate(new e97(this));
        Typeface typeface = this.B.getTypeface();
        yk0 yk0Var = this.T0;
        boolean zT = yk0Var.t(typeface);
        boolean z = yk0Var.z(typeface);
        if (zT || z) {
            yk0Var.l(false);
        }
        yk0Var.y(this.B.getTextSize());
        float letterSpacing = this.B.getLetterSpacing();
        if (yk0Var.h0 != letterSpacing) {
            yk0Var.h0 = letterSpacing;
            yk0Var.l(false);
        }
        int gravity = this.B.getGravity();
        yk0Var.s((gravity & (-113)) | 48);
        yk0Var.x(gravity);
        this.R0 = editText.getMinimumHeight();
        this.B.addTextChangedListener(new c97(this, editText));
        if (this.G0 == null) {
            this.G0 = this.B.getHintTextColors();
        }
        if (this.d0) {
            if (TextUtils.isEmpty(this.e0)) {
                CharSequence hint = this.B.getHint();
                this.C = hint;
                setHint(hint);
                this.B.setHint((CharSequence) null);
            }
            this.f0 = true;
        }
        if (Build.VERSION.SDK_INT >= 29) {
            r();
        }
        if (this.M != null) {
            p(this.B.getText());
        }
        t();
        this.H.b();
        this.y.bringToFront();
        fs1 fs1Var = this.z;
        fs1Var.bringToFront();
        Iterator it = this.C0.iterator();
        while (it.hasNext()) {
            ((es1) it.next()).a(this);
        }
        fs1Var.m();
        if (!isEnabled()) {
            editText.setEnabled(false);
        }
        w(false, true);
    }

    private void setHintInternal(CharSequence charSequence) {
        if (TextUtils.equals(charSequence, this.e0)) {
            return;
        }
        this.e0 = charSequence;
        this.T0.B(charSequence);
        if (this.S0) {
            return;
        }
        l();
    }

    private void setPlaceholderTextEnabled(boolean z) {
        if (this.Q == z) {
            return;
        }
        bh bhVar = this.R;
        if (!z) {
            if (bhVar != null) {
                bhVar.setVisibility(8);
            }
            this.R = null;
        } else if (bhVar != null) {
            this.x.addView(bhVar);
            this.R.setVisibility(0);
        }
        this.Q = z;
    }

    public final void a() {
        if (this.B == null || this.p0 != 1) {
            return;
        }
        if (getHintMaxLines() != 1) {
            EditText editText = this.B;
            editText.setPaddingRelative(editText.getPaddingStart(), (int) (this.T0.g() + this.A), this.B.getPaddingEnd(), getResources().getDimensionPixelSize(com.testranker.android.R.dimen.material_filled_edittext_font_1_3_padding_bottom));
        } else if (getContext().getResources().getConfiguration().fontScale >= 2.0f) {
            EditText editText2 = this.B;
            editText2.setPaddingRelative(editText2.getPaddingStart(), getResources().getDimensionPixelSize(com.testranker.android.R.dimen.material_filled_edittext_font_2_0_padding_top), this.B.getPaddingEnd(), getResources().getDimensionPixelSize(com.testranker.android.R.dimen.material_filled_edittext_font_2_0_padding_bottom));
        } else if (vj8.r(getContext())) {
            EditText editText3 = this.B;
            editText3.setPaddingRelative(editText3.getPaddingStart(), getResources().getDimensionPixelSize(com.testranker.android.R.dimen.material_filled_edittext_font_1_3_padding_top), this.B.getPaddingEnd(), getResources().getDimensionPixelSize(com.testranker.android.R.dimen.material_filled_edittext_font_1_3_padding_bottom));
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (!(view instanceof EditText)) {
            super.addView(view, i, layoutParams);
            return;
        }
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(layoutParams);
        layoutParams2.gravity = (layoutParams2.gravity & (-113)) | 16;
        FrameLayout frameLayout = this.x;
        frameLayout.addView(view, layoutParams2);
        frameLayout.setLayoutParams(layoutParams);
        v();
        setEditText((EditText) view);
    }

    public final void b(float f) {
        yk0 yk0Var = this.T0;
        if (yk0Var.b == f) {
            return;
        }
        if (this.W0 == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.W0 = valueAnimator;
            valueAnimator.setInterpolator(hm5.d0(getContext(), com.testranker.android.R.attr.motionEasingEmphasizedInterpolator, ic.b));
            this.W0.setDuration(hm5.c0(getContext(), com.testranker.android.R.attr.motionDurationMedium4, 167));
            this.W0.addUpdateListener(new a40(3, this));
        }
        this.W0.setFloatValues(yk0Var.b, f);
        this.W0.start();
    }

    public final void c() {
        int i;
        int i2;
        m34 m34Var = this.g0;
        if (m34Var == null) {
            return;
        }
        am6 am6VarI = m34Var.i();
        am6 am6Var = this.m0;
        if (am6VarI != am6Var) {
            this.g0.setShapeAppearanceModel(am6Var);
        }
        if (this.p0 == 2 && (i = this.r0) > -1 && (i2 = this.u0) != 0) {
            m34 m34Var2 = this.g0;
            m34Var2.y.j = i;
            m34Var2.invalidateSelf();
            ColorStateList colorStateListValueOf = ColorStateList.valueOf(i2);
            k34 k34Var = m34Var2.y;
            if (k34Var.d != colorStateListValueOf) {
                k34Var.d = colorStateListValueOf;
                m34Var2.onStateChange(m34Var2.getState());
            }
        }
        int iC = this.v0;
        if (this.p0 == 1) {
            iC = dm0.c(this.v0, qj8.k(getContext(), com.testranker.android.R.attr.colorSurface, 0));
        }
        this.v0 = iC;
        this.g0.q(ColorStateList.valueOf(iC));
        m34 m34Var3 = this.k0;
        if (m34Var3 != null && this.l0 != null) {
            if (this.r0 > -1 && this.u0 != 0) {
                m34Var3.q(this.B.isFocused() ? ColorStateList.valueOf(this.I0) : ColorStateList.valueOf(this.u0));
                this.l0.q(ColorStateList.valueOf(this.u0));
            }
            invalidate();
        }
        u();
    }

    public final Rect d(Rect rect) {
        if (this.B == null) {
            a2.f();
            return null;
        }
        boolean z = getLayoutDirection() == 1;
        int i = rect.bottom;
        Rect rect2 = this.x0;
        rect2.bottom = i;
        int i2 = this.p0;
        if (i2 == 1) {
            rect2.left = i(rect.left, z);
            rect2.top = rect.top + this.q0;
            rect2.right = j(rect.right, z);
            return rect2;
        }
        int i3 = rect.left;
        if (i2 != 2) {
            rect2.left = i(i3, z);
            rect2.top = getPaddingTop();
            rect2.right = j(rect.right, z);
            return rect2;
        }
        rect2.left = this.B.getPaddingLeft() + i3;
        rect2.top = rect.top - e();
        rect2.right = rect.right - this.B.getPaddingRight();
        return rect2;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchProvideAutofillStructure(ViewStructure viewStructure, int i) {
        EditText editText = this.B;
        if (editText == null) {
            super.dispatchProvideAutofillStructure(viewStructure, i);
            return;
        }
        if (this.C != null) {
            boolean z = this.f0;
            this.f0 = false;
            CharSequence hint = editText.getHint();
            this.B.setHint(this.C);
            try {
                super.dispatchProvideAutofillStructure(viewStructure, i);
                return;
            } finally {
                this.B.setHint(hint);
                this.f0 = z;
            }
        }
        viewStructure.setAutofillId(getAutofillId());
        onProvideAutofillStructure(viewStructure, i);
        onProvideAutofillVirtualStructure(viewStructure, i);
        FrameLayout frameLayout = this.x;
        viewStructure.setChildCount(frameLayout.getChildCount());
        for (int i2 = 0; i2 < frameLayout.getChildCount(); i2++) {
            View childAt = frameLayout.getChildAt(i2);
            ViewStructure viewStructureNewChild = viewStructure.newChild(i2);
            childAt.dispatchProvideAutofillStructure(viewStructureNewChild, i);
            if (childAt == this.B) {
                viewStructureNewChild.setHint(getHint());
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchRestoreInstanceState(SparseArray sparseArray) {
        this.Y0 = true;
        super.dispatchRestoreInstanceState(sparseArray);
        this.Y0 = false;
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        m34 m34Var;
        super.draw(canvas);
        boolean z = this.d0;
        yk0 yk0Var = this.T0;
        if (z) {
            yk0Var.f(canvas);
        }
        if (this.l0 == null || (m34Var = this.k0) == null) {
            return;
        }
        m34Var.draw(canvas);
        if (this.B.isFocused()) {
            Rect bounds = this.l0.getBounds();
            Rect bounds2 = this.k0.getBounds();
            float f = yk0Var.b;
            int iCenterX = bounds2.centerX();
            bounds.left = ic.c(f, iCenterX, bounds2.left);
            bounds.right = ic.c(f, iCenterX, bounds2.right);
            this.l0.draw(canvas);
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002f */
    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        boolean z;
        ColorStateList colorStateList;
        if (this.X0) {
            return;
        }
        this.X0 = true;
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        yk0 yk0Var = this.T0;
        if (yk0Var != null) {
            yk0Var.S = drawableState;
            ColorStateList colorStateList2 = yk0Var.p;
            if ((colorStateList2 == null || !colorStateList2.isStateful()) && ((colorStateList = yk0Var.o) == null || !colorStateList.isStateful())) {
                z = false;
            } else {
                yk0Var.l(false);
                z = true;
            }
        } else {
            z = false;
        }
        if (this.B != null) {
            w(isLaidOut() && isEnabled(), false);
        }
        t();
        z();
        if (z) {
            invalidate();
        }
        this.X0 = false;
    }

    public final int e() {
        if (this.d0) {
            int i = this.p0;
            yk0 yk0Var = this.T0;
            if (i == 0) {
                return (int) yk0Var.g();
            }
            if (i == 2) {
                if (getHintMaxLines() == 1) {
                    return (int) (yk0Var.g() / 2.0f);
                }
                float fG = yk0Var.g();
                TextPaint textPaint = yk0Var.V;
                textPaint.setTextSize(yk0Var.n);
                textPaint.setTypeface(yk0Var.x);
                textPaint.setLetterSpacing(yk0Var.g0);
                return Math.max(0, (int) (fG - ((-textPaint.ascent()) / 2.0f)));
            }
        }
        return 0;
    }

    public final s12 f() {
        s12 s12Var = new s12();
        ((ze7) s12Var).z = hm5.c0(getContext(), com.testranker.android.R.attr.motionDurationShort2, 87);
        ((ze7) s12Var).A = hm5.d0(getContext(), com.testranker.android.R.attr.motionEasingLinearInterpolator, ic.a);
        return s12Var;
    }

    public final boolean g() {
        return this.d0 && !TextUtils.isEmpty(this.e0) && (this.g0 instanceof xz0);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public int getBaseline() {
        EditText editText = this.B;
        if (editText == null) {
            return super.getBaseline();
        }
        return e() + getPaddingTop() + editText.getBaseline();
    }

    public m34 getBoxBackground() {
        int i = this.p0;
        if (i == 1 || i == 2) {
            return this.g0;
        }
        a2.f();
        return null;
    }

    public int getBoxBackgroundColor() {
        return this.v0;
    }

    public int getBoxBackgroundMode() {
        return this.p0;
    }

    public int getBoxCollapsedPaddingTop() {
        return this.q0;
    }

    public float getBoxCornerRadiusBottomEnd() {
        int layoutDirection = getLayoutDirection();
        am6 am6Var = this.m0;
        RectF rectF = this.y0;
        return layoutDirection == 1 ? am6Var.h.a(rectF) : am6Var.g.a(rectF);
    }

    public float getBoxCornerRadiusBottomStart() {
        int layoutDirection = getLayoutDirection();
        am6 am6Var = this.m0;
        RectF rectF = this.y0;
        return layoutDirection == 1 ? am6Var.g.a(rectF) : am6Var.h.a(rectF);
    }

    public float getBoxCornerRadiusTopEnd() {
        int layoutDirection = getLayoutDirection();
        am6 am6Var = this.m0;
        RectF rectF = this.y0;
        return layoutDirection == 1 ? am6Var.e.a(rectF) : am6Var.f.a(rectF);
    }

    public float getBoxCornerRadiusTopStart() {
        int layoutDirection = getLayoutDirection();
        am6 am6Var = this.m0;
        RectF rectF = this.y0;
        return layoutDirection == 1 ? am6Var.f.a(rectF) : am6Var.e.a(rectF);
    }

    public int getBoxStrokeColor() {
        return this.K0;
    }

    public ColorStateList getBoxStrokeErrorColor() {
        return this.L0;
    }

    public int getBoxStrokeWidth() {
        return this.s0;
    }

    public int getBoxStrokeWidthFocused() {
        return this.t0;
    }

    public int getCounterMaxLength() {
        return this.J;
    }

    public CharSequence getCounterOverflowDescription() {
        bh bhVar;
        if (this.I && this.K && (bhVar = this.M) != null) {
            return bhVar.getContentDescription();
        }
        return null;
    }

    public ColorStateList getCounterOverflowTextColor() {
        return this.a0;
    }

    public ColorStateList getCounterTextColor() {
        return this.W;
    }

    public ColorStateList getCursorColor() {
        return this.b0;
    }

    public ColorStateList getCursorErrorColor() {
        return this.c0;
    }

    public ColorStateList getDefaultHintTextColor() {
        return this.G0;
    }

    public EditText getEditText() {
        return this.B;
    }

    public CharSequence getEndIconContentDescription() {
        return this.z.D.getContentDescription();
    }

    public Drawable getEndIconDrawable() {
        return this.z.D.getDrawable();
    }

    public int getEndIconMinSize() {
        return this.z.J;
    }

    public int getEndIconMode() {
        return this.z.F;
    }

    public ImageView.ScaleType getEndIconScaleType() {
        return this.z.K;
    }

    public CheckableImageButton getEndIconView() {
        return this.z.D;
    }

    public CharSequence getError() {
        q43 q43Var = this.H;
        if (q43Var.q) {
            return q43Var.p;
        }
        return null;
    }

    public int getErrorAccessibilityLiveRegion() {
        return this.H.t;
    }

    public CharSequence getErrorContentDescription() {
        return this.H.s;
    }

    public int getErrorCurrentTextColors() {
        bh bhVar = this.H.r;
        if (bhVar != null) {
            return bhVar.getCurrentTextColor();
        }
        return -1;
    }

    public Drawable getErrorIconDrawable() {
        return this.z.z.getDrawable();
    }

    public CharSequence getHelperText() {
        q43 q43Var = this.H;
        if (q43Var.x) {
            return q43Var.w;
        }
        return null;
    }

    public int getHelperTextCurrentTextColor() {
        bh bhVar = this.H.y;
        if (bhVar != null) {
            return bhVar.getCurrentTextColor();
        }
        return -1;
    }

    public CharSequence getHint() {
        if (this.d0) {
            return this.e0;
        }
        return null;
    }

    public final float getHintCollapsedTextHeight() {
        return this.T0.g();
    }

    public final int getHintCurrentCollapsedTextColor() {
        yk0 yk0Var = this.T0;
        return yk0Var.h(yk0Var.p);
    }

    public int getHintMaxLines() {
        return this.T0.o0;
    }

    public ColorStateList getHintTextColor() {
        return this.H0;
    }

    public f97 getLengthCounter() {
        return this.L;
    }

    public int getMaxEms() {
        return this.E;
    }

    public int getMaxWidth() {
        return this.G;
    }

    public int getMinEms() {
        return this.D;
    }

    public int getMinWidth() {
        return this.F;
    }

    @Deprecated
    public CharSequence getPasswordVisibilityToggleContentDescription() {
        return this.z.D.getContentDescription();
    }

    @Deprecated
    public Drawable getPasswordVisibilityToggleDrawable() {
        return this.z.D.getDrawable();
    }

    public CharSequence getPlaceholderText() {
        if (this.Q) {
            return this.P;
        }
        return null;
    }

    public int getPlaceholderTextAppearance() {
        return this.T;
    }

    public ColorStateList getPlaceholderTextColor() {
        return this.S;
    }

    public CharSequence getPrefixText() {
        return this.y.z;
    }

    public ColorStateList getPrefixTextColor() {
        return this.y.y.getTextColors();
    }

    public TextView getPrefixTextView() {
        return this.y.y;
    }

    public am6 getShapeAppearanceModel() {
        return this.m0;
    }

    public CharSequence getStartIconContentDescription() {
        return this.y.A.getContentDescription();
    }

    public Drawable getStartIconDrawable() {
        return this.y.A.getDrawable();
    }

    public int getStartIconMinSize() {
        return this.y.D;
    }

    public ImageView.ScaleType getStartIconScaleType() {
        return this.y.E;
    }

    public CharSequence getSuffixText() {
        return this.z.M;
    }

    public ColorStateList getSuffixTextColor() {
        return this.z.N.getTextColors();
    }

    public TextView getSuffixTextView() {
        return this.z.N;
    }

    public Typeface getTypeface() {
        return this.z0;
    }

    public final m34 h(boolean z) {
        float dimensionPixelOffset = getResources().getDimensionPixelOffset(com.testranker.android.R.dimen.mtrl_shape_corner_size_small_component);
        float f = z ? dimensionPixelOffset : 0.0f;
        EditText editText = this.B;
        float popupElevation = editText instanceof i24 ? ((i24) editText).getPopupElevation() : getResources().getDimensionPixelOffset(com.testranker.android.R.dimen.m3_comp_outlined_autocomplete_menu_container_elevation);
        int dimensionPixelOffset2 = getResources().getDimensionPixelOffset(com.testranker.android.R.dimen.mtrl_exposed_dropdown_menu_popup_vertical_padding);
        a76 a76Var = new a76();
        a76 a76Var2 = new a76();
        a76 a76Var3 = new a76();
        a76 a76Var4 = new a76();
        lp1 lp1Var = new lp1(0);
        lp1 lp1Var2 = new lp1(0);
        lp1 lp1Var3 = new lp1(0);
        lp1 lp1Var4 = new lp1(0);
        b1 b1Var = new b1(f);
        b1 b1Var2 = new b1(f);
        b1 b1Var3 = new b1(dimensionPixelOffset);
        b1 b1Var4 = new b1(dimensionPixelOffset);
        am6 am6Var = new am6();
        am6Var.a = a76Var;
        am6Var.b = a76Var2;
        am6Var.c = a76Var3;
        am6Var.d = a76Var4;
        am6Var.e = b1Var;
        am6Var.f = b1Var2;
        am6Var.g = b1Var4;
        am6Var.h = b1Var3;
        am6Var.i = lp1Var;
        am6Var.j = lp1Var2;
        am6Var.k = lp1Var3;
        am6Var.l = lp1Var4;
        EditText editText2 = this.B;
        ColorStateList dropDownBackgroundTintList = editText2 instanceof i24 ? ((i24) editText2).getDropDownBackgroundTintList() : null;
        Context context = getContext();
        if (dropDownBackgroundTintList == null) {
            Paint paint = m34.c0;
            dropDownBackgroundTintList = ColorStateList.valueOf(qj8.w(context, oc8.B(com.testranker.android.R.attr.colorSurface, context, m34.class.getSimpleName())));
        }
        m34 m34Var = new m34();
        m34Var.m(context);
        m34Var.q(dropDownBackgroundTintList);
        m34Var.p(popupElevation);
        m34Var.setShapeAppearanceModel(am6Var);
        k34 k34Var = m34Var.y;
        if (k34Var.g == null) {
            k34Var.g = new Rect();
        }
        m34Var.y.g.set(0, dimensionPixelOffset2, 0, dimensionPixelOffset2);
        m34Var.invalidateSelf();
        return m34Var;
    }

    public final int i(int i, boolean z) {
        int compoundPaddingLeft;
        if (z || getPrefixText() == null) {
            compoundPaddingLeft = (!z || getSuffixText() == null) ? this.B.getCompoundPaddingLeft() : this.z.b();
        } else {
            compoundPaddingLeft = this.y.a();
        }
        return compoundPaddingLeft + i;
    }

    public final int j(int i, boolean z) {
        int compoundPaddingRight;
        if (z || getSuffixText() == null) {
            compoundPaddingRight = (!z || getPrefixText() == null) ? this.B.getCompoundPaddingRight() : this.y.a();
        } else {
            compoundPaddingRight = this.z.b();
        }
        return i - compoundPaddingRight;
    }

    public final void k() {
        int i = this.p0;
        if (i == 0) {
            this.g0 = null;
            this.k0 = null;
            this.l0 = null;
        } else if (i == 1) {
            this.g0 = new m34(this.m0);
            this.k0 = new m34();
            this.l0 = new m34();
        } else {
            if (i != 2) {
                p70.s(dr0.l(new StringBuilder(), this.p0, " is illegal; only @BoxBackgroundMode constants are supported."));
                return;
            }
            if (!this.d0 || (this.g0 instanceof xz0)) {
                this.g0 = new m34(this.m0);
            } else {
                am6 am6Var = this.m0;
                int i2 = xz0.f0;
                if (am6Var == null) {
                    am6Var = new am6();
                }
                wz0 wz0Var = new wz0(am6Var, new RectF());
                xz0 xz0Var = new xz0(wz0Var);
                xz0Var.e0 = wz0Var;
                this.g0 = xz0Var;
            }
            this.k0 = null;
            this.l0 = null;
        }
        u();
        z();
        if (this.p0 == 1) {
            if (getContext().getResources().getConfiguration().fontScale >= 2.0f) {
                this.q0 = getResources().getDimensionPixelSize(com.testranker.android.R.dimen.material_font_2_0_box_collapsed_padding_top);
            } else if (vj8.r(getContext())) {
                this.q0 = getResources().getDimensionPixelSize(com.testranker.android.R.dimen.material_font_1_3_box_collapsed_padding_top);
            }
        }
        a();
        if (this.p0 != 0) {
            v();
        }
        EditText editText = this.B;
        if (editText instanceof AutoCompleteTextView) {
            AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) editText;
            if (autoCompleteTextView.getDropDownBackground() == null) {
                int i3 = this.p0;
                if (i3 == 2) {
                    autoCompleteTextView.setDropDownBackgroundDrawable(getOrCreateOutlinedDropDownMenuBackground());
                } else if (i3 == 1) {
                    autoCompleteTextView.setDropDownBackgroundDrawable(getOrCreateFilledDropDownMenuBackground());
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:44:0x008d */
    /* JADX WARN: Code duplicated, block: B:51:0x00c5 */
    /* JADX WARN: Code duplicated, block: B:52:0x00cb */
    public final void l() {
        float f;
        float f2;
        float f3;
        RectF rectF;
        float f4;
        float lineWidth;
        int i;
        float f5;
        int i2;
        if (g()) {
            int width = this.B.getWidth();
            int gravity = this.B.getGravity();
            yk0 yk0Var = this.T0;
            boolean zC = yk0Var.c(yk0Var.H);
            yk0Var.J = zC;
            Rect rect = yk0Var.h;
            if (gravity != 17 && (gravity & 7) != 1) {
                if ((gravity & 8388613) == 8388613 || (gravity & 5) == 5) {
                    if (zC) {
                        i2 = rect.left;
                        f3 = i2;
                    } else {
                        f = rect.right;
                        f2 = yk0Var.k0;
                    }
                } else if (zC) {
                    f = rect.right;
                    f2 = yk0Var.k0;
                } else {
                    i2 = rect.left;
                    f3 = i2;
                }
                float fMax = Math.max(f3, rect.left);
                rectF = this.y0;
                rectF.left = fMax;
                rectF.top = rect.top;
                if (gravity != 17 || (gravity & 7) == 1) {
                    f4 = (width / 2.0f) + (yk0Var.k0 / 2.0f);
                } else if ((gravity & 8388613) == 8388613 || (gravity & 5) == 5) {
                    if (yk0Var.J) {
                        f5 = yk0Var.k0;
                        f4 = f5 + fMax;
                    } else {
                        i = rect.right;
                        f4 = i;
                    }
                } else if (yk0Var.J) {
                    i = rect.right;
                    f4 = i;
                } else {
                    f5 = yk0Var.k0;
                    f4 = f5 + fMax;
                }
                rectF.right = Math.min(f4, rect.right);
                rectF.bottom = yk0Var.g() + rect.top;
                if (yk0Var.j0 != null && !yk0Var.C()) {
                    StaticLayout staticLayout = yk0Var.j0;
                    lineWidth = (yk0Var.n / yk0Var.m) * staticLayout.getLineWidth(staticLayout.getLineCount() - 1);
                    if (yk0Var.J) {
                        rectF.left = rectF.right - lineWidth;
                    } else {
                        rectF.right = rectF.left + lineWidth;
                    }
                }
                if (rectF.width() > 0.0f || rectF.height() <= 0.0f) {
                }
                float f6 = rectF.left;
                float f7 = this.o0;
                rectF.left = f6 - f7;
                rectF.right += f7;
                rectF.offset(-getPaddingLeft(), ((-getPaddingTop()) - (rectF.height() / 2.0f)) + this.r0);
                rectF.top = 0.0f;
                xz0 xz0Var = (xz0) this.g0;
                xz0Var.getClass();
                xz0Var.w(rectF.left, rectF.top, rectF.right, rectF.bottom);
                return;
            }
            f = width / 2.0f;
            f2 = yk0Var.k0 / 2.0f;
            f3 = f - f2;
            float fMax2 = Math.max(f3, rect.left);
            rectF = this.y0;
            rectF.left = fMax2;
            rectF.top = rect.top;
            if (gravity != 17) {
                f4 = (width / 2.0f) + (yk0Var.k0 / 2.0f);
            } else {
                f4 = (width / 2.0f) + (yk0Var.k0 / 2.0f);
            }
            rectF.right = Math.min(f4, rect.right);
            rectF.bottom = yk0Var.g() + rect.top;
            if (yk0Var.j0 != null) {
                StaticLayout staticLayout2 = yk0Var.j0;
                lineWidth = (yk0Var.n / yk0Var.m) * staticLayout2.getLineWidth(staticLayout2.getLineCount() - 1);
                if (yk0Var.J) {
                    rectF.left = rectF.right - lineWidth;
                } else {
                    rectF.right = rectF.left + lineWidth;
                }
            }
            if (rectF.width() > 0.0f) {
            }
        }
    }

    public final void n(bh bhVar, int i) {
        try {
            bhVar.setTextAppearance(i);
            if (bhVar.getTextColors().getDefaultColor() != -65281) {
                return;
            }
        } catch (Exception unused) {
        }
        bhVar.setTextAppearance(com.testranker.android.R.style.TextAppearance_AppCompat_Caption);
        bhVar.setTextColor(getContext().getColor(com.testranker.android.R.color.design_error));
    }

    public final boolean o() {
        q43 q43Var = this.H;
        return (q43Var.o != 1 || q43Var.r == null || TextUtils.isEmpty(q43Var.p)) ? false : true;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.T0.k(configuration);
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        int iMax;
        fs1 fs1Var = this.z;
        fs1Var.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        boolean z = false;
        this.Z0 = false;
        if (this.B != null && this.B.getMeasuredHeight() < (iMax = Math.max(fs1Var.getMeasuredHeight(), this.y.getMeasuredHeight()))) {
            this.B.setMinimumHeight(iMax);
            z = true;
        }
        boolean zS = s();
        if (z || zS) {
            this.B.post(new h35(26, this));
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        float fI;
        int i5;
        int compoundPaddingTop;
        super.onLayout(z, i, i2, i3, i4);
        EditText editText = this.B;
        if (editText != null) {
            Rect rect = this.w0;
            ie1.a(this, editText, rect);
            m34 m34Var = this.k0;
            if (m34Var != null) {
                int i6 = rect.bottom;
                m34Var.setBounds(rect.left, i6 - this.s0, rect.right, i6);
            }
            m34 m34Var2 = this.l0;
            if (m34Var2 != null) {
                int i7 = rect.bottom;
                m34Var2.setBounds(rect.left, i7 - this.t0, rect.right, i7);
            }
            if (this.d0) {
                float textSize = this.B.getTextSize();
                yk0 yk0Var = this.T0;
                yk0Var.y(textSize);
                TextPaint textPaint = yk0Var.V;
                int gravity = this.B.getGravity();
                yk0Var.s((gravity & (-113)) | 48);
                yk0Var.x(gravity);
                Rect rectD = d(rect);
                yk0Var.o(rectD.left, rectD.top, rectD.right, rectD.bottom);
                if (this.B == null) {
                    a2.f();
                    return;
                }
                if (getHintMaxLines() == 1) {
                    textPaint.setTextSize(yk0Var.m);
                    textPaint.setTypeface(yk0Var.A);
                    textPaint.setLetterSpacing(yk0Var.h0);
                    fI = -textPaint.ascent();
                } else {
                    fI = yk0Var.i() * yk0Var.q;
                }
                int compoundPaddingLeft = this.B.getCompoundPaddingLeft() + rect.left;
                Rect rect2 = this.x0;
                rect2.left = compoundPaddingLeft;
                if (this.p0 != 1 || this.B.getMinLines() > 1) {
                    if (this.p0 != 0 || getHintMaxLines() == 1) {
                        i5 = 0;
                    } else {
                        textPaint.setTextSize(yk0Var.m);
                        textPaint.setTypeface(yk0Var.A);
                        textPaint.setLetterSpacing(yk0Var.h0);
                        i5 = (int) ((-textPaint.ascent()) / 2.0f);
                    }
                    compoundPaddingTop = (this.B.getCompoundPaddingTop() + rect.top) - i5;
                } else {
                    compoundPaddingTop = (int) (rect.centerY() - (fI / 2.0f));
                }
                rect2.top = compoundPaddingTop;
                rect2.right = rect.right - this.B.getCompoundPaddingRight();
                int compoundPaddingBottom = (this.p0 != 1 || this.B.getMinLines() > 1) ? rect.bottom - this.B.getCompoundPaddingBottom() : (int) (rect2.top + fI);
                rect2.bottom = compoundPaddingBottom;
                yk0Var.u(true, rect2.left, rect2.top, rect2.right, compoundPaddingBottom);
                yk0Var.l(false);
                if (!g() || this.S0) {
                    return;
                }
                l();
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        float f;
        EditText editText;
        super.onMeasure(i, i2);
        boolean z = this.Z0;
        fs1 fs1Var = this.z;
        if (!z) {
            fs1Var.getViewTreeObserver().addOnGlobalLayoutListener(this);
            this.Z0 = true;
        }
        if (this.R != null && (editText = this.B) != null) {
            this.R.setGravity(editText.getGravity());
            this.R.setPadding(this.B.getCompoundPaddingLeft(), this.B.getCompoundPaddingTop(), this.B.getCompoundPaddingRight(), this.B.getCompoundPaddingBottom());
        }
        fs1Var.m();
        if (getHintMaxLines() == 1) {
            return;
        }
        int measuredWidth = (this.B.getMeasuredWidth() - this.B.getCompoundPaddingLeft()) - this.B.getCompoundPaddingRight();
        yk0 yk0Var = this.T0;
        TextPaint textPaint = yk0Var.V;
        textPaint.setTextSize(yk0Var.n);
        textPaint.setTypeface(yk0Var.x);
        textPaint.setLetterSpacing(yk0Var.g0);
        float f2 = measuredWidth;
        yk0Var.t0 = yk0Var.e(yk0Var.p0, textPaint, yk0Var.H, (yk0Var.n / yk0Var.m) * f2, yk0Var.J).getHeight();
        textPaint.setTextSize(yk0Var.m);
        textPaint.setTypeface(yk0Var.A);
        textPaint.setLetterSpacing(yk0Var.h0);
        yk0Var.u0 = yk0Var.e(yk0Var.o0, textPaint, yk0Var.H, f2, yk0Var.J).getHeight();
        EditText editText2 = this.B;
        Rect rect = this.w0;
        ie1.a(this, editText2, rect);
        Rect rectD = d(rect);
        yk0Var.o(rectD.left, rectD.top, rectD.right, rectD.bottom);
        v();
        a();
        if (this.B == null) {
            return;
        }
        int i3 = yk0Var.u0;
        if (i3 != -1) {
            f = i3;
        } else {
            TextPaint textPaint2 = yk0Var.V;
            textPaint2.setTextSize(yk0Var.m);
            textPaint2.setTypeface(yk0Var.A);
            textPaint2.setLetterSpacing(yk0Var.h0);
            f = -textPaint2.ascent();
        }
        float fG = 0.0f;
        if (this.P != null) {
            TextPaint textPaint3 = new TextPaint(129);
            textPaint3.set(this.R.getPaint());
            textPaint3.setTextSize(this.R.getTextSize());
            textPaint3.setTypeface(this.R.getTypeface());
            textPaint3.setLetterSpacing(this.R.getLetterSpacing());
            c07 c07Var = new c07(this.P, textPaint3, measuredWidth);
            c07Var.k = getLayoutDirection() == 1;
            c07Var.j = true;
            float lineSpacingExtra = this.R.getLineSpacingExtra();
            float lineSpacingMultiplier = this.R.getLineSpacingMultiplier();
            c07Var.g = lineSpacingExtra;
            c07Var.h = lineSpacingMultiplier;
            c07Var.m = new k84(16, this);
            fG = (this.p0 == 1 ? yk0Var.g() + this.q0 + this.A : 0.0f) + c07Var.a().getHeight();
        }
        float fMax = Math.max(f, fG);
        if (this.B.getMeasuredHeight() < fMax) {
            this.B.setMinimumHeight(Math.round(fMax));
        }
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof g97)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        g97 g97Var = (g97) parcelable;
        super.onRestoreInstanceState(g97Var.x);
        setError(g97Var.z);
        if (g97Var.A) {
            post(new d97(0, this));
        }
        requestLayout();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onRtlPropertiesChanged(int i) {
        super.onRtlPropertiesChanged(i);
        boolean z = i == 1;
        if (z != this.n0) {
            av0 av0Var = this.m0.e;
            RectF rectF = this.y0;
            float fA = av0Var.a(rectF);
            float fA2 = this.m0.f.a(rectF);
            float fA3 = this.m0.h.a(rectF);
            float fA4 = this.m0.g.a(rectF);
            am6 am6Var = this.m0;
            un2 un2Var = am6Var.a;
            un2 un2Var2 = am6Var.b;
            un2 un2Var3 = am6Var.d;
            un2 un2Var4 = am6Var.c;
            lp1 lp1Var = new lp1(0);
            lp1 lp1Var2 = new lp1(0);
            lp1 lp1Var3 = new lp1(0);
            lp1 lp1Var4 = new lp1(0);
            b1 b1Var = new b1(fA2);
            b1 b1Var2 = new b1(fA);
            b1 b1Var3 = new b1(fA4);
            b1 b1Var4 = new b1(fA3);
            am6 am6Var2 = new am6();
            am6Var2.a = un2Var2;
            am6Var2.b = un2Var;
            am6Var2.c = un2Var3;
            am6Var2.d = un2Var4;
            am6Var2.e = b1Var;
            am6Var2.f = b1Var2;
            am6Var2.g = b1Var4;
            am6Var2.h = b1Var3;
            am6Var2.i = lp1Var;
            am6Var2.j = lp1Var2;
            am6Var2.k = lp1Var3;
            am6Var2.l = lp1Var4;
            this.n0 = z;
            setShapeAppearanceModel(am6Var2);
        }
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        g97 g97Var = new g97(super.onSaveInstanceState());
        if (o()) {
            g97Var.z = getError();
        }
        fs1 fs1Var = this.z;
        g97Var.A = fs1Var.F != 0 && fs1Var.D.A;
        return g97Var;
    }

    public final void p(Editable editable) {
        ((a66) this.L).getClass();
        int length = editable != null ? editable.length() : 0;
        boolean z = this.K;
        int i = this.J;
        if (i == -1) {
            this.M.setText(String.valueOf(length));
            this.M.setContentDescription(null);
            this.K = false;
        } else {
            this.K = length > i;
            Context context = getContext();
            this.M.setContentDescription(context.getString(this.K ? com.testranker.android.R.string.character_counter_overflowed_content_description : com.testranker.android.R.string.character_counter_content_description, Integer.valueOf(length), Integer.valueOf(this.J)));
            if (z != this.K) {
                q();
            }
            String str = rz.b;
            rz rzVar = TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1 ? rz.e : rz.d;
            bh bhVar = this.M;
            String string = getContext().getString(com.testranker.android.R.string.character_counter_pattern, Integer.valueOf(length), Integer.valueOf(this.J));
            rzVar.getClass();
            b40 b40Var = u87.a;
            bhVar.setText(string != null ? rzVar.c(string).toString() : null);
        }
        if (this.B == null || z == this.K) {
            return;
        }
        w(false, false);
        z();
        t();
    }

    public final void q() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        bh bhVar = this.M;
        if (bhVar != null) {
            n(bhVar, this.K ? this.N : this.O);
            if (!this.K && (colorStateList2 = this.W) != null) {
                this.M.setTextColor(colorStateList2);
            }
            if (!this.K || (colorStateList = this.a0) == null) {
                return;
            }
            this.M.setTextColor(colorStateList);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    public final void r() {
        ColorStateList colorStateList;
        ColorStateList colorStateListValueOf = this.b0;
        if (colorStateListValueOf == null) {
            Context context = getContext();
            TypedValue typedValueZ = oc8.z(context, com.testranker.android.R.attr.colorControlActivated);
            if (typedValueZ != null) {
                int i = typedValueZ.resourceId;
                if (i != 0) {
                    colorStateListValueOf = lq7.y(context, i);
                } else {
                    int i2 = typedValueZ.data;
                    if (i2 != 0) {
                        colorStateListValueOf = ColorStateList.valueOf(i2);
                    } else {
                        colorStateListValueOf = null;
                    }
                }
            } else {
                colorStateListValueOf = null;
            }
        }
        EditText editText = this.B;
        if (editText == null || l16.h(editText) == null) {
            return;
        }
        Drawable drawableMutate = l16.h(this.B).mutate();
        if ((o() || (this.M != null && this.K)) && (colorStateList = this.c0) != null) {
            colorStateListValueOf = colorStateList;
        }
        drawableMutate.setTintList(colorStateListValueOf);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x005f */
    /* JADX WARN: Code duplicated, block: B:23:0x0063 */
    /* JADX WARN: Code duplicated, block: B:25:0x0078 */
    public final boolean s() {
        boolean z;
        if (this.B == null) {
            return false;
        }
        CheckableImageButton checkableImageButton = null;
        boolean z2 = true;
        if (getStartIconDrawable() != null || (getPrefixText() != null && getPrefixTextView().getVisibility() == 0)) {
            az6 az6Var = this.y;
            if (az6Var.getMeasuredWidth() > 0) {
                int measuredWidth = az6Var.getMeasuredWidth() - this.B.getPaddingLeft();
                if (this.A0 == null || this.B0 != measuredWidth) {
                    ColorDrawable colorDrawable = new ColorDrawable();
                    this.A0 = colorDrawable;
                    this.B0 = measuredWidth;
                    colorDrawable.setBounds(0, 0, measuredWidth, 1);
                }
                Drawable[] compoundDrawablesRelative = this.B.getCompoundDrawablesRelative();
                Drawable drawable = compoundDrawablesRelative[0];
                ColorDrawable colorDrawable2 = this.A0;
                if (drawable != colorDrawable2) {
                    this.B.setCompoundDrawablesRelative(colorDrawable2, compoundDrawablesRelative[1], compoundDrawablesRelative[2], compoundDrawablesRelative[3]);
                    z = true;
                } else {
                    z = false;
                }
            } else if (this.A0 != null) {
                Drawable[] compoundDrawablesRelative2 = this.B.getCompoundDrawablesRelative();
                this.B.setCompoundDrawablesRelative(null, compoundDrawablesRelative2[1], compoundDrawablesRelative2[2], compoundDrawablesRelative2[3]);
                this.A0 = null;
                z = true;
            } else {
                z = false;
            }
        } else if (this.A0 != null) {
            Drawable[] compoundDrawablesRelative3 = this.B.getCompoundDrawablesRelative();
            this.B.setCompoundDrawablesRelative(null, compoundDrawablesRelative3[1], compoundDrawablesRelative3[2], compoundDrawablesRelative3[3]);
            this.A0 = null;
            z = true;
        } else {
            z = false;
        }
        fs1 fs1Var = this.z;
        if ((fs1Var.d() || ((fs1Var.F != 0 && fs1Var.c()) || fs1Var.M != null)) && fs1Var.getMeasuredWidth() > 0) {
            int measuredWidth2 = fs1Var.N.getMeasuredWidth() - this.B.getPaddingRight();
            if (fs1Var.d()) {
                checkableImageButton = fs1Var.z;
            } else if (fs1Var.F != 0 && fs1Var.c()) {
                checkableImageButton = fs1Var.D;
            }
            if (checkableImageButton != null) {
                measuredWidth2 = ((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams()).getMarginStart() + checkableImageButton.getMeasuredWidth() + measuredWidth2;
            }
            Drawable[] compoundDrawablesRelative4 = this.B.getCompoundDrawablesRelative();
            ColorDrawable colorDrawable3 = this.D0;
            if (colorDrawable3 != null && this.E0 != measuredWidth2) {
                this.E0 = measuredWidth2;
                colorDrawable3.setBounds(0, 0, measuredWidth2, 1);
                this.B.setCompoundDrawablesRelative(compoundDrawablesRelative4[0], compoundDrawablesRelative4[1], this.D0, compoundDrawablesRelative4[3]);
                return true;
            }
            if (colorDrawable3 == null) {
                ColorDrawable colorDrawable4 = new ColorDrawable();
                this.D0 = colorDrawable4;
                this.E0 = measuredWidth2;
                colorDrawable4.setBounds(0, 0, measuredWidth2, 1);
            }
            Drawable drawable2 = compoundDrawablesRelative4[2];
            ColorDrawable colorDrawable5 = this.D0;
            if (drawable2 != colorDrawable5) {
                this.F0 = drawable2;
                this.B.setCompoundDrawablesRelative(compoundDrawablesRelative4[0], compoundDrawablesRelative4[1], colorDrawable5, compoundDrawablesRelative4[3]);
                return true;
            }
        } else if (this.D0 != null) {
            Drawable[] compoundDrawablesRelative5 = this.B.getCompoundDrawablesRelative();
            if (compoundDrawablesRelative5[2] == this.D0) {
                this.B.setCompoundDrawablesRelative(compoundDrawablesRelative5[0], compoundDrawablesRelative5[1], this.F0, compoundDrawablesRelative5[3]);
            } else {
                z2 = z;
            }
            this.D0 = null;
            return z2;
        }
        return z;
    }

    public void setBoxBackgroundColor(int i) {
        if (this.v0 != i) {
            this.v0 = i;
            this.M0 = i;
            this.O0 = i;
            this.P0 = i;
            c();
        }
    }

    public void setBoxBackgroundColorResource(int i) {
        setBoxBackgroundColor(getContext().getColor(i));
    }

    public void setBoxBackgroundColorStateList(ColorStateList colorStateList) {
        int defaultColor = colorStateList.getDefaultColor();
        this.M0 = defaultColor;
        this.v0 = defaultColor;
        this.N0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
        this.O0 = colorStateList.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
        this.P0 = colorStateList.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
        c();
    }

    public void setBoxBackgroundMode(int i) {
        if (i == this.p0) {
            return;
        }
        this.p0 = i;
        if (this.B != null) {
            k();
        }
    }

    public void setBoxCollapsedPaddingTop(int i) {
        this.q0 = i;
    }

    public void setBoxCornerFamily(int i) {
        zl6 zl6VarJ = this.m0.j();
        av0 av0Var = this.m0.e;
        zl6VarJ.a = ek8.l(i);
        zl6VarJ.e = av0Var;
        av0 av0Var2 = this.m0.f;
        zl6VarJ.b = ek8.l(i);
        zl6VarJ.f = av0Var2;
        av0 av0Var3 = this.m0.h;
        zl6VarJ.d = ek8.l(i);
        zl6VarJ.h = av0Var3;
        av0 av0Var4 = this.m0.g;
        zl6VarJ.c = ek8.l(i);
        zl6VarJ.g = av0Var4;
        this.m0 = zl6VarJ.a();
        c();
    }

    public void setBoxStrokeColor(int i) {
        if (this.K0 != i) {
            this.K0 = i;
            z();
        }
    }

    public void setBoxStrokeColorStateList(ColorStateList colorStateList) {
        if (colorStateList.isStateful()) {
            this.I0 = colorStateList.getDefaultColor();
            this.Q0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
            this.J0 = colorStateList.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
            this.K0 = colorStateList.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
        } else if (this.K0 != colorStateList.getDefaultColor()) {
            this.K0 = colorStateList.getDefaultColor();
        }
        z();
    }

    public void setBoxStrokeErrorColor(ColorStateList colorStateList) {
        if (this.L0 != colorStateList) {
            this.L0 = colorStateList;
            z();
        }
    }

    public void setBoxStrokeWidth(int i) {
        this.s0 = i;
        z();
    }

    public void setBoxStrokeWidthFocused(int i) {
        this.t0 = i;
        z();
    }

    public void setBoxStrokeWidthFocusedResource(int i) {
        setBoxStrokeWidthFocused(getResources().getDimensionPixelSize(i));
    }

    public void setBoxStrokeWidthResource(int i) {
        setBoxStrokeWidth(getResources().getDimensionPixelSize(i));
    }

    public void setCounterEnabled(boolean z) {
        if (this.I != z) {
            q43 q43Var = this.H;
            if (z) {
                bh bhVar = new bh(getContext(), null);
                this.M = bhVar;
                bhVar.setId(com.testranker.android.R.id.textinput_counter);
                Typeface typeface = this.z0;
                if (typeface != null) {
                    this.M.setTypeface(typeface);
                }
                this.M.setMaxLines(1);
                q43Var.a(this.M, 2);
                ((ViewGroup.MarginLayoutParams) this.M.getLayoutParams()).setMarginStart(getResources().getDimensionPixelOffset(com.testranker.android.R.dimen.mtrl_textinput_counter_margin_start));
                q();
                if (this.M != null) {
                    EditText editText = this.B;
                    p(editText != null ? editText.getText() : null);
                }
            } else {
                q43Var.g(this.M, 2);
                this.M = null;
            }
            this.I = z;
        }
    }

    public void setCounterMaxLength(int i) {
        if (this.J != i) {
            if (i > 0) {
                this.J = i;
            } else {
                this.J = -1;
            }
            if (!this.I || this.M == null) {
                return;
            }
            EditText editText = this.B;
            p(editText == null ? null : editText.getText());
        }
    }

    public void setCounterOverflowTextAppearance(int i) {
        if (this.N != i) {
            this.N = i;
            q();
        }
    }

    public void setCounterOverflowTextColor(ColorStateList colorStateList) {
        if (this.a0 != colorStateList) {
            this.a0 = colorStateList;
            q();
        }
    }

    public void setCounterTextAppearance(int i) {
        if (this.O != i) {
            this.O = i;
            q();
        }
    }

    public void setCounterTextColor(ColorStateList colorStateList) {
        if (this.W != colorStateList) {
            this.W = colorStateList;
            q();
        }
    }

    public void setCursorColor(ColorStateList colorStateList) {
        if (this.b0 != colorStateList) {
            this.b0 = colorStateList;
            r();
        }
    }

    public void setCursorErrorColor(ColorStateList colorStateList) {
        if (this.c0 != colorStateList) {
            this.c0 = colorStateList;
            if (o() || (this.M != null && this.K)) {
                r();
            }
        }
    }

    public void setDefaultHintTextColor(ColorStateList colorStateList) {
        this.G0 = colorStateList;
        this.H0 = colorStateList;
        if (this.B != null) {
            w(false, false);
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        m(this, z);
        super.setEnabled(z);
    }

    public void setEndIconActivated(boolean z) {
        this.z.D.setActivated(z);
    }

    public void setEndIconCheckable(boolean z) {
        this.z.D.setCheckable(z);
    }

    public void setEndIconContentDescription(int i) {
        fs1 fs1Var = this.z;
        fs1Var.f(i != 0 ? fs1Var.getResources().getText(i) : null);
    }

    public void setEndIconDrawable(int i) {
        fs1 fs1Var = this.z;
        Drawable drawableO = i != 0 ? l70.o(fs1Var.getContext(), i) : null;
        TextInputLayout textInputLayout = fs1Var.x;
        CheckableImageButton checkableImageButton = fs1Var.D;
        checkableImageButton.setImageDrawable(drawableO);
        if (drawableO != null) {
            eo7.c(textInputLayout, checkableImageButton, fs1Var.H, fs1Var.I);
            eo7.K(textInputLayout, checkableImageButton, fs1Var.H);
        }
    }

    public void setEndIconMinSize(int i) {
        fs1 fs1Var = this.z;
        if (i < 0) {
            fs1Var.getClass();
            p70.s("endIconSize cannot be less than 0");
        } else if (i != fs1Var.J) {
            fs1Var.J = i;
            CheckableImageButton checkableImageButton = fs1Var.D;
            checkableImageButton.setMinimumWidth(i);
            checkableImageButton.setMinimumHeight(i);
            CheckableImageButton checkableImageButton2 = fs1Var.z;
            checkableImageButton2.setMinimumWidth(i);
            checkableImageButton2.setMinimumHeight(i);
        }
    }

    public void setEndIconMode(int i) {
        this.z.g(i);
    }

    public void setEndIconOnClickListener(View.OnClickListener onClickListener) {
        fs1 fs1Var = this.z;
        CheckableImageButton checkableImageButton = fs1Var.D;
        View.OnLongClickListener onLongClickListener = fs1Var.L;
        checkableImageButton.setOnClickListener(onClickListener);
        eo7.P(checkableImageButton, onLongClickListener);
    }

    public void setEndIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        fs1 fs1Var = this.z;
        fs1Var.L = onLongClickListener;
        CheckableImageButton checkableImageButton = fs1Var.D;
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        eo7.P(checkableImageButton, onLongClickListener);
    }

    public void setEndIconScaleType(ImageView.ScaleType scaleType) {
        fs1 fs1Var = this.z;
        fs1Var.K = scaleType;
        fs1Var.D.setScaleType(scaleType);
        fs1Var.z.setScaleType(scaleType);
    }

    public void setEndIconTintList(ColorStateList colorStateList) {
        fs1 fs1Var = this.z;
        if (fs1Var.H != colorStateList) {
            fs1Var.H = colorStateList;
            eo7.c(fs1Var.x, fs1Var.D, colorStateList, fs1Var.I);
        }
    }

    public void setEndIconTintMode(PorterDuff.Mode mode) {
        fs1 fs1Var = this.z;
        if (fs1Var.I != mode) {
            fs1Var.I = mode;
            eo7.c(fs1Var.x, fs1Var.D, fs1Var.H, mode);
        }
    }

    public void setEndIconVisible(boolean z) {
        this.z.h(z);
    }

    public void setError(CharSequence charSequence) {
        q43 q43Var = this.H;
        if (!q43Var.q) {
            if (TextUtils.isEmpty(charSequence)) {
                return;
            } else {
                setErrorEnabled(true);
            }
        }
        if (TextUtils.isEmpty(charSequence)) {
            q43Var.f();
            return;
        }
        q43Var.c();
        q43Var.p = charSequence;
        q43Var.r.setText(charSequence);
        int i = q43Var.n;
        if (i != 1) {
            q43Var.o = 1;
        }
        q43Var.i(i, q43Var.o, q43Var.h(q43Var.r, charSequence));
    }

    public void setErrorAccessibilityLiveRegion(int i) {
        q43 q43Var = this.H;
        q43Var.t = i;
        bh bhVar = q43Var.r;
        if (bhVar != null) {
            bhVar.setAccessibilityLiveRegion(i);
        }
    }

    public void setErrorContentDescription(CharSequence charSequence) {
        q43 q43Var = this.H;
        q43Var.s = charSequence;
        bh bhVar = q43Var.r;
        if (bhVar != null) {
            bhVar.setContentDescription(charSequence);
        }
    }

    public void setErrorEnabled(boolean z) {
        q43 q43Var = this.H;
        TextInputLayout textInputLayout = q43Var.h;
        if (q43Var.q == z) {
            return;
        }
        q43Var.c();
        if (z) {
            bh bhVar = new bh(q43Var.g, null);
            q43Var.r = bhVar;
            bhVar.setId(com.testranker.android.R.id.textinput_error);
            q43Var.r.setTextAlignment(5);
            Typeface typeface = q43Var.B;
            if (typeface != null) {
                q43Var.r.setTypeface(typeface);
            }
            int i = q43Var.u;
            q43Var.u = i;
            bh bhVar2 = q43Var.r;
            if (bhVar2 != null) {
                q43Var.h.n(bhVar2, i);
            }
            ColorStateList colorStateList = q43Var.v;
            q43Var.v = colorStateList;
            bh bhVar3 = q43Var.r;
            if (bhVar3 != null && colorStateList != null) {
                bhVar3.setTextColor(colorStateList);
            }
            CharSequence charSequence = q43Var.s;
            q43Var.s = charSequence;
            bh bhVar4 = q43Var.r;
            if (bhVar4 != null) {
                bhVar4.setContentDescription(charSequence);
            }
            int i2 = q43Var.t;
            q43Var.t = i2;
            bh bhVar5 = q43Var.r;
            if (bhVar5 != null) {
                bhVar5.setAccessibilityLiveRegion(i2);
            }
            q43Var.r.setVisibility(4);
            q43Var.a(q43Var.r, 0);
        } else {
            q43Var.f();
            q43Var.g(q43Var.r, 0);
            q43Var.r = null;
            textInputLayout.t();
            textInputLayout.z();
        }
        q43Var.q = z;
    }

    public void setErrorIconDrawable(int i) {
        fs1 fs1Var = this.z;
        fs1Var.i(i != 0 ? l70.o(fs1Var.getContext(), i) : null);
        eo7.K(fs1Var.x, fs1Var.z, fs1Var.A);
    }

    public void setErrorIconOnClickListener(View.OnClickListener onClickListener) {
        fs1 fs1Var = this.z;
        CheckableImageButton checkableImageButton = fs1Var.z;
        View.OnLongClickListener onLongClickListener = fs1Var.C;
        checkableImageButton.setOnClickListener(onClickListener);
        eo7.P(checkableImageButton, onLongClickListener);
    }

    public void setErrorIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        fs1 fs1Var = this.z;
        fs1Var.C = onLongClickListener;
        CheckableImageButton checkableImageButton = fs1Var.z;
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        eo7.P(checkableImageButton, onLongClickListener);
    }

    public void setErrorIconTintList(ColorStateList colorStateList) {
        fs1 fs1Var = this.z;
        if (fs1Var.A != colorStateList) {
            fs1Var.A = colorStateList;
            eo7.c(fs1Var.x, fs1Var.z, colorStateList, fs1Var.B);
        }
    }

    public void setErrorIconTintMode(PorterDuff.Mode mode) {
        fs1 fs1Var = this.z;
        if (fs1Var.B != mode) {
            fs1Var.B = mode;
            eo7.c(fs1Var.x, fs1Var.z, fs1Var.A, mode);
        }
    }

    public void setErrorTextAppearance(int i) {
        q43 q43Var = this.H;
        q43Var.u = i;
        bh bhVar = q43Var.r;
        if (bhVar != null) {
            q43Var.h.n(bhVar, i);
        }
    }

    public void setErrorTextColor(ColorStateList colorStateList) {
        q43 q43Var = this.H;
        q43Var.v = colorStateList;
        bh bhVar = q43Var.r;
        if (bhVar == null || colorStateList == null) {
            return;
        }
        bhVar.setTextColor(colorStateList);
    }

    public void setExpandedHintEnabled(boolean z) {
        if (this.U0 != z) {
            this.U0 = z;
            w(false, false);
        }
    }

    public void setHelperText(CharSequence charSequence) {
        boolean zIsEmpty = TextUtils.isEmpty(charSequence);
        q43 q43Var = this.H;
        if (zIsEmpty) {
            if (q43Var.x) {
                setHelperTextEnabled(false);
                return;
            }
            return;
        }
        if (!q43Var.x) {
            setHelperTextEnabled(true);
        }
        q43Var.c();
        q43Var.w = charSequence;
        q43Var.y.setText(charSequence);
        int i = q43Var.n;
        if (i != 2) {
            q43Var.o = 2;
        }
        q43Var.i(i, q43Var.o, q43Var.h(q43Var.y, charSequence));
    }

    public void setHelperTextColor(ColorStateList colorStateList) {
        q43 q43Var = this.H;
        q43Var.A = colorStateList;
        bh bhVar = q43Var.y;
        if (bhVar == null || colorStateList == null) {
            return;
        }
        bhVar.setTextColor(colorStateList);
    }

    public void setHelperTextEnabled(boolean z) {
        q43 q43Var = this.H;
        TextInputLayout textInputLayout = q43Var.h;
        if (q43Var.x == z) {
            return;
        }
        q43Var.c();
        if (z) {
            bh bhVar = new bh(q43Var.g, null);
            q43Var.y = bhVar;
            bhVar.setId(com.testranker.android.R.id.textinput_helper_text);
            q43Var.y.setTextAlignment(5);
            Typeface typeface = q43Var.B;
            if (typeface != null) {
                q43Var.y.setTypeface(typeface);
            }
            q43Var.y.setVisibility(4);
            q43Var.y.setImportantForAccessibility(2);
            int i = q43Var.z;
            q43Var.z = i;
            bh bhVar2 = q43Var.y;
            if (bhVar2 != null) {
                bhVar2.setTextAppearance(i);
            }
            ColorStateList colorStateList = q43Var.A;
            q43Var.A = colorStateList;
            bh bhVar3 = q43Var.y;
            if (bhVar3 != null && colorStateList != null) {
                bhVar3.setTextColor(colorStateList);
            }
            q43Var.a(q43Var.y, 1);
        } else {
            q43Var.c();
            int i2 = q43Var.n;
            if (i2 == 2) {
                q43Var.o = 0;
            }
            q43Var.i(i2, q43Var.o, q43Var.h(q43Var.y, ""));
            q43Var.g(q43Var.y, 1);
            q43Var.y = null;
            textInputLayout.t();
            textInputLayout.z();
        }
        q43Var.x = z;
    }

    public void setHelperTextTextAppearance(int i) {
        q43 q43Var = this.H;
        q43Var.z = i;
        bh bhVar = q43Var.y;
        if (bhVar != null) {
            bhVar.setTextAppearance(i);
        }
    }

    public void setHint(int i) {
        setHint(i != 0 ? getResources().getText(i) : null);
    }

    public void setHintAnimationEnabled(boolean z) {
        this.V0 = z;
    }

    public void setHintEnabled(boolean z) {
        if (z != this.d0) {
            this.d0 = z;
            if (z) {
                CharSequence hint = this.B.getHint();
                if (!TextUtils.isEmpty(hint)) {
                    if (TextUtils.isEmpty(this.e0)) {
                        setHint(hint);
                    }
                    this.B.setHint((CharSequence) null);
                }
                this.f0 = true;
            } else {
                this.f0 = false;
                if (!TextUtils.isEmpty(this.e0) && TextUtils.isEmpty(this.B.getHint())) {
                    this.B.setHint(this.e0);
                }
                setHintInternal(null);
            }
            if (this.B != null) {
                v();
            }
        }
    }

    public void setHintMaxLines(int i) {
        yk0 yk0Var = this.T0;
        if (i != yk0Var.p0) {
            yk0Var.p0 = i;
            yk0Var.l(false);
        }
        yk0Var.v(i);
        requestLayout();
    }

    public void setHintTextAppearance(int i) {
        yk0 yk0Var = this.T0;
        yk0Var.q(i);
        this.H0 = yk0Var.p;
        if (this.B != null) {
            w(false, false);
            v();
        }
    }

    public void setHintTextColor(ColorStateList colorStateList) {
        if (this.H0 != colorStateList) {
            if (this.G0 == null) {
                this.T0.r(colorStateList);
            }
            this.H0 = colorStateList;
            if (this.B != null) {
                w(false, false);
            }
        }
    }

    public void setLengthCounter(f97 f97Var) {
        this.L = f97Var;
    }

    public void setMaxEms(int i) {
        this.E = i;
        EditText editText = this.B;
        if (editText == null || i == -1) {
            return;
        }
        editText.setMaxEms(i);
    }

    public void setMaxWidth(int i) {
        this.G = i;
        EditText editText = this.B;
        if (editText == null || i == -1) {
            return;
        }
        editText.setMaxWidth(i);
    }

    public void setMaxWidthResource(int i) {
        setMaxWidth(getContext().getResources().getDimensionPixelSize(i));
    }

    public void setMinEms(int i) {
        this.D = i;
        EditText editText = this.B;
        if (editText == null || i == -1) {
            return;
        }
        editText.setMinEms(i);
    }

    public void setMinWidth(int i) {
        this.F = i;
        EditText editText = this.B;
        if (editText == null || i == -1) {
            return;
        }
        editText.setMinWidth(i);
    }

    public void setMinWidthResource(int i) {
        setMinWidth(getContext().getResources().getDimensionPixelSize(i));
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(int i) {
        fs1 fs1Var = this.z;
        fs1Var.D.setContentDescription(i != 0 ? fs1Var.getResources().getText(i) : null);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(int i) {
        fs1 fs1Var = this.z;
        fs1Var.D.setImageDrawable(i != 0 ? l70.o(fs1Var.getContext(), i) : null);
    }

    @Deprecated
    public void setPasswordVisibilityToggleEnabled(boolean z) {
        fs1 fs1Var = this.z;
        if (z && fs1Var.F != 1) {
            fs1Var.g(1);
        } else if (z) {
            fs1Var.getClass();
        } else {
            fs1Var.g(0);
        }
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintList(ColorStateList colorStateList) {
        fs1 fs1Var = this.z;
        fs1Var.H = colorStateList;
        eo7.c(fs1Var.x, fs1Var.D, colorStateList, fs1Var.I);
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintMode(PorterDuff.Mode mode) {
        fs1 fs1Var = this.z;
        fs1Var.I = mode;
        eo7.c(fs1Var.x, fs1Var.D, fs1Var.H, mode);
    }

    public void setPlaceholderText(CharSequence charSequence) {
        if (this.R == null) {
            bh bhVar = new bh(getContext(), null);
            this.R = bhVar;
            bhVar.setId(com.testranker.android.R.id.textinput_placeholder);
            this.R.setImportantForAccessibility(1);
            this.R.setAccessibilityLiveRegion(1);
            s12 s12VarF = f();
            this.U = s12VarF;
            ((ze7) s12VarF).y = 67L;
            this.V = f();
            setPlaceholderTextAppearance(this.T);
            setPlaceholderTextColor(this.S);
            nw7.p(this.R, new hm1(6));
        }
        if (TextUtils.isEmpty(charSequence)) {
            setPlaceholderTextEnabled(false);
        } else {
            if (!this.Q) {
                setPlaceholderTextEnabled(true);
            }
            this.P = charSequence;
        }
        EditText editText = this.B;
        x(editText != null ? editText.getText() : null);
    }

    public void setPlaceholderTextAppearance(int i) {
        this.T = i;
        bh bhVar = this.R;
        if (bhVar != null) {
            bhVar.setTextAppearance(i);
        }
    }

    public void setPlaceholderTextColor(ColorStateList colorStateList) {
        if (this.S != colorStateList) {
            this.S = colorStateList;
            bh bhVar = this.R;
            if (bhVar == null || colorStateList == null) {
                return;
            }
            bhVar.setTextColor(colorStateList);
        }
    }

    public void setPrefixText(CharSequence charSequence) {
        az6 az6Var = this.y;
        az6Var.getClass();
        az6Var.z = TextUtils.isEmpty(charSequence) ? null : charSequence;
        az6Var.y.setText(charSequence);
        az6Var.f();
    }

    public void setPrefixTextAppearance(int i) {
        this.y.y.setTextAppearance(i);
    }

    public void setPrefixTextColor(ColorStateList colorStateList) {
        this.y.y.setTextColor(colorStateList);
    }

    public void setShapeAppearanceModel(am6 am6Var) {
        m34 m34Var = this.g0;
        if (m34Var == null || m34Var.i() == am6Var) {
            return;
        }
        this.m0 = am6Var;
        c();
    }

    public void setStartIconCheckable(boolean z) {
        this.y.A.setCheckable(z);
    }

    public void setStartIconContentDescription(int i) {
        setStartIconContentDescription(i != 0 ? getResources().getText(i) : null);
    }

    public void setStartIconDrawable(int i) {
        setStartIconDrawable(i != 0 ? l70.o(getContext(), i) : null);
    }

    public void setStartIconMinSize(int i) {
        az6 az6Var = this.y;
        if (i < 0) {
            az6Var.getClass();
            p70.s("startIconSize cannot be less than 0");
        } else if (i != az6Var.D) {
            az6Var.D = i;
            CheckableImageButton checkableImageButton = az6Var.A;
            checkableImageButton.setMinimumWidth(i);
            checkableImageButton.setMinimumHeight(i);
        }
    }

    public void setStartIconOnClickListener(View.OnClickListener onClickListener) {
        az6 az6Var = this.y;
        CheckableImageButton checkableImageButton = az6Var.A;
        View.OnLongClickListener onLongClickListener = az6Var.F;
        checkableImageButton.setOnClickListener(onClickListener);
        eo7.P(checkableImageButton, onLongClickListener);
    }

    public void setStartIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        az6 az6Var = this.y;
        az6Var.F = onLongClickListener;
        CheckableImageButton checkableImageButton = az6Var.A;
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        eo7.P(checkableImageButton, onLongClickListener);
    }

    public void setStartIconScaleType(ImageView.ScaleType scaleType) {
        az6 az6Var = this.y;
        az6Var.E = scaleType;
        az6Var.A.setScaleType(scaleType);
    }

    public void setStartIconTintList(ColorStateList colorStateList) {
        az6 az6Var = this.y;
        if (az6Var.B != colorStateList) {
            az6Var.B = colorStateList;
            eo7.c(az6Var.x, az6Var.A, colorStateList, az6Var.C);
        }
    }

    public void setStartIconTintMode(PorterDuff.Mode mode) {
        az6 az6Var = this.y;
        if (az6Var.C != mode) {
            az6Var.C = mode;
            eo7.c(az6Var.x, az6Var.A, az6Var.B, mode);
        }
    }

    public void setStartIconVisible(boolean z) {
        this.y.d(z);
    }

    public void setSuffixText(CharSequence charSequence) {
        fs1 fs1Var = this.z;
        fs1Var.getClass();
        fs1Var.M = TextUtils.isEmpty(charSequence) ? null : charSequence;
        fs1Var.N.setText(charSequence);
        fs1Var.n();
    }

    public void setSuffixTextAppearance(int i) {
        this.z.N.setTextAppearance(i);
    }

    public void setSuffixTextColor(ColorStateList colorStateList) {
        this.z.N.setTextColor(colorStateList);
    }

    public void setTextInputAccessibilityDelegate(e97 e97Var) {
        EditText editText = this.B;
        if (editText != null) {
            nw7.p(editText, e97Var);
        }
    }

    public void setTypeface(Typeface typeface) {
        if (typeface != this.z0) {
            this.z0 = typeface;
            yk0 yk0Var = this.T0;
            boolean zT = yk0Var.t(typeface);
            boolean z = yk0Var.z(typeface);
            if (zT || z) {
                yk0Var.l(false);
            }
            q43 q43Var = this.H;
            if (typeface != q43Var.B) {
                q43Var.B = typeface;
                bh bhVar = q43Var.r;
                if (bhVar != null) {
                    bhVar.setTypeface(typeface);
                }
                bh bhVar2 = q43Var.y;
                if (bhVar2 != null) {
                    bhVar2.setTypeface(typeface);
                }
            }
            bh bhVar3 = this.M;
            if (bhVar3 != null) {
                bhVar3.setTypeface(typeface);
            }
        }
    }

    public final void t() {
        Drawable background;
        bh bhVar;
        EditText editText = this.B;
        if (editText == null || this.p0 != 0 || (background = editText.getBackground()) == null) {
            return;
        }
        int[] iArr = zl1.a;
        Drawable drawableMutate = background.mutate();
        if (o()) {
            drawableMutate.setColorFilter(tf.c(getErrorCurrentTextColors(), PorterDuff.Mode.SRC_IN));
        } else if (this.K && (bhVar = this.M) != null) {
            drawableMutate.setColorFilter(tf.c(bhVar.getCurrentTextColor(), PorterDuff.Mode.SRC_IN));
        } else {
            drawableMutate.clearColorFilter();
            this.B.refreshDrawableState();
        }
    }

    public final void u() {
        EditText editText = this.B;
        if (editText == null || this.g0 == null) {
            return;
        }
        if ((this.j0 || editText.getBackground() == null) && this.p0 != 0) {
            this.B.setBackground(getEditTextBoxBackground());
            this.j0 = true;
        }
    }

    public final void v() {
        if (this.p0 != 1) {
            FrameLayout frameLayout = this.x;
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) frameLayout.getLayoutParams();
            int iE = e();
            if (iE != layoutParams.topMargin) {
                layoutParams.topMargin = iE;
                frameLayout.requestLayout();
            }
        }
    }

    public final void w(boolean z, boolean z2) {
        ColorStateList colorStateList;
        bh bhVar;
        boolean zIsEnabled = isEnabled();
        EditText editText = this.B;
        boolean z3 = (editText == null || TextUtils.isEmpty(editText.getText())) ? false : true;
        EditText editText2 = this.B;
        boolean z4 = editText2 != null && editText2.hasFocus();
        ColorStateList colorStateList2 = this.G0;
        yk0 yk0Var = this.T0;
        if (colorStateList2 != null) {
            yk0Var.n(colorStateList2);
        }
        if (!zIsEnabled) {
            ColorStateList colorStateList3 = this.G0;
            int colorForState = this.Q0;
            if (colorStateList3 != null) {
                colorForState = colorStateList3.getColorForState(new int[]{-16842910}, colorForState);
            }
            yk0Var.n(ColorStateList.valueOf(colorForState));
        } else if (o()) {
            bh bhVar2 = this.H.r;
            yk0Var.n(bhVar2 != null ? bhVar2.getTextColors() : null);
        } else if (this.K && (bhVar = this.M) != null) {
            yk0Var.n(bhVar.getTextColors());
        } else if (z4 && (colorStateList = this.H0) != null) {
            yk0Var.r(colorStateList);
        }
        fs1 fs1Var = this.z;
        az6 az6Var = this.y;
        if (z3 || !this.U0 || (isEnabled() && z4)) {
            if (z2 || this.S0) {
                ValueAnimator valueAnimator = this.W0;
                if (valueAnimator != null && valueAnimator.isRunning()) {
                    this.W0.cancel();
                }
                if (z && this.V0) {
                    b(1.0f);
                } else {
                    yk0Var.A(1.0f);
                }
                this.S0 = false;
                if (g()) {
                    l();
                }
                EditText editText3 = this.B;
                x(editText3 != null ? editText3.getText() : null);
                az6Var.G = false;
                az6Var.f();
                fs1Var.O = false;
                fs1Var.n();
                return;
            }
            return;
        }
        if (z2 || !this.S0) {
            ValueAnimator valueAnimator2 = this.W0;
            if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                this.W0.cancel();
            }
            if (z && this.V0) {
                b(0.0f);
            } else {
                yk0Var.A(0.0f);
            }
            if (g() && !((xz0) this.g0).e0.q.isEmpty() && g()) {
                ((xz0) this.g0).w(0.0f, 0.0f, 0.0f, 0.0f);
            }
            this.S0 = true;
            bh bhVar3 = this.R;
            if (bhVar3 != null && this.Q) {
                bhVar3.setText((CharSequence) null);
                df7.a(this.x, this.V);
                this.R.setVisibility(4);
            }
            az6Var.G = true;
            az6Var.f();
            fs1Var.O = true;
            fs1Var.n();
        }
    }

    public final void x(Editable editable) {
        ((a66) this.L).getClass();
        int length = editable != null ? editable.length() : 0;
        FrameLayout frameLayout = this.x;
        if (length != 0 || this.S0) {
            bh bhVar = this.R;
            if (bhVar == null || !this.Q) {
                return;
            }
            bhVar.setText((CharSequence) null);
            df7.a(frameLayout, this.V);
            this.R.setVisibility(4);
            return;
        }
        if (this.R == null || !this.Q || TextUtils.isEmpty(this.P)) {
            return;
        }
        this.R.setText(this.P);
        df7.a(frameLayout, this.U);
        this.R.setVisibility(0);
        this.R.bringToFront();
    }

    public final void y(boolean z, boolean z2) {
        int defaultColor = this.L0.getDefaultColor();
        int colorForState = this.L0.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, defaultColor);
        int colorForState2 = this.L0.getColorForState(new int[]{R.attr.state_activated, R.attr.state_enabled}, defaultColor);
        if (z) {
            this.u0 = colorForState2;
        } else if (z2) {
            this.u0 = colorForState;
        } else {
            this.u0 = defaultColor;
        }
    }

    public final void z() {
        bh bhVar;
        EditText editText;
        EditText editText2;
        if (this.g0 == null || this.p0 == 0) {
            return;
        }
        boolean z = isFocused() || ((editText2 = this.B) != null && editText2.hasFocus());
        boolean z2 = isHovered() || ((editText = this.B) != null && editText.isHovered());
        if (!isEnabled()) {
            this.u0 = this.Q0;
        } else if (o()) {
            if (this.L0 != null) {
                y(z, z2);
            } else {
                this.u0 = getErrorCurrentTextColors();
            }
        } else if (!this.K || (bhVar = this.M) == null) {
            if (z) {
                this.u0 = this.K0;
            } else if (z2) {
                this.u0 = this.J0;
            } else {
                this.u0 = this.I0;
            }
        } else if (this.L0 != null) {
            y(z, z2);
        } else {
            this.u0 = bhVar.getCurrentTextColor();
        }
        if (Build.VERSION.SDK_INT >= 29) {
            r();
        }
        fs1 fs1Var = this.z;
        TextInputLayout textInputLayout = fs1Var.x;
        CheckableImageButton checkableImageButton = fs1Var.D;
        TextInputLayout textInputLayout2 = fs1Var.x;
        fs1Var.l();
        eo7.K(textInputLayout2, fs1Var.z, fs1Var.A);
        eo7.K(textInputLayout2, checkableImageButton, fs1Var.H);
        if (fs1Var.a() instanceof tn1) {
            if (!textInputLayout.o() || checkableImageButton.getDrawable() == null) {
                eo7.c(textInputLayout, checkableImageButton, fs1Var.H, fs1Var.I);
            } else {
                Drawable drawableMutate = checkableImageButton.getDrawable().mutate();
                drawableMutate.setTint(textInputLayout.getErrorCurrentTextColors());
                checkableImageButton.setImageDrawable(drawableMutate);
            }
        }
        az6 az6Var = this.y;
        eo7.K(az6Var.x, az6Var.A, az6Var.B);
        if (this.p0 == 2) {
            int i = this.r0;
            if (z && isEnabled()) {
                this.r0 = this.t0;
            } else {
                this.r0 = this.s0;
            }
            if (this.r0 != i && g() && !this.S0) {
                if (g()) {
                    ((xz0) this.g0).w(0.0f, 0.0f, 0.0f, 0.0f);
                }
                l();
            }
        }
        if (this.p0 == 1) {
            if (!isEnabled()) {
                this.v0 = this.N0;
            } else if (z2 && !z) {
                this.v0 = this.P0;
            } else if (z) {
                this.v0 = this.O0;
            } else {
                this.v0 = this.M0;
            }
        }
        c();
        if (getEndIconMode() == 3) {
            EditText editText3 = this.B;
            if ((editText3 instanceof AutoCompleteTextView) && editText3.getInputType() == 0) {
                getEndIconView().setFocusable(false);
                getEndIconView().setClickable(false);
            } else {
                getEndIconView().setFocusable(true);
                getEndIconView().setClickable(true);
            }
        }
    }

    public void setHint(CharSequence charSequence) {
        if (this.d0) {
            setHintInternal(charSequence);
            sendAccessibilityEvent(2048);
        }
    }

    public void setStartIconContentDescription(CharSequence charSequence) {
        this.y.b(charSequence);
    }

    public void setStartIconDrawable(Drawable drawable) {
        this.y.c(drawable);
    }

    public void setEndIconContentDescription(CharSequence charSequence) {
        this.z.f(charSequence);
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(CharSequence charSequence) {
        this.z.D.setContentDescription(charSequence);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(Drawable drawable) {
        this.z.D.setImageDrawable(drawable);
    }

    public void setErrorIconDrawable(Drawable drawable) {
        this.z.i(drawable);
    }

    public void setEndIconDrawable(Drawable drawable) {
        fs1 fs1Var = this.z;
        TextInputLayout textInputLayout = fs1Var.x;
        CheckableImageButton checkableImageButton = fs1Var.D;
        checkableImageButton.setImageDrawable(drawable);
        if (drawable != null) {
            eo7.c(textInputLayout, checkableImageButton, fs1Var.H, fs1Var.I);
            eo7.K(textInputLayout, checkableImageButton, fs1Var.H);
        }
    }

    public TextInputLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.testranker.android.R.attr.textInputStyle);
    }

    public TextInputLayout(Context context) {
        this(context, null);
    }
}
