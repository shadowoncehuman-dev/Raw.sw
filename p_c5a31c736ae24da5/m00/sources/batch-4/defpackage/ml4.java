package defpackage;

import android.R;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import android.util.StateSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.material.internal.BaselineLayout;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class ml4 extends FrameLayout implements pl4 {
    public static final int[] G0 = {R.attr.state_checked};
    public static final kl4 H0 = new kl4(0);
    public static final ll4 I0 = new ll4(0);
    public int A;
    public int A0;
    public int B;
    public boolean B0;
    public int C;
    public boolean C0;
    public int D;
    public boolean D0;
    public float E;
    public boolean E0;
    public float F;
    public Rect F0;
    public float G;
    public float H;
    public float I;
    public float J;
    public int K;
    public boolean L;
    public final LinearLayout M;
    public final LinearLayout N;
    public final View O;
    public final FrameLayout P;
    public final ImageView Q;
    public final BaselineLayout R;
    public final TextView S;
    public final TextView T;
    public final BaselineLayout U;
    public final TextView V;
    public final TextView W;
    public BaselineLayout a0;
    public int b0;
    public int c0;
    public int d0;
    public int e0;
    public int f0;
    public ColorStateList g0;
    public boolean h0;
    public mb4 i0;
    public ColorStateList j0;
    public Drawable k0;
    public Drawable l0;
    public ValueAnimator m0;
    public kl4 n0;
    public float o0;
    public boolean p0;
    public int q0;
    public int r0;
    public int s0;
    public int t0;
    public boolean u0;
    public int v0;
    public int w0;
    public boolean x;
    public iw x0;
    public ColorStateList y;
    public int y0;
    public Drawable z;
    public int z0;

    public ml4(Context context) {
        super(context);
        this.x = false;
        this.b0 = -1;
        this.c0 = 0;
        this.d0 = 0;
        this.e0 = 0;
        this.f0 = 0;
        this.h0 = false;
        this.n0 = H0;
        this.o0 = 0.0f;
        this.p0 = false;
        this.q0 = 0;
        this.r0 = 0;
        this.s0 = -2;
        this.t0 = 0;
        this.u0 = false;
        this.v0 = 0;
        this.w0 = 0;
        this.z0 = 0;
        this.A0 = 49;
        this.B0 = false;
        this.C0 = false;
        this.D0 = false;
        this.E0 = false;
        this.F0 = new Rect();
        LayoutInflater.from(context).inflate(getItemLayoutResId(), (ViewGroup) this, true);
        this.M = (LinearLayout) findViewById(com.testranker.android.R.id.navigation_bar_item_content_container);
        LinearLayout linearLayout = (LinearLayout) findViewById(com.testranker.android.R.id.navigation_bar_item_inner_content_container);
        this.N = linearLayout;
        this.O = findViewById(com.testranker.android.R.id.navigation_bar_item_active_indicator_view);
        this.P = (FrameLayout) findViewById(com.testranker.android.R.id.navigation_bar_item_icon_container);
        this.Q = (ImageView) findViewById(com.testranker.android.R.id.navigation_bar_item_icon_view);
        BaselineLayout baselineLayout = (BaselineLayout) findViewById(com.testranker.android.R.id.navigation_bar_item_labels_group);
        this.R = baselineLayout;
        TextView textView = (TextView) findViewById(com.testranker.android.R.id.navigation_bar_item_small_label_view);
        this.S = textView;
        TextView textView2 = (TextView) findViewById(com.testranker.android.R.id.navigation_bar_item_large_label_view);
        this.T = textView2;
        float dimension = getResources().getDimension(com.testranker.android.R.dimen.default_navigation_text_size);
        float dimension2 = getResources().getDimension(com.testranker.android.R.dimen.default_navigation_active_text_size);
        BaselineLayout baselineLayout2 = new BaselineLayout(getContext());
        this.U = baselineLayout2;
        baselineLayout2.setVisibility(8);
        this.U.setDuplicateParentStateEnabled(true);
        this.U.setMeasurePaddingFromBaseline(this.D0);
        TextView textView3 = new TextView(getContext());
        this.V = textView3;
        textView3.setMaxLines(1);
        TextView textView4 = this.V;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView4.setEllipsize(truncateAt);
        this.V.setDuplicateParentStateEnabled(true);
        this.V.setIncludeFontPadding(false);
        this.V.setGravity(16);
        this.V.setTextSize(dimension);
        TextView textView5 = new TextView(getContext());
        this.W = textView5;
        textView5.setMaxLines(1);
        this.W.setEllipsize(truncateAt);
        this.W.setDuplicateParentStateEnabled(true);
        this.W.setVisibility(4);
        this.W.setIncludeFontPadding(false);
        this.W.setGravity(16);
        this.W.setTextSize(dimension2);
        this.U.addView(this.V);
        this.U.addView(this.W);
        this.a0 = baselineLayout;
        setBackgroundResource(getItemBackgroundResId());
        this.A = getResources().getDimensionPixelSize(getItemDefaultMarginResId());
        this.B = baselineLayout.getPaddingBottom();
        this.C = 0;
        this.D = 0;
        textView.setImportantForAccessibility(2);
        textView2.setImportantForAccessibility(2);
        this.V.setImportantForAccessibility(2);
        this.W.setImportantForAccessibility(2);
        setFocusable(true);
        a();
        this.t0 = getResources().getDimensionPixelSize(com.testranker.android.R.dimen.m3_navigation_item_expanded_active_indicator_height_default);
        linearLayout.addOnLayoutChangeListener(new md0(2, (v30) this));
    }

    private int getItemVisiblePosition() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        int iIndexOfChild = viewGroup.indexOfChild(this);
        int i = 0;
        for (int i2 = 0; i2 < iIndexOfChild; i2++) {
            View childAt = viewGroup.getChildAt(i2);
            if ((childAt instanceof ml4) && childAt.getVisibility() == 0) {
                i++;
            }
        }
        return i;
    }

    private int getSuggestedIconWidth() {
        iw iwVar = this.x0;
        int minimumWidth = iwVar == null ? 0 : iwVar.getMinimumWidth() - this.x0.B.b.T.intValue();
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.P.getLayoutParams();
        return Math.max(minimumWidth, layoutParams.rightMargin) + this.Q.getMeasuredWidth() + Math.max(minimumWidth, layoutParams.leftMargin);
    }

    public static void i(int i, int i2, int i3, View view) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        layoutParams.topMargin = i;
        layoutParams.bottomMargin = i2;
        layoutParams.gravity = i3;
        view.setLayoutParams(layoutParams);
    }

    private void setLabelPivots(TextView textView) {
        textView.setPivotX(textView.getWidth() / 2);
        textView.setPivotY(textView.getBaseline());
    }

    public final void a() {
        float textSize = this.S.getTextSize();
        float textSize2 = this.T.getTextSize();
        this.E = textSize - textSize2;
        this.F = (textSize2 * 1.0f) / textSize;
        this.G = (textSize * 1.0f) / textSize2;
        float textSize3 = this.V.getTextSize();
        float textSize4 = this.W.getTextSize();
        this.H = textSize3 - textSize4;
        this.I = (textSize4 * 1.0f) / textSize3;
        this.J = (textSize3 * 1.0f) / textSize4;
    }

    public final void b() {
        Drawable rippleDrawable = this.z;
        RippleDrawable rippleDrawable2 = null;
        boolean z = true;
        if (this.y != null) {
            Drawable activeIndicatorDrawable = getActiveIndicatorDrawable();
            if (this.p0 && getActiveIndicatorDrawable() != null && activeIndicatorDrawable != null) {
                rippleDrawable2 = new RippleDrawable(x56.b(this.y), null, activeIndicatorDrawable);
                z = false;
            } else if (rippleDrawable == null) {
                ColorStateList colorStateList = this.y;
                int[] iArr = x56.d;
                int iA = x56.a(colorStateList, x56.c);
                int[] iArr2 = x56.b;
                rippleDrawable = new RippleDrawable(new ColorStateList(new int[][]{iArr, iArr2, StateSet.NOTHING}, new int[]{iA, x56.a(colorStateList, iArr2), x56.a(colorStateList, x56.a)}), null, null);
            }
        }
        FrameLayout frameLayout = this.P;
        frameLayout.setPadding(0, 0, 0, 0);
        frameLayout.setForeground(rippleDrawable2);
        setBackground(rippleDrawable);
        if (Build.VERSION.SDK_INT >= 26) {
            b02.s(this, z);
        }
    }

    public final void c(mb4 mb4Var) {
        this.i0 = mb4Var;
        setCheckable(mb4Var.isCheckable());
        setChecked(mb4Var.isChecked());
        setEnabled(mb4Var.isEnabled());
        setIcon(mb4Var.getIcon());
        setTitle(mb4Var.e);
        setId(mb4Var.a);
        if (!TextUtils.isEmpty(mb4Var.q)) {
            setContentDescription(mb4Var.q);
        }
        yh7.I(this, !TextUtils.isEmpty(mb4Var.r) ? mb4Var.r : mb4Var.e);
        m();
        this.x = true;
    }

    public final void d(float f, float f2) {
        kl4 kl4Var = this.n0;
        kl4Var.getClass();
        float fA = ic.a(0.4f, 1.0f, f);
        View view = this.O;
        view.setScaleX(fA);
        view.setScaleY(kl4Var.b(f));
        view.setAlpha(ic.b(0.0f, 1.0f, f2 == 0.0f ? 0.8f : 0.0f, f2 == 0.0f ? 1.0f : 0.2f, f));
        this.o0 = f;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.p0) {
            this.P.dispatchTouchEvent(motionEvent);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public final void e() {
        int i = this.Q.getLayoutParams().width > 0 ? this.D : 0;
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.U.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.rightMargin = getLayoutDirection() == 1 ? i : 0;
            layoutParams.leftMargin = getLayoutDirection() != 1 ? i : 0;
        }
    }

    public final void f(TextView textView, TextView textView2, float f, float f2) {
        i(this.y0 == 0 ? (int) (this.A + f2) : 0, 0, this.A0, this.M);
        int i = this.y0;
        i(i == 0 ? 0 : this.F0.top, i == 0 ? 0 : this.F0.bottom, i == 0 ? 17 : 8388627, this.N);
        int i2 = this.B;
        BaselineLayout baselineLayout = this.R;
        baselineLayout.setPadding(baselineLayout.getPaddingLeft(), baselineLayout.getPaddingTop(), baselineLayout.getPaddingRight(), i2);
        this.a0.setVisibility(0);
        textView.setScaleX(1.0f);
        textView.setScaleY(1.0f);
        textView.setVisibility(0);
        textView2.setScaleX(f);
        textView2.setScaleY(f);
        textView2.setVisibility(4);
    }

    public final void g() {
        int i = this.A;
        i(i, i, this.y0 == 0 ? 17 : this.A0, this.M);
        i(0, 0, 17, this.N);
        BaselineLayout baselineLayout = this.R;
        baselineLayout.setPadding(baselineLayout.getPaddingLeft(), baselineLayout.getPaddingTop(), baselineLayout.getPaddingRight(), 0);
        this.a0.setVisibility(8);
    }

    public Drawable getActiveIndicatorDrawable() {
        return this.O.getBackground();
    }

    public iw getBadge() {
        return this.x0;
    }

    public BaselineLayout getExpandedLabelGroup() {
        return this.U;
    }

    public int getItemBackgroundResId() {
        return com.testranker.android.R.drawable.mtrl_navigation_bar_item_background;
    }

    public mb4 getItemData() {
        return this.i0;
    }

    public int getItemDefaultMarginResId() {
        return com.testranker.android.R.dimen.mtrl_navigation_bar_item_default_margin;
    }

    public abstract int getItemLayoutResId();

    public int getItemPosition() {
        return this.b0;
    }

    public BaselineLayout getLabelGroup() {
        return this.R;
    }

    @Override // android.view.View
    public int getSuggestedMinimumHeight() {
        LinearLayout linearLayout = this.M;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) linearLayout.getLayoutParams();
        return linearLayout.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
    }

    @Override // android.view.View
    public int getSuggestedMinimumWidth() {
        if (this.y0 == 1) {
            LinearLayout linearLayout = this.N;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) linearLayout.getLayoutParams();
            return linearLayout.getMeasuredWidth() + layoutParams.leftMargin + layoutParams.rightMargin;
        }
        BaselineLayout baselineLayout = this.R;
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) baselineLayout.getLayoutParams();
        return Math.max(getSuggestedIconWidth(), baselineLayout.getMeasuredWidth() + layoutParams2.leftMargin + layoutParams2.rightMargin);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0027 */
    public final void h(TextView textView, int i) {
        int iRound;
        if (this.E0) {
            textView.setTextAppearance(i);
            return;
        }
        textView.setTextAppearance(i);
        Context context = textView.getContext();
        if (i == 0) {
            iRound = 0;
        } else {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i, fi5.x);
            TypedValue typedValue = new TypedValue();
            boolean value = typedArrayObtainStyledAttributes.getValue(0, typedValue);
            typedArrayObtainStyledAttributes.recycle();
            if (value) {
                int complexUnit = typedValue.getComplexUnit();
                int i2 = typedValue.data;
                iRound = complexUnit == 2 ? Math.round(TypedValue.complexToFloat(i2) * context.getResources().getDisplayMetrics().density) : TypedValue.complexToDimensionPixelSize(i2, context.getResources().getDisplayMetrics());
            } else {
                iRound = 0;
            }
        }
        if (iRound != 0) {
            textView.setTextSize(0, iRound);
        }
    }

    public final void j(View view) {
        if (this.x0 != null) {
            if (view != null) {
                setClipChildren(true);
                setClipToPadding(true);
                iw iwVar = this.x0;
                if (iwVar != null) {
                    if (iwVar.d() != null) {
                        iwVar.d().setForeground(null);
                    } else {
                        view.getOverlay().remove(iwVar);
                    }
                }
            }
            this.x0 = null;
        }
    }

    public final void k(int i) {
        if (i > 0 || getVisibility() != 0) {
            int iMin = Math.min(this.q0, i - (this.v0 * 2));
            int iMax = this.r0;
            if (this.y0 == 1) {
                int measuredWidth = i - (this.w0 * 2);
                int i2 = this.s0;
                if (i2 != -1) {
                    measuredWidth = i2 == -2 ? this.M.getMeasuredWidth() : Math.min(i2, measuredWidth);
                }
                iMin = measuredWidth;
                iMax = Math.max(this.t0, this.N.getMeasuredHeight());
            }
            View view = this.O;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
            if (this.u0 && this.K == 2) {
                iMax = iMin;
            }
            layoutParams.height = iMax;
            layoutParams.width = Math.max(0, iMin);
            view.setLayoutParams(layoutParams);
        }
    }

    public final void l(TextView textView, int i) {
        if (textView == null) {
            return;
        }
        h(textView, i);
        a();
        textView.setMinimumHeight(vj8.o(textView.getContext(), i));
        ColorStateList colorStateList = this.g0;
        if (colorStateList != null) {
            textView.setTextColor(colorStateList);
        }
        TextView textView2 = this.T;
        textView2.setTypeface(textView2.getTypeface(), this.h0 ? 1 : 0);
        TextView textView3 = this.W;
        textView3.setTypeface(textView3.getTypeface(), this.h0 ? 1 : 0);
    }

    public final void m() {
        mb4 mb4Var = this.i0;
        if (mb4Var != null) {
            setVisibility((!mb4Var.isVisible() || (!this.B0 && this.C0)) ? 8 : 0);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final int[] onCreateDrawableState(int i) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i + 1);
        mb4 mb4Var = this.i0;
        if (mb4Var != null && mb4Var.isCheckable() && this.i0.isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, G0);
        }
        return iArrOnCreateDrawableState;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x007c */
    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        Context context;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        iw iwVar = this.x0;
        if (iwVar != null && iwVar.isVisible()) {
            mb4 mb4Var = this.i0;
            CharSequence charSequence = mb4Var.e;
            if (!TextUtils.isEmpty(mb4Var.q)) {
                charSequence = this.i0.q;
            }
            StringBuilder sb = new StringBuilder();
            sb.append((Object) charSequence);
            sb.append(", ");
            iw iwVar2 = this.x0;
            kw kwVar = iwVar2.B;
            Object quantityString = null;
            if (iwVar2.isVisible()) {
                boolean zA = kwVar.a();
                jw jwVar = kwVar.b;
                if (zA) {
                    quantityString = jwVar.L;
                    if (quantityString == null) {
                        quantityString = iwVar2.B.b.G;
                    }
                } else if (!iwVar2.g()) {
                    quantityString = jwVar.M;
                } else if (jwVar.N != 0 && (context = (Context) iwVar2.x.get()) != null) {
                    if (iwVar2.E != -2) {
                        int iE = iwVar2.e();
                        int i = iwVar2.E;
                        if (iE <= i) {
                            quantityString = context.getResources().getQuantityString(jwVar.N, iwVar2.e(), Integer.valueOf(iwVar2.e()));
                        } else {
                            quantityString = context.getString(jwVar.O, Integer.valueOf(i));
                        }
                    } else {
                        quantityString = context.getResources().getQuantityString(jwVar.N, iwVar2.e(), Integer.valueOf(iwVar2.e()));
                    }
                }
            }
            sb.append(quantityString);
            accessibilityNodeInfo.setContentDescription(sb.toString());
        }
        accessibilityNodeInfo.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(0, 1, getItemVisiblePosition(), 1, false, isSelected()));
        if (isSelected()) {
            accessibilityNodeInfo.setClickable(false);
            accessibilityNodeInfo.removeAction((AccessibilityNodeInfo.AccessibilityAction) p5.g.a);
        }
        accessibilityNodeInfo.getExtras().putCharSequence("AccessibilityNodeInfo.roleDescription", getResources().getString(com.testranker.android.R.string.item_view_role_description));
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        post(new rb0(i, 3, this));
    }

    public void setActiveIndicatorDrawable(Drawable drawable) {
        this.O.setBackground(drawable);
        b();
    }

    public void setActiveIndicatorEnabled(boolean z) {
        this.p0 = z;
        b();
        this.O.setVisibility(z ? 0 : 8);
        requestLayout();
    }

    public void setActiveIndicatorExpandedHeight(int i) {
        this.t0 = i;
        k(getWidth());
    }

    public void setActiveIndicatorExpandedMarginHorizontal(int i) {
        this.w0 = i;
        if (this.y0 == 1) {
            setPadding(i, 0, i, 0);
        }
        k(getWidth());
    }

    public void setActiveIndicatorExpandedPadding(Rect rect) {
        this.F0 = rect;
    }

    public void setActiveIndicatorExpandedWidth(int i) {
        this.s0 = i;
        k(getWidth());
    }

    public void setActiveIndicatorHeight(int i) {
        this.r0 = i;
        k(getWidth());
    }

    public void setActiveIndicatorLabelPadding(int i) {
        if (this.C != i) {
            this.C = i;
            ((LinearLayout.LayoutParams) this.R.getLayoutParams()).topMargin = i;
            BaselineLayout baselineLayout = this.U;
            if (baselineLayout.getLayoutParams() != null) {
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) baselineLayout.getLayoutParams();
                layoutParams.rightMargin = getLayoutDirection() == 1 ? i : 0;
                if (getLayoutDirection() == 1) {
                    i = 0;
                }
                layoutParams.leftMargin = i;
                requestLayout();
            }
        }
    }

    public void setActiveIndicatorMarginHorizontal(int i) {
        this.v0 = i;
        k(getWidth());
    }

    public void setActiveIndicatorResizeable(boolean z) {
        this.u0 = z;
    }

    public void setActiveIndicatorWidth(int i) {
        this.q0 = i;
        k(getWidth());
    }

    public void setBadge(iw iwVar) {
        iw iwVar2 = this.x0;
        if (iwVar2 == iwVar) {
            return;
        }
        ImageView imageView = this.Q;
        if (iwVar2 != null && imageView != null) {
            Log.w("NavigationBar", "Multiple badges shouldn't be attached to one item.");
            j(imageView);
        }
        this.x0 = iwVar;
        int i = this.z0;
        kw kwVar = iwVar.B;
        if (kwVar.l != i) {
            kwVar.l = i;
            iwVar.l();
        }
        if (imageView == null || this.x0 == null) {
            return;
        }
        setClipChildren(false);
        setClipToPadding(false);
        iw iwVar3 = this.x0;
        Rect rect = new Rect();
        imageView.getDrawingRect(rect);
        iwVar3.setBounds(rect);
        iwVar3.k(imageView, null);
        if (iwVar3.d() != null) {
            iwVar3.d().setForeground(iwVar3);
        } else {
            imageView.getOverlay().add(iwVar3);
        }
    }

    public void setCheckable(boolean z) {
        refreshDrawableState();
    }

    public void setChecked(boolean z) {
        TextView textView = this.T;
        setLabelPivots(textView);
        TextView textView2 = this.S;
        setLabelPivots(textView2);
        TextView textView3 = this.W;
        setLabelPivots(textView3);
        TextView textView4 = this.V;
        setLabelPivots(textView4);
        float f = z ? 1.0f : 0.0f;
        if (this.p0 && this.x && isAttachedToWindow()) {
            ValueAnimator valueAnimator = this.m0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.m0 = null;
            }
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.o0, f);
            this.m0 = valueAnimatorOfFloat;
            valueAnimatorOfFloat.addUpdateListener(new jl4(this, f));
            this.m0.setInterpolator(hm5.d0(getContext(), com.testranker.android.R.attr.motionEasingEmphasizedInterpolator, ic.b));
            this.m0.setDuration(hm5.c0(getContext(), com.testranker.android.R.attr.motionDurationLong2, getResources().getInteger(com.testranker.android.R.integer.material_motion_duration_long_1)));
            this.m0.start();
        } else {
            d(f, f);
        }
        float f2 = this.E;
        float f3 = this.F;
        float f4 = this.G;
        if (this.y0 == 1) {
            f2 = this.H;
            f3 = this.I;
            f4 = this.J;
            textView = textView3;
            textView2 = textView4;
        }
        int i = this.K;
        if (i != -1) {
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        g();
                    }
                } else if (z) {
                    f(textView, textView2, f3, f2);
                } else {
                    f(textView2, textView, f4, 0.0f);
                }
            } else if (z) {
                f(textView, textView2, f3, 0.0f);
            } else {
                g();
            }
        } else if (this.L) {
            if (z) {
                f(textView, textView2, f3, 0.0f);
            } else {
                g();
            }
        } else if (z) {
            f(textView, textView2, f3, f2);
        } else {
            f(textView2, textView, f4, 0.0f);
        }
        refreshDrawableState();
        setSelected(z);
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        this.S.setEnabled(z);
        this.T.setEnabled(z);
        this.V.setEnabled(z);
        this.W.setEnabled(z);
        this.Q.setEnabled(z);
    }

    @Override // defpackage.pl4
    public void setExpanded(boolean z) {
        this.B0 = z;
        m();
    }

    public void setHorizontalTextAppearanceActive(int i) {
        this.e0 = i;
        if (i == 0) {
            i = this.c0;
        }
        l(this.W, i);
    }

    public void setHorizontalTextAppearanceInactive(int i) {
        this.f0 = i;
        if (i == 0) {
            i = this.d0;
        }
        TextView textView = this.V;
        if (textView == null) {
            return;
        }
        h(textView, i);
        a();
        textView.setMinimumHeight(vj8.o(textView.getContext(), i));
        ColorStateList colorStateList = this.g0;
        if (colorStateList != null) {
            textView.setTextColor(colorStateList);
        }
    }

    public void setIcon(Drawable drawable) {
        if (drawable == this.k0) {
            return;
        }
        this.k0 = drawable;
        if (drawable != null) {
            Drawable.ConstantState constantState = drawable.getConstantState();
            if (constantState != null) {
                drawable = constantState.newDrawable();
            }
            drawable = drawable.mutate();
            this.l0 = drawable;
            ColorStateList colorStateList = this.j0;
            if (colorStateList != null) {
                drawable.setTintList(colorStateList);
            }
        }
        this.Q.setImageDrawable(drawable);
    }

    public void setIconLabelHorizontalSpacing(int i) {
        if (this.D != i) {
            this.D = i;
            e();
            requestLayout();
        }
    }

    public void setIconSize(int i) {
        ImageView imageView = this.Q;
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) imageView.getLayoutParams();
        layoutParams.width = i;
        layoutParams.height = i;
        imageView.setLayoutParams(layoutParams);
        e();
    }

    public void setIconTintList(ColorStateList colorStateList) {
        Drawable drawable;
        this.j0 = colorStateList;
        if (this.i0 == null || (drawable = this.l0) == null) {
            return;
        }
        drawable.setTintList(colorStateList);
        this.l0.invalidateSelf();
    }

    public void setItemBackground(Drawable drawable) {
        if (drawable != null && drawable.getConstantState() != null) {
            drawable = drawable.getConstantState().newDrawable().mutate();
        }
        this.z = drawable;
        b();
    }

    public void setItemGravity(int i) {
        this.A0 = i;
        requestLayout();
    }

    public void setItemIconGravity(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        if (this.y0 != i) {
            this.y0 = i;
            this.z0 = 0;
            BaselineLayout baselineLayout = this.R;
            this.a0 = baselineLayout;
            BaselineLayout baselineLayout2 = this.U;
            LinearLayout linearLayout = this.N;
            int i8 = 8;
            if (i == 1) {
                if (baselineLayout2.getParent() == null) {
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams.gravity = 17;
                    linearLayout.addView(baselineLayout2, layoutParams);
                    e();
                }
                Rect rect = this.F0;
                int i9 = rect.left;
                int i10 = rect.right;
                int i11 = rect.top;
                i2 = rect.bottom;
                this.z0 = 1;
                int i12 = this.w0;
                this.a0 = baselineLayout2;
                i6 = i11;
                i5 = i10;
                i4 = i9;
                i3 = i12;
                i7 = 0;
            } else {
                i2 = 0;
                i3 = 0;
                i4 = 0;
                i5 = 0;
                i6 = 0;
                i7 = 8;
                i8 = 0;
            }
            baselineLayout.setVisibility(i8);
            baselineLayout2.setVisibility(i7);
            ((FrameLayout.LayoutParams) this.M.getLayoutParams()).gravity = this.A0;
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) linearLayout.getLayoutParams();
            layoutParams2.leftMargin = i4;
            layoutParams2.rightMargin = i5;
            layoutParams2.topMargin = i6;
            layoutParams2.bottomMargin = i2;
            setPadding(i3, 0, i3, 0);
            k(getWidth());
            b();
        }
    }

    public void setItemPaddingBottom(int i) {
        if (this.B != i) {
            this.B = i;
            mb4 mb4Var = this.i0;
            if (mb4Var != null) {
                setChecked(mb4Var.isChecked());
            }
        }
    }

    public void setItemPaddingTop(int i) {
        if (this.A != i) {
            this.A = i;
            mb4 mb4Var = this.i0;
            if (mb4Var != null) {
                setChecked(mb4Var.isChecked());
            }
        }
    }

    public void setItemPosition(int i) {
        this.b0 = i;
    }

    public void setItemRippleColor(ColorStateList colorStateList) {
        this.y = colorStateList;
        b();
    }

    public void setLabelFontScalingEnabled(boolean z) {
        this.E0 = z;
        setTextAppearanceActive(this.c0);
        setTextAppearanceInactive(this.d0);
        setHorizontalTextAppearanceActive(this.e0);
        setHorizontalTextAppearanceInactive(this.f0);
    }

    public void setLabelMaxLines(int i) {
        TextView textView = this.S;
        textView.setMaxLines(i);
        TextView textView2 = this.T;
        textView2.setMaxLines(i);
        this.V.setMaxLines(i);
        this.W.setMaxLines(i);
        if (Build.VERSION.SDK_INT > 34) {
            textView.setGravity(17);
            textView2.setGravity(17);
        } else if (i > 1) {
            textView.setEllipsize(null);
            textView2.setEllipsize(null);
            textView.setGravity(17);
            textView2.setGravity(17);
        } else {
            textView.setGravity(16);
            textView2.setGravity(16);
        }
        requestLayout();
    }

    public void setLabelVisibilityMode(int i) {
        if (this.K != i) {
            this.K = i;
            if (this.u0 && i == 2) {
                this.n0 = I0;
            } else {
                this.n0 = H0;
            }
            k(getWidth());
            mb4 mb4Var = this.i0;
            if (mb4Var != null) {
                setChecked(mb4Var.isChecked());
            }
        }
    }

    public void setMeasureBottomPaddingFromLabelBaseline(boolean z) {
        this.D0 = z;
        this.R.setMeasurePaddingFromBaseline(z);
        this.S.setIncludeFontPadding(z);
        this.T.setIncludeFontPadding(z);
        this.U.setMeasurePaddingFromBaseline(z);
        this.V.setIncludeFontPadding(z);
        this.W.setIncludeFontPadding(z);
        requestLayout();
    }

    @Override // defpackage.pl4
    public void setOnlyShowWhenExpanded(boolean z) {
        this.C0 = z;
        m();
    }

    public void setShifting(boolean z) {
        if (this.L != z) {
            this.L = z;
            mb4 mb4Var = this.i0;
            if (mb4Var != null) {
                setChecked(mb4Var.isChecked());
            }
        }
    }

    public void setTextAppearanceActive(int i) {
        this.c0 = i;
        l(this.T, i);
    }

    public void setTextAppearanceActiveBoldEnabled(boolean z) {
        this.h0 = z;
        setTextAppearanceActive(this.c0);
        setHorizontalTextAppearanceActive(this.e0);
        TextView textView = this.T;
        textView.setTypeface(textView.getTypeface(), this.h0 ? 1 : 0);
        TextView textView2 = this.W;
        textView2.setTypeface(textView2.getTypeface(), this.h0 ? 1 : 0);
    }

    public void setTextAppearanceInactive(int i) {
        this.d0 = i;
        TextView textView = this.S;
        if (textView == null) {
            return;
        }
        h(textView, i);
        a();
        textView.setMinimumHeight(vj8.o(textView.getContext(), i));
        ColorStateList colorStateList = this.g0;
        if (colorStateList != null) {
            textView.setTextColor(colorStateList);
        }
    }

    public void setTextColor(ColorStateList colorStateList) {
        this.g0 = colorStateList;
        if (colorStateList != null) {
            this.S.setTextColor(colorStateList);
            this.T.setTextColor(colorStateList);
            this.V.setTextColor(colorStateList);
            this.W.setTextColor(colorStateList);
        }
    }

    public void setTitle(CharSequence charSequence) {
        this.S.setText(charSequence);
        this.T.setText(charSequence);
        this.V.setText(charSequence);
        this.W.setText(charSequence);
        mb4 mb4Var = this.i0;
        if (mb4Var == null || TextUtils.isEmpty(mb4Var.q)) {
            setContentDescription(charSequence);
        }
        mb4 mb4Var2 = this.i0;
        if (mb4Var2 != null && !TextUtils.isEmpty(mb4Var2.r)) {
            charSequence = this.i0.r;
        }
        yh7.I(this, charSequence);
    }

    public void setItemBackground(int i) {
        setItemBackground(i == 0 ? null : getContext().getDrawable(i));
    }
}
