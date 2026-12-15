package defpackage;

import android.R;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.InputFilter;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.TransformationMethod;
import android.view.ActionMode;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.CompoundButton;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class t47 extends CompoundButton {
    public static final le0 r0 = new le0(Float.class, "thumbPos", 5);
    public static final int[] s0 = {R.attr.state_checked};
    public boolean A;
    public boolean B;
    public Drawable C;
    public ColorStateList D;
    public PorterDuff.Mode E;
    public boolean F;
    public boolean G;
    public int H;
    public int I;
    public int J;
    public boolean K;
    public CharSequence L;
    public CharSequence M;
    public CharSequence N;
    public CharSequence O;
    public boolean P;
    public int Q;
    public final int R;
    public float S;
    public float T;
    public final VelocityTracker U;
    public final int V;
    public float W;
    public int a0;
    public int b0;
    public int c0;
    public int d0;
    public int e0;
    public int f0;
    public int g0;
    public boolean h0;
    public final TextPaint i0;
    public final ColorStateList j0;
    public StaticLayout k0;
    public StaticLayout l0;
    public final p9 m0;
    public ObjectAnimator n0;
    public wf o0;
    public sq1 p0;
    public final Rect q0;
    public Drawable x;
    public ColorStateList y;
    public PorterDuff.Mode z;

    public t47(Context context) {
        Typeface typeface;
        int resourceId;
        super(context, null, com.testranker.android.R.attr.switchStyle);
        this.y = null;
        this.z = null;
        this.A = false;
        this.B = false;
        this.D = null;
        this.E = null;
        this.F = false;
        this.G = false;
        this.U = VelocityTracker.obtain();
        this.h0 = true;
        this.q0 = new Rect();
        y97.a(this, getContext());
        TextPaint textPaint = new TextPaint(1);
        this.i0 = textPaint;
        textPaint.density = getResources().getDisplayMetrics().density;
        int[] iArr = fi5.w;
        zu4 zu4VarK = zu4.k(com.testranker.android.R.attr.switchStyle, 0, context, null, iArr);
        TypedArray typedArray = (TypedArray) zu4VarK.z;
        nw7.o(this, context, iArr, null, typedArray, com.testranker.android.R.attr.switchStyle, 0);
        Drawable drawableE = zu4VarK.e(2);
        this.x = drawableE;
        if (drawableE != null) {
            drawableE.setCallback(this);
        }
        Drawable drawableE2 = zu4VarK.e(11);
        this.C = drawableE2;
        if (drawableE2 != null) {
            drawableE2.setCallback(this);
        }
        setTextOnInternal(typedArray.getText(0));
        setTextOffInternal(typedArray.getText(1));
        this.P = typedArray.getBoolean(3, true);
        this.H = typedArray.getDimensionPixelSize(8, 0);
        this.I = typedArray.getDimensionPixelSize(5, 0);
        this.J = typedArray.getDimensionPixelSize(6, 0);
        this.K = typedArray.getBoolean(4, false);
        ColorStateList colorStateListD = zu4VarK.d(9);
        if (colorStateListD != null) {
            this.y = colorStateListD;
            this.A = true;
        }
        PorterDuff.Mode modeC = zl1.c(typedArray.getInt(10, -1), null);
        if (this.z != modeC) {
            this.z = modeC;
            this.B = true;
        }
        if (this.A || this.B) {
            a();
        }
        ColorStateList colorStateListD2 = zu4VarK.d(12);
        if (colorStateListD2 != null) {
            this.D = colorStateListD2;
            this.F = true;
        }
        PorterDuff.Mode modeC2 = zl1.c(typedArray.getInt(13, -1), null);
        if (this.E != modeC2) {
            this.E = modeC2;
            this.G = true;
        }
        if (this.F || this.G) {
            b();
        }
        int resourceId2 = typedArray.getResourceId(7, 0);
        if (resourceId2 != 0) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(resourceId2, fi5.x);
            ColorStateList colorStateList = (!typedArrayObtainStyledAttributes.hasValue(3) || (resourceId = typedArrayObtainStyledAttributes.getResourceId(3, 0)) == 0 || (colorStateList = lq7.y(context, resourceId)) == null) ? typedArrayObtainStyledAttributes.getColorStateList(3) : colorStateList;
            if (colorStateList != null) {
                this.j0 = colorStateList;
            } else {
                this.j0 = getTextColors();
            }
            int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
            if (dimensionPixelSize != 0) {
                float f = dimensionPixelSize;
                if (f != textPaint.getTextSize()) {
                    textPaint.setTextSize(f);
                    requestLayout();
                }
            }
            int i = typedArrayObtainStyledAttributes.getInt(1, -1);
            int i2 = typedArrayObtainStyledAttributes.getInt(2, -1);
            if (i == 1) {
                typeface = Typeface.SANS_SERIF;
            } else if (i != 2) {
                typeface = i != 3 ? null : Typeface.MONOSPACE;
            } else {
                typeface = Typeface.SERIF;
            }
            if (i2 > 0) {
                Typeface typefaceDefaultFromStyle = typeface == null ? Typeface.defaultFromStyle(i2) : Typeface.create(typeface, i2);
                setSwitchTypeface(typefaceDefaultFromStyle);
                int i3 = (~(typefaceDefaultFromStyle != null ? typefaceDefaultFromStyle.getStyle() : 0)) & i2;
                textPaint.setFakeBoldText((i3 & 1) != 0);
                textPaint.setTextSkewX((2 & i3) != 0 ? -0.25f : 0.0f);
            } else {
                textPaint.setFakeBoldText(false);
                textPaint.setTextSkewX(0.0f);
                setSwitchTypeface(typeface);
            }
            if (typedArrayObtainStyledAttributes.getBoolean(14, false)) {
                Context context2 = getContext();
                p9 p9Var = new p9();
                p9Var.x = context2.getResources().getConfiguration().locale;
                this.m0 = p9Var;
            } else {
                this.m0 = null;
            }
            setTextOnInternal(this.L);
            setTextOffInternal(this.N);
            typedArrayObtainStyledAttributes.recycle();
        }
        new xg(this).f(null, com.testranker.android.R.attr.switchStyle);
        zu4VarK.l();
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.R = viewConfiguration.getScaledTouchSlop();
        this.V = viewConfiguration.getScaledMinimumFlingVelocity();
        getEmojiTextViewHelper().b(null, com.testranker.android.R.attr.switchStyle);
        refreshDrawableState();
        setChecked(isChecked());
    }

    private wf getEmojiTextViewHelper() {
        if (this.o0 == null) {
            this.o0 = new wf(this);
        }
        return this.o0;
    }

    private boolean getTargetCheckedState() {
        return this.W > 0.5f;
    }

    private int getThumbOffset() {
        boolean z = uy7.a;
        int layoutDirection = getLayoutDirection();
        float f = this.W;
        if (layoutDirection == 1) {
            f = 1.0f - f;
        }
        return (int) ((f * getThumbScrollRange()) + 0.5f);
    }

    private int getThumbScrollRange() {
        Drawable drawable = this.C;
        if (drawable == null) {
            return 0;
        }
        Rect rect = this.q0;
        drawable.getPadding(rect);
        Drawable drawable2 = this.x;
        Rect rectB = drawable2 != null ? zl1.b(drawable2) : zl1.c;
        return ((((this.a0 - this.c0) - rect.left) - rect.right) - rectB.left) - rectB.right;
    }

    private void setTextOffInternal(CharSequence charSequence) {
        this.N = charSequence;
        TransformationMethod transformationMethodS = ((hj7) getEmojiTextViewHelper().b.x).S(this.m0);
        if (transformationMethodS != null) {
            charSequence = transformationMethodS.getTransformation(charSequence, this);
        }
        this.O = charSequence;
        this.l0 = null;
        if (this.P) {
            d();
        }
    }

    private void setTextOnInternal(CharSequence charSequence) {
        this.L = charSequence;
        TransformationMethod transformationMethodS = ((hj7) getEmojiTextViewHelper().b.x).S(this.m0);
        if (transformationMethodS != null) {
            charSequence = transformationMethodS.getTransformation(charSequence, this);
        }
        this.M = charSequence;
        this.k0 = null;
        if (this.P) {
            d();
        }
    }

    public final void a() {
        Drawable drawable = this.x;
        if (drawable != null) {
            if (this.A || this.B) {
                Drawable drawableMutate = drawable.mutate();
                this.x = drawableMutate;
                if (this.A) {
                    drawableMutate.setTintList(this.y);
                }
                if (this.B) {
                    this.x.setTintMode(this.z);
                }
                if (this.x.isStateful()) {
                    this.x.setState(getDrawableState());
                }
            }
        }
    }

    public final void b() {
        Drawable drawable = this.C;
        if (drawable != null) {
            if (this.F || this.G) {
                Drawable drawableMutate = drawable.mutate();
                this.C = drawableMutate;
                if (this.F) {
                    drawableMutate.setTintList(this.D);
                }
                if (this.G) {
                    this.C.setTintMode(this.E);
                }
                if (this.C.isStateful()) {
                    this.C.setState(getDrawableState());
                }
            }
        }
    }

    public final void c() {
        setTextOnInternal(this.L);
        setTextOffInternal(this.N);
        requestLayout();
    }

    public final void d() {
        if (this.p0 == null && ((hj7) this.o0.b.x).y() && fq1.k != null) {
            fq1 fq1VarA = fq1.a();
            int iB = fq1VarA.b();
            if (iB == 3 || iB == 0) {
                sq1 sq1Var = new sq1(this);
                this.p0 = sq1Var;
                fq1VarA.f(sq1Var);
            }
        }
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int i;
        int i2;
        int i3 = this.d0;
        int i4 = this.e0;
        int i5 = this.f0;
        int i6 = this.g0;
        int thumbOffset = getThumbOffset() + i3;
        Drawable drawable = this.x;
        Rect rectB = drawable != null ? zl1.b(drawable) : zl1.c;
        Drawable drawable2 = this.C;
        Rect rect = this.q0;
        if (drawable2 != null) {
            drawable2.getPadding(rect);
            int i7 = rect.left;
            thumbOffset += i7;
            if (rectB != null) {
                int i8 = rectB.left;
                if (i8 > i7) {
                    i3 += i8 - i7;
                }
                int i9 = rectB.top;
                int i10 = rect.top;
                i = i9 > i10 ? (i9 - i10) + i4 : i4;
                int i11 = rectB.right;
                int i12 = rect.right;
                if (i11 > i12) {
                    i5 -= i11 - i12;
                }
                int i13 = rectB.bottom;
                int i14 = rect.bottom;
                if (i13 > i14) {
                    i2 = i6 - (i13 - i14);
                }
                this.C.setBounds(i3, i, i5, i2);
            } else {
                i = i4;
            }
            i2 = i6;
            this.C.setBounds(i3, i, i5, i2);
        }
        Drawable drawable3 = this.x;
        if (drawable3 != null) {
            drawable3.getPadding(rect);
            int i15 = thumbOffset - rect.left;
            int i16 = thumbOffset + this.c0 + rect.right;
            this.x.setBounds(i15, i4, i16, i6);
            Drawable background = getBackground();
            if (background != null) {
                background.setHotspotBounds(i15, i4, i16, i6);
            }
        }
        super.draw(canvas);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableHotspotChanged(float f, float f2) {
        super.drawableHotspotChanged(f, f2);
        Drawable drawable = this.x;
        if (drawable != null) {
            drawable.setHotspot(f, f2);
        }
        Drawable drawable2 = this.C;
        if (drawable2 != null) {
            drawable2.setHotspot(f, f2);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.x;
        boolean state = (drawable == null || !drawable.isStateful()) ? false : drawable.setState(drawableState);
        Drawable drawable2 = this.C;
        if (drawable2 != null && drawable2.isStateful()) {
            state |= drawable2.setState(drawableState);
        }
        if (state) {
            invalidate();
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingLeft() {
        boolean z = uy7.a;
        if (getLayoutDirection() != 1) {
            return super.getCompoundPaddingLeft();
        }
        int compoundPaddingLeft = super.getCompoundPaddingLeft() + this.a0;
        return !TextUtils.isEmpty(getText()) ? compoundPaddingLeft + this.J : compoundPaddingLeft;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingRight() {
        boolean z = uy7.a;
        if (getLayoutDirection() == 1) {
            return super.getCompoundPaddingRight();
        }
        int compoundPaddingRight = super.getCompoundPaddingRight() + this.a0;
        return !TextUtils.isEmpty(getText()) ? compoundPaddingRight + this.J : compoundPaddingRight;
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return zj4.I(super.getCustomSelectionActionModeCallback());
    }

    public boolean getShowText() {
        return this.P;
    }

    public boolean getSplitTrack() {
        return this.K;
    }

    public int getSwitchMinWidth() {
        return this.I;
    }

    public int getSwitchPadding() {
        return this.J;
    }

    public CharSequence getTextOff() {
        return this.N;
    }

    public CharSequence getTextOn() {
        return this.L;
    }

    public Drawable getThumbDrawable() {
        return this.x;
    }

    public final float getThumbPosition() {
        return this.W;
    }

    public int getThumbTextPadding() {
        return this.H;
    }

    public ColorStateList getThumbTintList() {
        return this.y;
    }

    public PorterDuff.Mode getThumbTintMode() {
        return this.z;
    }

    public Drawable getTrackDrawable() {
        return this.C;
    }

    public ColorStateList getTrackTintList() {
        return this.D;
    }

    public PorterDuff.Mode getTrackTintMode() {
        return this.E;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.x;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.C;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        ObjectAnimator objectAnimator = this.n0;
        if (objectAnimator == null || !objectAnimator.isStarted()) {
            return;
        }
        this.n0.end();
        this.n0 = null;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i + 1);
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, s0);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        int width;
        super.onDraw(canvas);
        Drawable drawable = this.C;
        Rect rect = this.q0;
        if (drawable != null) {
            drawable.getPadding(rect);
        } else {
            rect.setEmpty();
        }
        int i = this.e0;
        int i2 = this.g0;
        int i3 = i + rect.top;
        int i4 = i2 - rect.bottom;
        Drawable drawable2 = this.x;
        if (drawable != null) {
            if (!this.K || drawable2 == null) {
                drawable.draw(canvas);
            } else {
                Rect rectB = zl1.b(drawable2);
                drawable2.copyBounds(rect);
                rect.left += rectB.left;
                rect.right -= rectB.right;
                int iSave = canvas.save();
                canvas.clipRect(rect, Region.Op.DIFFERENCE);
                drawable.draw(canvas);
                canvas.restoreToCount(iSave);
            }
        }
        int iSave2 = canvas.save();
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
        StaticLayout staticLayout = getTargetCheckedState() ? this.k0 : this.l0;
        if (staticLayout != null) {
            int[] drawableState = getDrawableState();
            TextPaint textPaint = this.i0;
            ColorStateList colorStateList = this.j0;
            if (colorStateList != null) {
                textPaint.setColor(colorStateList.getColorForState(drawableState, 0));
            }
            textPaint.drawableState = drawableState;
            if (drawable2 != null) {
                Rect bounds = drawable2.getBounds();
                width = bounds.left + bounds.right;
            } else {
                width = getWidth();
            }
            canvas.translate((width / 2) - (staticLayout.getWidth() / 2), ((i3 + i4) / 2) - (staticLayout.getHeight() / 2));
            staticLayout.draw(canvas);
        }
        canvas.restoreToCount(iSave2);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("android.widget.Switch");
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.Switch");
        if (Build.VERSION.SDK_INT < 30) {
            CharSequence charSequence = isChecked() ? this.L : this.N;
            if (TextUtils.isEmpty(charSequence)) {
                return;
            }
            CharSequence text = accessibilityNodeInfo.getText();
            if (TextUtils.isEmpty(text)) {
                accessibilityNodeInfo.setText(charSequence);
                return;
            }
            StringBuilder sb = new StringBuilder();
            sb.append(text);
            sb.append(' ');
            sb.append(charSequence);
            accessibilityNodeInfo.setText(sb);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int iMax;
        int width;
        int paddingLeft;
        int height;
        int paddingTop;
        super.onLayout(z, i, i2, i3, i4);
        int iMax2 = 0;
        if (this.x != null) {
            Drawable drawable = this.C;
            Rect rect = this.q0;
            if (drawable != null) {
                drawable.getPadding(rect);
            } else {
                rect.setEmpty();
            }
            Rect rectB = zl1.b(this.x);
            iMax = Math.max(0, rectB.left - rect.left);
            iMax2 = Math.max(0, rectB.right - rect.right);
        } else {
            iMax = 0;
        }
        boolean z2 = uy7.a;
        if (getLayoutDirection() == 1) {
            paddingLeft = getPaddingLeft() + iMax;
            width = ((this.a0 + paddingLeft) - iMax) - iMax2;
        } else {
            width = (getWidth() - getPaddingRight()) - iMax2;
            paddingLeft = (width - this.a0) + iMax + iMax2;
        }
        int gravity = getGravity() & 112;
        if (gravity == 16) {
            int height2 = ((getHeight() + getPaddingTop()) - getPaddingBottom()) / 2;
            int i5 = this.b0;
            int i6 = height2 - (i5 / 2);
            height = i5 + i6;
            paddingTop = i6;
        } else if (gravity != 80) {
            paddingTop = getPaddingTop();
            height = this.b0 + paddingTop;
        } else {
            height = getHeight() - getPaddingBottom();
            paddingTop = height - this.b0;
        }
        this.d0 = paddingLeft;
        this.e0 = paddingTop;
        this.g0 = height;
        this.f0 = width;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        int intrinsicWidth;
        int intrinsicHeight;
        int iMax;
        int intrinsicHeight2 = 0;
        if (this.P) {
            StaticLayout staticLayout = this.k0;
            TextPaint textPaint = this.i0;
            if (staticLayout == null) {
                CharSequence charSequence = this.M;
                this.k0 = new StaticLayout(charSequence, textPaint, charSequence != null ? (int) Math.ceil(Layout.getDesiredWidth(charSequence, textPaint)) : 0, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
            }
            if (this.l0 == null) {
                CharSequence charSequence2 = this.O;
                this.l0 = new StaticLayout(charSequence2, textPaint, charSequence2 != null ? (int) Math.ceil(Layout.getDesiredWidth(charSequence2, textPaint)) : 0, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
            }
        }
        Drawable drawable = this.x;
        Rect rect = this.q0;
        if (drawable != null) {
            drawable.getPadding(rect);
            intrinsicWidth = (this.x.getIntrinsicWidth() - rect.left) - rect.right;
            intrinsicHeight = this.x.getIntrinsicHeight();
        } else {
            intrinsicWidth = 0;
            intrinsicHeight = 0;
        }
        if (this.P) {
            iMax = (this.H * 2) + Math.max(this.k0.getWidth(), this.l0.getWidth());
        } else {
            iMax = 0;
        }
        this.c0 = Math.max(iMax, intrinsicWidth);
        Drawable drawable2 = this.C;
        if (drawable2 != null) {
            drawable2.getPadding(rect);
            intrinsicHeight2 = this.C.getIntrinsicHeight();
        } else {
            rect.setEmpty();
        }
        int iMax2 = rect.left;
        int iMax3 = rect.right;
        Drawable drawable3 = this.x;
        if (drawable3 != null) {
            Rect rectB = zl1.b(drawable3);
            iMax2 = Math.max(iMax2, rectB.left);
            iMax3 = Math.max(iMax3, rectB.right);
        }
        boolean z = this.h0;
        int iMax4 = this.I;
        if (z) {
            iMax4 = Math.max(iMax4, (this.c0 * 2) + iMax2 + iMax3);
        }
        int iMax5 = Math.max(intrinsicHeight2, intrinsicHeight);
        this.a0 = iMax4;
        this.b0 = iMax5;
        super.onMeasure(i, i2);
        if (getMeasuredHeight() < iMax5) {
            setMeasuredDimension(getMeasuredWidthAndState(), iMax5);
        }
    }

    @Override // android.view.View
    public final void onPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onPopulateAccessibilityEvent(accessibilityEvent);
        CharSequence charSequence = isChecked() ? this.L : this.N;
        if (charSequence != null) {
            accessibilityEvent.getText().add(charSequence);
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x008e */
    /* JADX WARN: Code duplicated, block: B:42:0x0093 */
    /* JADX WARN: Code duplicated, block: B:47:0x00a3 */
    /* JADX WARN: Code duplicated, block: B:50:0x00aa */
    /* JADX WARN: Code duplicated, block: B:52:0x00be */
    /* JADX WARN: Code duplicated, block: B:61:0x00d3 */
    /* JADX WARN: Code duplicated, block: B:62:0x00d8 */
    /* JADX WARN: Code duplicated, block: B:64:0x00db */
    /* JADX WARN: Code duplicated, block: B:67:0x00f2 */
    @Override // android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        boolean zIsChecked;
        boolean targetCheckedState;
        float xVelocity;
        float f;
        VelocityTracker velocityTracker = this.U;
        velocityTracker.addMovement(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        int i = this.R;
        if (actionMasked != 0) {
            float f2 = 0.0f;
            if (actionMasked == 1) {
                if (this.Q == 2) {
                    this.Q = 0;
                    if (motionEvent.getAction() == 1 || !isEnabled()) {
                        z = false;
                    } else {
                        z = true;
                    }
                    zIsChecked = isChecked();
                    if (z) {
                        velocityTracker.computeCurrentVelocity(1000);
                        xVelocity = velocityTracker.getXVelocity();
                        if (Math.abs(xVelocity) > this.V) {
                            boolean z2 = uy7.a;
                            targetCheckedState = getLayoutDirection() == 1 ? xVelocity > 0.0f : xVelocity < 0.0f;
                        } else {
                            targetCheckedState = getTargetCheckedState();
                        }
                    } else {
                        targetCheckedState = zIsChecked;
                    }
                    if (targetCheckedState != zIsChecked) {
                        playSoundEffect(0);
                    }
                    setChecked(targetCheckedState);
                    MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
                    motionEventObtain.setAction(3);
                    super.onTouchEvent(motionEventObtain);
                    motionEventObtain.recycle();
                    super.onTouchEvent(motionEvent);
                    return true;
                }
                this.Q = 0;
                velocityTracker.clear();
            } else if (actionMasked == 2) {
                int i2 = this.Q;
                if (i2 == 1) {
                    float x = motionEvent.getX();
                    float y = motionEvent.getY();
                    float f3 = i;
                    if (Math.abs(x - this.S) > f3 || Math.abs(y - this.T) > f3) {
                        this.Q = 2;
                        getParent().requestDisallowInterceptTouchEvent(true);
                        this.S = x;
                        this.T = y;
                        return true;
                    }
                } else if (i2 == 2) {
                    float x2 = motionEvent.getX();
                    int thumbScrollRange = getThumbScrollRange();
                    float f4 = x2 - this.S;
                    if (thumbScrollRange != 0) {
                        f = f4 / thumbScrollRange;
                    } else {
                        f = f4 > 0.0f ? 1.0f : -1.0f;
                    }
                    boolean z3 = uy7.a;
                    if (getLayoutDirection() == 1) {
                        f = -f;
                    }
                    float f5 = this.W;
                    float f6 = f + f5;
                    if (f6 >= 0.0f) {
                        f2 = f6 > 1.0f ? 1.0f : f6;
                    }
                    if (f2 != f5) {
                        this.S = x2;
                        setThumbPosition(f2);
                    }
                    return true;
                }
            } else if (actionMasked == 3) {
                if (this.Q == 2) {
                    this.Q = 0;
                    if (motionEvent.getAction() == 1) {
                        z = false;
                    } else {
                        z = false;
                    }
                    zIsChecked = isChecked();
                    if (z) {
                        velocityTracker.computeCurrentVelocity(1000);
                        xVelocity = velocityTracker.getXVelocity();
                        if (Math.abs(xVelocity) > this.V) {
                            boolean z4 = uy7.a;
                            if (getLayoutDirection() == 1) {
                            }
                        } else {
                            targetCheckedState = getTargetCheckedState();
                        }
                    } else {
                        targetCheckedState = zIsChecked;
                    }
                    if (targetCheckedState != zIsChecked) {
                        playSoundEffect(0);
                    }
                    setChecked(targetCheckedState);
                    MotionEvent motionEventObtain2 = MotionEvent.obtain(motionEvent);
                    motionEventObtain2.setAction(3);
                    super.onTouchEvent(motionEventObtain2);
                    motionEventObtain2.recycle();
                    super.onTouchEvent(motionEvent);
                    return true;
                }
                this.Q = 0;
                velocityTracker.clear();
            }
        } else {
            float x3 = motionEvent.getX();
            float y2 = motionEvent.getY();
            if (isEnabled() && this.x != null) {
                int thumbOffset = getThumbOffset();
                Drawable drawable = this.x;
                Rect rect = this.q0;
                drawable.getPadding(rect);
                int i3 = this.e0 - i;
                int i4 = (this.d0 + thumbOffset) - i;
                int i5 = this.c0 + i4 + rect.left + rect.right + i;
                int i6 = this.g0 + i;
                if (x3 > i4 && x3 < i5 && y2 > i3 && y2 < i6) {
                    this.Q = 1;
                    this.S = x3;
                    this.T = y2;
                }
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z) {
        super.setAllCaps(z);
        getEmojiTextViewHelper().c(z);
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z) {
        super.setChecked(z);
        boolean zIsChecked = isChecked();
        if (zIsChecked) {
            if (Build.VERSION.SDK_INT >= 30) {
                Object string = this.L;
                if (string == null) {
                    string = getResources().getString(com.testranker.android.R.string.abc_capital_on);
                }
                Object obj = string;
                WeakHashMap weakHashMap = nw7.a;
                new bw7(com.testranker.android.R.id.tag_state_description, CharSequence.class, 64, 30, 2).g(this, obj);
            }
        } else if (Build.VERSION.SDK_INT >= 30) {
            Object string2 = this.N;
            if (string2 == null) {
                string2 = getResources().getString(com.testranker.android.R.string.abc_capital_off);
            }
            Object obj2 = string2;
            WeakHashMap weakHashMap2 = nw7.a;
            new bw7(com.testranker.android.R.id.tag_state_description, CharSequence.class, 64, 30, 2).g(this, obj2);
        }
        if (getWindowToken() == null || !isLaidOut()) {
            ObjectAnimator objectAnimator = this.n0;
            if (objectAnimator != null) {
                objectAnimator.cancel();
            }
            setThumbPosition(zIsChecked ? 1.0f : 0.0f);
            return;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, r0, zIsChecked ? 1.0f : 0.0f);
        this.n0 = objectAnimatorOfFloat;
        objectAnimatorOfFloat.setDuration(250L);
        this.n0.setAutoCancel(true);
        this.n0.start();
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(zj4.J(callback, this));
    }

    public void setEmojiCompatEnabled(boolean z) {
        getEmojiTextViewHelper().d(z);
        setTextOnInternal(this.L);
        setTextOffInternal(this.N);
        requestLayout();
    }

    public final void setEnforceSwitchWidth(boolean z) {
        this.h0 = z;
        invalidate();
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().a(inputFilterArr));
    }

    public void setShowText(boolean z) {
        if (this.P != z) {
            this.P = z;
            requestLayout();
            if (z) {
                d();
            }
        }
    }

    public void setSplitTrack(boolean z) {
        this.K = z;
        invalidate();
    }

    public void setSwitchMinWidth(int i) {
        this.I = i;
        requestLayout();
    }

    public void setSwitchPadding(int i) {
        this.J = i;
        requestLayout();
    }

    public void setSwitchTypeface(Typeface typeface) {
        TextPaint textPaint = this.i0;
        if ((textPaint.getTypeface() == null || textPaint.getTypeface().equals(typeface)) && (textPaint.getTypeface() != null || typeface == null)) {
            return;
        }
        textPaint.setTypeface(typeface);
        requestLayout();
        invalidate();
    }

    public void setTextOff(CharSequence charSequence) {
        setTextOffInternal(charSequence);
        requestLayout();
        if (isChecked() || Build.VERSION.SDK_INT < 30) {
            return;
        }
        Object string = this.N;
        if (string == null) {
            string = getResources().getString(com.testranker.android.R.string.abc_capital_off);
        }
        WeakHashMap weakHashMap = nw7.a;
        new bw7(com.testranker.android.R.id.tag_state_description, CharSequence.class, 64, 30, 2).g(this, string);
    }

    public void setTextOn(CharSequence charSequence) {
        setTextOnInternal(charSequence);
        requestLayout();
        if (!isChecked() || Build.VERSION.SDK_INT < 30) {
            return;
        }
        Object string = this.L;
        if (string == null) {
            string = getResources().getString(com.testranker.android.R.string.abc_capital_on);
        }
        WeakHashMap weakHashMap = nw7.a;
        new bw7(com.testranker.android.R.id.tag_state_description, CharSequence.class, 64, 30, 2).g(this, string);
    }

    public void setThumbDrawable(Drawable drawable) {
        Drawable drawable2 = this.x;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.x = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        requestLayout();
    }

    public void setThumbPosition(float f) {
        this.W = f;
        invalidate();
    }

    public void setThumbResource(int i) {
        setThumbDrawable(l70.o(getContext(), i));
    }

    public void setThumbTextPadding(int i) {
        this.H = i;
        requestLayout();
    }

    public void setThumbTintList(ColorStateList colorStateList) {
        this.y = colorStateList;
        this.A = true;
        a();
    }

    public void setThumbTintMode(PorterDuff.Mode mode) {
        this.z = mode;
        this.B = true;
        a();
    }

    public void setTrackDrawable(Drawable drawable) {
        Drawable drawable2 = this.C;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.C = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        requestLayout();
    }

    public void setTrackResource(int i) {
        setTrackDrawable(l70.o(getContext(), i));
    }

    public void setTrackTintList(ColorStateList colorStateList) {
        this.D = colorStateList;
        this.F = true;
        b();
    }

    public void setTrackTintMode(PorterDuff.Mode mode) {
        this.E = mode;
        this.G = true;
        b();
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public final void toggle() {
        setChecked(!isChecked());
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.x || drawable == this.C;
    }
}
