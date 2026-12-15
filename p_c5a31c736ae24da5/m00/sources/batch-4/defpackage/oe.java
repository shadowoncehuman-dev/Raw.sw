package defpackage;

import android.animation.AnimatorInflater;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.animation.AnimationUtils;
import android.widget.LinearLayout;
import com.google.android.material.appbar.AppBarLayout;
import com.testranker.android.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class oe extends LinearLayout {
    public int A;
    public boolean B;
    public int C;
    public h48 D;
    public ArrayList E;
    public boolean F;
    public boolean G;
    public boolean H;
    public boolean I;
    public ColorStateList J;
    public int K;
    public WeakReference L;
    public ValueAnimator M;
    public ValueAnimator.AnimatorUpdateListener N;
    public final ArrayList O;
    public final LinkedHashSet P;
    public final long Q;
    public final TimeInterpolator R;
    public int[] S;
    public int T;
    public Drawable U;
    public Integer V;
    public final float W;
    public AppBarLayout.Behavior a0;
    public int x;
    public int y;
    public int z;

    public oe(Context context) {
        super(a51.x(context, null, R.attr.appBarLayoutStyle, R.style.Widget_Design_AppBarLayout), null, R.attr.appBarLayoutStyle);
        this.y = -1;
        this.z = -1;
        this.A = -1;
        int i = 0;
        this.C = 0;
        this.O = new ArrayList();
        this.P = new LinkedHashSet();
        Context context2 = getContext();
        setOrientation(1);
        if (getOutlineProvider() == ViewOutlineProvider.BACKGROUND) {
            setOutlineProvider(ViewOutlineProvider.BOUNDS);
        }
        Context context3 = getContext();
        TypedArray typedArrayW = oc8.w(context3, null, to.j, R.attr.appBarLayoutStyle, R.style.Widget_Design_AppBarLayout, new int[0]);
        try {
            if (typedArrayW.hasValue(0)) {
                setStateListAnimator(AnimatorInflater.loadStateListAnimator(context3, typedArrayW.getResourceId(0, 0)));
            }
            typedArrayW.recycle();
            TypedArray typedArrayW2 = oc8.w(context2, null, vh5.a, R.attr.appBarLayoutStyle, R.style.Widget_Design_AppBarLayout, new int[0]);
            this.J = vj8.j(context2, typedArrayW2, 6);
            this.Q = hm5.c0(context2, R.attr.motionDurationMedium2, getResources().getInteger(R.integer.app_bar_elevation_anim_duration));
            this.R = hm5.d0(context2, R.attr.motionEasingStandardInterpolator, ic.a);
            if (typedArrayW2.hasValue(4)) {
                f(typedArrayW2.getBoolean(4, false), false, false);
            }
            if (typedArrayW2.hasValue(3)) {
                to.D(this, typedArrayW2.getDimensionPixelSize(3, 0));
            }
            setBackground(typedArrayW2.getDrawable(0));
            if (Build.VERSION.SDK_INT >= 26) {
                if (typedArrayW2.hasValue(2)) {
                    a.l(this, typedArrayW2.getBoolean(2, false));
                }
                if (typedArrayW2.hasValue(1)) {
                    setTouchscreenBlocksFocus(typedArrayW2.getBoolean(1, false));
                }
            }
            this.W = getResources().getDimension(R.dimen.design_appbar_elevation);
            this.I = typedArrayW2.getBoolean(5, false);
            this.K = typedArrayW2.getResourceId(7, -1);
            setStatusBarForeground(typedArrayW2.getDrawable(8));
            typedArrayW2.recycle();
            ie ieVar = new ie(i, this);
            WeakHashMap weakHashMap = nw7.a;
            fw7.c(this, ieVar);
        } catch (Throwable th) {
            typedArrayW.recycle();
            throw th;
        }
    }

    public static me c(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof LinearLayout.LayoutParams) {
            me meVar = new me((LinearLayout.LayoutParams) layoutParams);
            meVar.a = 1;
            return meVar;
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            me meVar2 = new me((ViewGroup.MarginLayoutParams) layoutParams);
            meVar2.a = 1;
            return meVar2;
        }
        me meVar3 = new me(layoutParams);
        meVar3.a = 1;
        return meVar3;
    }

    public final void a(ne neVar) {
        if (this.E == null) {
            this.E = new ArrayList();
        }
        if (neVar == null || this.E.contains(neVar)) {
            return;
        }
        this.E.add(neVar);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
    public final me generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        me meVar = new me(context, attributeSet);
        meVar.a = 1;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, vh5.b);
        meVar.a = typedArrayObtainStyledAttributes.getInt(1, 0);
        meVar.b = typedArrayObtainStyledAttributes.getInt(0, 0) != 1 ? null : new d68(3);
        if (typedArrayObtainStyledAttributes.hasValue(2)) {
            meVar.c = AnimationUtils.loadInterpolator(context, typedArrayObtainStyledAttributes.getResourceId(2, 0));
        }
        typedArrayObtainStyledAttributes.recycle();
        return meVar;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof me;
    }

    public final void d() {
        AppBarLayout.Behavior behavior = this.a0;
        le leVarD = (behavior == null || this.y == -1 || this.C != 0) ? null : behavior.D(z0.y, this);
        this.y = -1;
        this.z = -1;
        this.A = -1;
        if (leVarD != null) {
            AppBarLayout.Behavior behavior2 = this.a0;
            if (((AppBarLayout.BaseBehavior) behavior2).m != null) {
                return;
            }
            ((AppBarLayout.BaseBehavior) behavior2).m = leVarD;
        }
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        super.draw(canvas);
        if (this.U == null || getTopInset() <= 0) {
            return;
        }
        int iSave = canvas.save();
        canvas.translate(0.0f, -this.x);
        this.U.draw(canvas);
        canvas.restoreToCount(iSave);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.U;
        if (drawable != null && drawable.isStateful() && drawable.setState(drawableState)) {
            invalidateDrawable(drawable);
        }
    }

    public final void e(int i) {
        this.x = i;
        if (!willNotDraw()) {
            postInvalidateOnAnimation();
        }
        ArrayList arrayList = this.E;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                ne neVar = (ne) this.E.get(i2);
                if (neVar != null) {
                    neVar.a(i);
                }
            }
        }
    }

    public final void f(boolean z, boolean z2, boolean z3) {
        this.C = (z ? 1 : 2) | (z2 ? 4 : 0) | (z3 ? 8 : 0);
        requestLayout();
    }

    public final boolean g(boolean z) {
        if (this.F || this.H == z) {
            return false;
        }
        this.H = z;
        refreshDrawableState();
        if (!(getBackground() instanceof m34)) {
            return true;
        }
        if (this.J != null) {
            i(z ? 0.0f : 1.0f, z ? 1.0f : 0.0f);
            return true;
        }
        if (!this.I) {
            return true;
        }
        float f = this.W;
        i(z ? 0.0f : f, z ? f : 0.0f);
        return true;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new me(-2);
    }

    public fu0 getBehavior() {
        AppBarLayout.Behavior behavior = new AppBarLayout.Behavior();
        this.a0 = behavior;
        return behavior;
    }

    public int getDownNestedPreScrollRange() {
        int iMin;
        int minimumHeight;
        int i = this.z;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            if (childAt.getVisibility() != 8) {
                me meVar = (me) childAt.getLayoutParams();
                int measuredHeight = childAt.getMeasuredHeight();
                int i3 = meVar.a;
                if ((i3 & 5) != 5) {
                    if (i2 > 0) {
                        break;
                    }
                } else {
                    int i4 = ((LinearLayout.LayoutParams) meVar).topMargin + ((LinearLayout.LayoutParams) meVar).bottomMargin;
                    if ((i3 & 8) != 0) {
                        minimumHeight = childAt.getMinimumHeight();
                    } else {
                        if ((i3 & 2) != 0) {
                            minimumHeight = measuredHeight - childAt.getMinimumHeight();
                        } else {
                            iMin = i4 + measuredHeight;
                        }
                        if (childCount == 0 && childAt.getFitsSystemWindows()) {
                            iMin = Math.min(iMin, measuredHeight - getTopInset());
                        }
                        i2 += iMin;
                    }
                    iMin = minimumHeight + i4;
                    if (childCount == 0) {
                        iMin = Math.min(iMin, measuredHeight - getTopInset());
                    }
                    i2 += iMin;
                }
            }
        }
        int iMax = Math.max(0, i2);
        this.z = iMax;
        return iMax;
    }

    public int getDownNestedScrollRange() {
        int i = this.A;
        if (i != -1) {
            return i;
        }
        int childCount = getChildCount();
        int minimumHeight = 0;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            if (childAt.getVisibility() != 8) {
                me meVar = (me) childAt.getLayoutParams();
                int measuredHeight = ((LinearLayout.LayoutParams) meVar).topMargin + ((LinearLayout.LayoutParams) meVar).bottomMargin + childAt.getMeasuredHeight();
                int i3 = meVar.a;
                if ((i3 & 1) == 0) {
                    break;
                }
                minimumHeight += measuredHeight;
                if ((i3 & 2) != 0) {
                    minimumHeight -= childAt.getMinimumHeight();
                    break;
                }
            }
        }
        int iMax = Math.max(0, minimumHeight);
        this.A = iMax;
        return iMax;
    }

    public int getLiftOnScrollTargetViewId() {
        return this.K;
    }

    public m34 getMaterialShapeBackground() {
        Drawable background = getBackground();
        if (background instanceof m34) {
            return (m34) background;
        }
        return null;
    }

    public final int getMinimumHeightForVisibleOverlappingContent() {
        int topInset = getTopInset();
        int minimumHeight = getMinimumHeight();
        if (minimumHeight != 0) {
            int i = (minimumHeight * 2) + topInset;
            return i < getHeight() ? i : minimumHeight + topInset;
        }
        int childCount = getChildCount();
        int minimumHeight2 = childCount >= 1 ? getChildAt(childCount - 1).getMinimumHeight() : 0;
        if (minimumHeight2 == 0) {
            return getHeight() / 3;
        }
        int i2 = (minimumHeight2 * 2) + topInset;
        return i2 < getHeight() ? i2 : minimumHeight2 + topInset;
    }

    public int getPendingAction() {
        return this.C;
    }

    public Drawable getStatusBarForeground() {
        return this.U;
    }

    @Deprecated
    public float getTargetElevation() {
        return 0.0f;
    }

    public final int getTopInset() {
        h48 h48Var = this.D;
        if (h48Var != null) {
            return h48Var.d();
        }
        return 0;
    }

    public final int getTotalScrollRange() {
        int i = this.y;
        if (i != -1) {
            return i;
        }
        int childCount = getChildCount();
        int minimumHeight = 0;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            if (childAt.getVisibility() != 8) {
                me meVar = (me) childAt.getLayoutParams();
                int measuredHeight = childAt.getMeasuredHeight();
                int i3 = meVar.a;
                if ((i3 & 1) == 0) {
                    break;
                }
                int topInset = measuredHeight + ((LinearLayout.LayoutParams) meVar).topMargin + ((LinearLayout.LayoutParams) meVar).bottomMargin + minimumHeight;
                if (i2 == 0 && childAt.getFitsSystemWindows()) {
                    topInset -= getTopInset();
                }
                minimumHeight = topInset;
                if ((i3 & 2) != 0) {
                    minimumHeight -= childAt.getMinimumHeight();
                    break;
                }
            }
        }
        int iMax = Math.max(0, minimumHeight);
        this.y = iMax;
        return iMax;
    }

    public int getUpNestedPreScrollRange() {
        return getTotalScrollRange();
    }

    public final boolean h(View view) {
        int i;
        if (this.L == null && (i = this.K) != -1) {
            View viewFindViewById = view != null ? view.findViewById(i) : null;
            if (viewFindViewById == null && (getParent() instanceof ViewGroup)) {
                viewFindViewById = ((ViewGroup) getParent()).findViewById(this.K);
            }
            if (viewFindViewById != null) {
                this.L = new WeakReference(viewFindViewById);
            }
        }
        WeakReference weakReference = this.L;
        View view2 = weakReference != null ? (View) weakReference.get() : null;
        if (view2 != null) {
            view = view2;
        }
        if (view != null) {
            return view.canScrollVertically(-1) || view.getScrollY() > 0;
        }
        return false;
    }

    public final void i(float f, float f2) {
        ValueAnimator valueAnimator = this.M;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f, f2);
        this.M = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(this.Q);
        this.M.setInterpolator(this.R);
        ValueAnimator.AnimatorUpdateListener animatorUpdateListener = this.N;
        if (animatorUpdateListener != null) {
            this.M.addUpdateListener(animatorUpdateListener);
        }
        this.M.start();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        Drawable background = getBackground();
        if (background instanceof m34) {
            ek8.J(this, (m34) background);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final int[] onCreateDrawableState(int i) {
        if (this.S == null) {
            this.S = new int[4];
        }
        int[] iArr = this.S;
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i + iArr.length);
        boolean z = this.G;
        int i2 = R.attr.state_liftable;
        if (!z) {
            i2 = -R.attr.state_liftable;
        }
        iArr[0] = i2;
        int i3 = R.attr.state_lifted;
        if (!z || !this.H) {
            i3 = -R.attr.state_lifted;
        }
        iArr[1] = i3;
        int i4 = R.attr.state_collapsible;
        if (!z) {
            i4 = -R.attr.state_collapsible;
        }
        iArr[2] = i4;
        int i5 = R.attr.state_collapsed;
        if (!z || !this.H) {
            i5 = -R.attr.state_collapsed;
        }
        iArr[3] = i5;
        return View.mergeDrawableStates(iArrOnCreateDrawableState, iArr);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        WeakReference weakReference = this.L;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.L = null;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        boolean z2 = true;
        if (getFitsSystemWindows() && getChildCount() > 0) {
            View childAt = getChildAt(0);
            if (childAt.getVisibility() != 8 && !childAt.getFitsSystemWindows()) {
                int topInset = getTopInset();
                for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
                    View childAt2 = getChildAt(childCount);
                    WeakHashMap weakHashMap = nw7.a;
                    childAt2.offsetTopAndBottom(topInset);
                }
            }
        }
        d();
        this.B = false;
        int childCount2 = getChildCount();
        for (int i5 = 0; i5 < childCount2; i5++) {
            if (((me) getChildAt(i5).getLayoutParams()).c != null) {
                this.B = true;
                break;
            }
        }
        Drawable drawable = this.U;
        if (drawable != null) {
            drawable.setBounds(0, 0, getWidth(), getTopInset());
        }
        if (this.F) {
            return;
        }
        if (!this.I) {
            int childCount3 = getChildCount();
            int i6 = 0;
            while (true) {
                if (i6 >= childCount3) {
                    z2 = false;
                    break;
                }
                int i7 = ((me) getChildAt(i6).getLayoutParams()).a;
                if ((i7 & 1) == 1 && (i7 & 10) != 0) {
                    break;
                } else {
                    i6++;
                }
            }
        }
        if (this.G != z2) {
            this.G = z2;
            refreshDrawableState();
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int mode = View.MeasureSpec.getMode(i2);
        if (mode != 1073741824 && getFitsSystemWindows() && getChildCount() > 0) {
            View childAt = getChildAt(0);
            if (childAt.getVisibility() != 8 && !childAt.getFitsSystemWindows()) {
                int measuredHeight = getMeasuredHeight();
                if (mode == Integer.MIN_VALUE) {
                    measuredHeight = to.c(getTopInset() + getMeasuredHeight(), 0, View.MeasureSpec.getSize(i2));
                } else if (mode == 0) {
                    measuredHeight += getTopInset();
                }
                setMeasuredDimension(getMeasuredWidth(), measuredHeight);
            }
        }
        d();
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        m34 m34Var;
        ColorStateList colorStateList;
        Context context = getContext();
        if (drawable instanceof m34) {
            m34Var = (m34) drawable;
        } else {
            ColorStateList colorStateListN = e74.n(drawable);
            if (colorStateListN == null) {
                m34Var = null;
            } else {
                m34 m34Var2 = new m34();
                m34Var2.q(colorStateListN);
                m34Var = m34Var2;
            }
        }
        if (m34Var != null && (colorStateList = m34Var.y.c) != null) {
            this.T = colorStateList.getDefaultColor();
            ColorStateList colorStateList2 = this.J;
            if (colorStateList2 != null) {
                Context context2 = getContext();
                TypedValue typedValueZ = oc8.z(context2, R.attr.colorSurface);
                this.N = new ge(this, colorStateList2, m34Var, typedValueZ != null ? Integer.valueOf(qj8.w(context2, typedValueZ)) : null);
            } else {
                m34Var.m(context);
                this.N = new he(this, 0, m34Var);
            }
            drawable = m34Var;
        }
        super.setBackground(drawable);
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        Drawable background = getBackground();
        if (background instanceof m34) {
            ((m34) background).p(f);
        }
    }

    public void setExpanded(boolean z) {
        f(z, isLaidOut(), true);
    }

    public void setLiftOnScroll(boolean z) {
        this.I = z;
    }

    public void setLiftOnScrollColor(ColorStateList colorStateList) {
        if (this.J != colorStateList) {
            this.J = colorStateList;
            setBackground(getBackground());
        }
    }

    public void setLiftOnScrollTargetView(View view) {
        this.K = -1;
        if (view != null) {
            this.L = new WeakReference(view);
            return;
        }
        WeakReference weakReference = this.L;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.L = null;
    }

    public void setLiftOnScrollTargetViewId(int i) {
        this.K = i;
        WeakReference weakReference = this.L;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.L = null;
    }

    public void setLiftableOverrideEnabled(boolean z) {
        this.F = z;
    }

    @Override // android.widget.LinearLayout
    public void setOrientation(int i) {
        if (i == 1) {
            super.setOrientation(i);
        } else {
            p70.s("AppBarLayout is always vertical and does not support horizontal orientation");
        }
    }

    public void setPendingAction(int i) {
        this.C = i;
    }

    public void setStatusBarForeground(Drawable drawable) {
        Drawable drawable2 = this.U;
        if (drawable2 != drawable) {
            Integer numValueOf = null;
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
            this.U = drawableMutate;
            if (drawableMutate instanceof m34) {
                numValueOf = Integer.valueOf(((m34) drawableMutate).S);
            } else {
                ColorStateList colorStateListN = e74.n(drawableMutate);
                if (colorStateListN != null) {
                    numValueOf = Integer.valueOf(colorStateListN.getDefaultColor());
                }
            }
            this.V = numValueOf;
            Drawable drawable3 = this.U;
            boolean z = false;
            if (drawable3 != null) {
                if (drawable3.isStateful()) {
                    this.U.setState(getDrawableState());
                }
                this.U.setLayoutDirection(getLayoutDirection());
                this.U.setVisible(getVisibility() == 0, false);
                this.U.setCallback(this);
            }
            if (this.U != null && getTopInset() > 0) {
                z = true;
            }
            setWillNotDraw(!z);
            postInvalidateOnAnimation();
        }
    }

    public void setStatusBarForegroundColor(int i) {
        setStatusBarForeground(new ColorDrawable(i));
    }

    public void setStatusBarForegroundResource(int i) {
        setStatusBarForeground(l70.o(getContext(), i));
    }

    @Deprecated
    public void setTargetElevation(float f) {
        to.D(this, f);
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        boolean z = i == 0;
        Drawable drawable = this.U;
        if (drawable != null) {
            drawable.setVisible(z, false);
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.U;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return c(layoutParams);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final LinearLayout.LayoutParams generateDefaultLayoutParams() {
        return new me(-2);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ LinearLayout.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return c(layoutParams);
    }
}
